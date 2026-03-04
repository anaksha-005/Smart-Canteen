package com.example.cloudkitchan;


import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.*;

import java.io.ByteArrayOutputStream;

public class EditProductActivity extends AppCompatActivity {

    EditText etName, etPrice;
    ImageView imgProduct;
    Button btnSelectImage, btnUpdate;
    Spinner sp1;
    DBHelper db;
    Bitmap selectedBitmap;
    int productId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_product);

        db = new DBHelper(this);

        productId = getIntent().getIntExtra("id", -1);

        etName = findViewById(R.id.etName);

        etPrice = findViewById(R.id.etPrice);




        imgProduct = findViewById(R.id.imgProduct);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        btnUpdate = findViewById(R.id.btnSave);

        btnUpdate.setText("Update Item");

        loadProduct();

        btnSelectImage.setOnClickListener(v -> openGallery());
        btnUpdate.setOnClickListener(v -> updateData());

    }

    private void loadProduct() {
        Cursor c = db.getReadableDatabase().rawQuery(
                "SELECT * FROM items WHERE id=" + productId, null);

        if (c.moveToFirst()) {
            etName.setText(c.getString(1));

            etPrice.setText(c.getString(2));



            byte[] img = c.getBlob(3);
            Bitmap bitmap = BitmapFactory.decodeByteArray(img, 0, img.length);
            imgProduct.setImageBitmap(bitmap);
            selectedBitmap = bitmap;





        }
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, 100);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 100 && resultCode == RESULT_OK) {
            Uri uri = data.getData();
            try {
                selectedBitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), uri);
                imgProduct.setImageBitmap(selectedBitmap);
            } catch (Exception e) { }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    private byte[] getImageBytes() {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        selectedBitmap.compress(Bitmap.CompressFormat.JPEG, 80, stream);
        return stream.toByteArray();
    }

    private void updateData() {
        String name = etName.getText().toString();

        double price = Double.parseDouble(etPrice.getText().toString());



        boolean updated = db.updateProduct(productId, name, price, getImageBytes());

        if (updated) {
            Toast.makeText(this, "Updated Successfully", Toast.LENGTH_LONG).show();
            Intent i = new Intent(this, ProductListActivity.class);
            startActivity(i);
            //finish();
        } else {
            Toast.makeText(this, "Update Failed", Toast.LENGTH_LONG).show();
        }
    }

}