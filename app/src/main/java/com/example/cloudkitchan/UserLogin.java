package com.example.cloudkitchan;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.view.View;
import android.database.Cursor;
import android.widget.EditText;
import android.widget.Toast;
import android.database.sqlite.SQLiteDatabase;

public class UserLogin extends AppCompatActivity {

    SQLiteDatabase db;
    public EditText e1,e2;
    public String Userid="";
    public String pwd="";
    DBHelper helper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_login);

        e1=(EditText)findViewById(R.id.et_userid);
        e2=(EditText)findViewById(R.id.et_password);
        // ✅ Correct: Use DBHelper instead of openOrCreateDatabase
        helper = new DBHelper(this);
        db = helper.getWritableDatabase();

    }

    public void userlog(View v) {

        String uid = e1.getText().toString().trim();
        String pwd = e2.getText().toString().trim();

        if (uid.isEmpty() || pwd.isEmpty()) {
            Toast.makeText(this, "Enter User ID and Password", Toast.LENGTH_SHORT).show();
            return;
        }

        Cursor c = db.rawQuery(
                "SELECT * FROM userreg WHERE Userid = ? AND Pwd = ?",
                new String[]{uid, pwd}   // ✅ FIX
        );

        if (c.moveToFirst()) {
            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

            Intent i = new Intent(this, category.class);
            i.putExtra("Userid", uid);
            startActivity(i);

            c.close();
            finish();
        } else {
            Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show();
            c.close();
        }
    }

}