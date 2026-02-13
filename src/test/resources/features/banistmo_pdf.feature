Feature: Validar PDF de Prohibiciones en Banistmo

  Scenario: Navegar hasta Prohibiciones y validar el PDF generado
    Given que ingreso a Banistmo Personas
    When navego a Prestamos de Autos desde Productos y Servicios
    And ingreso a Prestamos de Automoviles Regulares con "Descubre mas"
    And abro Tasas y tarifas y selecciono Prohibiciones
    Then el PDF descargado debe ser el correcto
