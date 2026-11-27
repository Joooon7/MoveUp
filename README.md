
# 💪 MoveUp

### Sua evolução começa aqui.


<p align="center">
  <img src="logo_moveup.png" width="200">
</p>


## 🎓 Projeto acadêmico

- Instituição: Centro Universitário FMU
- Semestre: 2º semestre
- Disciplina: Programação Orientada a Objetos
- Evento: FMU Tech Inovação 2026.2
- Entrega: Checkpoint 2 — Protótipo e Evolução do Projeto

## 📌 Sobre o projeto

O MoveUp é um aplicativo mobile desenvolvido para incentivar a prática de atividades físicas em casa, utilizando elementos de gamificação para estimular a motivação, a disciplina e a evolução dos usuários.

## 🚨 Problema identificado

Muitas pessoas deixam de praticar atividades físicas devido à falta de motivação, dificuldades financeiras, falta de incentivo e necessidade de deslocamento até academias.

Esses fatores podem contribuir para o sedentarismo e dificultar a criação de hábitos saudáveis.

## 💡 Solução proposta

O MoveUp oferece uma alternativa acessível para a realização de exercícios físicos em casa, sem a necessidade de equipamentos ou mensalidades de academia.

O aplicativo utiliza um sistema de dias consecutivos de treino (Streak), acompanhamento de progresso e recompensas para incentivar a continuidade das atividades.

## 🎯 Público-alvo

Jovens e adultos, principalmente entre 14 e 28 anos, interessados em iniciar uma rotina de atividades físicas e desenvolver hábitos mais saudáveis.

## 🚀 Funcionalidades implementadas

- Tela de boas-vindas.
- Login com validação de dados.
- Cadastro com validação de campos.
- Página principal com indicadores de progresso.
- Sistema de treinos com cinco exercícios.
- Barra de progresso dos exercícios.
- Validação da conclusão do treino.
- Sistema de Streak.
- Contador de treinos concluídos.
- Recorde de dias consecutivos.
- Sistema de conquistas e recompensas.
- Perfil do usuário.
- Armazenamento local do progresso.
- Navegação entre as telas.

## 🛠️ Tecnologias utilizadas

- Java
- XML
- Android Studio
- Android SDK
- Gradle
- SharedPreferences
- Git
- GitHub

## 🧠 Programação Orientada a Objetos

O projeto utiliza conceitos de POO para organizar o código e separar responsabilidades.

### Conceitos aplicados

- Classes e objetos.
- Encapsulamento.
- Atributos privados.
- Construtores.
- Métodos getters e setters.
- Herança por meio das Activities.
- Sobrescrita de métodos.
- Separação de responsabilidades.

### Principais classes

| Classe | Responsabilidade |
|---|---|
| MainActivity | Tela de boas-vindas |
| LoginActivity | Validação do login |
| CadastroActivity | Validação do cadastro |
| HomeActivity | Página principal |
| TreinoActivity | Gerenciamento dos exercícios |
| PerfilActivity | Estatísticas e conquistas |
| Exercicio | Modelagem dos exercícios |
| GerenciadorProgresso | Armazenamento e regras de progresso |

## 🏗️ Arquitetura do projeto

O aplicativo possui uma estrutura organizada em três responsabilidades:

- Interface visual: arquivos XML.
- Navegação e interação: Activities Java.
- Modelagem e regras de negócio: Exercicio e GerenciadorProgresso.

Os dados de progresso são armazenados localmente utilizando SharedPreferences.

## 🔥 Sistema de Streak

O sistema registra os dias consecutivos em que o usuário conclui um treino.

- Primeiro treino: inicia a sequência.
- Treinos no mesmo dia: aumentam o total de treinos, mas não o Streak.
- Treinos em dias consecutivos: aumentam o Streak.
- Interrupção da sequência: reinicia o Streak no próximo treino.
- Recorde: mantém a maior sequência conquistada.

## 🏆 Sistema de recompensas

| Nível | Requisito |
|---|---|
| Iniciante | Nível inicial |
| Primeiros passos | 3 dias consecutivos |
| Uma semana de evolução | 7 dias consecutivos |
| Atleta dedicado | 15 dias consecutivos |
| Lenda MoveUp | 30 dias consecutivos |


## 📱 Capturas do protótipo

### Ícone do aplicativo

<img src="1-Imagem-do-app.png" width="250">

### Boas-vindas e login

<img src="2-Boas-Vindas.png" width="250"> <img src="4-Login.png" width="250">

### Cadastro e página principal

<img src="3-Cadastro.png" width="250"> <img src="5-Home-App.png" width="250">

### Sistema de treinos

<img src="6-Treinos.png" width="250">

### Perfil e conquistas

<img src="7-Perfil-pt1.png" width="250"> <img src="8-Perfil-pt2.png" width="250">

## ⚙️ Como executar o projeto

### Pré-requisitos

- Android Studio.
- Android SDK configurado.
- Emulador Android ou dispositivo físico.
- Android 7.0 (API 24) ou superior.
- Git (opcional para baixar o projeto).

### Instalação e execução

1. Acesse o repositório do MoveUp no GitHub.
2. Clique em Code e depois em Download ZIP.
3. Extraia o arquivo baixado.
4. Abra o Android Studio.
5. Selecione Open.
6. Selecione a pasta principal do projeto.
7. Aguarde a sincronização do Gradle.
8. Inicie um emulador ou conecte um dispositivo Android.
9. Clique em Run para executar o aplicativo.

### Dados para demonstração

- E-mail: teste@moveup.com
- Senha: 123456

A autenticação é simulada.

## 📈 Evolução desde o Checkpoint 1

No Checkpoint 1, foram definidos o problema, a solução proposta, o público-alvo, a identidade visual e as funcionalidades planejadas.

No Checkpoint 2, a proposta evoluiu para um protótipo funcional desenvolvido no Android Studio, utilizando Java e XML.

Foram implementadas telas navegáveis, validação de dados, sistema de exercícios, acompanhamento de progresso, Streak, recompensas e armazenamento local.

A mudança do FlutterFlow para o Android Studio permitiu maior controle sobre o código-fonte e a aplicação prática dos conceitos de Programação Orientada a Objetos.

## 🚧 Limitações atuais

- Autenticação e cadastro simulados.
- Exercícios predefinidos.
- Progresso vinculado à instalação do aplicativo.
- Ausência de integração com banco de dados online.

## 🎥 Vídeo de demonstração

Confira a apresentação do protótipo funcional do MoveUp,
desenvolvido para o Checkpoint 2 da FMU.

[▶️ Assistir à demonstração do MoveUp]((https://www.youtube.com/watch?v=aW7w-J2bNxo))

## 👥 Integrantes

- Gabriel Pereira de Almeida RA:2026109694
- Rafael Santana de Souza RA:2026110846
- Renan Rodrigues Santos RA:2026103483
- João Pedro de Almeida Silva RA:2026110707
- Jean Carlos Gonçalves da Costa RA:2026107530
- Pedro Henrique Pilla Pepe RA:2026106780
