package com.example.individualassignment;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Spinner spMonth;

    EditText etUnit;

    SeekBar seekRebate;

    TextView tvRebateValue;
    TextView tvTotal;
    TextView tvFinal;

    Button btnCalculate;
    Button btnViewBills;
    Button btnAbout;

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spMonth = findViewById(R.id.spMonth);

        etUnit = findViewById(R.id.etUnit);

        seekRebate = findViewById(R.id.seekRebate);
        tvRebateValue = findViewById(R.id.tvRebateValue);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnViewBills = findViewById(R.id.btnViewBills);
        btnAbout = findViewById(R.id.btnAbout);

        tvTotal = findViewById(R.id.tvTotal);
        tvFinal = findViewById(R.id.tvFinal);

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

        ArrayAdapter<String> monthAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        months
                );

        monthAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spMonth.setAdapter(monthAdapter);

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

        btnCalculate.setOnClickListener(v -> {

            if (etUnit.getText().toString().trim().isEmpty()) {

                Toast.makeText(
                        MainActivity.this,
                        "Please enter electricity usage",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int unit =
                    Integer.parseInt(
                            etUnit.getText().toString());

            if (unit < 1 || unit > 1000) {

                Toast.makeText(
                        MainActivity.this,
                        "Electricity usage must be between 1 and 1000 kWh",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            double rebate =
                    seekRebate.getProgress();

            String month =
                    spMonth.getSelectedItem().toString();

            double totalCharges =
                    calculateBill(unit);

            double finalCost =
                    totalCharges -
                            (totalCharges * rebate / 100);

            tvTotal.setText(
                    "RM " +
                            String.format(
                                    "%.2f",
                                    totalCharges));

            tvFinal.setText(
                    "RM " +
                            String.format(
                                    "%.2f",
                                    finalCost));

            dbHelper.insertBill(
                    month,
                    unit,
                    rebate,
                    totalCharges,
                    finalCost
            );

            Toast.makeText(
                    MainActivity.this,
                    "Bill Saved Successfully",
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnViewBills.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            BillListActivity.class
                    );

            startActivity(intent);
        });

        btnAbout.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            AboutActivity.class
                    );

            startActivity(intent);
        });
    }

    private double calculateBill(int unit) {

        double total = 0;

        if (unit <= 200) {

            total =
                    unit * 0.218;

        } else if (unit <= 300) {

            total =
                    (200 * 0.218)
                            +
                            ((unit - 200) * 0.334);

        } else if (unit <= 600) {

            total =
                    (200 * 0.218)
                            +
                            (100 * 0.334)
                            +
                            ((unit - 300) * 0.516);

        } else {

            total =
                    (200 * 0.218)
                            +
                            (100 * 0.334)
                            +
                            (300 * 0.516)
                            +
                            ((unit - 600) * 0.546);
        }

        return total;
    }


}
