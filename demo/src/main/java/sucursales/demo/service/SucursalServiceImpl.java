package sucursales.demo.service;

import sucursales.demo.dto.SucursalRequest;
import sucursales.demo.dto.SucursalResponse;
import sucursales.demo.exception.RecursoDuplicadoException;
import sucursales.demo.exception.RecursoNoEncontradoException;
import sucursales.demo.exception.ReglaNegocioException;
import sucursales.demo.model.Sucursal;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SucursalServiceImpl implements SucursalService {

    private final Map<Long, Sucursal> repositorio = new HashMap<>();
    private final AtomicLong secuenciaId = new AtomicLong(1);

    public SucursalServiceImpl() {
        Long id1 = secuenciaId.getAndIncrement();
        repositorio.put(id1, new Sucursal(id1, "SUC-001", "Sucursal Matriz Quevedo",
                "Av. 7 de Octubre", "Quevedo", "052750111", "matriz@sgcf.ec",
                45, LocalDate.of(2020, 5, 10), true));
    }

    @Override
    public List<SucursalResponse> listarTodas() {
        return repositorio.values().stream()
                .map(this::mapearAResponse)
                .toList();
    }

    @Override
    public SucursalResponse buscarPorId(Long id) {
        Sucursal sucursal = repositorio.get(id);
        if (sucursal == null) {
            throw new RecursoNoEncontradoException("No existe una sucursal con el ID: " + id);
        }
        return mapearAResponse(sucursal);
    }

    @Override
    public SucursalResponse registrar(SucursalRequest request) {
        validarReglasDeNegocio(request);

        boolean codigoExiste = repositorio.values().stream()
                .anyMatch(s -> s.getCodigo().equalsIgnoreCase(request.getCodigo()));
        if (codigoExiste) {
            throw new RecursoDuplicadoException("Ya existe una sucursal con el codigo: " + request.getCodigo());
        }

        Long nuevoId = secuenciaId.getAndIncrement();
        Sucursal sucursal = new Sucursal(
                nuevoId, request.getCodigo(), request.getNombre(), request.getDireccion(),
                request.getCiudad(), request.getTelefono(), request.getCorreo(),
                request.getCapacidadEmpleados(), request.getFechaApertura(), request.getActiva()
        );
        repositorio.put(nuevoId, sucursal);
        return mapearAResponse(sucursal);
    }

    @Override
    public SucursalResponse actualizar(Long id, SucursalRequest request) {
        Sucursal existente = repositorio.get(id);
        if (existente == null) {
            throw new RecursoNoEncontradoException("No existe una sucursal con el ID: " + id);
        }

        validarReglasDeNegocio(request);

        boolean codigoDuplicado = repositorio.values().stream()
                .anyMatch(s -> !s.getId().equals(id) && s.getCodigo().equalsIgnoreCase(request.getCodigo()));
        if (codigoDuplicado) {
            throw new RecursoDuplicadoException("El codigo " + request.getCodigo() + " ya pertenece a otra sucursal");
        }

        existente.setCodigo(request.getCodigo());
        existente.setNombre(request.getNombre());
        existente.setDireccion(request.getDireccion());
        existente.setCiudad(request.getCiudad());
        existente.setTelefono(request.getTelefono());
        existente.setCorreo(request.getCorreo());
        existente.setCapacidadEmpleados(request.getCapacidadEmpleados());
        existente.setFechaApertura(request.getFechaApertura());
        existente.setActiva(request.getActiva());

        return mapearAResponse(existente);
    }

    @Override
    public void eliminar(Long id) {
        if (!repositorio.containsKey(id)) {
            throw new RecursoNoEncontradoException("No se puede eliminar. No existe una sucursal con el ID: " + id);
        }
        repositorio.remove(id);
    }

    private void validarReglasDeNegocio(SucursalRequest request) {
        if (request.getFechaApertura().isAfter(LocalDate.now())) {
            throw new ReglaNegocioException("La fecha de apertura no puede ser una fecha futura.");
        }
        if (request.getCapacidadEmpleados() > 500) {
            throw new ReglaNegocioException("La capacidad de empleados no puede superar los 500.");
        }
    }

    private SucursalResponse mapearAResponse(Sucursal s) {
        return new SucursalResponse(
                s.getId(), s.getCodigo(), s.getNombre(), s.getDireccion(), s.getCiudad(),
                s.getTelefono(), s.getCorreo(), s.getCapacidadEmpleados(), s.getFechaApertura(), s.getActiva()
        );
    }
}
