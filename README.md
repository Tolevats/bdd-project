# Proyecto BDD - Escenarios de Comportamiento

## 📋 Descripción del Proyecto

Este proyecto implementa un conjunto completo de pruebas automatizadas basadas en la metodología **Behavior Driven Development (BDD)** utilizando **Cucumber** y **Java**. El objetivo es validar las funcionalidades principales de una aplicación web de gestión de usuarios, incluyendo registro, login y operaciones CRUD.

## 🎯 Objetivos Cumplidos

- ✅ Implementación de escenarios BDD con sintaxis Gherkin
- ✅ Step Definitions robustas con manejo de errores
- ✅ Sistema de Hooks para inicialización y limpieza automática
- ✅ Organización con Tags para ejecución selectiva
- ✅ Scenario Outlines para pruebas con múltiples datos
- ✅ Runners especializados para diferentes tipos de prueba
- ✅ Integración con Selenium WebDriver
- ✅ Generación de reportes automáticos

## 🏗️ Estructura del Proyecto

```
src/
├── test/
│   ├── java/
│   │   ├── hooks/              # Hooks de inicialización y limpieza
│   │   │   ├── Hooks.java
│   │   │   └── ConditionalHooks.java
│   │   ├── runners/            # Configuradores de ejecución
│   │   │   ├── TestRunner.java
│   │   │   ├── SmokeTestRunner.java
│   │   │   ├── LoginTestRunner.java
│   │   │   ├── CrudTestRunner.java
│   │   │   ├── RegressionTestRunner.java
│   │   │   ├── ScenarioOutlineRunner.java
│   │   │   └── HooksTestRunner.java
│   │   ├── steps/              # Implementación de pasos
│   │   │   ├── LoginSteps.java
│   │   │   ├── RegistroSteps.java
│   │   │   ├── ValidationSteps.java
│   │   │   └── HooksValidationSteps.java
│   │   └── utils/              # Utilidades del proyecto
│   │       ├── DriverManager.java
│   │       ├── TagDocumentation.java
│   │       └── TagValidationTest.java
│   └── resources/
│       └── features/           # Escenarios en Gherkin
│           ├── login.feature
│           ├── registro.feature
│           ├── login_outline.feature
│           ├── registro_outline.feature
│           └── hooks_validation.feature
```

## 🏃‍♂️ Ejecutar las Pruebas

### Prerrequisitos
- Java 21 o superior
- Maven 3.6+
- Chrome browser instalado

### Ejecución Completa
```bash
# Ejecutar todas las pruebas
mvn test

# Ejecutar con runner específico
mvn test -Dtest=TestRunner
```

### Ejecución por Tipo de Prueba
```bash
# Solo Smoke Tests (pruebas críticas rápidas)
mvn test -Dtest=SmokeTestRunner

# Solo pruebas de Login
mvn test -Dtest=LoginTestRunner

# Solo pruebas CRUD
mvn test -Dtest=CrudTestRunner

# Solo Scenario Outlines
mvn test -Dtest=ScenarioOutlineRunner

# Regression completa
mvn test -Dtest=RegressionTestRunner

# Validación de Hooks
mvn test -Dtest=HooksTestRunner
```

### Ejecución por Tags
```bash
# Usando filtros de Maven
mvn test -Dcucumber.filter.tags="@SmokeTest"
mvn test -Dcucumber.filter.tags="@Login and @Positive"
mvn test -Dcucumber.filter.tags="@DataDriven"
mvn test -Dcucumber.filter.tags="not @WIP"
```

## 🏷️ Sistema de Tags Implementado

### Por Funcionalidad
- `@Login` - Escenarios de autenticación
- `@Registro` - Escenarios de registro de usuario
- `@CRUD` - Operaciones de datos
- `@Functional` - Funcionalidades principales

### Por Prioridad
- `@SmokeTest` - Pruebas críticas esenciales
- `@Regression` - Suite completa de regresión
- `@Critical` - Funcionalidades críticas del sistema

### Por Tipo
- `@Positive` - Casos de éxito esperado
- `@Negative` - Casos de error y validación
- `@DataDriven` - Pruebas con múltiples datasets
- `@Security` - Validaciones de seguridad
- `@Validation` - Validaciones de formularios

### Por Estado
- `@WIP` - Work in Progress (en desarrollo)
- `@ignore` - Temporalmente deshabilitados

## 📊 Reportes Generados

Después de la ejecución, los reportes se generan en:

```
target/
├── cucumber-html-reports/          # Reporte principal HTML
├── cucumber-json-reports/          # Datos en formato JSON
├── cucumber-junit-reports/         # Reporte compatible JUnit
├── cucumber-timeline/              # Timeline de ejecución
├── screenshots/                    # Screenshots de fallos
└── cucumber-reports-{runner}/      # Reportes por runner específico
```

## 📋 Trazabilidad con Historias de Usuario

| Feature | Historia de Usuario | Escenarios | Estado |
|---------|-------------------|------------|--------|
| **login.feature** | HU-001: Autenticación | 3 escenarios | ✅ Completado |
| **registro.feature** | HU-002: Registro de usuarios | 3 escenarios | ✅ Completado |
| **login_outline.feature** | HU-003: Validación credenciales múltiples | 3 outlines | ✅ Completado |
| **registro_outline.feature** | HU-004: Validación registro múltiple | 3 outlines | ✅ Completado |
| **hooks_validation.feature** | HU-006: Validación de hooks | 4 escenarios | ✅ Completado |

## 🔧 Funcionalidades Técnicas Destacadas

### Hooks Automatizados
- **@Before/@After**: Inicialización y limpieza automática por escenario
- **@BeforeAll/@AfterAll**: Configuración global de la suite
- **Hooks Condicionales**: Activación específica por tags
- **Captura automática**: Screenshots en fallos
- **Logging detallado**: Trazabilidad completa de ejecución

### Gestión Robusta de WebDriver
- Patrón Singleton thread-safe para el driver
- Configuración automática de ChromeDriver
- Manejo de timeouts personalizables
- Generación dinámica de páginas de prueba
- Limpieza automática de recursos

### Scenario Outlines Avanzados
- Múltiples combinaciones de datos de prueba
- Validación de casos límite y edge cases
- Separación clara entre datos válidos e inválidos
- Reutilización eficiente de step definitions

## 📈 Estadísticas del Proyecto

- **Total Features**: 5 archivos
- **Total Escenarios**: 17 escenarios individuales
- **Step Definitions**: 45+ pasos implementados
- **Hooks**: 15+ hooks especializados
- **Runners**: 7 configuradores diferentes
- **Tags**: 15+ etiquetas organizacionales

## 🚀 Mejores Prácticas Implementadas

1. **Separación de responsabilidades**: Features, Steps, Hooks, Utils
2. **Reutilización de código**: DriverManager centralizado
3. **Manejo de errores**: Try-catch comprehensivo con logging
4. **Timeouts inteligentes**: Esperas explícitas e implícitas
5. **Limpieza automática**: Recursos liberados automáticamente
6. **Trazabilidad completa**: Logs detallados y reportes
7. **Configuración flexible**: Multiple runners especializados

## 🔍 Casos de Prueba Cubiertos

### Autenticación (Login)
- ✅ Login exitoso con credenciales válidas
- ✅ Error con credenciales inválidas  
- ✅ Validación de campos vacíos
- ✅ Múltiples combinaciones válidas (Scenario Outline)
- ✅ Validación de errores múltiples (Scenario Outline)

### Registro de Usuario
- ✅ Registro exitoso con datos válidos
- ✅ Error con email duplicado
- ✅ Validación de contraseñas no coincidentes
- ✅ Múltiples tipos de usuarios válidos (Scenario Outline)
- ✅ Validaciones con datos inválidos (Scenario Outline)

### Validación de Sistema
- ✅ Funcionamiento correcto de hooks
- ✅ Inicialización automática de navegador
- ✅ Limpieza automática de recursos
- ✅ Captura automática de screenshots en fallos

## 🎓 Valor Educativo del Proyecto

Este proyecto demuestra dominio completo de:
- Metodología BDD y su implementación práctica
- Cucumber framework con Java
- Selenium WebDriver para automatización web
- Patrones de diseño (Singleton, Page Object implícito)
- Gestión de dependencias con Maven
- Testing automation best practices
- Logging y debugging efectivo

## 📝 Información

**Desarrolladora**: Tolevats  
**Versión**: 1.0  
**Tecnologías**: Java 21, Cucumber 7.27.0, Selenium 4.34.0, JUnit 5.13.4  
**Patrón de diseño**: BDD con Page Object Model implícito

---
*Proyecto desarrollado como demostración de competencias en automatización de pruebas BDD*