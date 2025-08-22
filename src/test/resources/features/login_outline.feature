# Trazabilidad: HU-003 - Como administrador del sistema quiero validar diferentes combinaciones de credenciales
@Login @DataDriven @Regression
Feature: Validación de credenciales con múltiples datos
  Como administrador del sistema
  Quiero probar diferentes combinaciones de credenciales
  Para asegurar que la validación funciona correctamente en todos los casos

  Background:
    Given que estoy en la página de login

  @SmokeTest @Critical
  Scenario Outline: Validación de login con múltiples credenciales válidas
    Given que existe un usuario con email "<email>" y contraseña "<password>"
    When ingreso email "<email>"
    And ingreso contraseña "<password>"
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje "<mensaje_esperado>"
    And debería ser redirigido al dashboard principal

    Examples: Usuarios válidos del sistema
      | email               | password     | mensaje_esperado        |
      | usuario@test.com    | 123456       | Bienvenido al sistema   |
      | existente@email.com | password456  | Bienvenido al sistema   |
      | admin@sistema.com   | admin2024    | Bienvenido al sistema   |

  @Negative @Security
  Scenario Outline: Validación de errores con credenciales inválidas
    When ingreso email "<email>"
    And ingreso contraseña "<password>"
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje de error "<mensaje_error>"
    And debería permanecer en la página de login
    But no debería ver el dashboard

    Examples: Combinaciones inválidas
      | email                  | password        | mensaje_error              |
      | usuario@inexistente.com| 123456          | Credenciales inválidas     |
      | usuario@test.com       | passwordIncorrecta | Credenciales inválidas     |
      | emailmal_formado       | 123456          | Credenciales inválidas     |
      | usuario@test.com       |                 | Por favor, complete todos los campos |
      |                        | 123456          | Por favor, complete todos los campos |

  @EdgeCases @Boundary
  Scenario Outline: Pruebas de límites en campos de login
    When ingreso email "<email>"
    And ingreso contraseña "<password>"
    And hago clic en el botón "Iniciar sesión"
    Then debería ver el mensaje de error "Credenciales inválidas"

    Examples: Casos límite
      | email                                          | password    |
      | a@b.co                                         | 1           |
      | usuario.con.email.muy.largo@dominio.ejemplo.com| contraseñaMuyLargaParaSerRealista123456789 |
      | usuario@test.com                               | 12345       |