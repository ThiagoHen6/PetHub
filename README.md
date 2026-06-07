# PetHub 🐾

API REST para gerenciamento de pets por usuário, com autenticação JWT e controle de acesso por conta.

## Sobre o projeto

O PetHub permite que usuários cadastrem e gerenciem seus animais de estimação de forma segura. Cada usuário só tem acesso aos próprios pets, e todas as rotas (exceto cadastro e login) exigem autenticação via token JWT.

## Funcionalidades

- Cadastro e login de usuários com senha criptografada (BCrypt)
- Autenticação stateless via JWT
- CRUD completo de pets vinculados ao usuário logado
- Listagem paginada de pets
- Suporte aos tipos: `GATO`, `CACHORRO`, `PASSARO`

## Tecnologias

- Java 21
- Spring Boot 4.0.6
- Spring Security + JWT (jjwt 0.11.5)
- Spring Data JPA
- Bean Validation
- Lombok
- MySQL
- Maven

## Estrutura do projeto

```
src/
└── main/java/com/example/pethub/
    ├── controller/      # AuthController, PetController, UserController
    ├── dto/             # PetRequestDTO, PetResponseDTO, UserRequestDTO, UserResponseDTO
    ├── mapper/          # PetMapper, UserMapper
    ├── model/           # Pet, User, PetType
    ├── repository/      # PetRepository, UserRepository
    ├── security/        # SecurityConfig, JwtFilter, EncoderConfig, JwtService
    └── service/         # PetService, UserService
```

## Endpoints principais

### Auth
| Método | Rota | Descrição |
|--------|------|-----------|
| POST | `/auth/login` | Login — retorna token JWT |

### Usuários
| Método | Rota | Autenticação |
|--------|------|--------------|
| POST | `/usuarios/cadastrar` | Não |

### Pets
| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/pets?pagina=0&tamanho=10` | Lista pets do usuário logado |
| POST | `/pets` | Cadastra novo pet |
| PUT | `/pets/{id}` | Atualiza pet |
| DELETE | `/pets/{id}` | Remove pet |

> Todas as rotas de `/pets` exigem o header `Authorization: Bearer {token}`

## Como executar

### Pré-requisitos

- Java 21+
- MySQL rodando localmente
- Maven

### Configuração

Configure seu banco no `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/pethub
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.hibernate.ddl-auto=update
```

### Rodando

```bash
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

## Exemplo de uso

**1. Cadastrar usuário**
```bash
POST /usuarios/cadastrar
{
  "username": "thiago",
  "password": "123456"
}
```

**2. Fazer login**
```bash
POST /auth/login
{
  "username": "thiago",
  "password": "123456"
}
# Retorna: { "token": "eyJ..." }
```

**3. Cadastrar pet**
```bash
POST /pets
Authorization: Bearer eyJ...
{
  "petName": "Bolinha",
  "age": 3,
  "race": "Vira-lata",
  "petType": "CACHORRO",
  "description": "Muito brincalhão"
}
```

## Autor

[Thiago](https://github.com/ThiagoHen6)
