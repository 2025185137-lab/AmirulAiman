package com.example.individualassignment;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class EditBillActivity extends AppCompatActivity {

    Spinner spMonth;

    EditText etUnit;

    SeekBar seekRebate;

    TextView tvRebateValue;
    TextView tvTotal;
    TextView tvFinal;

    Button btnUpdate;

    DBHelper dbHelper;

    int billId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_bill);

        spMonth = findViewById(R.id.spMonth);

        etUnit = findViewById(R.id.etUnit);

        seekRebate = findViewById(R.id.seekRebate);
        tvRebateValue = findViewById(R.id.tvRebateValue);

        tvTotal = findViewById(R.id.tvTotal);
        tvFinal = findViewById(R.id.tvFinal);

        btnUpdate = findViewById(R.id.btnUpdate);

        dbHelper = new DBHelper(this);

        String[] months = {
                "January",
                "February",
                "March",
                "April",
                "May",
                "June",
                "July",
                "August",
                "September",
                "October",
                "November",
                "December"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        months
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spMonth.setAdapter(adapter);

        billId = getIntent().getIntExtra(
                "bill_id",
                -1
        );

        loadBill();

        seekRebate.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        tvRebateValue.setText(
                                progress + "%"
                        );
                    }

                    @Override
                    public void onStartTrackingTouch(
                            SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(
                            SeekBar seekBar) {
                    }
                });

        btnUpdate.setOnClickListener(v -> {

            if (etUnit.getText().toString().trim().isEmpty()) {

                Toast.makeText(
                        EditBillActivity.this,
                        "Please enter electricity usage",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int unit =
                    Integer.parseInt(
                            etUnit.getText().toString()
                    );

            double rebate =
                    seekRebate.getProgress();

            String month =
                    spMonth.getSelectedItem().toString();

            double total =
                    calculateBill(unit);

            double finalCost =
                    total -
                            (total * rebate / 100);

            dbHelper.updateBill(
                    billId,
                    month,
                    unit,
                    rebate,
                    total,
                    finalCost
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

            Toast.makeText(
                    EditBillActivity.this,
                    "Bill Updated Successfully",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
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

            int rebate =
                    (int) cursor.getDouble(3);

            double total =
                    cursor.getDouble(4);

            double finalCost =
                    cursor.getDouble(5);

            etUnit.setText(
                    String.valueOf(unit)
            );

            seekRebate.setProgress(
                    rebate
            );

            tvRebateValue.setText(
                    rebate + "%"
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

            String[] months = {
                    "January",
                    "February",
                    "March",
                    "April",
                    "May",
                    "June",
                    "July",
                    "August",
                    "September",
                    "October",
                    "November",
                    "December"
            };

            for (int i = 0; i < months.length; i++) {

                if (months[i].equals(month)) {

                    spMonth.setSelection(i);
                    break;
                }
            }
        }

        cursor.close();
    }

    private double calculateBill(int unit) {

        if (unit <= 200) {

            return unit * 0.218;

        } else if (unit <= 300) {

            return (200 * 0.218)
                    + ((unit - 200) * 0.334);

        } else if (unit <= 600) {

            return (200 * 0.218)
                    + (100 * 0.334)
                    + ((unit - 300) * 0.516);

        } else {

            return (200 * 0.218)
                    + (100 * 0.334)
                    + (300 * 0.516)
                    + ((unit - 600) * 0.546);
        }
    }

}
