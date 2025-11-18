package org.example;

import com.raylib.Colors;
import com.raylib.Helpers;

import java.util.ArrayList;
import java.util.Random;

import static com.raylib.Raylib.*;

public class Main {

    static Random random = new Random();
    static int poloha_x;
    static int poloha_y;
    static int height;
    static int sirka;
    static int sirka_okna = 900;
    static int vyska_okna = 1050;
    static int pocet_bodu;
    static boolean konec = false;
    static Entiti entiti;
    static ArrayList<Entiti> list;

    public static void main(String[] args) {
        list = new ArrayList<>();

        InitWindow(sirka_okna, vyska_okna, "ss");
        generace();
        SetTargetFPS(60);
        while (!WindowShouldClose()) {
            if (konec == true) {
                DrawText("PROHRAL JSI", 400, 500, 100, Colors.YELLOW);
            } else {

                if (entiti.isOnGround()) {
                    list.add(entiti);
                    generace();
                }
                okno();

            }
        }
    }

    public static void okno() {
        BeginDrawing();
        DrawRectangle(100, 150, 700, 900, Colors.WHITE);

        ClearBackground(Helpers.newColor(62, 53, 70, 255));
        DrawText(String.valueOf(pocet_bodu), 440, 50, 80, Colors.WHITE);
        entiti.listEntit(list);
        entiti.draw();
        entiti.move();

        EndDrawing();
    }

    public static void generace() {
        poloha_x = random.nextInt(0, sirka_okna);
        poloha_y = 0;
        height = random.nextInt(50, 120);
        sirka = random.nextInt(50, 175);
        entiti = new Entiti(poloha_x, poloha_y, sirka, height);
        konec = konec1();
        pocet_bodu++;
    }

    static boolean konec1() {
        for (Entiti e : list) {
            Rectangle prvni = Helpers.newRectangle(poloha_x, poloha_y, sirka, height);
            Rectangle druhy = Helpers.newRectangle(e.poloha_x, e.poloha_y, e.sirka, e.height);
            if (CheckCollisionRecs(prvni, druhy)) {
                return true;
            }
        }
        return false;
    }
}
