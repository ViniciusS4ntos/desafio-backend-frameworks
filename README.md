# desafio-backend-frameworks

Repositório do desafio prático da Unidade I — Arquitetura em Camadas e Classificação por Linguagem.

Dois projetos back-end implementados com arquitetura MVC para o cadastro de usuários:

- `/node-express` — Node.js com Express
- `/java-springboot` — Java com Spring Boot

---

## Estrutura do Repositório

```
desafio-backend-frameworks/
├── node-express/
│   ├── package.json
│   └── src/
│       ├── app.js
│       ├── models/
│       │   └── UserModel.js
│       ├── controllers/
│       │   └── UserController.js
│       └── routes/
│           └── UserRoutes.js
│
└── java-springboot/
    ├── pom.xml
    └── src/main/java/com/desafio/cadastro/
        ├── CadastroApplication.java
        ├── models/
        │   └── User.java
        ├── controllers/
        │   └── UserController.java
        └── services/
            └── UserService.java
```

---

## Endpoints disponíveis (ambos os projetos)

| Método | Rota           | Descrição               |
|--------|----------------|-------------------------|
| GET    | /usuarios      | Lista todos os usuários |
| GET    | /usuarios/{id} | Busca usuário por ID    |
| POST   | /usuarios      | Cria novo usuário       |
| PUT    | /usuarios/{id} | Atualiza usuário        |
| DELETE | /usuarios/{id} | Remove usuário          |

---

## Explicação da Arquitetura em Camadas (MVC)

Ambos os projetos seguem o padrão MVC, onde cada camada tem uma responsabilidade bem definida:

### Model
Representa a entidade `User` e suas regras de validação. É aqui que os dados são estruturados — campos obrigatórios, formato do e-mail, tamanho mínimo de senha. O Model não sabe nada sobre requisições HTTP ou interface; ele só conhece o dado.

### Controller
Recebe as requisições HTTP, extrai os dados necessários e decide o que fazer com eles. Não executa a lógica de negócio diretamente — delega para o Model (no Express) ou para o Service (no Spring Boot). Também é responsável por montar a resposta HTTP correta.

### Routes / Service
No Express, a camada de `routes` define os endpoints e conecta as URLs ao Controller correto. No Spring Boot, essa responsabilidade é assumida pelas anotações (`@GetMapping`, `@PostMapping` etc.) diretamente no Controller, e a camada `Service` surge para isolar a lógica de negócio — tornando o código ainda mais organizado.

### Fluxo de uma requisição
```
Requisição HTTP
     ↓
  Routes (Express) / @RequestMapping (Spring)
     ↓
  Controller → valida entrada e coordena
     ↓
  Service / Model → aplica regras de negócio
     ↓
  Resposta HTTP
```

---

## Comparação entre Node.js/Express e Java/Spring Boot

### Facilidade de configuração inicial

O **Node.js com Express** é extremamente simples de iniciar. Com apenas `npm init` e `npm install express`, o servidor já está funcional em poucos minutos. Não há geração de código, XML ou configurações obrigatórias — o desenvolvedor parte do zero e adiciona apenas o que precisa.

O **Spring Boot** exige um pouco mais de cerimônia na largada. A forma recomendada é usar o [Spring Initializr](https://start.spring.io), que gera a estrutura base do projeto com o `pom.xml` já configurado. Apesar disso, o Spring Boot eliminou grande parte da complexidade que existia no Spring tradicional, tornando a inicialização bastante acessível.

**Vantagem:** Node.js/Express para quem quer subir rápido; Spring Boot para quem quer uma base sólida já estruturada.

---

### Verbosidade do código

O Express é **minimalista por natureza**. Um controller inteiro pode ter poucas linhas, sem anotações, sem tipagem obrigatória e sem estrutura imposta. Isso dá liberdade, mas também exige disciplina do desenvolvedor para manter a organização.

O Spring Boot é **mais verboso**, especialmente em Java. As classes precisam de anotações (`@RestController`, `@Service`, `@Autowired`), getters/setters explícitos e tipagem forte em tudo. Em compensação, essa verbosidade traz previsibilidade: qualquer desenvolvedor Java consegue entender um projeto Spring Boot sem muito esforço, pois as convenções são bem estabelecidas.

**Vantagem:** Express para projetos menores ou protótipos; Spring Boot para equipes maiores que se beneficiam da padronização.

---

### Gestão de dependências

O **npm** (Node.js) é ágil e tem o maior ecossistema de pacotes do mundo. O `package.json` é simples de entender e manter. A desvantagem é que a liberdade de escolher tudo manualmente pode gerar inconsistências em projetos maiores.

O **Maven** (Spring Boot) usa o `pom.xml`, que é mais verboso que o `package.json`, mas oferece um gerenciamento de dependências robusto e maduro. O Spring Boot Starter simplifica muito: em vez de adicionar 5 bibliotecas separadas, basta incluir um `spring-boot-starter-web` e todas as dependências necessárias chegam juntas.

**Vantagem:** npm para agilidade; Maven/Spring Boot Starters para projetos corporativos que precisam de controle e estabilidade.

---

### Resumo comparativo

| Critério                     | Node.js / Express       | Java / Spring Boot         |
|------------------------------|-------------------------|----------------------------|
| Configuração inicial         | Muito simples           | Simples (com Initializr)   |
| Verbosidade                  | Baixa                   | Alta                       |
| Tipagem                      | Dinâmica (opcional)     | Estática (obrigatória)     |
| Gestão de dependências       | npm / package.json      | Maven / pom.xml            |
| Curva de aprendizado         | Suave                   | Moderada                   |
| Uso ideal                    | APIs rápidas, startups  | Sistemas corporativos      |
| Performance                  | Alta (I/O não-bloqueante) | Alta (JVM otimizada)     |

---

## Como executar

### Node.js / Express
```bash
cd node-express
npm install
npm start
# Servidor em http://localhost:3000
```

### Java / Spring Boot
```bash
cd java-springboot
./mvnw spring-boot:run
# Servidor em http://localhost:8080
```

---

## Tecnologias utilizadas

- Node.js + Express 4
- Java 17 + Spring Boot 3
- Arquitetura MVC
