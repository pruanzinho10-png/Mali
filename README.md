# MaliBoost — Minecraft Java 1.21.11

Mod Fabric exclusivamente client-side, criado como protótipo conservador para aparelhos Android com GPU integrada.

## Compatibilidade declarada
- Minecraft Java 1.21.11
- Java 21
- Fabric Loader 0.20.1+
- Fabric API 0.140.0+
- Yarn 1.21.11+build.4
- Projetado para não substituir o Sodium nem o backend gráfico.

## O que faz
- Começa com a renderização de partículas desativada.
- Pressione **P** para alternar a renderização de partículas.
- A mudança é somente visual e local: não altera entidades, pacotes, movimento, combate ou estado do servidor.

## Limitações importantes
Este primeiro protótipo **não otimiza a geração nem a construção de chunks**. Ele cancela o passe de desenho de partículas; a simulação das partículas continua acontecendo. Portanto, o ganho pode ser pequeno quando o gargalo é o carregamento de chunks ou a CPU.

Não inclui render scale, FSR, culling de terreno ou alterações na fila de chunks. Essas técnicas exigem integração mais profunda com o renderer e precisam ser validadas com Sodium e com o driver Mali específico.

## Compilar
O GitHub Actions compila automaticamente em cada push:
1. Abra a aba **Actions** do repositório.
2. Entre na execução mais recente de **Build MaliBoost**.
3. Na área **Artifacts**, baixe `MaliBoost-Minecraft-1.21.11`.
4. Extraia o ZIP e copie o JAR para a pasta `mods`.

Também é possível compilar localmente com JDK 21 e Gradle 9.2.1:
```bash
gradle clean build
```
O JAR fica em `build/libs/`.

## Instalar no MojoLauncher
1. Faça backup da instância/perfil.
2. Confirme que o perfil é Minecraft 1.21.11 + Fabric + Java 21.
3. Copie `maliboost-0.1.0.jar` para a pasta `mods` dessa instância.
4. Mantenha Fabric API instalada.
5. Inicie primeiro sem outros mods novos, para conferir se abre.
6. No jogo, pressione **P** para alternar as partículas.

## Teste justo
Compare na mesma área e com o mesmo renderizador:
- FPS médio e quedas durante o carregamento de chunks.
- Tempo de abertura do jogo.
- Temperatura após o mesmo período de jogo.
- Teste com partículas ativadas e desativadas.

Use F3 para observar FPS. Faça três passagens por cenário e compare a média, não apenas o maior FPS.

## Aviso de validação
O código-fonte foi preparado para a API/mappings indicados, mas não foi possível executar o Gradle contra os repositórios externos neste ambiente. O primeiro resultado de compilação do GitHub Actions é a validação real do build. Se falhar, envie o log completo para corrigir.
