package com.example.pet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import com.example.pet.DTO.*;
import com.example.pet.Services.*;
import com.example.pet.Transformation.EnumStatusOcorrencia;

@Controller
@CrossOrigin(origins = "*")
public class PetController {

	@Autowired
	private PetDataService petDataService;

	private final String UPLOAD_DIR = System.getProperty("user.dir").replace("/target", "") + "/uploads/";

	@GetMapping("/")
	public String index(Model model) {
		File dir = new File(UPLOAD_DIR);
		if (!dir.exists())
			dir.mkdirs();

		model.addAttribute("especies", petDataService.buscarTodasAsEspecies());

		try (var stream = Files.list(Paths.get(UPLOAD_DIR))) {
			List<String> arquivos = stream.map(path -> path.getFileName().toString()).collect(Collectors.toList());
			model.addAttribute("arquivos", arquivos);
			model.addAttribute("dadosPerdas", petDataService.buscarTodasAsPerdas());

		} catch (Exception e) {
			model.addAttribute("arquivos", Collections.emptyList());
			model.addAttribute("dadosPerdas", Collections.emptyList());
		}
		return "index";
	}

	@PostMapping("/upload")
	public String upload(@ModelAttribute RegistroPerdaDTO dto, @RequestParam("imagem") MultipartFile imagem,
			Model model) throws IOException {

		if (!imagem.isEmpty()) {

			RegistroPerdaDTO novaPerda = petDataService.registrarPerda(dto);

			String ret = uploadImagem(imagem, dto.getNome().replace(' ', '-'), novaPerda.getPerdaId(), "P");

			model.addAttribute("mensagem", "Registro de perda '" + ret + "' realizado com sucesso!");
		}

		return index(model);
	}

	private String uploadImagem(MultipartFile imagem, String nome, Integer id, String prefixo) throws IOException {
		// Pega a extensão original (ex: .jpg)
		String originalName = imagem.getOriginalFilename();
		String extensao = originalName.substring(originalName.lastIndexOf("."));

		// Novo nome: [nome]_[data]_[local].ext
		String novoNome = String.format("%s_%s%s%s", nome, prefixo, id, extensao);

		Path path = Paths.get(UPLOAD_DIR + novoNome);
		Files.write(path, imagem.getBytes());

		return novoNome;
	}

	@GetMapping("/api/pets")
	@ResponseBody // Retorna JSON em vez de HTML
	public List<String> buscarPets(@RequestParam(value = "termo", required = false) String termo) throws IOException {
		File dir = new File(UPLOAD_DIR);
		if (!dir.exists())
			return Collections.emptyList();

		try (var stream = Files.list(Paths.get(UPLOAD_DIR))) {
			return stream.map(path -> path.getFileName().toString())
					// Filtra pelo termo (ignora maiúsculas/minúsculas)
					.filter(nome -> termo == null || termo.isEmpty()
							|| nome.toLowerCase().contains(termo.toLowerCase()))
					.collect(Collectors.toList());
		}
	}

	@GetMapping("/api/perdas/termos")
	@ResponseBody // Retorna JSON em vez de HTML
	public List<RegistroPerdaDTO> buscar(@RequestParam("termo") String termo) {

		// 2. Buscar no banco
		List<RegistroPerdaDTO> resultados = petDataService.buscarPerdasPorTermos(termo);

		return resultados;
	}

	@GetMapping("/api/perda/find")
	@ResponseBody // Retorna JSON em vez de HTML
	public RegistroPerdaDTO consultarPerda(@RequestParam("id") int id) throws IOException {

		var retornoDTO = petDataService.buscarPerdaDTOPorId(id);

		if (retornoDTO != null) {
			File dir = new File(UPLOAD_DIR);
			if (!dir.exists())
				return new RegistroPerdaDTO();

			try (var stream = Files.list(Paths.get(UPLOAD_DIR))) {
				var img = stream.map(path -> path.getFileName().toString())
						.filter(nome -> nome.contains("_P" + String.valueOf(id) + ".")).findFirst();
				if (!img.isEmpty())
					retornoDTO.setUrlImagem(img.get());
			}

			return retornoDTO;
		} else
			return new RegistroPerdaDTO();

	}

	/**
	 * Lista todos os registros de achados
	 */
	@GetMapping("/achados/listar")
	public String listarAchados(Model model) {
		List<RegistroAchadoDTO> achados = petDataService.buscarTodosOsAchadosDTO();
		model.addAttribute("achados", achados);
		return "achados/listar";
	}

	/**
	 * Exibe detalhes de um achado específico para edição
	 */
	@GetMapping("/achados/detalhes/{achadoId}")
	public String detalhesAchado(@PathVariable Integer achadoId, Model model) {
		RegistroAchadoDTO achado = petDataService.obterAchadoDTOPorId(achadoId);
		RegistroPerdaDTO registroPerdaDTO = petDataService.buscarPerdaDTOPorId(achado.getIdRegistroPerdida());
		
		model.addAttribute("achado", achado);
		model.addAttribute("registroPerdaDTO", registroPerdaDTO);
		model.addAttribute("statusOcorrenciaEnum", EnumStatusOcorrencia.values());

		return "achados/detalhes";
	}

	/**
	 * Salva as alterações do registro de achado
	 */
	@PostMapping("/achados/salvar")
	public String salvarAchado(@ModelAttribute RegistroAchadoDTO achado) {
		petDataService.registrarAchadoDTO(achado);
		return "redirect:/achados/listar?sucesso=true";
	}

	@PostMapping("/api/achado")
	public ResponseEntity<String> registrarPetAchado(@RequestParam("perdaId") Integer perdaId,
													 @RequestParam("local") String localAchado,
													 @RequestParam("detalhes") String detalhes, 
													 @RequestParam("foto") MultipartFile foto) {

		try {
			// 1. Validação básica de entrada
			if (detalhes == null || detalhes.trim().isEmpty()) {
				return ResponseEntity.badRequest().body("Os detalhes não podem estar vazios.");
			}
			if (foto == null || foto.isEmpty()) {
				return ResponseEntity.badRequest().body("A foto é obrigatória.");
			}

			RegistroAchadoDTO achado = new RegistroAchadoDTO();
			achado.setIdRegistroPerdida(perdaId);
			achado.setLocalAchado(localAchado);
			achado.setStatusOcorrencia(2);
			achado.setDataAchado(LocalDate.now());
			achado.setDetalhes(detalhes);
			if (localAchado == null || localAchado.isEmpty())
				achado.setLocalAchado("Não definido");
			else
				achado.setLocalAchado(localAchado);
				
			achado.setStatusOcorrencia(2);

			petDataService.registrarAchadoDTO(achado);
			RegistroPerdaDTO perda = petDataService.buscarPerdaDTOPorId(perdaId);
			uploadImagem(foto, perda.getNome(), achado.getAchadoId(), "A");

			return ResponseEntity.ok("OK");

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Erro interno ao processar o registro.");
		}
	}

	@GetMapping("/api/achado/find")
	@ResponseBody // Retorna JSON em vez de HTML
	public RegistroAchadoDTO consultarAchado(@RequestParam("achadoId") int id) throws IOException {

		RegistroAchadoDTO retorno = petDataService.buscarAchadoDTOPorId(id);
		if (retorno != null) {
			return retorno;
		}
		return new RegistroAchadoDTO();

	}

}
