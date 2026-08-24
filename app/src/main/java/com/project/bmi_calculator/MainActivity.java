package com.project.bmi_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity implements BmiFragment.OnBmiCalculated  {
    String name = "Yuvraj";
    int age = 22;
    int weight;
    int heightFt;
    int heightIn;
    double bmi;
    @Override
    public void onBmiCalculated(
            int weight,
            int heightFt,
            int heightIn,
            double bmi
    ) {

        this.weight = weight;
        this.heightFt = heightFt;
        this.heightIn = heightIn;
        this.bmi = bmi;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //STep-1: Create Variables
        TextView btnHome, btnBmi, btnProfile;

        //Step-2: Bind with UI Elements
        btnHome = findViewById(R.id.btnHome);
        btnBmi = findViewById(R.id.btnBmi);
        btnProfile = findViewById(R.id.btnProfile);
        btnHome.setSelected(true);
        btnBmi.setSelected(false);
        btnProfile.setSelected(false);

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager manager = getSupportFragmentManager();
                btnHome.setSelected(true);
                btnBmi.setSelected(false);
                btnProfile.setSelected(false);
                manager.beginTransaction()
                        .replace(R.id.fragmentContainerView, Home.class, null)
                        .setReorderingAllowed(true)
                        .commit();
            }
        });

        btnBmi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager manager = getSupportFragmentManager();
                btnHome.setSelected(false);
                btnBmi.setSelected(true);
                btnProfile.setSelected(false);
                manager.beginTransaction()
                        .replace(R.id.fragmentContainerView, BmiFragment.class, null)
                        .setReorderingAllowed(true)
                        .commit();
            }
        });

        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnHome.setSelected(false);
                btnBmi.setSelected(false);
                btnProfile.setSelected(true);

                Bundle bundle = new Bundle();
                bundle.putString("name", "Yuvraj");
                bundle.putInt("age", 22);
                bundle.putInt("weight", weight);
                bundle.putInt("heightFt", heightFt);
                bundle.putInt("heightIn", heightIn);
                bundle.putDouble("bmi", bmi);

                ProfileFragment profileFragment = new ProfileFragment();
                profileFragment.setArguments(bundle);
                FragmentManager manager = getSupportFragmentManager();
                manager.beginTransaction()
                        .replace(R.id.fragmentContainerView, profileFragment) //Initislly we was passing .class file but now
                        .setReorderingAllowed(true)                           //we are passing obj of the fragment with bundle
                        .commit();
            }
        });
    }
}