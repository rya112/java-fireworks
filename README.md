# Fireworks Simulator 🎆

Um simulador de fogos de artifício simples e imersivo construído inteiramente com **Java Swing** e **Java 2D**, sem necessidade de bibliotecas externas. 

O projeto demonstra conceitos básicos de física (como gravidade, velocidade e resistência do ar) aplicados a um sistema de partículas, gerando um belo efeito visual em tela cheia com rastro animado (*motion blur*) e anti-aliasing.

## 🚀 Como Funciona

- **Lançamento**: Pressione a barra de **ESPAÇO** para lançar um novo foguete. Cada foguete sobe com uma velocidade aleatória e sofre influência da gravidade.
- **Explosão**: Quando o foguete perde a sua força de subida, ele explode e gera dezenas de partículas.
- **Partículas**: Cada partícula se move em uma direção aleatória, com tamanhos e velocidades variadas. Elas vão gradualmente perdendo velocidade (devido à "resistência do ar") e desaparecendo até sumirem por completo.
- **Sair**: Pressione **ESC** a qualquer momento para fechar a aplicação.

## 🛠️ Estrutura do Código

A base de código foi separada para manter a organização orientada a objetos:
- `Main.java`: Ponto de entrada da aplicação e painel de renderização (herda de `JPanel`). Gerencia a janela em tela cheia, o loop de física (a ~60 FPS) e desenha os componentes na tela.
- `Rocket.java`: Representa o foguete lançado.
- `Particle.java`: Representa as fagulhas coloridas resultantes da explosão.

## ⚙️ Pré-requisitos

- **Java Development Kit (JDK) 8** ou superior.
Não é necessário nenhum gerenciador de dependências (como Maven ou Gradle) para rodar o projeto.

## 🏃 Como Rodar

O projeto acompanha um script facilitador para sistemas baseados em Unix (Linux/macOS).

Abra o seu terminal na pasta raiz do projeto e execute:

```bash
# Caso o script ainda não tenha permissão de execução:
chmod +x run.sh

# Executa o script que compila e roda o projeto:
./run.sh
```

*(O script vai compilar automaticamente todos os arquivos `.java` da pasta `src/main/java/fireworks/` e colocá-los na pasta `out/`, antes de iniciar o simulador).*
