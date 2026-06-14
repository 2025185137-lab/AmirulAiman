package com.example.individualassignment;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "ElectricityDB";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE bills (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "month TEXT," +
                        "unit INTEGER," +
                        "rebate REAL," +
                        "total REAL," +
                        "final REAL)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion,
                          int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS bills");
        onCreate(db);
    }

    // INSERT BILL
    public void insertBill(String month,
                           int unit,
                           double rebate,
                           double total,
                           double finalCost) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues cv =
                new ContentValues();

        cv.put("month", month);
        cv.put("unit", unit);
        cv.put("rebate", rebate);
        cv.put("total", total);
        cv.put("final", finalCost);

        db.insert(
                "bills",
                null,
                cv
        );
    }

    // GET ALL BILLS
    public Cursor getAllBills() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM bills ORDER BY id DESC",
                null
        );
    }

    // GET BILL BY ID
    public Cursor getBillById(int id) {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM bills WHERE id=?",
                new String[]{
                        String.valueOf(id)
                }
        );
    }

    // UPDATE BILL
    public void updateBill(int id,
                           String month,
                           int unit,
                           double rebate,
                           double total,
                           double finalCost) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        ContentValues cv =
                new ContentValues();

        cv.put("month", month);
        cv.put("unit", unit);
        cv.put("rebate", rebate);
        cv.put("total", total);
        cv.put("final", finalCost);

        db.update(
                "bills",
                cv,
                "id=?",
                new String[]{
                        String.valueOf(id)
                }
        );
    }

    // DELETE ONE BILL
    public void deleteBill(int id) {

        SQLiteDatabase db =
                this.getWritableDatabase();

        db.delete(
                "bills",
                "id=?",
                new String[]{
                        String.valueOf(id)
                }
        );
    }

    // DELETE ALL BILLS
    public void deleteAllBills() {

        SQLiteDatabase db =
                this.getWritableDatabase();

        db.delete(
                "bills",
                null,
                null
        );
    }
}