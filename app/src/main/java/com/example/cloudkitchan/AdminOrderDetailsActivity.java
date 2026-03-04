package com.example.cloudkitchan;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.SimpleCursorAdapter;
public class AdminOrderDetailsActivity extends AppCompatActivity {
    TextView txtName, txtEmail, txtMobile, txtAddress, txtTotal;
    ListView listItems;
    DBHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_order_details);


        long orderId = getIntent().getLongExtra("order_id", 0);
        String userid = getIntent().getStringExtra("userid");
        double total = getIntent().getDoubleExtra("total", 0);

        txtName = findViewById(R.id.txtName);
        txtEmail = findViewById(R.id.txtEmail);
        txtMobile = findViewById(R.id.txtMobile);
        txtAddress = findViewById(R.id.txtAddress);
        txtTotal = findViewById(R.id.txtTotal);
        listItems = findViewById(R.id.listOrderItems);

        db = new DBHelper(this);

        // 🔹 Load user info
        Cursor u = db.getUserDetails(userid);
        if (u.moveToFirst()) {
            txtName.setText(u.getString(0));
            txtEmail.setText(u.getString(1));
            txtMobile.setText(u.getString(2));
            txtAddress.setText(u.getString(3));
        }
        u.close();

        // 🔹 Load order items
        Cursor items = db.getOrderItems(orderId);

        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                R.layout.order_item_row_admin,
                items,
                new String[]{"item_name", "qty", "price", "total"},
                new int[]{
                        R.id.txtItemName,
                        R.id.txtQty,
                        R.id.txtPrice,
                        R.id.txtTotal
                },
                0
        );

        listItems.setAdapter(adapter);

        txtTotal.setText("Grand Total: ₹" + total);

    }
}