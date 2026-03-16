package com.example.karpovamv2_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView textSurname, textName;
    private EditText editSubject;
    private Button buttonEnter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textSurname = findViewById(R.id.textSurname);
        textName = findViewById(R.id.textName);
        editSubject = findViewById(R.id.editSubject);
        buttonEnter = findViewById(R.id.buttonEnter);

        String fullName = getIntent().getStringExtra("FULL_NAME");

        if (fullName != null && !fullName.isEmpty()) {
            String[] parts = fullName.split(" ", 2);
            if (parts.length == 2) {
                textSurname.setText(getString(R.string.text_surname) + parts[0]);
                textName.setText(getString(R.string.text_name) + parts[1]);
            } else {
                textName.setText(getString(R.string.text_name) + fullName);
            }
        }

        buttonEnter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String subject = editSubject.getText().toString().trim();
                if (subject.isEmpty()) {
                    Toast.makeText(SecondActivity.this,
                            R.string.toast_fill, Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
                intent.putExtra("SUBJECT", subject);
                startActivityForResult(intent, 1);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            String timeInfo = data.getStringExtra("TIME_INFO");
            Intent returnIntent = new Intent();
            returnIntent.putExtra("TIME_INFO", timeInfo);
            setResult(RESULT_OK, returnIntent);
            finish();
        }
    }
}