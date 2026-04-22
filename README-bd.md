# Diseño de Base de Datos FarmManager

## 1. Análisis de Datos
La aplicación FarmManager consta de 4 entidades
- **Granjas:** Entidad raíz. Tiene un nombre, ubicación y propietario.
- **Corrales:** Lugares físicos donde residen los animales. Pertenece a una granja y tiene capacidad máxima.
- **Animales:** Almacena la información de cada animal. Tiene número de crotal, especie, raza, fecha de nacimiento, peso, propósito y estado de salud, y está asignado a un corral específico.
- **Tratamientos:** Registro de cuidados médicos aplicados a los animales.

### Relaciones
- **1 Granja posee N Corrales (1:N):** Un corral pertenece a una sola granja, pero una granja puede tener múltiples corrales.
- **1 Corral alberga N Animales (1:N):** Un animal sólo puede estar en un corral, pero un corral puede tener varios animales.
- **1 Animal recibe N Tratamientos (1:N):** Un tratamiento médico se aplica a un solo animal, pero a lo largo de su vida un animal puede recibir múltiples tratamientos.

## 2. Diagrama Entidad-Relación
El diagrama completo puede verse en Draw.io  abriendo el archivo XML `diagrama_ER.drawio`


## 3. Modelo Relacional
A partir del diagrama, se ha diseñado el siguiente esquema de tablas:

**Tabla: `granjas`**
- `id` (INT, PK, Auto): ID de la granja.
- `nombre` (VARCHAR, NOT NULL): Nombre de la granja.
- `ubicacion` (VARCHAR, NOT NULL): Ubicación.
- `propietario` (VARCHAR, NOT NULL): Nombre del dueño.

**Tabla: `corrales`**
- `id` (INT, PK, Auto): ID del corral.
- `granja_id` (INT, FK): Clave foránea referenciando `granjas(id)`.
- `nombre` (VARCHAR, NOT NULL): Nombre del corral.
- `capacidad` (INT, NOT NULL): Capacidad máxima.

**Tabla: `animales`**
- `id` (INT, PK, Auto): Identificador interno numérico.
- `numero_crotal` (VARCHAR, UNIQUE NOT NULL): Número de identificación oficial (ej: ES123).
- `especie` (VARCHAR, NOT NULL): Especie (Bovino, Porcino, Ovino, Aviar).
- `raza` (VARCHAR, NOT NULL): Raza del animal.
- `fecha_nacimiento` (DATE, NOT NULL): Fecha de nacimiento.
- `peso_kg` (DECIMAL, NOT NULL): Peso del espécimen en kilos.
- `estado_salud` (VARCHAR, DEFAULT 'Sano'): Condición de salud (Sano, Enfermo).
- `proposito` (VARCHAR, NOT NULL): Tipo de producción (Carne, Leche, Lana, Huevos).
- `corral_id` (INT, FK): Clave foránea referenciando `corrales(id)`.

**Tabla: `tratamientos`**
- `id` (INT, PK, Auto): ID del tratamiento.
- `animal_id` (INT, FK): Clave foránea referenciando a `animales(id)`.
- `descripcion` (VARCHAR, NOT NULL): Descripción del historial médico.
- `fecha` (DATE, NOT NULL): Fecha de tratamiento.

## 4. Scripts y Consultas
En el directorio `/sql`:
- `farm_db.sql`: Script DDL (CREATE TABLE) con las claves foráneas y DML (INSERT) para datos iniciales.
- `consultas.sql`: Diferentes consultas SQL.