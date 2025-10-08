# Sistema de Gestión Simple

Proyecto básico con JPA/Hibernate y PostgreSQL.

## Entidades

- **Producto**: id, nombre, precio, stock
- **Categoria**: id, nombre

## Tecnologías

- Java 21
- JPA/Hibernate 7.0.4
- PostgreSQL 42.7.8
- Lombok 1.18.42
- Maven

## Configuración

1. Crear base de datos en PostgreSQL
2. Editar `src/main/resources/META-INF/persistence.xml`:
   - Cambiar nombre de BD en `jdbc.url`
   - Cambiar usuario y contraseña

## Ejecución

```bash
./mvnw clean compile
./mvnw exec:java -Dexec.mainClass="run.Main"
```

## Estructura

```
src/main/java/
├── config/JPAUtil.java
├── entities/
│   ├── Producto.java
│   └── Categoria.java
├── repository/
│   ├── IProducto.java
│   ├── ICategoria.java
│   └── dao/
│       ├── ProductoDAO.java
│       └── CategoriaDAO.java
└── run/Main.java
```
