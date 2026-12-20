package proyecto5.tiendavideojugos.controllers;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import proyecto5.tiendavideojugos.entities.Categoria;
import proyecto5.tiendavideojugos.entities.Desarrolladora;
import proyecto5.tiendavideojugos.entities.FichaTecnica;
import proyecto5.tiendavideojugos.entities.Plataforma;
import proyecto5.tiendavideojugos.entities.Videojuego;
import proyecto5.tiendavideojugos.services.CategoriaService;
import proyecto5.tiendavideojugos.services.DesarrolladoraService;
import proyecto5.tiendavideojugos.services.FichaTecnicaService;
import proyecto5.tiendavideojugos.services.PlataformaService;
import proyecto5.tiendavideojugos.services.VideojuegoService;

import java.io.UncheckedIOException;
import java.util.Optional;

@Controller
@RequestMapping("/videojuegos")
public class VideojuegoController {

    private static final String FORMULARIO = "videojuegos/form";

    private final VideojuegoService videojuegoService;
    private final CategoriaService categoriaService;
    private final FichaTecnicaService fichaService;
    private final PlataformaService plataformaService;
    private final DesarrolladoraService desarrolladoraService;

    public VideojuegoController(VideojuegoService videojuegoService, CategoriaService categoriaService,
                                FichaTecnicaService fichaService, PlataformaService plataformaService,
                                DesarrolladoraService desarrolladoraService) {
        this.videojuegoService = videojuegoService;
        this.categoriaService = categoriaService;
        this.fichaService = fichaService;
        this.plataformaService = plataformaService;
        this.desarrolladoraService = desarrolladoraService;
    }

    @GetMapping
    public String listar(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(defaultValue = "titulo") String sortField,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {
        Sort sort = Sort.by(Sort.Direction.fromString(sortDir), sortField);
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Videojuego> pageVideojuegos = videojuegoService.listarPaginado(titulo, categoriaId, pageable);
        model.addAttribute("pageVideojuegos", pageVideojuegos);
        model.addAttribute("listCategorias", categoriaService.listar());
        model.addAttribute("titulo", titulo);
        model.addAttribute("categoriaId", categoriaId);
        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        return "videojuegos/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Optional<Videojuego> videojuego = videojuegoService.buscarPorId(id);
        if (videojuego.isEmpty()) {
            ra.addFlashAttribute("error", "El videojuego no existe.");
            return "redirect:/videojuegos";
        }
        model.addAttribute("videojuego", videojuego.get());
        return "videojuegos/detalle";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        return prepararFormulario(model, new Videojuego());
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Optional<Videojuego> videojuego = videojuegoService.buscarPorId(id);
        if (videojuego.isEmpty()) {
            ra.addFlashAttribute("error", "El videojuego no existe.");
            return "redirect:/videojuegos";
        }
        return prepararFormulario(model, videojuego.get());
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("videojuego") Videojuego videojuego,
                          BindingResult result,
                          @RequestParam(value = "archivoImagen", required = false) MultipartFile archivoImagen,
                          Model model, RedirectAttributes ra) {

        Long categoriaId = videojuego.getCategoria() != null ? videojuego.getCategoria().getId() : null;
        Categoria categoria = categoriaId == null ? null : categoriaService.buscarPorId(categoriaId).orElse(null);
        if (categoria == null) {
            result.rejectValue("categoria", "obligatoria", "Debes seleccionar una categoría");
        }
        videojuego.setCategoria(categoria);

        Long fichaId = videojuego.getFichaTecnica() != null ? videojuego.getFichaTecnica().getId() : null;
        FichaTecnica ficha = fichaId == null ? null : fichaService.buscarPorId(fichaId).orElse(null);
        if (ficha != null) {
            Optional<Videojuego> otro = videojuegoService.buscarPorFicha(fichaId);
            if (otro.isPresent() && !otro.get().getId().equals(videojuego.getId())) {
                result.rejectValue("fichaTecnica", "duplicada", "Esa ficha técnica ya está asignada a otro videojuego");
            }
        }
        videojuego.setFichaTecnica(ficha);

        Long plataformaId = videojuego.getPlataforma() != null ? videojuego.getPlataforma().getId() : null;
        Plataforma plataforma = plataformaId == null ? null : plataformaService.findById(plataformaId).orElse(null);
        videojuego.setPlataforma(plataforma);

        Long desarrolladoraId = videojuego.getDesarrolladora() != null ? videojuego.getDesarrolladora().getId() : null;
        Desarrolladora desarrolladora = desarrolladoraId == null ? null
                : desarrolladoraService.findById(desarrolladoraId).orElse(null);
        videojuego.setDesarrolladora(desarrolladora);

        if (videojuego.getTitulo() != null && !videojuego.getTitulo().isBlank()) {
            Optional<Videojuego> existente = videojuegoService.buscarPorTitulo(videojuego.getTitulo().trim());
            if (existente.isPresent() && !existente.get().getId().equals(videojuego.getId())) {
                result.rejectValue("titulo", "duplicado", "Ya existe un videojuego con ese título");
            }
        }

        if (result.hasErrors()) {
            return prepararFormulario(model, videojuego);
        }

        videojuego.setTitulo(videojuego.getTitulo().trim());
        boolean esNuevo = videojuego.getId() == null;
        try {
            videojuegoService.guardar(videojuego, archivoImagen);
        } catch (IllegalArgumentException | UncheckedIOException e) {
            result.rejectValue("imagen", "imagenInvalida", e.getMessage());
            return prepararFormulario(model, videojuego);
        }
        ra.addFlashAttribute("exito", esNuevo ? "Videojuego creado correctamente." : "Videojuego actualizado correctamente.");
        return "redirect:/videojuegos";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        try {
            videojuegoService.eliminar(id);
            ra.addFlashAttribute("exito", "Videojuego eliminado correctamente.");
        } catch (DataIntegrityViolationException e) {
            ra.addFlashAttribute("error", "No se puede eliminar el videojuego porque está incluido en algún pedido o registro relacionado.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "No se pudo eliminar el videojuego: " + e.getMessage());
        }
        return "redirect:/videojuegos";
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String imagenDemasiadoGrande(RedirectAttributes ra) {
        ra.addFlashAttribute("error", "La imagen supera el tamaño máximo permitido (5 MB).");
        return "redirect:/videojuegos";
    }

    private String prepararFormulario(Model model, Videojuego videojuego) {
        model.addAttribute("videojuego", videojuego);
        model.addAttribute("categorias", categoriaService.listar());
        model.addAttribute("fichas", fichaService.listarDisponibles(videojuego.getId()));
        model.addAttribute("plataformas", plataformaService.findAll());
        model.addAttribute("desarrolladoras", desarrolladoraService.findAll());
        return FORMULARIO;
    }
}