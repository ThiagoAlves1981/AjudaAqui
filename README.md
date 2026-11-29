# 🛠️ AjudaAqui

Sistema Web de gestão de produtos, clientes e pedidos desenvolvido como Trabalho Final da disciplina de **Desenvolvimento de Aplicações Web I (DAW I)** no **Instituto Federal do Triângulo Mineiro (IFTM) — Campus Avançado Uberaba Parque Tecnológico**.

---

## 🚀 Tecnologias Utilizadas

* **Backend:** Java 17, Spring Boot 4.1.1, Spring Web MVC, Spring Data JPA, Spring Validation
* **Segurança:** Spring Security, BCrypt Password Encoder, HTTPS/SSL (PKCS12)
* **Banco de Dados & Migrações:** MySQL 8, Hibernate, Flyway
* **Frontend:** Thymeleaf, Thymeleaf Extras Spring Security 6, HTMX, Tailwind CSS
* **Produtividade & Build:** Maven, Lombok, Spring Boot DevTools

---

## 📋 Funcionalidades Implementadas

* **Autenticação e Segurança (HTTPS):**
  * Comunicação criptografada via SSL na porta `8443` (`https://localhost:8443`).
  * Login customizado com senhas armazenadas em hash **BCrypt**.
  * Páginas de erro personalizadas (`403 - Acesso Negado` e `404 - Não Encontrado`).
* **Controle de Acesso por Perfis (`ADMIN` vs. `OPERADOR`):**
  * **`ADMIN`:** Acesso total ao sistema, incluindo gerenciamento de usuários e manutenção completa do catálogo de produtos.
  * **`OPERADOR`:** Acesso operacional para gerenciar clientes, consultar produtos e criar/finalizar pedidos.
* **Gerenciamento de Usuários (`/usuarios`):**
  * CRUD completo exclusivo para administradores, com proteção de regra de negócio que impede desativar, rebaixar ou excluir o último administrador ativo do sistema.
* **Catálogo de Produtos (`/produtos`) e Clientes (`/clientes`):**
  * Cadastros completos com validação no backend, paginação e atualizações dinâmicas de tabela via **HTMX**.
* **Gestão de Pedidos (`/pedidos`):**
  * Relacionamento `1:N` entre `Pedido` e `Item`, controle de status, baixa/validação de estoque e cálculo automático do valor total.

---

## 🗂️ Estrutura do Projeto

```text
src/main/
├── java/com/AjudaAqui/trabalhoFinalDAW/
│   ├── config/          # Configurações do Spring Security e carga inicial de usuários
│   ├── controller/      # Controladores Web e endpoints HTMX
│   ├── model/           # Entidades JPA (Cliente, Produto, Pedido, Item, Usuario) e Enums
│   ├── repository/      # Interfaces Spring Data JPA
│   └── service/         # Regras de negócio e integração com UserDetailsService
└── resources/
    ├── db/migration/    # Scripts SQL versionados do Flyway (V1, V2, V3...)
    ├── templates/       # Views Thymeleaf, fragmentos HTMX e páginas de erro
    ├── application.properties
    └── keystore.p12     # Certificado SSL local para HTTPS
```

---

## ⚙️ Como Executar o Projeto

### Pré-requisitos
* **JDK 17** (ou superior) instalado
* **MySQL** rodando localmente na porta `3306`

### Passo a passo

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/ThiagoAlves1981/AjudaAqui.git
   cd AjudaAqui
   ```

2. **Verifique a configuração do banco de dados:**
   No arquivo `src/main/resources/application.properties`, o sistema está configurado para criar automaticamente o banco `db_ajuda_aqui` com usuário `root` e senha `12345678`. Ajuste caso suas credenciais locais sejam diferentes.

3. **Execute a aplicação:**
   * **Linux / macOS:**
     ```bash
     ./mvnw spring-boot:run
     ```
   * **Windows:**
     ```cmd
     mvnw.cmd spring-boot:run
     ```

4. **Acesse no navegador:**
   Abra **`https://localhost:8443`** *(como o certificado SSL é autoassinado para desenvolvimento, aceite o aviso de segurança do navegador na primeira visita)*.

---

## 🔐 Usuários Padrão (Ambiente de Testes)

Na primeira execução, o sistema cria automaticamente dois perfis para demonstração do controle de acesso:

| Perfil | Login | Senha | Permissões |
| :--- | :--- | :--- | :--- |
| **Administrador** | `admin` | `123456` | Acesso total (Usuários, Produtos, Clientes e Pedidos) |
| **Operador** | `operador` | `123456` | Acesso restrito (Clientes, Pedidos e visualização de Produtos) |

---

## 📌 Roadmap de Entregas

- [x] **Etapa 1:** Definição do tema e diagrama de classes
- [x] **Etapa 2:** Implementação das classes de domínio
- [x] **Etapa 3:** Mapeamento objeto-relacional (JPA)
- [x] **Etapa 4:** CRUD completo com Flyway, Service, Controller e Views
- [x] **Etapa 5:** Lógica de negócios (Pedidos, Itens e controle de estoque)
- [x] **Etapa 6:** Segurança (Spring Security, perfis de acesso, cadastro de usuários e HTTPS)
- [ ] **Etapa 7:** Relatório em PDF com sub-relatório (`1:N`)
- [ ] **Etapa 8:** Apresentação final do sistema

---

## 👨‍💻 Autor

* **Thiago Alves** — [@ThiagoAlves1981](https://github.com/ThiagoAlves1981)
* **Disciplina:** Desenvolvimento de Aplicações Web I — Prof. Rafael Godoi Orbolato (IFTM)
