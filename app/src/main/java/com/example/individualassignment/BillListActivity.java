package com.example.individualassignment;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class BillListActivity extends AppCompatActivity {

    ListView listViewBills;
    Button btnDeleteAll;

    DBHelper dbHelper;

    ArrayList<Bill> billList;
    BillAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bill_list);

        listViewBills = findViewById(R.id.listViewBills);
        btnDeleteAll = findViewById(R.id.btnDeleteAll);

        dbHelper = new DBHelper(this);

        loadBills();

        // Click item to open detail page
        listViewBills.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Bill selectedBill =
                            billList.get(position);

                    Intent intent =
                            new Intent(
                                    BillListActivity.this,
                                    BillDetailActivity.class
                            );

                    intent.putExtra(
                            "bill_id",
                            selectedBill.getId());

                    startActivity(intent);
                });

        // Delete all bills
        btnDeleteAll.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Delete Bills")
                    .setMessage("Are you sure you want to delete all saved bills?")
                    .setPositiveButton("Yes",
                            (dialog, which) -> {

                                dbHelper.deleteAllBills();

                                loadBills();

                                Toast.makeText(
                                        BillListActivity.this,
                                        "All Bills Deleted",
                                        Toast.LENGTH_SHORT
                                ).show();
                            })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    private void loadBills() {

        billList = new ArrayList<>();

        Cursor cursor =
                dbHelper.getAllBills();

        while (cursor.moveToNext()) {

            int id =
                    cursor.getInt(0);

            String month =
                    cursor.getString(1);

            int unit =
                    cursor.getInt(2);

            double rebate =
                    cursor.getDouble(3);

            double total =
                    cursor.getDouble(4);

            double finalCost =
                    cursor.getDouble(5);

            billList.add(
                    new Bill(
                            id,
                            month,
                            unit,
                            rebate,
                            total,
                            finalCost
                    ));
        }

        cursor.close();

        adapter =
                new BillAdapter(
                        BillListActivity.this,
                        billList
                );

        listViewBills.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBills();
    }
}