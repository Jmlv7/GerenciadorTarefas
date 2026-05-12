# Gerenciador de Tarefas (Android)

Projeto em **Kotlin + Jetpack Compose + Navigation + Room (SQLite)**, com **CRUD** e **persistência local**.

## Requisitos atendidos (do enunciado)
- **Navegação/Fluxo**: telas de **listagem**, **cadastro/edição** e **detalhes**.
- **CRUD**: criar, listar (read), editar (update) e excluir (delete) tarefas.
- **Persistência**: dados salvos em **Room/SQLite**.
- **Status**: pendente/concluída.
- **Data limite**: campo `yyyy-MM-dd`.
- **Categorias**: cadastro simples e filtro por categoria.

> Observação: o documento cita servidor remoto (PHP/MySQL). Eu incluí um **backend exemplo** em `server/` (PHP + MySQL), mas o app entregue usa Room para garantir funcionamento imediato no Android Studio sem depender de hospedagem.

## Como abrir no Android Studio
1. Abra o Android Studio.
2. **File > Open...** e selecione a pasta `gerenciador-tarefas`.
3. Aguarde o Gradle sincronizar.
4. Rode no emulador ou em um Android físico.

> O Android Studio cria automaticamente o arquivo `local.properties` com o caminho do seu Android SDK.

## Como usar
- Aba **Tarefas**: lista, filtra por status/categoria, abre detalhes, edita e exclui.
- Botão **+**: cria nova tarefa.
- Aba **Categorias**: cria e exclui categorias.

## Backend opcional (PHP + MySQL)
Pasta: `server/`

- `schema.sql`: cria as tabelas no MySQL.
- `api/`: endpoints simples em PHP (`tarefas.php`, `categorias.php`, `usuarios.php`).

### Teste rápido no XAMPP/WAMP
1. Copie a pasta `server` para o `htdocs` do XAMPP (ex.: `C:\xampp\htdocs\gerenciador-tarefas`).
2. No phpMyAdmin, execute o `schema.sql`.
3. Ajuste usuário/senha do MySQL em `server/api/config.php`.
4. Teste no navegador:
   - `http://localhost/gerenciador-tarefas/api/categorias.php`
   - `http://localhost/gerenciador-tarefas/api/tarefas.php?usuario_id=1`

