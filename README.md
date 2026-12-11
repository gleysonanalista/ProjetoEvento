Projeto Cadastro de Evento

Tecnologias utilizadas: 
 1) Spring Boot no Backend e Angular no Frontend
 2) Docker para conteinização das aplicações
 3) Banco Dados Postgress

Principais Apis Desenvolvidas 
GET /api/events – listagem com paginação (page, size)
GET /api/events/{id} – detalhes do evento
POST /api/events – cria novo evento
PUT /api/events/{id} – atualiza evento existente
DELETE /api/events/{id} – remove (soft delete)

Para Rodar: 
 1) faça o git clone do repositorio: https://github.com/gleysonanalista/ProjetoEvento.git
 2) Premissa: Ter o Docker Desktop instalado na maquina e Startado
 3) abra o projeto no Intellij(Ide usada para desenvolvimento)
 4) abra um terminal e execute o comando: docker compose up --build
