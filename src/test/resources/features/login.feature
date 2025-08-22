# Trazabilidad: HU-001 - Como usuario quiero poder autenticarme en el sistema
@Login @Functional
Feature: Autenticación de usuario
  Como usuario del sistema
  Quiero poder iniciar sesión con mis credenciales
  Para acceder a las funcionalidades de la aplicación

  Background:
    Given que estoy en la página de login

  @SmokeTest @Positive @Critical
  Scenario: Login exitoso con credenciales válidas
    Given que existe un usuario con email "usuario@test.com" y contraseña "123456"
    When ingreso email "usuario@test.com"
    And ingreso contraseña "123456"
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje "Bienvenido al sistema"
    And debería ser redirigido al dashboard principal
    And debería ver mi nombre en la barra superior

  @Negative @Security @Regression
  Scenario: Error con credenciales inválidas
    When ingreso email "usuario@test.com"
    And ingreso contraseña "contraseña_incorrecta"
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje de error "Credenciales inválidas"
    And debería permanecer en la página de login
    But no debería ver el dashboard

  @Negative @Validation @Regression
  Scenario: Error con campos vacíos
    When dejo el campo email vacío
    And dejo el campo contraseña vacío
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje "Por favor, complete todos los campos"
    And los campos deberían estar marcados como requeridos