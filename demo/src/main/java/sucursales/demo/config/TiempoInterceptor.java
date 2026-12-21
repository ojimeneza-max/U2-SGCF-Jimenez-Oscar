package sucursales.demo.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class TiempoInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        request.setAttribute("tiempoInicio", System.currentTimeMillis());
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        Long inicio = (Long) request.getAttribute("tiempoInicio");
        if (inicio != null) {
            long duracion = System.currentTimeMillis() - inicio;
            System.out.println("[INTERCEPTOR] URL: " + request.getRequestURI()
                    + " | Tiempo de procesamiento: " + duracion + " ms | Status: " + response.getStatus());
        }
    }
}
