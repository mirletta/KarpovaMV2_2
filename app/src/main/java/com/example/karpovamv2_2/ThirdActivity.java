package com.example.karpovamv2_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    private EditText editDay, editTime, editComment;
    private Button buttonOk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        editDay = findViewById(R.id.editDay);
        editTime = findViewById(R.id.editTime);
        editComment = findViewById(R.id.editComment);
        buttonOk = findViewById(R.id.buttonOk);

        buttonOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String day = editDay.getText().toString().trim();
                String time = editTime.getText().toString().trim();
                String comment = editComment.getText().toString().trim();

                if (day.isEmpty() || time.isEmpty()) {
                    Toast.makeText(ThirdActivity.this,
                            "Заполните день и время", Toast.LENGTH_SHORT).show();
                    return;
                }

                String timeInfo = day + " " + time + " " + comment;

                Intent resultIntent = new Intent();
                resultIntent.putExtra("TIME_INFO", timeInfo);
                setResult(RESULT_OK, resultIntent);

                Toast.makeText(ThirdActivity.this,
                        R.string.toast_success, Toast.LENGTH_SHORT).show();

                finish();
            }
        });
    }
}