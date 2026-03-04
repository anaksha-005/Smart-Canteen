package com.example.cloudkitchan;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.VH> {

    Context context;
    ArrayList<CartModel> list;
    DBHelper db;
    OnCartChangeListener listener;


    // 🔔 callback interface
    public interface OnCartChangeListener {
        void onCartChanged();


    }

    public CartAdapter(Context c, ArrayList<CartModel> l, OnCartChangeListener listener) {
        context = c;
        list = l;
        this.listener = listener;
        db = new DBHelper(c);
    }

    @Override
    public VH onCreateViewHolder(ViewGroup p, int v) {
        View itemView = LayoutInflater.from(context)
                .inflate(R.layout.cart_item, p, false); // Must be cart_item.xml

        return new VH(itemView);
    }


    @Override
    public void onBindViewHolder(VH h, int i) {
        CartModel m = list.get(i);

        h.name.setText(m.name);
        h.price.setText("₹" + m.price);
        h.qty.setText("Qty: " + m.qty);

        // ✅ qty * price
        double itemTotal = m.price * m.qty;
        h.totamt.setText("Total: ₹" + itemTotal);

        if (m.image != null) {
            h.img.setImageBitmap(
                    BitmapFactory.decodeByteArray(m.image, 0, m.image.length)
            );
        }

        // ❌ Remove single item
        h.btnRemove.setOnClickListener(v -> {
            db.deleteCartItem(m.id);
            list.remove(h.getAdapterPosition());
            notifyItemRemoved(h.getAdapterPosition());

            if (listener != null)
                listener.onCartChanged();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class VH extends RecyclerView.ViewHolder {
        ImageView img;
        TextView name, price, qty;
        Button btnRemove;
        TextView totamt;

        VH(View v) {
            super(v);
            img = v.findViewById(R.id.img);
            name = v.findViewById(R.id.name);
            price = v.findViewById(R.id.price);
            qty = v.findViewById(R.id.qty);
            btnRemove = v.findViewById(R.id.btnRemove);
            totamt = v.findViewById(R.id.totamt);

        }
    }
}
