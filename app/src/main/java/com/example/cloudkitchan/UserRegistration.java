package com.example.cloudkitchan;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;


import android.widget.EditText;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Toast;
import android.view.View;
public class UserRegistration extends AppCompatActivity {
    public EditText e1,e2,e3,e4,e5,e6;
    SQLiteDatabase db;

    DBHelper helper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_registration);

        e1=(EditText) findViewById(R.id.et_name);
        e2=(EditText) findViewById(R.id.et_userid);
        e3=(EditText) findViewById(R.id.et_password);
        e4=(EditText) findViewById(R.id.et_phone);
        e5=(EditText) findViewById(R.id.et_addr);
        e6=(EditText) findViewById(R.id.et_password);

        // ✅ Correct: Use DBHelper instead of openOrCreateDatabase
        helper = new DBHelper(this);
        db = helper.getWritableDatabase();  // This automatically creates tables from DBHelper

    }

    public void addreg(View v) {

        String name = e1.getText().toString().trim();
        String uid = e2.getText().toString().trim();
        String email = e3.getText().toString().trim();
        String mob = e4.getText().toString().trim();
        String addr = e5.getText().toString().trim();
        String pwd = e6.getText().toString().trim();


        // --- Validate empty fields ---
        if (name.isEmpty() || email.isEmpty() || mob.isEmpty() || pwd.isEmpty() || uid.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_LONG).show();
            return;
        }

        // --- Check if email already exists ---
        Cursor cursor = db.rawQuery(
                "SELECT * FROM userreg WHERE Email = ?",
                new String[]{email}
        );

        if (cursor.moveToFirst()) {
            Toast.makeText(this, "Email already registered", Toast.LENGTH_LONG).show();
            cursor.close();
            return;
        }
        cursor.close();

        // --- Insert user data ---
        String insertQuery =
                "INSERT INTO userreg (Fullname, Userid, Email, Mob, Addr, Pwd) VALUES('" +
                        name + "','" + uid + "','" + email + "','" + mob + "','" + addr + "','" + pwd + "')";

        db.execSQL(insertQuery);

        Toast.makeText(this, "Registered Successfully", Toast.LENGTH_LONG).show();

        // --- Navigate to Login screen ---
        startActivity(new Intent(this, UserLogin.class));
        finish();
    }

}