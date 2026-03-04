package com.example.cloudkitchan;


import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;
import android.widget.Button;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "cloudkitchen";
    public static final int DB_VERSION = 1;
    public static final String TABLE_NAME = "items";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE userreg (" +
                        "Fullname TEXT, " +
                        "Userid TEXT, " +
                        "Email TEXT, " +
                        "Mob TEXT, " +
                        "Addr TEXT, " +
                        "Pwd TEXT)"
        );

        db.execSQL("CREATE TABLE " + TABLE_NAME + "(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "price REAL, " +
                "image BLOB, " +
                "cate TEXT)");

        db.execSQL("CREATE TABLE cart (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "userid TEXT," +
                "product_id INTEGER," +
                "name TEXT," +
                "price REAL," +
                "qty INTEGER," +
                "image BLOB)");


        db.execSQL("CREATE TABLE orders (" +
                "order_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "userid TEXT," +
                "grand_total REAL," +
                "Ftime TEXT," +
                "Status TEXT," +
                "order_date TEXT)");


        db.execSQL("CREATE TABLE OrderItems (" +
                "item_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "order_id INTEGER," +
                "item_name TEXT," +
                "qty INTEGER," +
                "price REAL," +
                "total REAL)");


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public boolean insertProduct(String name, double price, byte[] image, String cate) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("name", name);
        cv.put("price", price);
        cv.put("image", image);
        cv.put("cate", cate);

        long result = db.insert(TABLE_NAME, null, cv);
        return result != -1;
    }

    public Cursor getAllProducts() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    public Cursor getProductsByCategory(String cate) {
        SQLiteDatabase db = this.getReadableDatabase();

        // If category is null, return all products
        if (cate == null || cate.isEmpty()) {
            return db.rawQuery("SELECT * FROM items", null);
        } else {
            return db.rawQuery("SELECT * FROM items WHERE cate = ?", new String[]{cate});
        }
    }



    public boolean updateProduct(int id, String name, double price, byte[] image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("name", name);
        cv.put("price", price);
        cv.put("image", image);


        int result = db.update(TABLE_NAME, cv, "id=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    public void addToCart(String userId, ProductModel p, int qty) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("product_id", p.id);
        cv.put("userid", userId);   // ✅ STRING USERID
        cv.put("name", p.name);
        cv.put("price", p.price);
        cv.put("qty", qty);
        cv.put("image", p.image);

        db.insert("cart", null, cv);
    }




    public boolean deleteProduct(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_NAME, "id=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    public Cursor getCartItems(String userid) {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery(
                "SELECT * FROM cart WHERE userid=?",
                new String[]{userid}
        );
    }

    public void deleteCartItem(int cartId) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("cart", "id=?", new String[]{String.valueOf(cartId)});
    }



    // Delete all cart items for a specific user
    public void clearCartForUser(String userid) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("Cart", "userid = ?", new String[]{userid});
    }


    public int getCartTotal(String userid) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT SUM(price * qty) FROM cart WHERE userid=?",
                new String[]{userid}
        );

        int total = 0;
        if (c.moveToFirst() && !c.isNull(0))
            total = c.getInt(0);

        c.close();
        return total;
    }

    public void placeOrder(String userid, int total, String payment) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("userid", userid);
        cv.put("total", total);
        cv.put("payment", payment);
        cv.put("date", System.currentTimeMillis());
        db.insert("orders", null, cv);
    }

    public long createOrder(String userid, double grandTotal, String otime, String Status) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("userid", userid);
        cv.put("grand_total", grandTotal);
        cv.put("Ftime", otime);
        cv.put("Status", Status);
        cv.put("order_date", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));

        return db.insert("Orders", null, cv);
    }

    public void insertOrderItem(long orderId, String name, int qty, double price) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("order_id", orderId);
        cv.put("item_name", name);
        cv.put("qty", qty);
        cv.put("price", price);
        cv.put("total", qty * price);

        db.insert("OrderItems", null, cv);
    }


    public Cursor getOrdersByUser(String userid) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT order_id AS _id, order_id, userid, grand_total, order_date, Ftime, Status " +
                        "FROM orders WHERE userid=? ORDER BY order_id DESC",
                new String[]{userid}
        );
    }

    public Cursor getOrderItems(long orderId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT item_id AS _id, item_name, qty, price, total " +
                        "FROM OrderItems WHERE order_id=?",
                new String[]{String.valueOf(orderId)}
        );
    }

    public Cursor getAllOrdersAdmin() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT order_id AS _id, order_id, userid, grand_total, order_date, Ftime, Status " +
                        "FROM orders ORDER BY order_id DESC",
                null
        );
    }
    public Cursor getUserDetails(String userid) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery(
                "SELECT Fullname, Email, Mob, Addr FROM userreg WHERE Userid=?",
                new String[]{userid}
        );
    }

    public boolean updateOrderStatus(long orderId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("Status", status);

        int result = db.update(
                "orders",
                cv,
                "order_id=?",
                new String[]{String.valueOf(orderId)}
        );
        return result > 0;
    }


    public boolean insertAdmin(String canteen, String owner, String email, String mobile) {

        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM admin_table WHERE canteen_name=?",
                new String[]{canteen});

        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();

        if (count >= 2) {
            return false;   // ❌ 3rd admin not allowed
        }

        ContentValues cv = new ContentValues();
        cv.put("canteen_name", canteen);
        cv.put("owner_name", owner);
        cv.put("email", email);
        cv.put("mobile", mobile);

        long result = db.insert("admin_table", null, cv);

        return result != -1;
    }
    public boolean checkAdmin(String canteen, String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM admin_table WHERE canteen_name=? AND email=?",
                new String[]{canteen, email});

        boolean exists = cursor.getCount() > 0;
        cursor.close();

        return exists;
    }

}

