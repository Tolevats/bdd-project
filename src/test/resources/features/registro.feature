# Trazabilidad: HU-002 - Como visitante quiero registrarme en el sistema
@Registro @Functional
Feature: Registro de nuevos usuarios
  Como visitante del sitio web
  Quiero poder crear una cuenta nueva
  Para acceder a las funcionalidades del sistema

  Background:
    Given que estoy en la página de registro

  @SmokeTest @Positive @Critical
  Scenario: Registro exitoso con datos válidos
    When ingreso nombre "Juanita Quintana"
    And ingreso email de registro "juanita.quintana@email.com"
    And ingreso contraseña de registro "MiPassword123!"
    And confirmo la contraseña "MiPassword123!"
    And acepto los términos y condiciones
    And hago clic en el botón de registro "Crear cuenta"
    Then debería ver el mensaje de registro "¡Cuenta creada exitosamente!"
    And debería recibir un email de confirmación
    But no debería estar logueado automáticamente

  @Negative @CRUD @Regression
  Scenario: Error al registrarse con email duplicado
    Given que ya existe un usuario con email "existente@email.com"
    When ingreso nombre "Paz Manríquez"
    And ingreso email de registro "existente@email.com"
    And ingreso contraseña de registro "OtraPassword456!"
    And confirmo la contraseña "OtraPassword456!"
    And acepto los términos y condiciones
    And hago clic en el botón de registro "Crear cuenta"
    Then debería ver el mensaje de error de registro "Este email ya está registrado"
    And debería permanecer en la página de registro

  @Negative @Validation @Regression
  Scenario: Error con contraseñas que no coinciden
    When ingreso nombre "Ximena Muro"
    And ingreso email de registro "ximena.muro@email.com"
    And ingreso contraseña de registro "Password789!"
    And confirmo la contraseña "Password123!"
    And acepto los términos y condiciones
    And hago clic en el botón de registro "Crear cuenta"
    Then debería ver el mensaje de error de registro "Las contraseñas no coinciden"
    And el campo de confirmación debería estar marcado en rojo