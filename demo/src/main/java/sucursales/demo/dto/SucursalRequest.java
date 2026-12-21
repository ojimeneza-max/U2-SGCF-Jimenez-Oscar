package sucursales.demo.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class SucursalRequest {
    @NotBlank(message = "El codigo es obligatorio")
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La direccion es obligatoria")
    private String direccion;

    @NotBlank(message = "La ciudad es obligatoria")
    private String ciudad;

    @NotBlank(message = "El telefono es obligatorio")
    private String telefono;

    @Email(message = "El correo debe tener un formato valido")
    @NotBlank(message = "El correo es obligatorio")
    private String correo;

    @NotNull(message = "La capacidad de empleados es obligatoria")
    @Min(value = 1, message = "La sucursal debe tener al menos 1 empleado")
    private Integer capacidadEmpleados;

    @NotNull(message = "La fecha de apertura es obligatoria")
    private LocalDate fechaApertura;

    @NotNull(message = "El estado activa/inactiva es obligatorio")
    private Boolean activa;

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public Integer getCapacidadEmpleados() { return capacidadEmpleados; }
    public void setCapacidadEmpleados(Integer capacidadEmpleados) { this.capacidadEmpleados = capacidadEmpleados; }
    public LocalDate getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(LocalDate fechaApertura) { this.fechaApertura = fechaApertura; }
    public Boolean getActiva() { return activa; }
    public void setActiva(Boolean activa) { this.activa = activa; }
}
