# 📱 PesquisaElei

Aplicativo Android para coleta de pesquisas eleitorais em campo, desenvolvido em Java com Android Studio.

---

## 📸 Sobre o Projeto

O **PesquisaElei** é um app mobile que permite a entrevistadores registrar dados de pesquisas eleitorais diretamente no campo, de forma rápida e prática. O app captura o voto do eleitor, os principais problemas apontados, dados pessoais e a localização GPS automaticamente.

---

## ✨ Funcionalidades

- 🔐 Login com dois perfis: **Admin** e **Entrevistador**
- 🗳️ Pesquisa **Estimulada** — eleitor escolhe entre candidatos em cards
- 💬 Pesquisa **Espontânea** — eleitor indica livremente seu candidato
- ☑️ Registro dos principais problemas da cidade (Saúde, Educação, Segurança...)
- 📍 Captura automática de **localização GPS** com endereço legível
- 💾 Armazenamento local com **Room Database**
- 📊 Painel admin com resultados e controle dos dados

---

## 🛠️ Tecnologias

| Tecnologia | Uso |
|---|---|
| Java | Linguagem principal |
| Android Studio | IDE de desenvolvimento |
| Room (SQLite) | Banco de dados local |
| Material Design 3 | Interface visual |
| FusedLocationProviderClient | Captura de GPS |
| Geocoder | Conversão de coordenadas em endereço |

---

## 🗂️ Estrutura de Telas

```
MainActivity        → Splash screen (2s)
Login               → Autenticação admin / entrevistador
├── AdminActivity       → Painel admin: eleitores, resultados, limpar dados
│   ├── EleitoresActivity   → Lista de eleitores cadastrados
│   └── ResultadoActivity   → Resultado da votação por candidato
└── MenuPesquisa        → Menu do entrevistador
    ├── PesqEstim           → Pesquisa estimulada (cards de candidatos)
    │   └── ProblemasAtual      → Seleção de problemas
    │       └── TelaDados           → Cadastro nome, telefone e GPS
    └── PesqEspontanea      → Pesquisa espontânea (resposta livre)
```

---

## 🎨 Paleta de Cores

| Cor | Hex | Uso |
|---|---|---|
| Azul Confiança | `#1B4F8A` | Fundo principal, toolbar |
| Azul Ação | `#2979C8` | Links, bordas ativas |
| Azul Suave | `#E8F1FA` | Fundo de campos |
| Verde Confirmar | `#27AE60` | Botão principal, seleção |
| Âmbar Aviso | `#F39C12` | Ações secundárias |
| Vermelho Erro | `#E74C3C` | Finalizar, ações destrutivas |
| Cinza Página | `#F5F6F8` | Background de formulários |
| Texto Principal | `#263238` | Texto geral |

---

## 🚀 Como Rodar

### Pré-requisitos
- Android Studio Hedgehog ou mais recente
- JDK 17+
- Android 8.0+ (API 26)
- Google Play Services (necessário para GPS)

### Passo a passo

```bash
# 1. Clone o repositório
git clone https://github.com/Fabricio7219/-pesquisa-elei.git

# 2. Abra no Android Studio
# File → Open → selecione a pasta do projeto

# 3. Aguarde o Gradle sincronizar

# 4. Rode no device ou emulador
```

### Credenciais de acesso

| Perfil | Usuário | Senha |
|---|---|---|
| Admin | `admin` | `admin` |
| Entrevistador | `entrevistador` | `entrevistador` |

---

## 🗄️ Banco de Dados

Entidade principal: **Pesquisa**

| Campo | Tipo | Descrição |
|---|---|---|
| id | int | Chave primária (autogerada) |
| nome | String | Nome do eleitor |
| telefone | String | Telefone de contato |
| candidato | String | Candidato escolhido |
| problema | String | Problemas selecionados |
| latitude | String | Coordenada GPS |
| longitude | String | Coordenada GPS |
| dataHora | String | Data e hora da entrevista |

---

## 📌 Pontos de Melhoria Futuros

- [ ] Substituir login hardcoded por autenticação real
- [ ] Queries do banco em background (LiveData / Coroutines)
- [ ] Gráficos de resultado (pizza / barras)
- [ ] Exportar dados em CSV ou PDF
- [ ] Sincronização com servidor remoto via API REST
- [ ] Suporte offline com sync automático

---

## 👨‍💻 Autor

Feito por **Fabricio** — projeto de aprendizado Android 🚀

[![GitHub](https://img.shields.io/badge/GitHub-Fabricio7219-1B4F8A?style=flat&logo=github)](https://github.com/Fabricio7219)

---

## 📄 Licença

Este projeto é de uso educacional e está disponível para estudo e referência.
