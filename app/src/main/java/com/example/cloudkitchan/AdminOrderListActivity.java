package com.example.cloudkitchan;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdminOrderListActivity extends AppCompatActivity {

    ListView listView;
    DBHelper db;
    Cursor cursor;
    OrderCursorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_order_list);

        listView = findViewById(R.id.listOrders);
        db = new DBHelper(this);

        loadOrders();


    }

    private void loadOrders() {
        cursor = db.getAllOrdersAdmin();
        adapter = new OrderCursorAdapter(cursor);
        listView.setAdapter(adapter);
    }

    // ===================== CURSOR ADAPTER =====================
    class OrderCursorAdapter extends SimpleCursorAdapter {

        public OrderCursorAdapter(Cursor c) {
            super(
                    AdminOrderListActivity.this,
                    R.layout.order_row_admin,
                    c,
                    new String[]{
                            "order_id",
                            "userid",
                            "grand_total",
                            "order_date",
                            "Ftime",
                            "Status"
                    },
                    new int[]{
                            R.id.txtOrderId,
                            R.id.txtUserId,
                            R.id.txtGrandTotal,
                            R.id.txtOrderDate,
                            R.id.txttime,
                            R.id.txtsta
                    },
                    0
            );
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {

            View view = convertView;
            if (view == null) {
                view = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.order_row_admin, parent, false);
            }

            Cursor c = getCursor();
            c.moveToPosition(position);

            long orderId = c.getLong(c.getColumnIndexOrThrow("order_id"));
            String status = c.getString(c.getColumnIndexOrThrow("Status"));

            // Bind TextViews manually (safe)
            ((TextView) view.findViewById(R.id.txtOrderId)).setText(String.valueOf(orderId));
            ((TextView) view.findViewById(R.id.txtUserId))
                    .setText(c.getString(c.getColumnIndexOrThrow("userid")));
            ((TextView) view.findViewById(R.id.txtGrandTotal))
                    .setText("₹" + c.getDouble(c.getColumnIndexOrThrow("grand_total")));
            ((TextView) view.findViewById(R.id.txtOrderDate))
                    .setText(c.getString(c.getColumnIndexOrThrow("order_date")));
            ((TextView) view.findViewById(R.id.txttime))
                    .setText(c.getString(c.getColumnIndexOrThrow("Ftime")));
            ((TextView) view.findViewById(R.id.txtsta))
                    .setText(status);

            Spinner spinner = view.findViewById(R.id.spinner1);
            Button btnUpdate = view.findViewById(R.id.Upbutton);

            // Set spinner selection based on DB value
            if (status != null) {
                for (int i = 0; i < spinner.getCount(); i++) {
                    if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(status)) {
                        spinner.setSelection(i);
                        break;
                    }
                }
            }

            btnUpdate.setOnClickListener(v -> {
                String newStatus = spinner.getSelectedItem().toString();

                boolean updated = db.updateOrderStatus(orderId, newStatus);

                if (updated) {
                    Toast.makeText(
                            AdminOrderListActivity.this,
                            "Order status updated",
                            Toast.LENGTH_SHORT
                    ).show();

                    reload();
                } else {
                    Toast.makeText(
                            AdminOrderListActivity.this,
                            "Update failed",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });

            view.setOnClickListener(v -> {
                Intent i = new Intent(AdminOrderListActivity.this, AdminOrderDetailsActivity.class);
                i.putExtra("order_id", orderId);
                i.putExtra("userid", c.getString(c.getColumnIndexOrThrow("userid")));
                i.putExtra("total", c.getDouble(c.getColumnIndexOrThrow("grand_total")));
                startActivity(i);
            });


            return view;
        }
    }

    private void reload() {
        Cursor newCursor = db.getAllOrdersAdmin();
        adapter.changeCursor(newCursor);
        cursor = newCursor;
    }
}
