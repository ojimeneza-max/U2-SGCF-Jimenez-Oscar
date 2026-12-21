[readme.md.txt](https://github.com/user-attachments/files/36629072/readme.md.txt)
# Módulo de Sucursales - SGCF

**Estudiante:** Oscar Jimenez Ayala

## Descripción
Este proyecto es el **Módulo de Sucursales** del Sistema de Gestión Comercial y Financiera (SGCF), desarrollado en **Spring Boot**. Permite gestionar la información de las sucursales de la empresa mediante una **API REST** y una **vista web dinámica con Thymeleaf**.

## ¿Qué hace el módulo?
- **Listar y buscar:** Permite ver todas las sucursales registradas o buscar una por su ID.
- **Registrar:** Crea nuevas sucursales con sus datos (código, nombre, ciudad, dirección, teléfono, correo, capacidad de empleados, fecha de apertura y estado).
- **Actualizar:** Modifica la información de una sucursal existente.
- **Eliminar:** Borra una sucursal del sistema.
- **Validaciones:** Controla errores como datos vacíos (`400`), registros que no existen (`404`) y códigos repetidos (`409`).
- **Vista web:** Muestra la tabla actualizada automáticamente en `http://localhost:8080/sucursales` usando Thymeleaf.

## Pruebas
Todas las operaciones fueron probadas en **Postman** y la colección se encuentra guardada en la carpeta `postman/`.

---
**Práctica completada.**
