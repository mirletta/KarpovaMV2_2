package com.example.karpovamv2_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editFullName;
    private Button buttonNext, buttonToFragments;

    private ActivityResultLauncher<Intent> activityResultLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editFullName = findViewById(R.id.editFullName);
        buttonNext = findViewById(R.id.buttonNext);
        buttonToFragments = findViewById(R.id.buttonToFragments); // Новая кнопка

        activityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK) {
                            Intent data = result.getData();
                            if (data != null) {
                                String timeInfo = data.getStringExtra("TIME_INFO");
                                Toast.makeText(MainActivity.this,
                                        "Получено время: " + timeInfo,
                                        Toast.LENGTH_LONG).show();
                            }
                        }
                    }
                }
        );

        buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fullName = editFullName.getText().toString().trim();
                if (fullName.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            R.string.toast_fill, Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("FULL_NAME", fullName);
                activityResultLauncher.launch(intent);
            }
        });

        buttonToFragments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent;
                intent = new Intent(MainActivity.this, MainActivityFragments.class);
                startActivity(intent);
            }
        });
    }
}