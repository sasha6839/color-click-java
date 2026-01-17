package com.example.color_click;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class ColorClick extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.color_lick);

        // кнопка щоб відкрити іншу сторінку
        Button btnFastColor = findViewById(R.id.button_fast_color);
        btnFastColor.setOnClickListener(view -> openFastColor());
    }

    private void openFastColor(){
        Intent intent = new Intent(ColorClick.this,
                FastColor.class);

        startActivity(intent);
    }
}
