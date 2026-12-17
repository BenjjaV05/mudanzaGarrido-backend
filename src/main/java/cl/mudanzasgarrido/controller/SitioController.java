package cl.mudanzasgarrido.controller;

import cl.mudanzasgarrido.model.Empresa;
import cl.mudanzasgarrido.model.Servicio;
import cl.mudanzasgarrido.model.Trabajo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api")
public class SitioController {

    private final String whatsapp;
    private final String mensaje;

    public SitioController(@Value("${empresa.whatsapp}") String whatsapp,
                           @Value("${empresa.whatsapp-mensaje}") String mensaje) {
        this.whatsapp = whatsapp;
        this.mensaje = mensaje;
    }

    @GetMapping("/empresa")
    public Empresa empresa() {
        String url = "https://wa.me/" + whatsapp + "?text=" + URLEncoder.encode(mensaje, StandardCharsets.UTF_8);
        return new Empresa(
            "Fletes y Mudanzas Garrido",
            "Tu mudanza en buenas manos",
            "Realizamos mudanzas dentro de Santiago y fuera de Santiago, entregándote un servicio rápido, responsable y seguro para que tu traslado sea lo más cómodo y tranquilo posible.",
            "Somos Fletes y Mudanzas Garrido, un equipo que se dedica a trasladar hogares y empresas dentro de Santiago. "
                + "Sabemos que una mudanza es un momento importante, por eso cuidamos tus pertenencias como si fueran nuestras. "
                + "Contamos con camiones de distintos tamaños, incluidos camiones cerrados con plataforma hidráulica, "
                + "y con servicio de embalaje opcional para que llegues a tu nuevo lugar sin preocupaciones.",
            "Santiago, Chile",
            "mudanzas_garrido",
            "+56 9 4559 1458",
            url,
            List.of("Servicio rápido y seguro", "Cuidamos tus pertenencias",
                    "Servicio de embalaje (opcional)", "Servicio en Santiago"));
    }

    @GetMapping("/servicios")
    public List<Servicio> servicios() {
        return List.of(
            new Servicio("casas", "Mudanzas de casas y departamentos",
                "Te ayudamos a cambiarte de casa o departamento.",
                List.of("Mudanzas de casas y departamentos", "Traslados de muebles y electrodomésticos",
                        "Servicio de embalaje opcional")),
            new Servicio("empresas", "Mudanzas de oficinas y empresas",
                "Traslados para tu oficina o negocio, con el vehículo adecuado.",
                List.of("Mudanzas de oficinas y empresas", "Camiones de distintos tamaños según tu necesidad",
                        "Camiones cerrados con plataforma hidráulica")));
    }

    // Reemplaza los textos y coloca tus videos en frontend/public/videos/
    @GetMapping("/trabajos")
    public List<Trabajo> trabajos() {
        return List.of(
            new Trabajo(1, "Mudanza de casa", "Casas y departamentos", "/videos/mudanza1.mp4",
                "En esta oportunidad realizamos un servicio de mudanza de casa a casa dentro de la comuna de Quilicura, contando con 3 ayudantes para realizar las labores de carga y descarga.",
                "Santiago - Quilicura", "Camión cerrado", "Medio día"),
            new Trabajo(2, "Mudanza de departamento", "Casas y departamentos", "/videos/mudanza2.mp4",
                "En esta oportunidad realizamos el traslado de enseres desde un departamento hacia otro dentro de la misma comuna.",
                "Santiago - Las condes", "Camión cerrado", "Un día"),
            new Trabajo(3, "Traslado de casa", "casas y departementos", "/videos/mudanza3.mp4",
                "En esta oportunidad realizamos un nuevo servicio de mudanza desde una casa en Santiago hasta una casa en La Serena, brindando un traslado seguro, organizado y profesional.",
                "Santiago - La Serena", "Camión con plataforma hidráulica", "2 días"),
            new Trabajo(4, "Traslado de casa", "Fletes", "/videos/mudanza4.mp4",
                "En esta oportunidad realizamos un traslado especial: una casa de muñecas, desde un jardín de niños ubicado en Cerro Navia hasta una vivienda en Padre Hurtado.",
                "Santiago - Padre Hurtado", "Camión con plataforma hidraulica", "medio dia "));
    }
}
