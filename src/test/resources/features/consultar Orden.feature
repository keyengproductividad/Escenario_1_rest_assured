Feature: Consulta una mascota
  @consultaMascota

  Scenario Outline: Consulta una orden por id
    Given estoy en la pagina de orden
    When hago la consulta de la orden con el id <id>
    Then el código de la respuesta de orden es <statusCode>

    Examples:
      | id        | statusCode |
      | 1         | 200        |
      | 2         | 200        |