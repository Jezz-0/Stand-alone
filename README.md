# EV01 - Sistema CRUD de Usuarios con Hibernate

Proyecto Java que implementa operaciones CRUD (Create, Read, Update, Delete) para la gestión de usuarios utilizando Hibernate ORM y MySQL.

## 📋 Descripción

Este proyecto demuestra la implementación de un sistema básico de gestión de usuarios con las siguientes funcionalidades:

- ✅ Crear usuarios
- ✅ Buscar usuarios por ID
- ✅ Modificar usuarios existentes
- ✅ Eliminar usuarios

## 🛠️ Tecnologías Utilizadas

- **Java 21**
- **Maven** - Gestión de dependencias
- **Hibernate 5.6.15** - Framework ORM
- **MySQL 8.0** - Base de datos
- **JPA (Java Persistence API)** - API de persistencia

## 📁 Estructura del Proyecto

```
EV01/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/mycompany/ev01/
│   │   │       ├── EV01.java          # Clase principal
│   │   │       ├── dao/
│   │   │       │   └── UsuarioDAO.java # Data Access Object
│   │   │       ├── model/
│   │   │       │   └── Usuario.java    # Entidad Usuario
│   │   │       └── util/
│   │   │           └── HibernateUtil.java # Utilidad de Hibernate
│   │   └── resources/
│   │       └── hibernate.cfg.xml       # Configuración de Hibernate
│   └── test/
├── pom.xml                             # Configuración Maven
└── README.md
```

## ⚙️ Configuración

### Requisitos Previos

- Java JDK 21 o superior
- Maven 3.6 o superior
- MySQL 8.0 o superior
- Apache NetBeans (opcional, pero recomendado)

### Configuración de la Base de Datos

1. Crea una base de datos en MySQL:
```sql
CREATE DATABASE stand_alone;
```

2. Crea la tabla `usuarios`:
```sql
USE stand_alone;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(255) NOT NULL,
    contraseña VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
```

3. Configura las credenciales en `src/main/resources/hibernate.cfg.xml`:
   - Usuario: `root` (o tu usuario de MySQL)
   - Contraseña: (tu contraseña de MySQL)
   - URL: `jdbc:mysql://localhost:3306/stand_alone`

## 🚀 Ejecución

### Desde NetBeans

1. Abre el proyecto en NetBeans
2. Haz clic derecho en el proyecto → **Run**

### Desde la Línea de Comandos

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar el programa
mvn exec:java
```

## 📝 Uso

El programa ejecuta automáticamente ejemplos de las operaciones CRUD:

1. **Crear usuarios**: Crea usuarios de ejemplo en la base de datos
2. **Buscar usuarios**: Busca usuarios por su ID
3. **Modificar usuarios**: Actualiza información de usuarios existentes
4. **Eliminar usuarios**: Elimina usuarios de la base de datos

## 🔧 Ejemplo de Código

```java
// Crear un nuevo usuario
UsuarioDAO dao = new UsuarioDAO();
Usuario nuevoUsuario = new Usuario("admin", "1234");
dao.crear(nuevoUsuario);

// Buscar un usuario por ID
Usuario usuario = dao.buscarPorId(1);

// Modificar un usuario
usuario.setUsuario("admin_modificado");
usuario.setContraseña("5678");
dao.modificar(usuario);

// Eliminar un usuario
dao.eliminar(usuario);
```

## 📦 Dependencias

Las dependencias se gestionan automáticamente mediante Maven:

- `hibernate-core` (5.6.15.Final)
- `mysql-connector-j` (8.0.33)
- `javax.persistence-api` (2.2)

## 👤 Autor

GA7-220501096-AA3

## 📄 Licencia

Este proyecto es parte de un ejercicio académico.

