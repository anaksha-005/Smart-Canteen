package com.example.cloudkitchan;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class UserProductListActivity extends AppCompatActivity {

    EditText etSearch;
    RecyclerView rv;
    DBHelper db;
    ArrayList<ProductModel> list;
    UserProductAdapter adapter;
    String categ;
    String Userid;
    int qty = 1;
    Button btnPlus, btnMinus, btnAddCart;
    TextView txtQty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.user_products);

        Intent ii = getIntent();
        Userid = ii.getStringExtra("Userid");

       // categ = getIntent().getStringExtra("categ");
        etSearch = findViewById(R.id.etSearch);
        rv = findViewById(R.id.recyclerUser);

        db = new DBHelper(this);
        list = new ArrayList<>();

        loadProducts();

        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new UserProductAdapter(this, list, Userid);
        rv.setAdapter(adapter);


        // 🔍 Search filtering
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable input) {
                filter(input.toString());
            }
        });
    }



    private void loadProducts() {

        list.clear();
        Cursor c = db.getProductsByCategory(categ);

        while (c.moveToNext()) {
            list.add(new ProductModel(
                    c.getInt(0),
                    c.getString(1),
                    c.getDouble(2),
                    c.getBlob(3),
                    c.getString(4)
            ));
        }
    }


    private void filter(String text) {
        ArrayList<ProductModel> filtered = new ArrayList<>();

        for (ProductModel m : list) {
            if (m.name.toLowerCase().contains(text.toLowerCase())) {
                filtered.add(m);
            }
        }

        adapter = new UserProductAdapter(this, filtered, Userid);
        rv.setAdapter(adapter);
    }

}
