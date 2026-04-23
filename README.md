# desafio-backend-frameworks

Atividade prática da Unidade I sobre Arquitetura em Camadas. A ideia foi criar o mesmo projeto de cadastro de usuários duas vezes, cada um num framework diferente, pra comparar como cada um lida com a organização do código.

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

## Endpoints (os dois projetos têm os mesmos)

| Método | Rota           | O que faz               |
|--------|----------------|-------------------------|
| GET    | /usuarios      | Lista todos os usuários |
| GET    | /usuarios/{id} | Busca usuário por ID    |
| POST   | /usuarios      | Cria novo usuário       |
| PUT    | /usuarios/{id} | Atualiza usuário        |
| DELETE | /usuarios/{id} | Remove usuário          |

---

## Como as camadas se comunicam

Os dois projetos seguem o padrão MVC. Na prática, o fluxo funciona assim:

```
Requisição HTTP
     ↓
  Routes (Express) / @RequestMapping (Spring)
     ↓
  Controller → decide o que fazer com a requisição
     ↓
  Service / Model → cuida dos dados e regras de negócio
     ↓
  Resposta HTTP
```

**Model** — é onde fica a estrutura do usuário (nome, e-mail, senha) e as validações. Não sabe nada sobre HTTP, só conhece o dado em si.

**Controller** — recebe a requisição, checa o básico e repassa pro Model ou Service. Também monta a resposta (200, 404, 409...).

**Routes / Service** — no Express, as rotas só ligam a URL ao controller certo. No Spring Boot não tem uma pasta de rotas separada, isso é feito com anotações direto no controller (`@GetMapping`, etc.). O Service aparece lá pra isolar melhor a lógica de negócio.

---

## Comparação entre os dois frameworks

### Configuração inicial

O Express foi bem mais rápido de subir. Basicamente `npm init`, instala o express e já tá rodando. Não tem estrutura obrigatória, você monta do jeito que quiser — o que é bom e ruim ao mesmo tempo.

O Spring Boot já vem com mais coisa "pronta". Usei o [Spring Initializr](https://start.spring.io) pra gerar o projeto base, o que ajudou bastante. Mas até entender onde colocar cada arquivo e como as anotações funcionam, levou um tempo a mais.

---

### Verbosidade

Essa diferença é bem visível. No Express, um controller simples tem umas 30 linhas. No Spring Boot, a mesma coisa facilmente passa de 60, por causa das anotações, getters/setters, tipagem obrigatória em tudo...

Não acho que um é melhor que o outro nesse ponto — o Java ser mais verboso também significa que o código fica mais explícito e previsível. Mas pra quem tá começando, o Express é bem menos intimidador.

---

### Gestão de dependências

O `package.json` do Node é simples de ler e mexer. O `pom.xml` do Maven assusta um pouco no começo, mas os Spring Starters ajudam muito: em vez de adicionar várias dependências na mão, você coloca um `spring-boot-starter-web` e ele já puxa tudo que precisa.

---

### Resumo

| Critério               | Node.js / Express        | Java / Spring Boot       |
|------------------------|--------------------------|--------------------------|
| Configuração inicial   | Muito simples            | Requer mais setup        |
| Verbosidade            | Baixa                    | Alta                     |
| Tipagem                | Dinâmica                 | Estática                 |
| Dependências           | npm / package.json       | Maven / pom.xml          |
| Curva de aprendizado   | Suave                    | Moderada                 |

No geral, o Express é melhor pra quem quer ir rápido ou tá aprendendo. O Spring Boot compensa a complexidade inicial quando o projeto cresce — a estrutura mais rígida ajuda a manter tudo organizado em equipe.

---

## Como rodar

**Node.js / Express**
```bash
cd node-express
npm install
npm start
# http://localhost:3000
```

**Java / Spring Boot**
```bash
cd java-springboot
./mvnw spring-boot:run
# http://localhost:8080
```
