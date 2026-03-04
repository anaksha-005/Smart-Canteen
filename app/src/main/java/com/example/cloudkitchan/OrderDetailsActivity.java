package com.example.cloudkitchan;


import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderDetailsActivity extends AppCompatActivity {

    DBHelper db;
    long orderId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_details);

        db = new DBHelper(this);
        orderId = getIntent().getLongExtra("order_id", -1);

        TextView txtOrder = findViewById(R.id.txtOrder);
        ListView listItems = findViewById(R.id.listItems);

        txtOrder.setText("Order ID: " + orderId);

        Cursor c = db.getOrderItems(orderId);

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                R.layout.order_item_row,
                c,
                new String[]{"item_name", "qty", "price", "total"},
                new int[]{R.id.txtName, R.id.txtQty, R.id.txtPrice, R.id.txtItemTotal},
                0
        );

        listItems.setAdapter(adapter);
    }
}
