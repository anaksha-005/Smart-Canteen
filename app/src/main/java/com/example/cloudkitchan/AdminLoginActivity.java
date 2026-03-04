package com.example.cloudkitchan;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;
import android.content.Intent;

public class AdminLoginActivity extends AppCompatActivity {
    private EditText etUsername, etPassword;
    private Button btnLogin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_login);
        etUsername = (EditText)findViewById(R.id.et_username);
        etPassword = (EditText)findViewById(R.id.et_password);
    }

    public void Alog(View v)
    {
        //
        if(etUsername.getText().toString().equals("admin") &&
                etPassword.getText().toString().equals("admin"))
        {

            Toast.makeText(getApplicationContext(),
                    "Redirecting...",Toast.LENGTH_SHORT).show();
            Intent ss=new Intent(AdminLoginActivity.this,admindashboard.class);
            startActivity(ss);
        }

        else
        {
            Toast.makeText(getApplicationContext(), "Wrong",Toast.LENGTH_SHORT).show();


        }

        //

    }
}



//public class AdminLoginActivity extends AppCompatActivity {
//
//    EditText etCanteen, etEmail;
//    Button btnLogin;
//    DBHelper dbHelper;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_admin_login);
//
//        etCanteen = findViewById(R.id.et_canteen);
//        etEmail = findViewById(R.id.et_email);
//        btnLogin = findViewById(R.id.btn_login);
//
//        dbHelper = new DBHelper(this);
//
//        btnLogin.setOnClickListener(v -> loginAdmin());
//    }
//
//    private void loginAdmin() {
//
//        String canteen = etCanteen.getText().toString().trim();
//        String email = etEmail.getText().toString().trim();
//
//        if (canteen.isEmpty() || email.isEmpty()) {
//            Toast.makeText(this, "Enter all details", Toast.LENGTH_SHORT).show();
//            return;
//        }
//
//        boolean exists = dbHelper.checkAdmin(canteen, email);
//
//        if (exists) {
//            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
//
//            Intent intent = new Intent(AdminLoginActivity.this, admindashboard.class);
//            startActivity(intent);
//            finish();
//
//        } else {
//            Toast.makeText(this, "Invalid Details", Toast.LENGTH_SHORT).show();
//        }
//    }
//}
