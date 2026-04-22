# FarmManager - Sistema de Gestión de Animales

## Descripción
Sistema de gestión de animales para granjas desarrollado en Java con conexión a base de datos MySQL. Permite agregar, eliminar, listar y buscar animales de forma interactiva.

## Requisitos Previos
- Java JDK 8 o superior
- MySQL Server
- Driver MySQL Connector/J (mysql-connector-java)

## Configuración de la Base de Datos

### 1. Crear la Base de Datos
```sql
CREATE DATABASE granja_db;
USE granja_db;
```

### 2. Crear la Tabla ANIMALES
```sql
CREATE TABLE animales (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero_crotal VARCHAR(20) UNIQUE NOT NULL,
    especie VARCHAR(50) NOT NULL,
    raza VARCHAR(50) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    peso_kg DECIMAL(6,2) NOT NULL,
    estado_salud VARCHAR(50) DEFAULT 'Sano',
    proposito VARCHAR(50) NOT NULL,
    corral_id INT
);
```

### 3. Insertar Datos de Ejemplo
```sql
INSERT INTO animales (numero_crotal, especie, raza, fecha_nacimiento, peso_kg, estado_salud, proposito, corral_id)
VALUES 
('ES123456789', 'Bovino', 'Frisona', '2022-01-15', 650.50, 'Sano', 'Leche', 1),
('ES987654321', 'Bovino', 'Angus', '2021-06-20', 420.00, 'Sano', 'Carne', 1),
('ES456123789', 'Porcino', 'Duroc', '2023-03-10', 110.20, 'Enfermo', 'Carne', 2);
```

## Configuración de la Conexión

### 1. Archivo de Configuración
Editar el archivo `src/conexion/ConexionBD.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/granja_db";
private static final String USER = "root"; // Cambiar si usas otro usuario
private static final String PASSWORD = "tu_contraseña_aqui"; // Cambiar por tu contraseña
```

### 2. Agregar Driver MySQL
Asegúrate de tener el driver MySQL en el classpath:
- Descargar mysql-connector-java-x.x.x.jar
- Agregar al proyecto o classpath

## Compilación y Ejecución

### 1. Compilar el Proyecto
```bash
javac -d bin -cp "mysql-connector-java-x.x.x.jar" src/conexion/*.java src/modelo/*.java src/dao/*.java src/Main.java
```

### 2. Ejecutar la Aplicación
```bash
java -cp "bin:mysql-connector-java-x.x.x.jar" Main
```

## Uso de la Aplicación

Al ejecutar la aplicación, se mostrará el siguiente menú:

```
=== GESTIÓN DE ANIMALES - FARM MANAGER ===
1. Agregar animal
2. Eliminar animal
3. Listar todos los animales
4. Buscar animal por crotal
5. Salir
Elige una opción:
```

### Opciones del Menú

1. **Agregar animal**: Ingresa todos los datos del animal
2. **Eliminar animal**: Elige entre eliminar por ID o por número de crotal
3. **Listar todos los animales**: Muestra todos los animales registrados
4. **Buscar animal por crotal**: Busca un animal específico por su número de crotal
5. **Salir**: Cierra la aplicación

## Estructura del Proyecto

```
farme/
├── src/
│   ├── conexion/
│   │   └── ConexionBD.java (Conexión a BD)
│   ├── modelo/
│   │   └── Animal.java (POJO Animal)
│   ├── dao/
│   │   └── AnimalDAO.java (Operaciones CRUD)
│   └── Main.java (Menú principal)
├── README.md (Este archivo)
└── granja_db.sql (Script de base de datos)
```

## Manejo de Errores

La aplicación incluye manejo básico de excepciones:
- Conexión a base de datos
- Operaciones SQL
- Entrada de datos del usuario
- Validación de formatos

## Notas Importantes

- El número de crotal debe ser único
- El peso debe ser un número positivo
- La fecha de nacimiento debe estar en formato YYYY-MM-DD
- El estado de salud puede ser 'Sano' o 'Enfermo'
- El propósito puede ser 'Leche', 'Carne' o 'Reproducción'
- El ID del corral es opcional (puede ser NULL)

## Licencia
Proyecto educativo para demostración de gestión de granjas.