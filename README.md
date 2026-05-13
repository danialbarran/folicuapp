# FolicuApp 🏥

> Aplicación de escritorio para la gestión de pacientes en tratamientos de reproducción asistida.

![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk)
![SQLite](https://img.shields.io/badge/SQLite-3.46-blue?logo=sqlite)
![Maven](https://img.shields.io/badge/Maven-3-red?logo=apachemaven)
![OpenPDF](https://img.shields.io/badge/OpenPDF-1.3.30-green)

---

## 📋 Descripción

FolicuApp es una aplicación de escritorio desarrollada en Java con interfaz gráfica Swing para la gestión integral de pacientes sometidos a tratamientos de reproducción asistida. Permite registrar y hacer seguimiento de pacientes, ciclos de tratamiento, visitas médicas y mediciones foliculares, además de generar informes clínicos en PDF.

**Proyecto Final de Grado Superior en Desarrollo de Aplicaciones Multiplataforma (DAM) — iLERNA 2025/26.**

---

## ✨ Funcionalidades

- 👤 **Gestión de pacientes** — Alta, modificación y consulta con número NHC autogenerado
- 🔄 **Ciclos de tratamiento** — Registro y seguimiento de ciclos por paciente
- 📅 **Visitas médicas** — Control de visitas asociadas a cada ciclo
- 🔬 **Seguimiento folicular** — Registro de mediciones foliculares por visita
- 📄 **Generación de informes PDF** — Informes clínicos automáticos con OpenPDF
- 🔍 **Búsqueda y filtrado** — Consulta rápida de pacientes e historial completo

---

## 🏗️ Arquitectura

El proyecto sigue una **arquitectura multicapa** que separa responsabilidades:

```
src/main/java/es/folicuapp/
├── aplicacion/       # Punto de entrada — Main.java
├── modelo/           # Entidades del dominio
│   ├── Paciente.java
│   ├── Ciclo.java
│   ├── Visita.java
│   └── Foliculo.java
├── datos/            # Capa DAO — acceso a base de datos
│   ├── PacienteDAO.java
│   ├── CicloDAO.java
│   ├── VisitaDAO.java
│   ├── FoliculoDAO.java
│   └── GeneradorNHC.java
├── baseDatos/        # Conexión SQLite
│   └── Database.java
├── interfaz/         # Capa de presentación — Java Swing
│   ├── VentanaPrincipal.java
│   ├── VentanaAltaPaciente.java
│   ├── VentanaCiclo.java
│   └── VentanaVisita.java
└── util/             # Utilidades
    └── GeneradorInformePDF.java
```

### Base de datos — SQLite

5 tablas relacionales gestionadas mediante patrón DAO:

| Tabla | Descripción |
|-------|-------------|
| `pacientes` | Datos personales y médicos del paciente |
| `ciclos` | Ciclos de tratamiento por paciente |
| `visitas` | Visitas médicas por ciclo |
| `foliculos` | Mediciones foliculares por visita |
| `usuarios` | Gestión de acceso a la aplicación |

### Patrones aplicados

- **DAO (Data Access Object)** — Separación de lógica de negocio y acceso a datos
- **MVC** — Separación de modelo, vista y controlador
- **Singleton** — Gestión de conexión a base de datos

---

## 🛠️ Stack Tecnológico

| Tecnología | Versión | Uso |
|-----------|---------|-----|
| Java | 17 | Lenguaje principal |
| Java Swing | — | Interfaz gráfica de escritorio |
| SQLite JDBC | 3.46.1.0 | Base de datos local |
| Maven | 3 | Gestión de dependencias y build |
| OpenPDF | 1.3.30 | Generación de informes PDF |

---

## 📐 Documentación Técnica

El proyecto incluye documentación técnica completa:

- 📊 **Diagrama Entidad-Relación (ER)** — Modelo de base de datos
- 📦 **Diagrama de Clases UML** — Estructura del código
- 👥 **Diagrama de Casos de Uso** — Funcionalidades del sistema
- 📅 **Diagrama de Gantt** — Planificación y seguimiento del proyecto

---

## 🚀 Instalación y ejecución

### Opción A — Ejecutable directo (recomendado)

Descarga `FolicuApp.jar` desde la sección [Releases](../../releases) y ejecuta:

```bash
java -jar FolicuApp.jar
```

> Requiere **Java 17** o superior instalado.

### Opción B — Desde el código fuente

```bash
# 1. Clona el repositorio
git clone https://github.com/danialbarran/folicuapp.git

# 2. Abre el proyecto en IntelliJ IDEA como proyecto Maven

# 3. Ejecuta la clase principal
#    src/main/java/es/folicuapp/aplicacion/Main.java
```

---

## 👨‍💻 Autor

**Daniel Albarrán Peribáñez**
RPA Developer · Process Automation · AI Agents

[![LinkedIn](https://img.shields.io/badge/LinkedIn-danialbarran-blue?logo=linkedin)](https://linkedin.com/in/danialbarran)
[![GitHub](https://img.shields.io/badge/GitHub-danialbarran-black?logo=github)](https://github.com/danialbarran)

---

*Proyecto académico — Trabajo Final de Grado DAM 2025/26 — iLERNA*
