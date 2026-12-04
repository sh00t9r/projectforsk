package ru.chakchak;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2D;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.ScreenUtils;




/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    public SpriteBatch batch;
    public GameScreen gameScreen;
    public OrthographicCamera camera;
    private Texture image;
    World world;
    MyGdxGame mygdxgame;
    URO uro;



    @Override
    public void create() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, gamesettings.SCREEN_WIDTH, gamesettings.SCREEN_HEIGHT);
        gameScreen = new GameScreen(mygdxgame);
        batch = new SpriteBatch();
        Box2D.init();
        world = new World(new Vector2(0, 0), true);
        image = new Texture("libgdx.png");
        uro = new URO("libgdx.png", 100,100,50,50, world);
    }

    @Override
    public void render() {
        world.step(gamesettings.STEP_TIME, gamesettings.VELOCITY_ITERATIONS, gamesettings.POSITION_ITERATIONS);
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        batch.begin();
        batch.draw(image, 140, 210);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        image.dispose();
    }
}
