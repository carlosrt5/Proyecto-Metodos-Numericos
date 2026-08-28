package metodosnumericos.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.awt.Desktop;
import java.net.URI;

/**
 * Abre automáticamente el navegador por defecto apuntando a la aplicación
 * en cuanto el servidor embebido termina de arrancar, para no tener que
 * escribir la URL a mano cada vez que se ejecuta en local.
 *
 * Se ignora en pruebas (@SpringBootTest sin servidor real) porque en ese
 * caso Spring Boot no publica la propiedad "local.server.port".
 */
@Slf4j
@Component
public class DevBrowserLauncher {

    private static final String FLAG_YA_ABIERTO = "metodosnumericos.browserOpened";

    @EventListener(ApplicationReadyEvent.class)
    public void abrirNavegador(ApplicationReadyEvent event) {
        // Evita abrir una pestaña nueva en cada reinicio de DevTools dentro del mismo proceso
        if (System.getProperty(FLAG_YA_ABIERTO) != null) {
            return;
        }

        Environment env = event.getApplicationContext().getEnvironment();
        String port = env.getProperty("local.server.port");
        if (port == null) {
            // No hay servidor web real arrancado (p. ej. una prueba) -> no hacer nada
            return;
        }

        System.setProperty(FLAG_YA_ABIERTO, "true");

        if (!Desktop.isDesktopSupported() || !Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
            return;
        }

        String url = "http://localhost:" + port;
        try {
            Desktop.getDesktop().browse(new URI(url));
            log.info("Abriendo el navegador automáticamente en {}", url);
        } catch (Exception e) {
            log.warn("No se pudo abrir el navegador automáticamente: {}", e.getMessage());
        }
    }
}
