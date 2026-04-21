package io.kess.firstproject.ui.splash_screen;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import io.kess.firstproject.R;
import io.kess.firstproject.ui.home.HomeActivity;

public class SplashScreenActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);

        new android.os.Handler().postDelayed(
                new Runnable() {
                    @Override
                    public void run() {
                        // Code to execute after 3 seconds
                        Intent intent=new Intent(SplashScreenActivity.this, HomeActivity.class);
                        startActivity(intent);
                    }
                },
                3000 // 3000 milliseconds = 3 seconds
        );



    }
}

