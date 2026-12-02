
package com.example.nuorderingsystem;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Locale;

public class MyOrderActivity extends Activity {

    LinearLayout orderContainer;
    TextView totalBill;
    Button checkoutButton;

    String[] productNames = {
            "Pink Lights",
            "Hello Kitty",
            "Chrome Hearts",
            "Vivienne Westwood"
    };

    String[] productEmoji = {
            "🩷", "🎀", "🖤", "💗"
    };

    double[] prices = {
            299.00, 289.00, 509.00, 529.00
    };

    int[] quantities;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        orderContainer = findViewById(R.id.orderContainer);
        totalBill = findViewById(R.id.totalBill);
        checkoutButton = findViewById(R.id.checkoutButton);

        quantities = getIntent().getIntArrayExtra("quantities");

        if (quantities == null || quantities.length != productNames.length) {
            quantities = new int[]{0, 0, 0, 0};
        }

        displayOrders();


        checkoutButton.setOnClickListener(view -> {

            if (calculateTotal() == 0) {

                new AlertDialog.Builder(MyOrderActivity.this)
                        .setTitle("Empty Cart!")
                        .setMessage("You haven't added any products to your cart. Please add at least one item before checking out.")
                        .setPositiveButton("OK", (dialog, which) -> {
                            dialog.dismiss();
                        })
                        .setCancelable(false)
                        .show();

            } else {

                new AlertDialog.Builder(MyOrderActivity.this)
                        .setTitle("Order Completed!")
                        .setMessage("Thank you for your purchase!\n\nLog out?")
                        .setPositiveButton("Yes", (dialog, which) -> {

                            Intent intent = new Intent(
                                    MyOrderActivity.this,
                                    MainActivity.class
                            );

                            intent.setFlags(
                                    Intent.FLAG_ACTIVITY_NEW_TASK |
                                            Intent.FLAG_ACTIVITY_CLEAR_TASK
                            );

                            startActivity(intent);
                            finish();

                        })
                        .setNegativeButton("No", (dialog, which) -> {
                            finish();
                        })
                        .setCancelable(false)
                        .show();
            }
        });

    }

    private double calculateTotal() {

        double total = 0;

        for (int i = 0; i < productNames.length; i++) {
            total += prices[i] * quantities[i];
        }

        return total;
    }

    private void displayOrders() {

        orderContainer.removeAllViews();

        for (int i = 0; i < productNames.length; i++) {

            if (quantities[i] <= 0) {
                continue;
            }

            final int index = i;

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.HORIZONTAL);
            card.setPadding(15, 15, 15, 15);
            card.setBackgroundColor(0xFFFFFFFF);

            LinearLayout.LayoutParams cardParams =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            cardParams.setMargins(0, 0, 0, 15);
            card.setLayoutParams(cardParams);

            TextView product = new TextView(this);

            product.setText(
                    productEmoji[i] + "\n" +
                            productNames[i] + "\n" +
                            String.format(Locale.US, "₱%.2f", prices[i])
            );

            product.setTextSize(16);
            product.setTypeface(
                    androidx.core.content.res.ResourcesCompat.getFont(
                            this, R.font.bahiana
                    )
            );
            product.setTextColor(0xFF222222);
            product.setPadding(10, 10, 10, 10);

            LinearLayout controls = new LinearLayout(this);
            controls.setOrientation(LinearLayout.VERTICAL);

            Button minus = new Button(this);
            minus.setText("-");

            TextView quantity = new TextView(this);
            quantity.setText(String.valueOf(quantities[i]));
            quantity.setTextSize(16);
            quantity.setTextColor(0xFF222222);
            quantity.setPadding(10, 10, 10, 10);

            Button plus = new Button(this);
            plus.setText("+");

            Button delete = new Button(this);
            delete.setText("DELETE");

            controls.addView(minus);
            controls.addView(quantity);
            controls.addView(plus);
            controls.addView(delete);

            card.addView(product);
            card.addView(controls);

            orderContainer.addView(card);

            minus.setOnClickListener(view -> {
                if (quantities[index] > 1) {
                    quantities[index]--;
                } else {
                    quantities[index] = 0;
                }

                displayOrders();
            });

            plus.setOnClickListener(view -> {
                quantities[index]++;
                displayOrders();
            });

            delete.setOnClickListener(view -> {
                quantities[index] = 0;
                displayOrders();
            });
        }

        if (calculateTotal() == 0) {

            TextView emptyMessage = new TextView(this);
            emptyMessage.setText("Your cart is empty.");
            emptyMessage.setTextSize(16);
            emptyMessage.setTextColor(0xFF777777);

            orderContainer.addView(emptyMessage);
        }

        totalBill.setText(
                String.format(
                        Locale.US,
                        "Total Bill: ₱%.2f",
                        calculateTotal()
                )
        );
    }
}
