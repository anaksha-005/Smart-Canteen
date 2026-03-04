package com.example.cloudkitchan;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.database.Cursor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;


import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductListActivity extends AppCompatActivity {


    RecyclerView rvProducts;
    EditText etSearch;

    DBHelper db;
    ArrayList<Product> list;
    ProductAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_list);

        rvProducts = findViewById(R.id.rvProducts);
        etSearch = findViewById(R.id.etSearch);

        db = new DBHelper(this);
        list = new ArrayList<>();

        loadData();

        adapter = new ProductAdapter(this, list);
        rvProducts.setLayoutManager(new LinearLayoutManager(this));
        rvProducts.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            public void afterTextChanged(Editable s) {}
        });

    }

    private void loadData() {
        Cursor c = db.getAllProducts();
        list.clear();

        while (c.moveToNext()) {
            list.add(new Product(
                    c.getInt(0),
                    c.getString(1),

                    c.getDouble(2),


                    c.getBlob(3),
                    c.getString(4)
            ));
        }
    }

    private void filter(String text) {
        ArrayList<Product> filtered = new ArrayList<>();

        for (Product p : list) {
            if (p.name.toLowerCase().contains(text.toLowerCase())) {
                filtered.add(p);
            }
        }

        adapter = new ProductAdapter(this, filtered);
        rvProducts.setAdapter(adapter);
    }
}