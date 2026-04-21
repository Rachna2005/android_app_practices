package io.kess.firstproject.ui.profile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import io.kess.firstproject.R;
import io.kess.firstproject.databinding.ActivityProfileBinding;
import io.kess.firstproject.ui.detail.DetailActivity;

public class ProfileActivity extends AppCompatActivity {

    //private ImageView actionBack;

    private ActivityProfileBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setUpAction();

    }

//    private void setUpView(){
//       // actionBack=findViewById(R.id.actionBack);
//
//        binding.textView.setText("Hello!");
//
//    }

    private void setUpAction() {
       /* actionBack.setOnClickListener(v -> {
            finish();
        });*/

        binding.actionBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        binding.openDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, DetailActivity.class);
                startActivity(intent);

            }
        });

    }
}