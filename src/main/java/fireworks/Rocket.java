package fireworks;

import java.awt.Color;

public class Rocket {
    double x, y, vx, vy;
    Color color;

    Rocket(double x, double y, double vx, double vy, Color color) {
        this.x = x;
        this.y = y;
        this.vx = vx;
        this.vy = vy;
        this.color = color;
    }

    void update() {
        x += vx;
        y += vy;
        vy += 0.25; // Gravidade puxando o foguete de volta
    }

    boolean shouldExplode() {
        return vy >= -1.0; // Explode quando perde o impulso de subida
    }
}
