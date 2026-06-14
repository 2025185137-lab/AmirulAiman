package com.example.individualassignment;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class BillDetailActivity extends AppCompatActivity {

    TextView tvMonth;
    TextView tvUnit;
    TextView tvRebate;
    TextView tvTotal;
    TextView tvFinal;

    Button btnEdit;
    Button btnDelete;

    DBHelper dbHelper;

    int billId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bill_detail);

        tvMonth = findViewById(R.id.tvMonth);
        tvUnit = findViewById(R.id.tvUnit);
        tvRebate = findViewById(R.id.tvRebate);
        tvTotal = findViewById(R.id.tvTotal);
        tvFinal = findViewById(R.id.tvFinal);

        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);

        dbHelper = new DBHelper(this);

        billId = getIntent().getIntExtra(
                "bill_id",
                -1
        );

        loadBill();

        btnEdit.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            BillDetailActivity.this,
                            EditBillActivity.class
                    );

            intent.putExtra(
                    "bill_id",
                    billId
            );

            startActivity(intent);
        });

        btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Delete Bill")
                    .setMessage(
                            "Are you sure you want to delete this bill?"
                    )
                    .setPositiveButton(
                            "Yes",
                            (dialog, which) -> {

                                dbHelper.deleteBill(
                                        billId
                                );

                                Toast.makeText(
                                        BillDetailActivity.this,
                                        "Bill Deleted Successfully",
                                        Toast.LENGTH_SHORT
                                ).show();

                                finish();
                            })
                    .setNegativeButton(
                            "No",
                            null
                    )
                    .show();
        });
    }

    private void loadBill() {

        Cursor cursor =
                dbHelper.getBillById(
                        billId
                );

        if (cursor.moveToFirst()) {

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

            tvMonth.setText(
                    "Month : " +
                            month
            );

            tvUnit.setText(
                    "Unit Used : " +
                            unit +
                            " kWh"
            );

            tvRebate.setText(
                    "Rebate : " +
                            rebate +
                            "%"
            );

            tvTotal.setText(
                    "RM " +
                            String.format(
                                    "%.2f",
                                    total
                            )
            );

            tvFinal.setText(
                    "RM " +
                            String.format(
                                    "%.2f",
                                    finalCost
                            )
            );
        }

        cursor.close();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBill();
    }
}