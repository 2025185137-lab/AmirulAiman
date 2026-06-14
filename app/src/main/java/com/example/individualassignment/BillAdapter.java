package com.example.individualassignment;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class BillAdapter extends ArrayAdapter<Bill> {

    Context context;

    public BillAdapter(Context context,
                       ArrayList<Bill> billList) {

        super(context, 0, billList);
        this.context = context;
    }

    @Override
    public View getView(int position,
                        View convertView,
                        ViewGroup parent) {

        if(convertView == null){

            convertView =
                    LayoutInflater.from(context)
                            .inflate(
                                    R.layout.row,
                                    parent,
                                    false
                            );
        }

        Bill bill = getItem(position);

        TextView txtMonth =
                convertView.findViewById(
                        R.id.txtMonth);

        TextView txtFinalCost =
                convertView.findViewById(
                        R.id.txtFinalCost);

        txtMonth.setText(
                bill.getMonth() +
                        " (ID: " +
                        bill.getId() +
                        ")");

        txtFinalCost.setText(
                "RM " +
                        String.format(
                                "%.2f",
                                bill.getFinalCost()));

        return convertView;
    }
}