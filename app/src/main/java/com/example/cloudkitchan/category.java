package com.example.cloudkitchan;


import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.content.Intent;

public class category extends AppCompatActivity {
    String Userid;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_category);

        Intent ii = getIntent();
        Userid = ii.getStringExtra("Userid");

    }

    public void bone(View v) {


        Intent i = new Intent(this, UserProductListActivity.class);
        i.putExtra("Userid",Userid);
        startActivity(i);

    }

    public void btwo(View v) {


        Intent i = new Intent(this, CartActivity.class);
        i.putExtra("Userid",Userid);
        startActivity(i);

    }

    public void bthree(View v) {


        Intent i = new Intent(this, OrderHistoryActivity.class);
        i.putExtra("Userid",Userid);
        startActivity(i);

    }








    public void ulogout(View v) {


        Intent i = new Intent(this, MainActivity.class);

        startActivity(i);

    }



}