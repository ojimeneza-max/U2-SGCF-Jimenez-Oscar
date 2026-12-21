package sucursales.demo.service;

import sucursales.demo.dto.SucursalRequest;
import sucursales.demo.dto.SucursalResponse;
import java.util.List;

public interface SucursalService {
    List<SucursalResponse> listarTodas();
    SucursalResponse buscarPorId(Long id);
    SucursalResponse registrar(SucursalRequest request);
    SucursalResponse actualizar(Long id, SucursalRequest request);
    void eliminar(Long id);
}
