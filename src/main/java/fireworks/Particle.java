package fireworks;

import java.awt.Color;
import java.util.Random;

public class Particle {
    double x, y, vx, vy;
    Color color;
    double alpha = 255;
    double fade;
    double size;

    Particle(double x, double y, double angle, double speed, Color color) {
        this.x = x;
        this.y = y;
        this.vx = Math.cos(angle) * speed;
        this.vy = Math.sin(angle) * speed;
        this.color = color;
        
        Random r = new Random();
        this.fade = r.nextDouble() * 3 + 2; // Velocidade com que a partícula some
        this.size = r.nextDouble() * 3 + 2; // Tamanho aleatório da partícula
    }

    void update() {
        x += vx;
        y += vy;
        vy += 0.12; // Gravidade agindo nas partículas pós-explosão
        vx *= 0.98; // Resistência do ar
        vy *= 0.98;
        alpha -= fade;
        if (alpha < 0) alpha = 0;
    }

    boolean isDead() {
        return alpha <= 0;
    }
}
