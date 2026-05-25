# MannaTeam FTC — Exemplos do Manual

Repositório de exemplos didáticos usados no Manual de Programação FTC.

## Objetivo

Este repositório guarda códigos completos que aparecem de forma resumida no manual.  
A ideia é manter o PDF limpo e deixar os exemplos completos disponíveis para consulta, cópia e estudo.

## Como usar

1. Abra o projeto `FtcRobotController` no Android Studio.
2. Copie o arquivo `.java` desejado para a pasta `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/`.
3. Confira se o nome dos dispositivos no código é igual ao nome configurado no Driver Hub.
4. Compile o projeto.
5. Envie para o Control Hub.
6. Selecione a OpMode no Driver Station.

## Observação importante

Os nomes usados nos exemplos são apenas padrão didático:

- `rodaEsquerda`
- `rodaDireita`
- `motorBraco`
- `garra`
- `sensorDistancia`
- `sensorCor`

Se o robô usar outros nomes, altere no código ou na configuração do Driver Hub.

## Organização dos exemplos

| Pasta | Conteúdo |
|---|---|
| `01-Primeira-OpMode` | OpMode mínima para testar se o código aparece no Driver Hub |
| `02-HardwareMap` | Exemplo de conexão entre nomes configurados e código |
| `03-TeleOp-Tanque` | TeleOp básico para tração tanque |
| `04-Gamepad-Telemetry` | Teste de botões, analógicos, gatilhos e telemetry |
| `05-Motores-Servos` | Controle simples de motor DC e servo |
| `06-Telemetry` | Uso da telemetry como ferramenta de diagnóstico |
| `07-Autonomo-Encoder` | Autônomo básico usando encoders |
| `08-Organizacao-Codigo` | Exemplo de separação por classes |
| `09-Sensores-Sistemas-Avancados` | Introdução a sensores, IMU e leituras por telemetry |

## Segurança

Antes de testar movimento no chão, apoie o robô ou levante as rodas.  
Sempre comece com potência baixa.
