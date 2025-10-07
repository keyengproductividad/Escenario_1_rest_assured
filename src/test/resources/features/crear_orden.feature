Feature: Crear orden PetStore

  @test1
  Scenario: Crear orden

    When creo la orden con id 1 , petId 1, quantity 1, shipDate "2025-10-06T23:40:18.017Z",status "placed", complete "true"
    Then el código de respuesta es 200
    And el id es 1
    And el status es "placed"