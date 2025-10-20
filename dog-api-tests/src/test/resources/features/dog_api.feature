Feature: Testar a Dog API

  Scenario: Listar todas as raças de cães disponíveis
    Given que a API está disponível
    When eu consulto todas as raças
    Then a resposta deve conter a raça "hound"
    And o status code deve ser 200

  Scenario: Buscar imagens de uma raça específica
    Given que a API está disponível
    When eu consulto imagens da raça "beagle"
    Then devo receber uma lista de URLs de imagens
    And o status code deve ser 200

  Scenario: Buscar uma imagem aleatória de um cão
    Given que a API está disponível
    When eu consulto uma imagem aleatória
    Then a resposta deve conter um link de imagem válido
    And o status code deve ser 200

  Scenario: Buscar imagens de uma sub-raça
    Given que a API está disponível
    When eu consulto imagens da sub-raça "hound/afghan"
    Then devo receber uma lista de URLs de imagens
    And o status code deve ser 200
