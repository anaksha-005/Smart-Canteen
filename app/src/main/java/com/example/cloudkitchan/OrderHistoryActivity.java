package com.example.cloudkitchan;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;

import androidx.appcompat.app.AppCompatActivity;

public class OrderHistoryActivity extends AppCompatActivity {

    DBHelper db;
    ListView listOrders;
    String userid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        db = new DBHelper(this);
        listOrders = findViewById(R.id.listOrders);

        userid = getIntent().getStringExtra("Userid");

        Cursor c = db.getOrdersByUser(userid);

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                R.layout.order_row,
                c,
                new String[]{"order_id", "order_date", "grand_total", "Ftime", "Status"},
                new int[]{R.id.txtOrderId, R.id.txtOrderDate, R.id.txtGrandTotal, R.id.txttime,  R.id.txtsta},
                0
        );

        listOrders.setAdapter(adapter);

        listOrders.setOnItemClickListener((parent, view, position, id) -> {
            Intent i = new Intent(this, OrderDetailsActivity.class);
            i.putExtra("order_id", id);
            startActivity(i);
        });
    }
}
