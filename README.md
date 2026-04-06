# Todo List API

API REST desenvolvida em Java com Spring Boot para gerenciamento de tarefas, projetada com foco em regras de negócio, consistência de estados e controle do fluxo da aplicação pelo backend.

---

## Visão Geral

O projeto implementa uma API responsável por administrar o ciclo de vida de tarefas, permitindo que o cliente crie, consulte, atualize e remova registros de forma segura e padronizada.

A aplicação segue o modelo REST e delega ao backend toda a responsabilidade sobre estados, datas e validações críticas, evitando inconsistências e dependência de regras no cliente.

---

## Funcionamento da Aplicação

A API controla automaticamente comportamentos essenciais durante o ciclo de vida de uma tarefa:

- Toda nova tarefa é criada com estado inicial **PENDING**
- A data de criação é registrada automaticamente no momento da criação
- O cliente não define manualmente a data de conclusão
- A data de conclusão é atribuída exclusivamente quando a tarefa é finalizada ou cancelada
- Estados finais encerram o ciclo da tarefa de forma definitiva

Essa abordagem garante que decisões sensíveis fiquem centralizadas na camada de serviço, mantendo o domínio da aplicação íntegro.

---

## Regras de Negócio Aplicadas

A lógica de negócio é aplicada diretamente no backend, garantindo que:

- O status inicial seja padronizado
- Alterações de estado sejam validadas
- Datas importantes reflitam com precisão o momento real da operação
- Nenhuma tarefa seja concluída ou cancelada sem registro automático de conclusão

Essas regras evitam cenários inconsistentes como tarefas pendentes com data de conclusão ou tarefas finalizadas sem histórico temporal.

---

## Arquitetura

A aplicação segue uma separação clara de responsabilidades:

- **Controller**  
  Responsável por expor os endpoints REST e lidar com requisições HTTP

- **Service**  
  Camada onde ficam concentradas as regras de negócio e decisões de domínio

- **Repository**  
  Responsável pela persistência e acesso aos dados

Esse modelo favorece manutenção, legibilidade e evolução do sistema.

---

## Endpoints

A API disponibiliza endpoints REST para:

- Criação de tarefas
- Listagem geral
- Busca por identificador
- Atualização de dados
- Remoção de tarefas

As operações utilizam verbos HTTP adequados e seguem convenções REST.

---

## Tecnologias Utilizadas

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Maven
- Banco de dados relacional

---

## Objetivo do Projeto

Este projeto foi desenvolvido com foco em aprendizado prático, visando:

- Construção de APIs REST
- Implementação de regras de negócio no backend
- Controle de fluxo de estados
- Organização de aplicações Spring Boot
- Separação clara de camadas
