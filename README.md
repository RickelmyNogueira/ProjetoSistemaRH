# Sistema de RH com Controle de Ponto
 
Aplicação de console em Java que gerencia funcionários de uma empresa e o registro de horários de trabalho. Cada cargo tem regras próprias: alguns batem ponto, outros não, e cada um tem um limite de horas extras.
 
## Funcionalidades
 
| Opção | Descrição |
|---|---|
| 1 | Cadastrar funcionário (ID, nome e cargo) |
| 2 | Registrar horário de um funcionário (data, entrada e saída) |
| 3 | Buscar funcionário pelo ID |
| 4 | Remover funcionário pelo ID |
| 5 | Listar todos os funcionários |
| 6 | Listar os registros de horário de um funcionário |
| 0 | Sair |
 
## Cargos e regras
 
| Cargo | Bate ponto | Limite de horas extras |
|---|---|---|
| Gerente | Não | 0 |
| Coordenador | Não | 5 |
| Analista | Sim | 3 |
| Assistente | Sim | 3 |
| Estagiário | Não | 0 |
 
## Validações do registro de horário
 
O registro só é aceito quando:
 
- o funcionário existe e o cargo permite bater ponto;
- a entrada é às 06:00 ou depois;
- a saída é às 22:00 ou antes;
- a saída é posterior à entrada;
- as horas extras não passam do limite do cargo. A jornada considerada é de 9 horas, e o que passar disso conta como hora extra.
 
No cálculo das horas trabalhadas de cada registro, é descontada 1 hora de intervalo.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `Main.java` | Classe principal: menu e leitura dos dados |
| `com/classes/entity/SistemaRH.java` | Regras do sistema: cadastro, busca, remoção, listagens e validação do ponto |
| `com/classes/entity/Funcionario.java` | Classe abstrata com ID, nome e registros, e os métodos `podeBaterPonto` e `limiteHoraExtra` |
| `com/classes/entity/Gerente.java` | Cargo: gerente |
| `com/classes/entity/Coordenador.java` | Cargo: coordenador |
| `com/classes/entity/Analista.java` | Cargo: analista |
| `com/classes/entity/Assistente.java` | Cargo: assistente |
| `com/classes/entity/Estagiario.java` | Cargo: estagiário |
| `com/classes/entity/RegistroHorario.java` | Registro de ponto com data, entrada, saída e cálculo das horas |

## Conceitos praticados
 
- Herança com classe abstrata (`Funcionario`) e cinco subclasses
- Métodos abstratos implementados com `@Override`
- Polimorfismo: o sistema trata todos os cargos como `Funcionario`
- Composição: cada funcionário tem uma lista de `RegistroHorario`
- API de datas: `LocalDate`, `LocalTime`, `Duration` e `ChronoUnit`
- `switch` aninhado, `removeIf` com expressão lambda e operador ternário
- Organização em pacotes (`com.classes.entity`)
