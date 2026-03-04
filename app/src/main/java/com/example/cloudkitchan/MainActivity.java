package com.example.cloudkitchan;


import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btnUserLogin, btnAdminLogin, btnUserRegister;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initViews();
        setClickListeners();


    }


    private void initViews() {
        btnUserLogin = findViewById(R.id.btn_user_login);
        btnAdminLogin = findViewById(R.id.btn_admin_login);
        btnUserRegister = findViewById(R.id.btn_user_register);
    }

    private void setClickListeners() {
        btnUserLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, UserLogin.class));
            }
        });

        btnAdminLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, MainActivity.class));
            }
        });

        btnUserRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, UserRegistration.class));
            }
        });

        btnAdminLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AdminLoginActivity.class));
            }
        });
    }



}

//package com.example.cloudkitchan;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.Button;
//
//import androidx.activity.EdgeToEdge;
//import androidx.appcompat.app.AppCompatActivity;
//
//public class MainActivity extends AppCompatActivity {
//
//    private Button btnUserLogin, btnAdminLogin, btnUserRegister, btnAdminRegister;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//
//        initViews();
//        setClickListeners();
//    }
//
//    private void initViews() {
//        btnUserLogin = findViewById(R.id.btn_user_login);
//        btnAdminLogin = findViewById(R.id.btn_admin_login);
//        btnUserRegister = findViewById(R.id.btn_user_register);
//        btnAdminRegister = findViewById(R.id.btn_admin_register); // NEW
//    }
//
//    private void setClickListeners() {
//
//        btnUserLogin.setOnClickListener(v ->
//                startActivity(new Intent(MainActivity.this, UserLogin.class))
//        );
//
//        btnUserRegister.setOnClickListener(v ->
//                startActivity(new Intent(MainActivity.this, UserRegistration.class))
//        );
//
//        btnAdminLogin.setOnClickListener(v ->
//                startActivity(new Intent(MainActivity.this, AdminLoginActivity.class))
//        );
//
//        btnAdminRegister.setOnClickListener(v ->
//                startActivity(new Intent(MainActivity.this, AdminRegisterActivity.class))
//        );
//    }
//}
