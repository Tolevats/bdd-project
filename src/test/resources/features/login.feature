# Trazabilidad: HU-001 - Como usuario quiero poder autenticarme en el sistema
Feature: Autenticación de usuario
  Como usuario del sistema
  Quiero poder iniciar sesión con mis credenciales
  Para acceder a las funcionalidades de la aplicación

  Scenario: Login exitoso con credenciales válidas
    Given que estoy en la página de login
    When ingreso usuario "admin" y contraseña "123456"
    And hago clic en el botón de iniciar sesión
    Then debería ver el mensaje "Bienvenido al sistema"
    And debería ser redirigido al dashboard principal