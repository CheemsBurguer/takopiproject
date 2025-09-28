package com.pougang.takopi;

import android.os.Bundle;
import android.transition.Explode;
import android.transition.Fade;
import android.transition.Scene;
import android.transition.Slide;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Scene scene1, scene2, scene3;
    private ViewGroup sceneRoot;
    private ImageButton btn1, btn2, btn3;
    private TransitionSet transition = new TransitionSet()
            .addTransition(new Fade())
            .addTransition(new Slide(Gravity.END))
            .addTransition(new Explode())
            .setDuration(700);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sceneRoot = findViewById(R.id.sceneRoot);

        scene1 = Scene.getSceneForLayout(sceneRoot, R.layout.first_scene, this);
        scene2 = Scene.getSceneForLayout(sceneRoot, R.layout.second_scene, this);
        scene3 = Scene.getSceneForLayout(sceneRoot, R.layout.third_scene, this);


        scene1.enter();

        setupScene1Btn();


    }

    private void setupScene1Btn() {
        btn1 = findViewById(R.id.btnTakopi);
        if (btn1 != null) {
            btn1.setOnClickListener(v -> {
                TransitionManager.go(scene2, transition);
                setupScene2Btn();
            });

        }
    }

    private void setupScene2Btn() {
        btn2 = findViewById(R.id.btnTakopi2);
        if (btn2 != null) {
            btn2.setOnClickListener(v -> {
                TransitionManager.go(scene3, transition);
                setupScene3Btn();
            });

        }
    }

    private void setupScene3Btn() {
        btn3 = findViewById(R.id.btnEarth1);
        if (btn3 != null) {
            btn3.setOnClickListener(v -> {
                TransitionManager.go(scene1, transition);
                setupScene1Btn();
            });
        }
    }

}