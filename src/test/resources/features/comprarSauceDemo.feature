Feature: Comprar en pagina Saucedemo

  Scenario: Compara exitosa
    Given que el usuario navega a la pagina de login de saucedemo
    When ingresa sus credenciales
      | usuario      |  password    |
      | standard_user|  secret_sauce|
    And Agrega 2 productos al  carrito
      | Sauce Labs Backpack    |
      | Sauce Labs Bike Light |
    And completa formulario de compra
      | firstName | lastName | zipCode |
      | Cristhian  | Cordova| 987654   |
    Then Finaliza compra y verifica mensaje "Thank you for your order!"
