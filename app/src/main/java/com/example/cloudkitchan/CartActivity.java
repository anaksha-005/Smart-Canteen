package com.example.cloudkitchan;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CartActivity extends AppCompatActivity {

    RecyclerView rv;
    TextView txtTotal;
    Button btnCheckout, btnClearCart;
    DBHelper db;
    ArrayList<CartModel> list;
    String userid;
    double total = 0;
    TextView txtGrandTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);

        userid = getIntent().getStringExtra("Userid");


        txtGrandTotal = findViewById(R.id.txtGrandTotal);
        rv = findViewById(R.id.rvCart);
        //txtTotal = findViewById(R.id.txtTotal);
        btnCheckout = findViewById(R.id.btnCheckout);
        btnClearCart = findViewById(R.id.btnClearCart); // initialize

        db = new DBHelper(this);
        list = new ArrayList<>();

        loadCart();

        CartAdapter adapter = new CartAdapter(this, list, () -> {
            txtTotal.setText("Total: ₹" + db.getCartTotal(userid));
        });


        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new CartAdapter(this, list, () -> {
            txtTotal.setText("Total: ₹" + db.getCartTotal(userid));
        }));

        rv.setAdapter(new CartAdapter(this, list, () -> {
            double newTotal = db.getCartTotal(userid);
            txtGrandTotal.setText("Grand Total: ₹" + newTotal);
        }));


        btnCheckout.setOnClickListener(v -> {
            Intent i = new Intent(this, PaymentActivity.class);
            i.putExtra("Userid", userid);
            i.putExtra("Total", db.getCartTotal(userid));
            startActivity(i);
        });



        btnClearCart.setOnClickListener(v -> {
            db.clearCartForUser(userid);
            list.clear();
            rv.getAdapter().notifyDataSetChanged();

            txtGrandTotal.setText("Grand Total: ₹0");

            Toast.makeText(this, "Cart cleared successfully", Toast.LENGTH_SHORT).show();
        });



    }



    private void loadCart() {
        Cursor c = db.getCartItems(userid);
        list.clear();
        total = 0;

        while (c.moveToNext()) {
            double price = c.getDouble(4);
            int qty = c.getInt(5);

            list.add(new CartModel(
                    c.getInt(0),
                    c.getString(3),
                    price,
                    qty,
                    c.getBlob(6)
            ));

            // ✅ overall total
            total += price * qty;
        }

        txtGrandTotal.setText("Grand Total: ₹" + total);
    }

}
