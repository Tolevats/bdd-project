# Trazabilidad: HU-004 - Como administrador quiero validar diferentes combinaciones de datos de registro
@Registro @DataDriven @Regression
Feature: Validación de registro con múltiples combinaciones de datos
  Como administrador del sistema
  Quiero probar diferentes combinaciones de datos de registro
  Para asegurar que las validaciones funcionan correctamente

  Background:
    Given que estoy en la página de registro

  @SmokeTest @Positive
  Scenario Outline: Registro exitoso con diferentes tipos de usuarios válidos
    When ingreso nombre "<nombre>"
    And ingreso email de registro "<email>"
    And ingreso contraseña de registro "<password>"
    And confirmo la contraseña "<password>"
    And acepto los términos y condiciones
    And hago clic en el botón de registro "Crear cuenta"
    Then debería ver el mensaje de registro "¡Cuenta creada exitosamente!"
    And debería recibir un email de confirmación
    But no debería estar logueado automáticamente

    Examples: Usuarios válidos para registro
      | nombre                | email                    | password        |
      | Ana García López      | ana.garcia@nuevo.com     | Password123!    |
      | Carlos Rodríguez M.   | carlos.r@empresa.cl      | MiClave456$     |
      | María José Fernández  | mj.fernandez@gmail.com   | SuperSecure789# |

  @Negative @Validation
  Scenario Outline: Errores de validación con datos inválidos
    When ingreso nombre "<nombre>"
    And ingreso email de registro "<email>"
    And ingreso contraseña de registro "<password>"
    And confirmo la contraseña "<confirmacion>"
    And acepto los términos y condiciones
    And hago clic en el botón de registro "Crear cuenta"
    Then debería ver el mensaje de error de registro "<mensaje_error>"
    And debería permanecer en la página de registro

    Examples: Combinaciones que generan errores
      | nombre     | email                | password    | confirmacion | mensaje_error                   |
      | Juan Pérez | juan@nuevo.com       | 123456      | 123457       | Las contraseñas no coinciden    |
      | Ana López  | existente@email.com  | password789 | password789  | Este email ya está registrado   |
      | Carlos M.  | email-malformado     | 123456      | 123456       | Por favor, complete todos los campos |
      |            | vacio@test.com       | 123456      | 123456       | Por favor, complete todos los campos |
      | María José | maria@test.com       |             |              | Por favor, complete todos los campos |

  @Security @PasswordValidation
  Scenario Outline: Validación de políticas de contraseña
    When ingreso nombre "Usuario Prueba"
    And ingreso email de registro "usuario.prueba@test.com"
    And ingreso contraseña de registro "<password>"
    And confirmo la contraseña "<password>"
    And acepto los términos y condiciones
    And hago clic en el botón de registro "Crear cuenta"
    Then debería ver el mensaje de error de registro "<mensaje_error>"

    Examples: Contraseñas que no cumplen políticas
      | password | mensaje_error                              |
      | 123      | La contraseña debe tener al menos 6 caracteres |
      | 12345    | La contraseña debe tener al menos 6 caracteres |
      |          | Por favor, complete todos los campos      |