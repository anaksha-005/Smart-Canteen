package com.example.cloudkitchan;


import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.view.Menu;
import android.view.View;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import android.database.sqlite.SQLiteDatabase;
import android.widget.ArrayAdapter;
import android.database.Cursor;
import android.app.AlertDialog.Builder;
public class admindashboard extends AppCompatActivity {

    String arrData[][] = null;
    SQLiteDatabase db;
    DBHelper helper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admindashboard);

        helper = new DBHelper(this);
        db = helper.getWritableDatabase();

    }


    public void vuser(View arg)
    {

        try{
            Cursor c=db.rawQuery("SELECT * FROM userreg", null);
            if(c.getCount()==0)
            {
                showMessage("Error", "No records found");
                return;
            }
            StringBuffer buffer=new StringBuffer();
            while(c.moveToNext())
            {
                buffer.append("Fullname: "+c.getString(0)+"\n");
                buffer.append("Userid: "+c.getString(1)+"\n");
                buffer.append("Email: "+c.getString(2)+"\n");
                buffer.append("Mobile: "+c.getString(3)+"\n");
                buffer.append("Address: "+c.getString(4)+"\n");
                buffer.append("Pwd: "+c.getString(5)+"\n");

                buffer.append("\n");

            }
            showMessage("User Details", buffer.toString());
        }
        catch(Exception e){

            Toast.makeText(getApplicationContext(), "No Record",Toast.LENGTH_SHORT).show();
        }

    }



    public void showMessage(String title,String message)
    {
        Builder builder=new Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.show();
    }


    public void alogout(View arg)
    {

        Intent i = new Intent(this, MainActivity.class);
        startActivity(i);

    }


    public void addpro(View arg)
    {

        Intent i = new Intent(this, AddProductActivity.class);
        startActivity(i);

    }

    public void viewpro(View arg)
    {

        Intent i = new Intent(this, ProductListActivity.class);
        startActivity(i);

    }

    public void vieword(View arg)
    {

        Intent i = new Intent(this, AdminOrderListActivity.class);
        startActivity(i);

    }









}