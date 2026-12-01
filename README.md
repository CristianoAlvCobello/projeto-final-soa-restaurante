## Organização

| Pasta | Responsabilidade |
|---|---|
| `source/restaurante-soap/dominio` | Mesa, categoria, produto, pedido e item; situações e valores monetários. |
| `source/restaurante-soap/aplicacao` | Regras de negócio e interface de persistência. |
| `source/restaurante-soap/infraestrutura` | JDBC, credenciais externas, migração Flyway e QR Code. |
| `source/restaurante-soap/contrato` | XSD, quatro WSDLs e geração de tipos/clientes com `wsimport`. |
| `source/restaurante-soap/servidor` | WAR, filtro de autenticação, autorização por papel, endpoints SOAP e API pública de leitura. |
| `source/restaurante-soap/desktop` | Telas Swing: cadastros administrativos (admin) e operação de pedidos (garçom). |
| `source/restaurante-rest-openapi` | API REST em Spring Boot com documentação OpenAPI/Swagger. |
| `cardapio-web` | Cardápio responsivo (HTML/CSS/JS) servido pelo WAR em `/cardapio`. |
| `banco` | Script de criação dos bancos MySQL. |
| `scripts` | `configurar-sessao.ps1` define as variáveis de ambiente (senhas) no terminal. |
| `testes` | `rest.http` e mensagens SOAP de exemplo. |
| `diagramas` | Componentes e entidades. |

## Portas, bancos e endereços

| Sistema | Porta | Banco MySQL | Endereços |
|---|---|---|---|
| SOAP | 8080 | `restaurante_soap` | `/restaurante/soap/{mesas,categorias,produtos,pedidos}?wsdl`, `/restaurante/cardapio/`, `/restaurante/api/public/cardapio` |
| REST | 8081 | `restaurante_rest` | `/api/public/ping`, `/api/public/cardapio`, `/swagger-ui.html` (admin) |

Perfis: `admin` (administra cadastros) e `garcom` (lê cadastros e opera pedidos).
Rotas públicas: cardápio e ping. Todo o resto exige login HTTP Basic.

## Requisitos

JDK 17, Maven 3.9+, MySQL 8.4 e Tomcat 10.1. Eclipse é opcional.

## Como executar (Windows / PowerShell)

### 1. Banco de dados
Execute `banco/criar-bancos-mysql.sql` como administrador do MySQL. Depois crie o usuário com a sua senha e conceda as permissões:

```sql
CREATE USER 'restaurante'@'localhost' IDENTIFIED BY 'SUA_SENHA';
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX, REFERENCES ON restaurante_soap.* TO 'restaurante'@'localhost';
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX, REFERENCES ON restaurante_rest.* TO 'restaurante'@'localhost';
```

As tabelas são criadas automaticamente pelo Flyway na primeira execução.

### 2. Senhas e build
Em cada terminal novo, as variáveis precisam ser definidas de novo (senhas nunca ficam em arquivo):

```powershell
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"      # ajuste para o seu JDK
. .\scripts\configurar-sessao.ps1 soap               # pede senha do banco, ADMIN e GARCOM (12+ caracteres, distintas)
mvn clean install
```

### 3. SOAP (Tomcat)
Pare o serviço do Windows `Tomcat10`, se existir, para liberar a porta 8080.

```powershell
copy source\restaurante-soap\servidor\target\restaurante.war "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\"
cd "C:\Program Files\Apache Software Foundation\Tomcat 10.1\bin"
.\catalina.bat run
```

Use o mesmo terminal em que as variáveis foram definidas e deixe a janela aberta.
Teste: `http://localhost:8080/restaurante/cardapio/`

### 4. REST
Em outro terminal:

```powershell
. .\scripts\configurar-sessao.ps1 rest
cd source\restaurante-rest-openapi
.\mvnw spring-boot:run
```

Teste: `http://localhost:8081/api/public/ping` e `http://localhost:8081/swagger-ui.html` (login `admin`).

### 5. Telas desktop (precisam do SOAP no ar)

```powershell
# administração (login admin)
mvn -q -pl source/restaurante-soap/desktop org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=br.edu.soa.restaurante.TelaProdutos"
# garçom (login garcom)
mvn -q -pl source/restaurante-soap/desktop org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=br.edu.soa.restaurante.TelaPedidos"
```