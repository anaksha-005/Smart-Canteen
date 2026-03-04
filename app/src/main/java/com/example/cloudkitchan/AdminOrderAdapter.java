package com.example.cloudkitchan;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CursorAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class AdminOrderAdapter extends CursorAdapter {

    DBHelper db;

    public AdminOrderAdapter(Context context, Cursor c, DBHelper db) {
        super(context, c, 0);
        this.db = db;
    }

    @Override
    public View newView(Context context, Cursor cursor, ViewGroup parent) {
        return LayoutInflater.from(context)
                .inflate(R.layout.order_row_admin, parent, false);
    }

    @Override
    public void bindView(View view, Context context, Cursor cursor) {

        TextView txtOrderId = view.findViewById(R.id.txtOrderId);
        TextView txtUserId = view.findViewById(R.id.txtUserId);
        TextView txtTotal = view.findViewById(R.id.txtGrandTotal);
        TextView txtDate = view.findViewById(R.id.txtOrderDate);
        TextView txtTime = view.findViewById(R.id.txttime);
        TextView txtStatus = view.findViewById(R.id.txtsta);
        Spinner spinner = view.findViewById(R.id.spinner1);
        Button btnUpdate = view.findViewById(R.id.Upbutton);

        long orderId = cursor.getLong(cursor.getColumnIndexOrThrow("order_id"));

        txtOrderId.setText(String.valueOf(orderId));
        txtUserId.setText(cursor.getString(cursor.getColumnIndexOrThrow("userid")));
        txtTotal.setText("₹ " + cursor.getDouble(cursor.getColumnIndexOrThrow("grand_total")));
        txtDate.setText(cursor.getString(cursor.getColumnIndexOrThrow("order_date")));
        txtTime.setText(cursor.getString(cursor.getColumnIndexOrThrow("Ftime")));
        txtStatus.setText(cursor.getString(cursor.getColumnIndexOrThrow("Status")));

        btnUpdate.setOnClickListener(v -> {
            String selectedStatus = spinner.getSelectedItem().toString();

            boolean ok = db.updateOrderStatus(orderId, selectedStatus);

            if (ok) {
                Toast.makeText(context, "Status Updated", Toast.LENGTH_SHORT).show();
                changeCursor(db.getAllOrdersAdmin());
            } else {
                Toast.makeText(context, "Update Failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
