# Actualización Segura de Datos con PreparedStatement (Repaso 19)

Programa en Java que permite modificar registros existentes en una base de datos Oracle, utilizando técnicas de parametrización para garantizar la seguridad y la integridad de la información.

## 🚀 Funcionalidades
* **Validación de Existencia:** Antes de intentar la modificación, el programa verifica mediante una consulta `SELECT` si el ID del empleado existe en la base de datos.
* **Seguridad contra Inyección SQL:** Implementa `PreparedStatement` para todas las interacciones con la base de datos, evitando la concatenación directa de variables en las sentencias SQL.
* **Lógica de Negocio Robusta:** Incluye validaciones anidadas para asegurar que tanto el ID como el nuevo salario sean valores numéricos válidos y positivos.
* **Actualización Parametrizada:** Utiliza marcadores de posición (`?`) para inyectar de forma segura los nuevos valores en la sentencia `UPDATE`.

## 🛠️ Estructura técnica
El código demuestra un flujo de control avanzado y buenas prácticas en JDBC:
* **`PreparedStatement` con Parámetros:** Uso de `ps.setDouble()` y `ps.setInt()` para asignar valores de forma tipada y segura.
* **Manejo de cursores:** Utiliza un `ResultSet` temporal para validar la presencia del registro antes de proceder con el cambio.
* **Bucles de Reintento:** Estructuras `do-while` que garantizan que el usuario no pueda avanzar hasta introducir datos que cumplan con los requisitos técnicos y de negocio.
* **Gestión de Recursos:** Implementa el cierre de sentencias y conexiones para evitar fugas de memoria (*memory leaks*) en el servidor de base de datos.