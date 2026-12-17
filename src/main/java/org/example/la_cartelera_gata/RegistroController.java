package org.example.la_cartelera_gata;

import org.example.la_cartelera_gata.entity.Usuario;
import org.example.la_cartelera_gata.entity.UsuarioRepository;
import org.example.la_cartelera_gata.entity.enums.Estado;
import org.example.la_cartelera_gata.entity.enums.Rol;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Controller
public class RegistroController {
    private static final Logger logger = LoggerFactory.getLogger(RegistroController.class);

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public RegistroController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/registro")
    public String mostrarFormulario(Model model) {
        model.addAttribute("registro", new RegistroUsuarioForm());
        return "RegistroPrueba";
    }

    @PostMapping("/registro")
    public String registrar(
            @ModelAttribute("registro") RegistroUsuarioForm form,
            Model model,
            RedirectAttributes redirectAttributes) {
        String nombre = limpiar(form.getNombre());
        String apellidos = limpiar(form.getApellidos());
        String email = limpiar(form.getEmail());
        String password = form.getPassword();

        if (nombre == null || nombre.isBlank() || nombre.length() > 50
                || (apellidos != null && apellidos.length() > 50)
                || email == null || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
                || email.length() > 50 || password == null || password.length() < 8
                || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            model.addAttribute("error", "Revisa los datos: completa los campos obligatorios y usa una contraseña de 8 a 72 bytes.");
            return "RegistroPrueba";
        }

        email = email.toLowerCase(Locale.ROOT);
        try {
            if (usuarioRepository.existsByEmail(email)) {
                model.addAttribute("error", "Ya existe una cuenta registrada con ese correo.");
                return "RegistroPrueba";
            }

            Usuario usuario = new Usuario();
            usuario.setNombre(nombre);
            usuario.setApellidos(apellidos);
            usuario.setEmail(email);
            usuario.setPassword(passwordEncoder.encode(password));
            usuario.setRol(Rol.USUARIO);
            usuario.setEstado(Estado.ACTIVO);
            usuarioRepository.saveAndFlush(usuario);
        } catch (DataIntegrityViolationException exception) {
            model.addAttribute("error", "Ya existe una cuenta registrada con ese correo.");
            return "RegistroPrueba";
        } catch (DataAccessException exception) {
            logger.error("No se pudo guardar el nuevo usuario en la base de datos.", exception);
            model.addAttribute("error", "No se pudo completar el registro. Comprueba la conexión y las credenciales de la base de datos e inténtalo de nuevo.");
            return "RegistroPrueba";
        }

        redirectAttributes.addFlashAttribute("exito", "¡Tu cuenta se ha creado correctamente!");
        return "redirect:/registro";
    }

    private String limpiar(String valor) {
        if (valor == null) {
            return null;
        }
        String limpio = valor.trim();
        return limpio.isEmpty() ? null : limpio;
    }
}
