package sucursales.demo.model;

import java.time.LocalDate;

public class Sucursal {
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

    public Sucursal() {}

    public Sucursal(Long id, String codigo, String nombre, String direccion, String ciudad,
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
    public void setId(Long id) { this.id = id; }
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
