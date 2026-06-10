package fireworks;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class Main extends JPanel {

    private final List<Rocket> rockets = new ArrayList<>();
    private final List<Particle> particles = new ArrayList<>();
    private final Random random = new Random();
    private static int screenWidth;
    private static int screenHeight;

    public Main(int width, int height) {
        Main.screenWidth = width;
        Main.screenHeight = height;
        setBackground(Color.BLACK);
        setFocusable(true);

        // Listener para detectar a barra de espaço
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    launchRocket();
                } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    // Sair do app ao apertar ESC
                    System.exit(0);
                }
            }
        });

        // Loop de atualização do jogo/animação (~60 FPS)
        Timer timer = new Timer(16, e -> {
            updatePhysics();
            repaint();
        });
        timer.start();
    }

    private void launchRocket() {
        double startX = random.nextInt(screenWidth / 2) + (screenWidth / 4.0);
        double startY = screenHeight;
        double speedY = -random.nextInt(7) - 12; // Velocidade de subida aleatória
        double speedX = random.nextDouble() * 4 - 2; // Pequena inclinação para os lados
        Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
        
        rockets.add(new Rocket(startX, startY, speedX, speedY, color));
    }

    private void updatePhysics() {
        // Atualizar foguetes
        Iterator<Rocket> rocketIt = rockets.iterator();
        while (rocketIt.hasNext()) {
            Rocket r = rocketIt.next();
            r.update();
            if (r.shouldExplode()) {
                explode(r.x, r.y, r.color);
                rocketIt.remove();
            }
        }

        // Atualizar partículas da explosão
        Iterator<Particle> particleIt = particles.iterator();
        while (particleIt.hasNext()) {
            Particle p = particleIt.next();
            p.update();
            if (p.isDead()) {
                particleIt.remove();
            }
        }
    }

    private void explode(double x, double y, Color color) {
        int count = random.nextInt(40) + 60; // Quantidade de partículas
        for (int i = 0; i < count; i++) {
            double angle = random.nextDouble() * Math.PI * 2;
            double speed = random.nextDouble() * 6 + 2;
            particles.add(new Particle(x, y, angle, speed, color));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        // Ativar Anti-Aliasing para deixar as partículas redondas e suaves
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Efeito de Rastro (Motion Blur): desenha um fundo preto semi-transparente
        g2d.setColor(new Color(0, 0, 0, 25));
        g2d.fillRect(0, 0, screenWidth, screenHeight);

        // Desenhar Foguetes
        for (Rocket r : rockets) {
            g2d.setColor(r.color);
            g2d.fill(new Ellipse2D.Double(r.x, r.y, 5, 5));
        }

        // Desenhar Partículas
        for (Particle p : particles) {
            g2d.setColor(new Color(p.color.getRed(), p.color.getGreen(), p.color.getBlue(), (int) p.alpha));
            g2d.fill(new Ellipse2D.Double(p.x, p.y, p.size, p.size));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Fireworks Simulator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setUndecorated(true); // Remove as bordas da janela

            // Configura o modo de tela cheia nativo
            GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
            
            if (gd.isFullScreenSupported()) {
                DisplayMode dm = gd.getDisplayMode();
                Main panel = new Main(dm.getWidth(), dm.getHeight());
                frame.add(panel);
                gd.setFullScreenWindow(frame);
            } else {
                // Fallback caso o sistema não suporte Fullscreen exclusivo
                Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
                Main panel = new Main(screenSize.width, screenSize.height);
                frame.add(panel);
                frame.setSize(screenSize);
                frame.setVisible(true);
            }

            // Ocultar o cursor do mouse para imersão total
            BufferedImage cursorImg = new BufferedImage(16, 16, BufferedImage.TYPE_INT_ARGB);
            Cursor blankCursor = Toolkit.getDefaultToolkit().createCustomCursor(cursorImg, new Point(0, 0), "blank");
            frame.setCursor(blankCursor);
        });
    }
}