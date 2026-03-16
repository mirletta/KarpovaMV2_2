package com.example.karpovamv2_2;

import static com.example.karpovamv2_2.R.*;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivityFragments extends AppCompatActivity {

    private Button buttonFragment1, buttonFragment2, buttonFragment3;
    private FragmentManager fragmentManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_fragments);

        buttonFragment1 = findViewById(R.id.buttonFragment1);
        buttonFragment2 = findViewById(R.id.buttonFragment2);
        buttonFragment3 = findViewById(R.id.buttonFragment3);

        if (buttonFragment1 == null || buttonFragment2 == null || buttonFragment3 == null) {
            Toast.makeText(this, "Ошибка: кнопки не найдены в разметке", Toast.LENGTH_LONG).show();
            return;
        }

        fragmentManager = getSupportFragmentManager();

        DynamicFragment dynamicFragment = new DynamicFragment();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.add(R.id.dynamicContainer, dynamicFragment);
        transaction.commit();

        buttonFragment1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavFragment1 fragment = new NavFragment1();
                FragmentTransaction transaction = fragmentManager.beginTransaction();
                transaction.replace(R.id.fragmentContainerView, fragment);
                transaction.addToBackStack(null);
                transaction.commit();
            }
        });

        buttonFragment2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavFragment2 fragment = new NavFragment2();
                FragmentTransaction transaction = fragmentManager.beginTransaction();
                transaction.replace(R.id.fragmentContainerView, fragment);
                transaction.addToBackStack(null);
                transaction.commit();
            }
        });

        buttonFragment3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavFragment3 fragment = new NavFragment3();
                FragmentTransaction transaction = fragmentManager.beginTransaction();
                transaction.replace(R.id.fragmentContainerView, fragment);
                transaction.addToBackStack(null);
                transaction.commit();
            }
        });
    }
}