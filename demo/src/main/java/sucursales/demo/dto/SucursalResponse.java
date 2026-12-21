package sucursales.demo.dto;

import java.time.LocalDate;

public class SucursalResponse {
    private Long id;
    private String codigo;
    private String nombre;
    private String direccion;
    private String ciudad;
    private String telefono;
    private String correo;
    private Integer capacidadEmpleados;
    private LocalDate fechaApertura;
    private Boolean activa;

    public SucursalResponse(Long id, String codigo, String nombre, String direccion, String ciudad,
                            String telefono, String correo, Integer capacidadEmpleados,
                            LocalDate fechaApertura, Boolean activa) {
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.correo = correo;
        this.capacidadEmpleados = capacidadEmpleados;
        this.fechaApertura = fechaApertura;
        this.activa = activa;
    }

    public Long getId() { return id; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getCiudad() { return ciudad; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public Integer getCapacidadEmpleados() { return capacidadEmpleados; }
    public LocalDate getFechaApertura() { return fechaApertura; }
    public Boolean getActiva() { return activa; }
}
