package io.kess.firstproject.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import io.kess.firstproject.databinding.ActivityMainBinding;
import io.kess.firstproject.ui.app_home.AppHomeActivity;
import io.kess.firstproject.ui.profile.ProfileActivity;
import io.kess.firstproject.util.Util;

public class HomeActivity extends AppCompatActivity {
    private Util util;
   // private Button actionOpenProfile;

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding= ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setUpView();
        setUpAction();
        setUpObserver();
    }

    private void setUpView(){
       // actionOpenProfile=findViewById(R.id.actionOpenProfile);
        util=new Util();
        String convertNumber=util.convertNumber();

    }


    private void setUpAction(){
      /*  actionOpenProfile.setOnClickListener(v -> {
            Intent intent=new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });*/

        binding.actionOpenProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(HomeActivity.this, ProfileActivity.class);
                startActivity(intent);

            }
        });

        binding.openAppHomePage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, AppHomeActivity.class);
                startActivity(intent);
            }
        });



    }


    private void setUpObserver(){

    }


}