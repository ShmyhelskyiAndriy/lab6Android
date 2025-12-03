package com.ldubgd.list;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import java.util.ArrayList;

public class ProductAdapter extends ArrayAdapter<Product> {

    private final LayoutInflater inflater;
    private final int layout;
    private final ArrayList<Product> list;

    public ProductAdapter(Context context, int resource, ArrayList<Product> list) {
        super(context, resource, list);
        this.inflater = LayoutInflater.from(context);
        this.layout = resource;
        this.list = list;
    }

    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(layout, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else holder = (ViewHolder) convertView.getTag();

        Product product = list.get(position);

        holder.nameView.setText(product.getName());
        holder.countView.setText(product.getCount() + " " + product.getUnit());

        holder.addButton.setOnClickListener(v -> {
            product.setCount(product.getCount() + 1);
            holder.countView.setText(product.getCount() + " " + product.getUnit());
        });

        holder.removeButton.setOnClickListener(v -> {
            product.setCount(product.getCount() - 1);
            holder.countView.setText(product.getCount() + " " + product.getUnit());
        });

        return convertView;
    }

    private static class ViewHolder {
        final TextView nameView, countView;
        final Button addButton, removeButton;

        public ViewHolder(View v) {
            nameView = v.findViewById(R.id.nameView);
            countView = v.findViewById(R.id.countView);
            addButton = v.findViewById(R.id.addButton);
            removeButton = v.findViewById(R.id.removeButton);
        }
    }
}
