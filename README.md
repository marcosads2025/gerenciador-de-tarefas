# Projeto de Gerenciamento de Tarefas

API REST para um sistema de gerenciamento de tarefas, permitindo a criação e organização de projetos, tarefas e responsáveis.

## Tecnologias utilizadas

- **Java 17**
- **Spring Boot**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**

## Endpoints

| Método | Rota | Descrição |
| ------ | ---- | --------- |
| `POST` | `/projetos` | Cadastrar um projeto |
| `GET` | `/projetos` | Listar projetos |
| `POST` | `/responsaveis` | Cadastrar um responsável |
| `GET` | `/responsaveis` | Listar responsáveis |
| `POST` | `/tarefas` | Criar uma tarefa |
| `GET` | `/tarefas` | Listar tarefas (filtros opcionais: `status` e `projetoId`) |
| `GET` | `/tarefas/{id}` | Buscar tarefa por ID |
| `PUT` | `/tarefas/{id}` | Atualizar tarefa |
| `DELETE` | `/tarefas/{id}` | Remover tarefa (resposta `204 No Content`) |

Status possíveis da tarefa: `NOVA`, `EM_ANDAMENTO`, `CONCLUIDA`, `CANCELADA`. Prioridade: por exemplo `ALTA` e `MEDIA`.

## Testes

Ainda não há testes automatizados neste repositório.

## Estrutura do projeto

```
src/main/java/com/eventoapp/projeto_ge_tarefas
├── controller/   # ProjetoController, ResponsavelControlle, TarefaController, TratamentoErroGlobal
├── domain/       # Projeto, Responsavel, Tarefa, Prioridade, StatusTarefa, RecursoNaoEncontradoException
├── repository/   # ProjetoRepository, ResponsavelRepository, TarefaRepository
└── service/      # ProjetoService, ResponsavelService, TarefaService
```

## Estado atual do repositório

> **Atenção:** este repositório contém apenas o código-fonte em `src/main/java` e este README. **Não há `pom.xml`, classe principal (`@SpringBootApplication`), `src/main/resources/application.properties` nem testes.** Por isso, o projeto **não compila nem executa** a partir deste repositório como ele está hoje — os comandos da seção "Como Executar o Projeto" abaixo pressupõem esses arquivos, que precisam ser adicionados primeiro.
>
> Por esse motivo, **não foram criados Dockerfile nem CI** neste PR: não há build Maven para containerizar ou testar. Próximos passos sugeridos: adicionar o `pom.xml` (Spring Boot, Java 17, `spring-boot-starter-web`, `spring-boot-starter-data-jpa` e driver PostgreSQL), a classe principal e o `application.properties` com a configuração do banco.

## Como Executar o Projeto

### Pré-requisitos

- JDK 17 ou superior instalado.
- Maven configurado nas variáveis de ambiente.
- PostgreSQL instalado e um banco de dados criado para o projeto.

### 1. Configuração do Banco de Dados

Antes de iniciar a aplicação, configure as credenciais de acesso ao seu banco de dados no arquivo `src/main/resources/application.properties`:

```properties
# Endereço do seu banco, porta e nome do banco de dados
spring.datasource.url=jdbc:postgresql://localhost:5432/seu-banco-de-dados

# Usuário e senha do PostgreSQL
spring.datasource.username=seu-usuario
spring.datasource.password=sua-senha

# Permite que o Hibernate gerencie o schema do banco (crie/atualize tabelas)
spring.jpa.hibernate.ddl-auto=update
```

### 2. Executando a Aplicação

Com o projeto aberto em seu terminal, na pasta raiz, execute o seguinte comando Maven:

```bash
mvn spring-boot:run
```

Após a inicialização, a API estará pronta para receber requisições no endereço `http://localhost:8080`.

---

## Como Testar a Aplicação com Postman

Este guia descreve o passo a passo para testar todos os endpoints da API, garantindo que o fluxo de dados (criação, leitura, atualização e exclusão) está funcionando corretamente.

### Pré-requisitos para os Testes

1.  **Aplicação em Execução:** Garanta que o projeto esteja rodando localmente.
2.  **Postman Instalado:** Tenha o Postman instalado em sua máquina.
3.  **Importar a Coleção:** Para agilizar os testes, importe a coleção de requisições abaixo. No Postman, vá em **Import > Raw text**, cole o JSON no final deste arquivo e confirme a importação.

### Passo a Passo dos Testes

Siga esta ordem para simular um fluxo de uso real da API.

#### Passo 1: Cadastrar um Responsável

Vamos criar um responsável para atribuir a uma tarefa.

1.  Na coleção do Postman, selecione a requisição **Responsáveis > Cadastrar Responsável**.
2.  Clique em **Send**.
3.  **Verificação:** Você receberá uma resposta `201 Created` com o `id` do responsável. **Anote este `id`**.

#### Passo 2: Cadastrar um Projeto

Agora, vamos criar o projeto que conterá as tarefas.

1.  Selecione a requisição **Projetos > Cadastrar Projeto**.
2.  Clique em **Send**.
3.  **Verificação:** A resposta será `201 Created`. **Anote o `id` do projeto**.

#### Passo 3: Criar uma Tarefa

Com um projeto e um responsável, podemos criar a tarefa.

1.  Selecione a requisição **Tarefas > Criar Tarefa**.
2.  Na aba **Body**, atualize o JSON com os `id`s que você anotou:

    ```json
    {
      "titulo": "Configurar ambiente de dev",
      "descricao": "Instalar todas as dependências necessárias.",
      "prioridade": "ALTA",
      "projeto": {
        "id": 1 
      },
      "responsavel": {
        "id": 1 
      }
    }
    ```

3.  Clique em **Send**.
4.  **Verificação:** A resposta será `201 Created`. **Anote o `id` da tarefa**.

#### Passo 4: Listar e Verificar

Vamos confirmar se tudo foi salvo corretamente.

1.  Execute as requisições **Listar Projetos**, **Listar Responsáveis** e **Listar Tarefas**.
2.  **Verificação:** Confirme que os itens criados aparecem nas listas.

#### Passo 5: Buscar, Atualizar e Deletar a Tarefa

1.  **Buscar:** Use a requisição **Tarefas > Buscar Tarefa por ID**, substituindo o `id` na URL pelo `id` da sua tarefa. Verifique se os dados retornam corretamente.
2.  **Atualizar:** Use a requisição **Tarefas > Atualizar Tarefa**, ajustando o `id` na URL. Mude o `status` no corpo da requisição para `"EM_ANDAMENTO"` e envie. Verifique se o corpo da resposta reflete a mudança.
3.  **Deletar:** Use a requisição **Tarefas > Remover Tarefa**, com o `id` correto na URL. A resposta deve ser `204 No Content`.
4.  **Verificação Final:** Execute a requisição **Listar Tarefas** novamente. A tarefa removida não deve mais aparecer na lista.

---

## Coleção Postman para Importação

Copie o JSON abaixo e importe no Postman para ter acesso a todas as requisições prontas para uso.

```json
{
	"info": {
		"_postman_id": "a1b2c3d4-e5f6-a1b2-c3d4-e5f6a1b2c3d4",
		"name": "Gerenciamento de Tarefas API",
		"schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
	},
	"item": [
		{
			"name": "Projetos",
			"item": [
				{
					"name": "Cadastrar Projeto",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n  \"nome\": \"Novo Projeto Web\",\n  \"descricao\": \"Descrição do novo projeto web.\"\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "http://localhost:8080/projetos",
							"protocol": "http",
							"host": [
								"localhost"
							],
							"port": "8080",
							"path": [
								"projetos"
							]
						}
					},
					"response": []
				},
				{
					"name": "Listar Projetos",
					"request": {
						"method": "GET",
						"header": [],
						"url": {
							"raw": "http://localhost:8080/projetos",
							"protocol": "http",
							"host": [
								"localhost"
							],
							"port": "8080",
							"path": [
								"projetos"
							]
						}
					},
					"response": []
				}
			]
		},
		{
			"name": "Responsáveis",
			"item": [
				{
					"name": "Cadastrar Responsável",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n  \"nome\": \"Maria Souza\",\n  \"email\": \"maria.souza@example.com\"\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "http://localhost:8080/responsaveis",
							"protocol": "http",
							"host": [
								"localhost"
							],
							"port": "8080",
							"path": [
								"responsaveis"
							]
						}
					},
					"response": []
				},
				{
					"name": "Listar Responsáveis",
					"request": {
						"method": "GET",
						"header": [],
						"url": {
							"raw": "http://localhost:8080/responsaveis",
							"protocol": "http",
							"host": [
								"localhost"
							],
							"port": "8080",
							"path": [
								"responsaveis"
							]
						}
					},
					"response": []
				}
			]
		},
		{
			"name": "Tarefas",
			"item": [
				{
					"name": "Criar Tarefa",
					"request": {
						"method": "POST",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n  \"titulo\": \"Configurar ambiente de dev\",\n  \"descricao\": \"Instalar todas as dependências necessárias.\",\n  \"prioridade\": \"MEDIA\",\n  \"projeto\": {\n    \"id\": 1\n  }\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "http://localhost:8080/tarefas",
							"protocol": "http",
							"host": [
								"localhost"
							],
							"port": "8080",
							"path": [
								"tarefas"
							]
						}
					},
					"response": []
				},
				{
					"name": "Listar Tarefas",
					"request": {
						"method": "GET",
						"header": [],
						"url": {
							"raw": "http://localhost:8080/tarefas",
							"protocol": "http",
							"host": [
								"localhost"
							],
							"port": "8080",
							"path": [
								"tarefas"
							]
						}
					},
					"response": []
				},
				{
					"name": "Buscar Tarefa por ID",
					"request": {
						"method": "GET",
						"header": [],
						"url": {
							"raw": "http://localhost:8080/tarefas/1",
							"protocol": "http",
							"host": [
								"localhost"
							],
							"port": "8080",
							"path": [
								"tarefas",
								"1"
							]
						}
					},
					"response": []
				},
				{
					"name": "Atualizar Tarefa",
					"request": {
						"method": "PUT",
						"header": [],
						"body": {
							"mode": "raw",
							"raw": "{\n  \"status\": \"CONCLUIDA\"\n}",
							"options": {
								"raw": {
									"language": "json"
								}
							}
						},
						"url": {
							"raw": "http://localhost:8080/tarefas/1",
							"protocol": "http",
							"host": [
								"localhost"
							],
							"port": "8080",
							"path": [
								"tarefas",
								"1"
							]
						}
					},
					"response": []
				},
				{
					"name": "Remover Tarefa",
					"request": {
						"method": "DELETE",
						"header": [],
						"url": {
							"raw": "http://localhost:8080/tarefas/1",
							"protocol": "http",
							"host": [
								"localhost"
							],
							"port": "8080",
							"path": [
								"tarefas",
								"1"
							]
						}
					},
					"response": []
				}
			]
		}
	]
}
```
