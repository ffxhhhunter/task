## **Run instructions**:
1. Start the docker-compose.yml file:
    - Go to the root directory and execute `docker-compose up -d --build`
2. Now you can test functionalities:
   - Register: `curl -X POST http://localhost:8080/api/v1/auth/register -H "Content-Type: application/json" -d "{\"username\": \"user1\", \"email\": \"user@gmail.com\", \"password\": \"userpassword\"}"`  
   You can specify any registration data you want in the body arguments.
   - Login: `curl -X POST http://localhost:8080/api/v1/auth/login -H "Content-Type: application/json" -d "{\"username\": \"user1\", \"password\": \"userpassword\"}"`  
   Specify your account's data from the previous step in appropriate parameters. The JWT token will be returned in the response.
   - Process: `curl -X POST http://localhost:8080/api/v1/process -H "Content-Type: application/json" -H "Authorization: Bearer <your token>" -H "X-Internal-Token: <your internaltoken>" -d "{\"text\": \"sometext\"}"`  
   You should specify your JWT token from the previous step and the `X-Internal-Token` header. The response is a transformed text from your input in "text" body argument.