package com.example.cloudkitchan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AdminRegisterActivity extends AppCompatActivity {

    EditText etCanteen, etOwner, etEmail, etMobile;
    Button btnRegister;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_register);

        etCanteen = findViewById(R.id.et_username);
        etOwner = findViewById(R.id.et_owner);
        etEmail = findViewById(R.id.et_password);
        etMobile = findViewById(R.id.et_mobile);
        btnRegister = findViewById(R.id.btn_register);

        dbHelper = new DBHelper(this);

        btnRegister.setOnClickListener(v -> registerAdmin());
    }

    private void registerAdmin() {

        String canteen = etCanteen.getText().toString().trim();
        String owner = etOwner.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();

        if (canteen.isEmpty() || owner.isEmpty() || email.isEmpty() || mobile.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean inserted = dbHelper.insertAdmin(canteen, owner, email, mobile);

        if (inserted) {
            Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show();

            // Redirect to Login Page
            Intent intent = new Intent(AdminRegisterActivity.this, AdminLoginActivity.class);
            startActivity(intent);
            finish();

        } else {
            Toast.makeText(this, "Only 2 admins allowed for this canteen", Toast.LENGTH_LONG).show();
        }
    }
}

