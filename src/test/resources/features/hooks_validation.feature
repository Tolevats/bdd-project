# Trazabilidad: HU-006 - Como QA quiero validar que los hooks funcionan correctamente
@Hooks @Validation @SmokeTest
Feature: Validación del funcionamiento de Hooks
  Como ingeniero de QA
  Quiero verificar que los hooks se ejecutan correctamente
  Para asegurar que la inicialización y limpieza automática funciona

  Background:
    Given que el sistema de hooks está configurado

  @SmokeTest @Critical
  Scenario: Hook básico debe inicializar y limpiar navegador
    Given que estoy en la página de login
    When ingreso email "usuario@test.com"
    And ingreso contraseña "123456"
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje "Bienvenido al sistema"
    # El hook @After debe cerrar el navegador automáticamente

  @DataDriven @Regression
  Scenario Outline: Hooks condicionales deben activarse según tags
    Given que existe un usuario con email "<email>" y contraseña "<password>"
    When ingreso email "<email>"
    And ingreso contraseña "<password>"
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje "<resultado>"

    Examples: Datos para probar hooks condicionales
      | email               | password    | resultado                |
      | usuario@test.com    | 123456      | Bienvenido al sistema    |
      | admin@sistema.com   | admin2024   | Bienvenido al sistema    |

  @Security @Negative
  Scenario: Hook de seguridad debe detectar credenciales inválidas
    Given que estoy en la página de login
    When ingreso email "hacker@malicious.com"
    And ingreso contraseña "invalidPassword"
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje de error "Credenciales inválidas"
    # Hook @Security debe activar logging especial

  @WIP @Experimental
  Scenario: Hook WIP debe mostrar advertencias apropiadas
    Given que estoy en la página de login
    When ingreso email "test@wip.com"
    And ingreso contraseña "wipPassword"
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje de error "Credenciales inválidas"
    # Hook @WIP debe mostrar advertencias de desarrollo