package com.example.intents_l6;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btn = findViewById(R.id.button2_3);
        Button btn1 = findViewById(R.id.bookingdetailbutton);
        Button btn2 = findViewById(R.id.bookingroom2button);
        Button btn3 = findViewById(R.id.bookingroom3button);

        NavigationHelper.attachBookButton(this, btn1, "Room 1");
        NavigationHelper.attachBookButton(this, btn2, "Room 2");
        NavigationHelper.attachBookButton(this, btn3, "Room 3");


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent = new Intent(SecondActivity.this, Mybooking.class);

                startActivity(intent);


            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Intent intent = new Intent(SecondActivity.this, BookActivity.class);

                startActivity(intent);


            }
        });


    }


    public void goTothirdActivity() {
        Intent intent = new Intent(this, Mybooking.class);
        startActivity(intent);
    }

    private void goToBookActivity() {
        Intent intent = new Intent(SecondActivity.this, BookActivity.class);
        startActivity(intent);
    }


}
