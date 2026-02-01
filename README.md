

Projeto: Apoio Comunitário






Autor: Terinela Agostinho
Curso: Computação – 3º Ano















Luanda 2026
Introdução
O presente relatório descreve o desenvolvimento do aplicativo "Apoio Comunitário", que tem como objetivo facilitar o apoio social e comunitário, conectando voluntários a tarefas e ações de interesse social em diferentes localidades.
O projeto é desenvolvido em Kotlin, utilizando Jetpack Compose para a interface, Room como banco de dados local e integração com API de CEP para busca de tarefas por bairros.
Objetivo do Projeto
O aplicativo permite:
•	Cadastro de usuários voluntários.
•	Login de usuários cadastrados.
•	Visualização de tarefas comunitárias por CEP ou bairro.
•	Registro e consulta de tarefas locais.
•	Interface amigável e funcional, priorizando usabilidade e acessibilidade.
Estrutura do Aplicativo

O aplicativo é dividido em:
•	Tela Inicial: Apresenta os botões de login e cadastro.
•	Tela de Login e Cadastro: Permite autenticação e registro de voluntários.
•	Tela Principal: Exibe tarefas cadastradas na API por CEP.
•	Tela de Busca: Pesquisa de tarefas por bairro.
•	Tela de Tarefas: Exibe tarefas específicas para voluntários cadastrados.
O fluxo segue o padrão tela inicial → login/cadastro → tela principal → tarefas/consulta.
6.	Funcionalidades
Cadastro de Voluntário: Validação de campos (nome, email, senha e confirmação de senha).
Login de Usuário: Validação de credenciais e acesso à tela principal.
Busca de Tarefas:
o	Por CEP via API.
o	Por bairro via API.




Telas do Sistema
Exibição de Tarefas:
o	Lista detalhada com informações: CEP, logradouro, bairro, cidade, estado e DDD.
Botões de Navegação:
o	Voltar entre telas usando popBackStack().
o	Navegação direta entre cadastro, login e tela principal.
Telas do Sistema
Tela Inicial: Botões “Cadastra-se” e “Fazer Login”, com boas-vindas e imagem de capa.
 


Tela de Cadastro: Formulário com validação, botão “Cadastrar” e navegação para login.
 
 










Tela de Login: Formulário com validação, botão “Entrar” e link para cadastro.
 
 










Tela Principal: Exibição de tarefas da API, com cards estilizados.
 









Tela de Busca: Pesquisa por bairro, exibindo resultados em lista com detalhes.
 










Tela Tarefa: Lista de tarefas vinculadas ao Tarefas.
 








Tecnologias
•	Kotlin + Jetpack Compose: UI declarativa.
•	Room: Banco de dados local.
•	ViewModel + State: Gerenciamento de estado e dados reativos.
•	API de CEP: Integração para buscar tarefas por CEP e bairro.
•	Navegação: Jetpack Navigation Compose.
•	Gradle: Gerenciamento de dependências.





















Conclusão

O aplicativo “Apoio Comunitário” proporciona uma experiência interativa para voluntários, permitindo consulta, cadastro e busca de tarefas sociais de forma rápida e organizada.
O uso de tecnologias modernas como Jetpack Compose e Room garante robustez e manutenção facilitada, além de escalabilidade para futuras funcionalidades.





















Referências
•	Documentação oficial Jetpack Compose: https://developer.android.com/jetpack/compose
•	Documentação oficial Room: https://developer.android.com/jetpack/androidx/releases/room
•	API de CEP Brasil: https://viacep.com.br

