
package com.wardina.zakatemas;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etValue;
    private RadioGroup rgType;
    private RadioButton rbKeep;
    private TextView tvTotalValue, tvPayableValue, tvTotalZakat;

    // Application GitHub URL
    private final String githubUrl =
            "https://github.com/2024764917-hash/ICT602-Gold-Zakat-Calculator";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set application title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Gold Zakat Calculator");
        }

        // Initialize user interface
        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);
        rgType = findViewById(R.id.rgType);
        rbKeep = findViewById(R.id.rbKeep);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvPayableValue = findViewById(R.id.tvPayableValue);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);

        Button btnCalculate = findViewById(R.id.btnCalculate);
        Button btnAbout = findViewById(R.id.btnAbout);

        btnCalculate.setOnClickListener(v -> calculateZakat());

        // Open About Page
        btnAbout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this, AboutActivity.class);
            startActivity(intent);
        });
    }

    private void calculateZakat() {

        String weightStr = etWeight.getText().toString().trim();
        String valueStr = etValue.getText().toString().trim();

        // Validate empty input
        if (weightStr.isEmpty()) {
            etWeight.setError("Please enter gold weight");
            etWeight.requestFocus();
            return;
        }

        if (valueStr.isEmpty()) {
            etValue.setError("Please enter current gold value");
            etValue.requestFocus();
            return;
        }

        double weight;
        double value;

        // Validate numeric input
        try {
            weight = Double.parseDouble(weightStr);
        } catch (NumberFormatException e) {
            etWeight.setError("Please enter a valid gold weight");
            etWeight.requestFocus();
            return;
        }

        try {
            value = Double.parseDouble(valueStr);
        } catch (NumberFormatException e) {
            etValue.setError("Please enter a valid gold value");
            etValue.requestFocus();
            return;
        }

        // Validate positive values
        if (weight <= 0 || Double.isNaN(weight)
                || Double.isInfinite(weight)) {
            etWeight.setError("Gold weight must be greater than zero");
            etWeight.requestFocus();
            return;
        }

        if (value <= 0 || Double.isNaN(value)
                || Double.isInfinite(value)) {
            etValue.setError("Gold value must be greater than zero");
            etValue.requestFocus();
            return;
        }

        // Gold threshold: Keep = 85g, Wear = 200g
        double urufX = rbKeep.isChecked() ? 85.0 : 200.0;

        // Calculate total gold value
        double totalValue = weight * value;

        // Calculate zakat payable value
        double weightMinusX = weight - urufX;
        double payableValue = (weightMinusX > 0)
                ? weightMinusX * value : 0.0;

        // Calculate total zakat at 2.5%
        double totalZakat = payableValue * 0.025;

        // Display calculation results
        tvTotalValue.setText(String.format(
                Locale.US, "Total Gold Value: RM %.2f", totalValue));

        tvPayableValue.setText(String.format(
                Locale.US, "Zakat Payable Value: RM %.2f", payableValue));

        tvTotalZakat.setText(String.format(
                Locale.US, "Total Zakat: RM %.2f", totalZakat));

        Toast.makeText(this,
                "Calculation Successful",
                Toast.LENGTH_SHORT).show();
    }

    // Create Share Button in ActionBar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        MenuItem item = menu.add(
                Menu.NONE, 1, Menu.NONE, "Share App URL");

        item.setShowAsAction(MenuItem.SHOW_AS_ACTION_IF_ROOM);
        item.setIcon(android.R.drawable.ic_menu_share);

        return true;
    }

    // Share application GitHub URL
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == 1) {

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Check out this Gold Zakat Calculator App: "
                            + githubUrl);

            startActivity(Intent.createChooser(
                    shareIntent, "Share via"));

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
