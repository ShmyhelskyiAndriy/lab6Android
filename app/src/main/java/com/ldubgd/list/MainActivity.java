package com.ldubgd.list;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.view.WindowManager;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Product> products = new ArrayList<>();
    ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Button addButton = findViewById(R.id.addButton);
        ListView productList = findViewById(R.id.productList);
        Button clearButton = findViewById(R.id.clearButton);

        adapter = new ProductAdapter(this, R.layout.list_item, products);
        productList.setAdapter(adapter);

        clearButton.setOnClickListener(v -> {
            products.clear();
            adapter.notifyDataSetChanged();
        });

        addButton.setOnClickListener(v -> askForProduct());

    }

    private void askForProduct() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(MainActivity.this);
        dialog.setTitle("Додати товар");

        LinearLayout layout = new LinearLayout(MainActivity.this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 10);

        final EditText nameInput = new EditText(MainActivity.this);
        nameInput.setHint("Name");
        nameInput.setInputType(android.text.InputType.TYPE_CLASS_TEXT);
        layout.addView(nameInput);

        final EditText unitInput = new EditText(MainActivity.this);
        unitInput.setHint("units");
        unitInput.setInputType(android.text.InputType.TYPE_CLASS_TEXT);
        layout.addView(unitInput);

        dialog.setView(layout);

        dialog.setPositiveButton("OK", (d, w) -> {
            String name = nameInput.getText().toString().trim();
            String unit = unitInput.getText().toString().trim();

            if (!name.isEmpty() && !unit.isEmpty()) {
                products.add(new Product(name, unit));
                adapter.notifyDataSetChanged();
            }
        });

        AlertDialog alert = dialog.create();
        alert.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        alert.show();
    }
}

