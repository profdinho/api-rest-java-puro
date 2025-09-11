# Servidor HTTP Simples com Java Puro

Um servidor HTTP simples implementado em Java puro.

## Como executar

1. Clone o repositório
```sh
git clone https://github.com/profdinho/api-rest-java-puro.git
cd api-rest-java-puro
```
2. Execute a classe Main
3. Acesse os endpoints via navegador ou ferramentas como Postman ou curl:
- ` GET http://localhost:8080/api/users` - Lista todos os usuários
- ` POST http://localhost:8080/api/users` - Adiciona um novo usuário (enviando JSON no corpo da requisição).

  Exemplo de corpo da requisição:
    ```json
    {
      "nome": "João",
      "email": "joao@email.com"
    }
    ```
- ` DELETE http://localhost:8080/api/users/{id}` - Deleta um usuário pelo ID
