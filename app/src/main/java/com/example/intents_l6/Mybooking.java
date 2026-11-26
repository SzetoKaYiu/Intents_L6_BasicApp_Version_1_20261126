package com.example.intents_l6;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.intents_l6.databinding.MybookingBinding;

public class Mybooking extends AppCompatActivity {

    private MybookingBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = MybookingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        NavigationHelper.attachHomeButton(this, binding.homebutton);

        Button btn = findViewById(R.id.button2);
        NavigationHelper.attachMyBookingButton(this, btn);
    }

    @Override
    public boolean onSupportNavigateUp() {
        return super.onSupportNavigateUp();
    }
}