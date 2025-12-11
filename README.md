# fake-store-api-test

Template de projeto de teste utilizando Rest Assured para testes integrados de APIs REST
Este projeto tem como objetivo auxiliar na estrutura inicial de um projeto de testes integrado funcionais para APIs Rest.

## [Estratégia de Testes](https://wiki.sicredi.io/pages/viewpage.action?pageId=212111754)
- Testes de Healthcheck
    - Pacote de testes que visa validar a saúde da API, deveria ser o primeiro nível de teste.
- Testes de Contrato
  - Pacote de testes que validam os contratos existentes na API, deveria ser o segundo nível de teste.
- Testes Funcionais 
    - Pacote de testes que validam todas rotas existentes na API, deveria ser o terceiro nível de teste.
- Testes com Mock
    - Pacote de testes que validam a API quando ela não está disponível em ambiente de teste.

### Estratégia de Smoke Test
- Estes testes devem ficar em um repositório de projeto separado.
  - Acesse a documentação para mais detalhes de smoke-test: 
    - https://gitlab.sicredi.net/qualidade/templates/smoke

## Tecnologias e Bibliotecas
- Java 21
- Gradle
- [TestNG 7.11.0](https://testng.org/doc/)
- [Rest Assured 5.4.0](https://github.com/rest-assured/rest-assured/wiki/GettingStarted)
- [Json Schema Validator](https://github.com/rest-assured/rest-assured/wiki/Usage#json-schema-validation)
- [Lombok 1.18.32](https://projectlombok.org/)
- [Java Faker 1.0.2](https://github.com/DiUS/java-faker)
- [Owner 1.0.12](https://github.com/owner/owner)
- [Tm4j-Integration](https://gitlab.sicredi.net/common/qa/tm4j-integration)
- [Gerador Massa Dados](https://gitlab.sicredi.net/qualidade/gerador-massa-dados)

## Padrões de Projeto
- Orientação a Objetos
- Builder
- Factory
- DataProvider

## Como executar via linha de comando
- Para isso basta executar a linha de comando a seguir:
```shell
gradle test --tests healthcheck.qa.figueiredo.nicolas.HealthCheckTest
```

## Configuração para clone manual (fora da Devconsole)
Caso você realize o clone do template manualmente você deve obrigatoriamente alterar as seguintes propriedades:
- No arquivo **build.gradle** alterar o atributo _group_.
- No arquivo **settings.gradle** alterar o atributo _rootProject.name_.


