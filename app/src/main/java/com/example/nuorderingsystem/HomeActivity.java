
package com.example.nuorderingsystem;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

import java.util.Locale;

public class HomeActivity extends Activity {

    TextView greeting, cartPreview, cartTotal;
    Button orderButton;

    String[] productNames = {
            "Pink Lights",
            "Hello Kitty",
            "Chrome Hearts",
            "Vivienne Westwood"
    };

    double[] prices = {
            299.00, 289.00, 509.00, 529.00
    };

    int[] quantities = {0, 0, 0, 0};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        greeting = findViewById(R.id.greeting);
        cartPreview = findViewById(R.id.cartPreview);
        cartTotal = findViewById(R.id.cartTotal);
        orderButton = findViewById(R.id.orderButton);

        String username = getIntent().getStringExtra("username");

        if (username != null && !username.isEmpty()) {
            greeting.setText("Hello, " + username + "!");
        } else {
            greeting.setText("Hello!");
        }

        Button pink = findViewById(R.id.btnPinklights);
        Button hellokitty = findViewById(R.id.btnhk);
        Button chrome = findViewById(R.id.btnchromehrts);
        Button vivienne = findViewById(R.id.btnvivienne);

        pink.setOnClickListener(v -> addToCart(0));
        hellokitty.setOnClickListener(v -> addToCart(1));
        chrome.setOnClickListener(v -> addToCart(2));
        vivienne.setOnClickListener(v -> addToCart(3));


        orderButton.setOnClickListener(v -> {

            int itemCount = 0;

            for (int quantity : quantities) {
                itemCount += quantity;
            }

            if (itemCount == 0) {

                new android.app.AlertDialog.Builder(HomeActivity.this)
                        .setTitle("Empty Cart!")
                        .setMessage("You haven't added any products yet. Please add at least one lighter before viewing your order.")
                        .setPositiveButton("OK", (dialog, which) -> {
                            dialog.dismiss();
                        })
                        .show();

            } else {

                Intent intent = new Intent(
                        HomeActivity.this,
                        MyOrderActivity.class
                );

                intent.putExtra("quantities", quantities);

                startActivity(intent);
            }
        });

    }

    private void addToCart(int index) {

        quantities[index]++;

        updateCart();
    }

    private void updateCart() {

        StringBuilder preview = new StringBuilder();
        double total = 0;

        for (int i = 0; i < productNames.length; i++) {

            if (quantities[i] > 0) {

                preview.append("• ")
                        .append(productNames[i])
                        .append(" x ")
                        .append(quantities[i])
                        .append("\n");

                total += prices[i] * quantities[i];
            }
        }

        if (preview.length() == 0) {
            cartPreview.setText("No items added yet.");
        } else {
            cartPreview.setText(preview.toString());
        }

        cartTotal.setText(
                String.format(
                        Locale.US,
                        "Total: ₱%.2f",
                        total
                )
        );
    }
}
