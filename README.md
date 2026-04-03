# 🏥 MedConnect - Sistema de Gestão Médica

## 📋 Sobre o Projeto

O **MedConnect** é um sistema desktop para gestão completa de clínicas médicas, desenvolvido em Java com banco de dados MySQL. O sistema permite o gerenciamento de pacientes, médicos, consultas e prontuários eletrônicos de forma integrada e eficiente.

## Objetivo

Digitalizar e otimizar o processo de agendamento e gerenciamento de consultas em clínicas médicas, resolvendo problemas como:
- Agendamentos manuais e propensos a erros
- Falta de organização de horários e salas
- Ausência de histórico clínico centralizado
- Dificuldade no acesso a prontuários

## Time de Desenvolvimento

- **Pedro Henrique Martins de Souza** - Desenvolvedor Full Stack

## Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade |
|------------|--------|------------|
| Java | 8+ | Linguagem de programação principal |
| MySQL | 8.0 | Banco de dados relacional |
| NetBeans | 12+ | IDE de desenvolvimento |
| Swing | - | Interface gráfica desktop |
| JDBC | 8.0 | Conexão Java-MySQL |
| Git/GitHub | - | Versionamento e controle |

## Funcionalidades

### Módulo de Autenticação
- Login de usuários com validação
- Controle de sessões
- Recuperação de senha

### Dashboard
- Visão geral com indicadores (KPIs)
- Total de pacientes e médicos
- Consultas do dia
- Acesso rápido às funcionalidades

### Gestão de Pacientes (RF001)
- Cadastro completo (nome, CPF, data nascimento, telefone, email, endereço)
- Edição de dados
- Exclusão com confirmação
- Busca por nome
- Validação de CPF único

### Gestão de Médicos (RF002)
- Cadastro de profissionais (nome, CRM, especialidade, horários)
- Edição e exclusão
- Busca por nome ou especialidade
- Validação de CRM único

### Agendamento de Consultas (RF003)
- Agenda nova consulta (médico + paciente + data/hora)
- Visualização de disponibilidade
- Prevenção de conflitos de horário
- Confirmação de agendamento

### Prontuário Eletrônico (RF004)
- Registro de observações clínicas
- Prescrição de receitas médicas
- Histórico completo do paciente
- Vínculo com consultas realizadas

### Agenda/Consultas (RF005)
- Visualização semanal por médico
- Grade de horários (08:00 às 19:00)
- Blocos coloridos por tipo de consulta
- Navegação entre semanas

### Cancelamento (RF006)
- Exclusão de consultas
- Registro de motivo do cancelamento
- Liberação de horário na agenda

## Requisitos Não Funcionais

| Código | Requisito | Descrição |
|--------|-----------|-----------|
| RNF001 | Permissões | Controle de acesso por perfil (Admin, Recepcionista, Médico) |
| RNF002 | Backup | Backup automático diário às 23h |
| RNF003 | Performance | Tempo de resposta ≤ 2 segundos |
| RNF004 | Acessibilidade | Interface responsiva e acessível |
| RNF005 | Usabilidade | Interface amigável e intuitiva |

## Estrutura do Projeto

MedConnect/
├── src/
│ ├── principal/
│ │ └── MedConnect.java # Tela de Login
│ ├── telas/
│ │ ├── Dashboard.java # Painel principal
│ │ ├── TelaPacientes.java # CRUD Pacientes
│ │ ├── TelaMedicos.java # CRUD Médicos
│ │ ├── TelaAgenda.java # Agenda/Consultas
│ │ └── TelaProntuario.java # Prontuário Eletrônico
│ ├── modelo/
│ │ ├── Paciente.java # Entity Paciente
│ │ ├── Medico.java # Entity Médico
│ │ ├── Consulta.java # Entity Consulta
│ │ └── Prontuario.java # Entity Prontuário
│ └── dao/
│ ├── ConexaoDB.java # Conexão MySQL
│ ├── PacienteDAO.java # DAO Pacientes
│ ├── MedicoDAO.java # DAO Médicos
│ ├── ConsultaDAO.java # DAO Consultas
│ └── ProntuarioDAO.java # DAO Prontuários
├── lib/
│ └── mysql-connector-java.jar # Driver MySQL
