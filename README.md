# 📚 Biblioteca JPA

Projeto de estudo em **Java com JPA e Hibernate**, simulando um sistema simples de biblioteca.  
Permite gerenciar **Livros, Clientes, Pedidos e Itens de Pedido** com persistência em banco de dados MySQL.

---

## 🚀 Tecnologias
- Java 17+ (ou a versão que você está usando)
- Maven
- JPA / Hibernate
- MySQL

---

## 📂 Estrutura
- `modelo/` → Entidades JPA (Cliente, Livro, Pedido, ItemPedido)
- `dao/` → Classes DAO com operações de CRUD
- `infra/` → Classe utilitária para gerenciar o `EntityManager` (`JPAUtil`)
- `resources/` → Arquivos de configuração (`persistence.xml`, `db.properties`)
- `app/` → Classe `MainTeste` com exemplos prontos de uso dos DAOs

---

## 🛠️ Configuração do Banco de Dados

1. Crie um banco no MySQL (ou deixe que o Hibernate crie automaticamente).
2. Renomeie o arquivo `db.properties.example` para `db.properties`.
3. Preencha com suas credenciais:

```properties
javax.persistence.jdbc.url=jdbc:mysql://localhost:3306/biblioteca_jpa?createDatabaseIfNotExist=true&serverTimezone=UTC
javax.persistence.jdbc.user=SEU_USUARIO
javax.persistence.jdbc.password=SUA_SENHA
```

⚠️ O arquivo real `db.properties` está no `.gitignore` para não expor credenciais.

---

## ▶️ Como executar
1. Clone este repositório:
```
git clone https://github.com/leoferreira9/biblioteca-jpa
```
2. Abra o projeto no IntelliJ ou Eclipse.
3. Configure o db.properties.
4. Rode a classe MainTeste.
   - Descomente os blocos desejados (cadastrar, listar, remover etc).