package org.example;
import com.raylib.Helpers;

import java.security.spec.RSAOtherPrimeInfo;
import java.util.ArrayList;
import java.util.Random;

import static com.raylib.Raylib.*;

public class Entiti {
    int poloha_x;
    int poloha_y;
    int sirka;
    int height;
    boolean touch;
    int vyska_okna = 900;
    int sirka_okna = 700;
    Random random = new Random();
    int r = random.nextInt(25, 255);
    int g = random.nextInt(25, 255);
    int b = random.nextInt(25, 255);
    Color color = Helpers.newColor(r, g, b, 255);

    public Entiti(int spawn_x, int poloha_y, int sirka, int height) {
        this.poloha_x = spawn_x;
        this.poloha_y = poloha_y;
        this.sirka = sirka;
        this.height = height;
    }

    void draw() {
        poloha_x = Math.max(0, Math.min(sirka_okna - sirka, poloha_x));
        poloha_y = Math.max(0, Math.min(vyska_okna - height, poloha_y));

        if (!isOnGround()) {
            poloha_y++;
        }
        if (poloha_y >= vyska_okna - height) {
            touch = true;
        }

        DrawRectangle(poloha_x +100, poloha_y + 150, sirka, height, color);
    }

    void move() {
        if (poloha_y < vyska_okna - height) {
            if (IsKeyDown(KEY_LEFT)) {
                poloha_x--;
                poloha_x--;
            }
            if (IsKeyDown(KEY_RIGHT)) {
                poloha_x++;
                poloha_x++;
            }
        }
    }

    boolean isOnGround() {
        return touch ;
    }

    void listEntit(ArrayList<Entiti> list) {
        for (Entiti e : list) {
            e.draw();
            Rectangle down = Helpers.newRectangle(poloha_x, poloha_y + height, sirka, 1);
            Rectangle vrch = Helpers.newRectangle(e.poloha_x, e.poloha_y, e.sirka, 1);

            Rectangle left_list = Helpers.newRectangle(poloha_x, poloha_y , 1, height);
            Rectangle left_drop = Helpers.newRectangle(e.poloha_x, e.poloha_y,1, e.height);

            Rectangle right_list = Helpers.newRectangle(poloha_x , poloha_y , 1+sirka, height);
            Rectangle right_drop = Helpers.newRectangle(e.poloha_x, e.poloha_y, 1+e.sirka, e.height);

            if (CheckCollisionRecs(down, vrch)) {
                touch = true;
            }
            if(CheckCollisionRecs(right_drop, left_list)){
                poloha_x = e.poloha_x + e.sirka;
            }
            if(CheckCollisionRecs(right_list, left_drop)){
                poloha_x = e.poloha_x - sirka;
            }
        }
    }
}





