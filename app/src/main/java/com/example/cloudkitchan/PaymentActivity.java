package com.example.cloudkitchan;

import android.app.TimePickerDialog;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class PaymentActivity extends AppCompatActivity {
    RadioGroup radioPay;
    Button btnPay;
    DBHelper db;
    String userid, ftime;
    int grandTotal;
    TextView txtUserId, txtGrandTotal;
    String selectedTime = "";
    String Status = "Order";
    Button btnTime;
    TextView t1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_payment);

        btnTime = findViewById(R.id.btnPickTime);
        t1 = findViewById(R.id.t1);
       // String ordertime  = t1.getText().toString();
        db = new DBHelper(this);
        txtUserId = findViewById(R.id.txtUserId);
        txtGrandTotal = findViewById(R.id.txtGrandTotal);
        btnPay = findViewById(R.id.btnPay);
        radioPay = findViewById(R.id.radioPay);

        userid = getIntent().getStringExtra("Userid");
        grandTotal = getIntent().getIntExtra("Total", 0);


        txtUserId.setText("User ID: " + userid);
        txtGrandTotal.setText("Grand Total: ₹" + grandTotal);
        btnTime.setOnClickListener(v -> pickTime());



        btnPay.setOnClickListener(v -> {

            if (radioPay.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this, "Select Payment Method", Toast.LENGTH_SHORT).show();
                return;
            }

            if (selectedTime.isEmpty()) {
                Toast.makeText(this, "Please select delivery time", Toast.LENGTH_SHORT).show();
                return;
            }

            // 1️⃣ Create order
            long orderId = db.createOrder(userid, grandTotal, selectedTime, Status);

            // 2️⃣ Insert order items
            Cursor c = db.getCartItems(userid);
            while (c.moveToNext()) {
                String name = c.getString(3);
                double price = c.getDouble(4);
                int qty = c.getInt(5);

                db.insertOrderItem(orderId, name, qty, price);
            }
            c.close();

            // 3️⃣ Clear cart
            db.clearCartForUser(userid);

            Toast.makeText(this, "Order Placed Successfully", Toast.LENGTH_LONG).show();
            Intent i = new Intent(this, category.class);
            i.putExtra("Userid", userid);
            startActivity(i);
        });




    }

    // ✅ 24-hour picker, AM/PM display
    private void pickTime() {
        Calendar now = Calendar.getInstance();

        new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {

                    // STORE (24h)
                    selectedTime = String.format(
                            Locale.getDefault(),
                            "%02d:%02d",
                            hourOfDay,
                            minute
                    );

                    // DISPLAY (AM/PM)
                    Calendar displayCal = Calendar.getInstance();
                    displayCal.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    displayCal.set(Calendar.MINUTE, minute);

                    SimpleDateFormat uiFormat =
                            new SimpleDateFormat("hh:mm a", Locale.getDefault());

                    btnTime.setText(uiFormat.format(displayCal.getTime()));
                },
                now.get(Calendar.HOUR_OF_DAY),
                now.get(Calendar.MINUTE),
                true   // ✅ MUST be TRUE
        ).show();
    }
}