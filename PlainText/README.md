# PlainText - Gerenciador de Senhas

## 1. Sobre o projeto

O PlainText é uma aplicação Android simples para gerenciamento de senhas. O aplicativo foi desenvolvido como parte do Hands-On Android do curso DevTITANS.

O projeto utiliza os conteúdos estudados durante as aulas:

- Kotlin;
- Jetpack Compose;
- Navigation Compose;
- ViewModel;
- Flow e corrotinas;
- Room;
- Hilt.

A aplicação permite entrar no sistema, cadastrar senhas, visualizar os registros, editar uma senha e excluir um registro com confirmação.

## 2. Requisitos

Para abrir e executar o projeto, é necessário ter:

- Android Studio instalado;
- Android SDK 34 ou superior;
- JDK 17;
- acesso à internet durante a primeira sincronização do Gradle;
- emulador Android ou aparelho físico com Android 11 (API 30) ou superior.

O projeto utiliza Gradle 8.9. Essa versão não deve ser executada com o JDK 25. Para este projeto, deve ser selecionado o JDK 17.

## 3. Abrindo o projeto no Android Studio

1. Abra o Android Studio.
2. Na tela inicial, clique em **Open**.
3. Selecione somente a pasta `PlainText`.
4. Clique em **OK**.
5. Caso apareça uma mensagem de segurança, escolha **Trust Project**.
6. Aguarde o Android Studio carregar os arquivos.

Exemplo do caminho do projeto no Windows:

```text
D:\Acadêmico\DevTITANS\Desenvolvimento na Plataforma Android\HandsOn\PlainText
```

## 4. Configurando o JDK 17 do Gradle

1. No Android Studio, abra **File > Settings**.
2. Entre em **Build, Execution, Deployment > Build Tools > Gradle**.
3. No campo **Gradle JDK**, selecione uma instalação do JDK 17.
4. Caso ela não apareça, clique em **Add JDK** e informe o diretório do JDK 17.
5. Clique em **Apply** e depois em **OK**.

Exemplo de instalação usada no Windows:

```text
C:\Program Files\Microsoft\jdk-17.0.20.8-hotspot
```

O caminho pode ser diferente em outro computador. O importante é selecionar uma versão 17 do Java.

Se o Android Studio oferecer a migração para **Daemon JVM Toolchain**, a migração pode ser realizada usando Java 17. Isso ajuda o Android Studio e o terminal a utilizarem uma versão compatível do Java.

## 5. Configurando o Android SDK

O arquivo `local.properties` deve apontar para o Android SDK instalado no computador. Normalmente, o próprio Android Studio cria ou atualiza esse arquivo.

Exemplo no Windows:

```properties
sdk.dir=C\:\\Users\\NomeDoUsuario\\AppData\\Local\\Android\\Sdk
```

O `local.properties` contém uma configuração local. O caminho de outro integrante da equipe pode ser diferente.

Depois de configurar o SDK e o JDK, execute:

**File > Sync Project with Gradle Files**

O projeto também possui `android.overridePathCheck=true` em `gradle.properties`, pois o Android Gradle Plugin pode bloquear caminhos do Windows que contêm caracteres acentuados, como `Acadêmico`.

## 6. Criando um emulador

1. Abra **Tools > Device Manager**.
2. Clique em **Create Virtual Device**.
3. Escolha um aparelho, como Pixel 7.
4. Escolha uma imagem Android API 34 ou superior.
5. Faça o download da imagem, se necessário.
6. Finalize a configuração.
7. Inicie o emulador pelo botão de execução.

Também é possível executar o aplicativo em um aparelho físico com a depuração USB habilitada.

## 7. Criando a configuração de execução

Se a barra superior mostrar **Add Configuration**:

1. Clique em **Add Configuration**.
2. Clique no botão **+**.
3. Escolha **Android App**.
4. Use `app` como nome.
5. Selecione o módulo `PlainText.app` ou `app`.
6. Em **Launch**, mantenha **Default Activity**.
7. Clique em **Apply** e depois em **OK**.

## 8. Executando o aplicativo

1. Inicie um emulador ou conecte um aparelho físico.
2. Selecione a configuração `app`.
3. Selecione o dispositivo Android.
4. Clique em **Run** ou pressione `Shift + F10`.

O APK de depuração também pode ser criado com:

```powershell
.\gradlew.bat :app:assembleDebug
```

O arquivo será gerado em:

```text
app\build\outputs\apk\debug\app-debug.apk
```

Para instalar um APK já criado, arraste o arquivo `app-debug.apk` para a tela do emulador ou utilize o Android Studio.

## 9. Acesso inicial

As credenciais iniciais são:

```text
Usuário: devtitans
Senha: 123
```

O menu de opções não aparece na tela de login. Dessa forma, as configurações só podem ser acessadas depois que o usuário entra no aplicativo.

As credenciais podem ser alteradas na tela de configurações. Essas alterações permanecem apenas durante a execução atual do aplicativo. Ao encerrar completamente o processo, os valores voltam para `devtitans` e `123`.

As senhas cadastradas no gerenciador são armazenadas no banco Room e continuam salvas depois que o aplicativo é fechado.

## 10. Funcionalidades implementadas

### Login

- Entrada de usuário e senha;
- validação das credenciais;
- mensagem para credenciais inválidas;
- preenchimento automático opcional do login;
- bloqueio do acesso às configurações antes da autenticação.

### Lista de senhas

- Leitura reativa dos registros armazenados no Room;
- mensagem de carregamento;
- mensagem quando não existem senhas cadastradas;
- botão para cadastrar uma nova senha;
- seleção de um registro para edição.

### Cadastro e edição

- Campo para nome do serviço;
- campo para usuário ou e-mail;
- campo de senha;
- campo de notas;
- validação dos campos obrigatórios;
- inserção de novos registros;
- atualização de registros existentes.

### Exclusão

- Opção **Excluir senha** na tela de edição;
- diálogo de confirmação;
- opção **Cancelar**;
- exclusão permanente do registro após a confirmação.

### Configurações

- Alteração do login de acesso;
- alteração da senha de acesso;
- ativação ou desativação do preenchimento automático do login;
- acesso disponível somente depois da autenticação.

### Sobre

- Diálogo com o nome e a versão do aplicativo.

## 11. Organização básica do código

O projeto utiliza uma separação simples de responsabilidades:

```text
Tela Compose
    |
    v
ViewModel
    |
    v
PasswordDBStore
    |
    v
PasswordDao
    |
    v
Banco Room
```

- As telas exibem os dados e recebem as ações do usuário.
- Os ViewModels controlam o estado das telas.
- O repositório organiza o acesso aos dados.
- O DAO contém as operações do banco.
- O Room mantém as senhas salvas no dispositivo.
- O Hilt cria e conecta as dependências necessárias.

## 12. Principais arquivos trabalhados

### Dados

- `data/model/Password.kt`: define a entidade Room e o objeto usado pela interface.
- `data/dao/PasswordDao.kt`: consulta a lista, busca registros e verifica o banco.
- `data/repository/PasswordStore.kt`: realiza cadastro, atualização, consulta e exclusão.
- `data/PlainTextDatabase.kt`: declara o banco Room.
- `data/di/DataDiModule.kt`: fornece banco, DAO e repositório com Hilt.

### Telas

- `ui/screens/PlainTextApp.kt`: define as rotas e liga as telas.
- `ui/screens/login/Login.kt`: implementa autenticação e barra superior.
- `ui/screens/list/List.kt`: mostra as senhas cadastradas.
- `ui/screens/editList/EditList.kt`: cadastra, edita e exclui senhas.
- `ui/screens/preferences/Preferences.kt`: altera as configurações da sessão.
- `ui/screens/PlainTextAppState.kt`: contém os destinos usados na navegação.

### ViewModels

- `ui/viewmodel/ListViewModel.kt`: coleta a lista do Room e executa salvamento e exclusão.
- `ui/viewmodel/PreferencesViewModel.kt`: mantém login, senha e preenchimento automático.

### Configuração

- `gradle.properties`: inclui a permissão para compilar em caminhos acentuados no Windows.
- `app/build.gradle.kts`: contém Compose, Room, Hilt, Navigation e demais dependências.

## 13. Roteiro simples de teste

1. Execute o aplicativo.
2. Tente entrar com dados incorretos.
3. Entre com `devtitans` e `123`.
4. Cadastre uma nova senha.
5. Confirme que ela aparece na lista.
6. Abra o registro e altere algum campo.
7. Salve e confira a atualização.
8. Abra o registro novamente e toque em **Excluir senha**.
9. Teste o botão **Cancelar** do diálogo.
10. Confirme a exclusão e verifique que o item saiu da lista.
11. Abra as configurações e altere as credenciais.
12. Teste as novas credenciais durante a mesma execução.
13. Feche e abra o aplicativo para confirmar que os registros do Room continuam salvos.

## 14. Branch de desenvolvimento

Esta implementação foi desenvolvida na branch:

```text
feature/plaintext-hands-on
```

Antes de integrar as alterações à branch principal, recomenda-se revisar o código, executar o aplicativo em um emulador e concluir o roteiro de testes deste documento.
