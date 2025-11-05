# Padrão Chain of Responsibility

O **padrão Chain of Responsibility** é um padrão de projeto **comportamental** que tem como objetivo **desacoplar o remetente de uma solicitação dos possíveis receptores**, permitindo que **vários objetos tenham a chance de processar a requisição**.  
Cada objeto na cadeia decide **se trata a solicitação ou a encaminha para o próximo**.  

Esse padrão é útil para criar fluxos de aprovação, validação em etapas e sistemas hierárquicos onde a responsabilidade por tratar uma requisição pode variar conforme o tipo ou criticidade dela.

## Estrutura do projeto
- **Solicitacao** → Representa a solicitação que será processada pela cadeia (conteúdo, tipo e estado).  
- **Suporte** → Interface/base que define o contrato que todos os níveis de suporte implementam (definir próximo e resolver).  
- **SuporteAtendente**, **SuporteTecnico**, **SuporteSupervisor**, **SuporteGerente** → Implementações concretas que representam os níveis de atendimento; cada uma pode resolver certos tipos de solicitação ou encaminhar adiante.  
- **TipoSolicitacao** → Estrutura base para descrever um tipo de solicitação.  
- **TipoSolicitacaoSenha**, **TipoSolicitacaoSistema**, **TipoSolicitacaoHardware**, **TipoSolicitacaoRede**, **TipoSolicitacaoBackup** → Tipos concretos de solicitação que a cadeia pode processar.

## Funcionamento
- Uma **Solicitação** (por exemplo: redefinição de senha, falha de hardware, problema de rede) é criada com um **TipoSolicitacao**.  
- A solicitação é enviada para o primeiro **Suporte** da cadeia (por exemplo, `SuporteAtendente`).  
- Cada nível:
  - verifica se **pode** tratar o tipo daquela solicitação;
  - **se puder**, processa (marca como resolvida, registra, etc.);
  - **se não puder**, encaminha para o próximo (`setProximo`) na cadeia.  
- O processo termina quando algum nível trata a solicitação ou quando se chega ao último nível (`SuporteGerente`), que assume os casos mais complexos.  

Esse fluxo promove um sistema **flexível e extensível**: novos níveis ou tipos podem ser adicionados sem mudar o fluxo existente.

## Quando usar Chain of Responsibility
- Quando várias camadas podem processar uma mesma solicitação e você **não quer acoplar** o remetente a um manipulador específico.  
- Quando deseja **evitar longas estruturas condicionais** (ifs/switches) e transformar o fluxo em uma sequência de handlers.  
- Quando quer adicionar/alterar etapas de processamento com **baixo impacto** no código existente.

## Como usar este projeto
Clone o repositório:

```bash
git clone https://github.com/devjuliomartins/padrao-chainofresponsability.git
