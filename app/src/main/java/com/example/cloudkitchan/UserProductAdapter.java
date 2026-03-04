package com.example.cloudkitchan;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class UserProductAdapter extends RecyclerView.Adapter<UserProductAdapter.ViewHolder> {
    String userId;
    Context context;
    ArrayList<ProductModel> list;

    public UserProductAdapter(Context context, ArrayList<ProductModel> list, String userId) {
        this.context = context;
        this.list = list;
        this.userId = userId;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.user_product_item, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int pos) {

        ProductModel m = list.get(pos);

        holder.name.setText(m.name);
        holder.amazon.setText("Price: ₹" + m.price);
        holder.cate.setText(m.cate);

        if (m.image != null) {
            holder.image.setImageBitmap(
                    BitmapFactory.decodeByteArray(m.image, 0, m.image.length)
            );
        }

        // 🔢 Quantity logic
        holder.qty = 1;
        holder.txtQty.setText("1");

        holder.btnPlus.setOnClickListener(v -> {
            holder.qty++;
            holder.txtQty.setText(String.valueOf(holder.qty));
        });

        holder.btnMinus.setOnClickListener(v -> {
            if (holder.qty > 1) {
                holder.qty--;
                holder.txtQty.setText(String.valueOf(holder.qty));
            }
        });

        // 🛒 Add to cart
        holder.btnAddCart.setOnClickListener(v -> {
            DBHelper db = new DBHelper(context);
            db.addToCart(userId, m, holder.qty);
            Toast.makeText(context, "Added to Cart", Toast.LENGTH_SHORT).show();
        });

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    // 🔽 VIEW HOLDER
    class ViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        TextView name, amazon, cate, txtQty;
        Button btnPlus, btnMinus, btnAddCart;
        int qty = 1;

        public ViewHolder(View item) {
            super(item);

            image = item.findViewById(R.id.itemImage);
            name = item.findViewById(R.id.itemName);
            amazon = item.findViewById(R.id.itemAmazon);
            cate = item.findViewById(R.id.categ);

            // 🔽 NEW VIEWS
            btnPlus = item.findViewById(R.id.btnPlus);
            btnMinus = item.findViewById(R.id.btnMinus);
            btnAddCart = item.findViewById(R.id.btnAddCart);
            txtQty = item.findViewById(R.id.txtQty);
        }
    }
}
