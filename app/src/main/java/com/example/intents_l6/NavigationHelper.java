package com.example.intents_l6;

import android.app.Activity;
import android.content.Intent;
import android.view.View;

public class NavigationHelper {

    public static void attachHomeButton(Activity currentActivity, View homeView) {
        if (homeView == null) {
            return;
        }
        homeView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(currentActivity, SecondActivity.class);
                currentActivity.startActivity(intent);
            }
        });
    }

    public static void attachBookButton(Activity currentActivity, View bookView, String roomName) {
        if (bookView == null) {
            return;
        }
        bookView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(currentActivity, BookActivity.class);
                if (roomName != null) {
                    intent.putExtra("ROOM_NAME", roomName);
                }
                currentActivity.startActivity(intent);
            }
        });
    }

    public static void attachMyBookingButton(Activity currentActivity, View myBookingView) {
        if (myBookingView == null) {
            return;
        }
        myBookingView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(currentActivity, Mybooking.class);
                currentActivity.startActivity(intent);
            }
        });
    }
}