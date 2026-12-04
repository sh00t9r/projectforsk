package ru.chakchak;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.physics.box2d.World;

public class gamesettings {
    public static final int SCREEN_WIDTH = 720;
    public static final int SCREEN_HEIGHT = 1280;
    public final static float SCALE=0.05f;
    public static final float STEP_TIME = 1f / 60;
    public static final int VELOCITY_ITERATIONS = 6;
    public static final int POSITION_ITERATIONS = 6;
    World world;
    Gdx gdx;
    float accumulator = 0;

    public void stepWorld() {
        float delta = gdx.graphics.getDeltaTime();
        accumulator += delta;

        if (accumulator >= STEP_TIME) {
            accumulator -= STEP_TIME;
            world.step(STEP_TIME, VELOCITY_ITERATIONS, POSITION_ITERATIONS);
        }
    }
}
