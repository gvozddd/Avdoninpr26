package com.example.avdoninpz26;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddPaymentMethodActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_payment_method);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        RadioGroup radioGroup = findViewById(R.id.radioGroupPayment);
        Button btnAdd = findViewById(R.id.btnAdd);

        btnAdd.setOnClickListener(v -> {
            int selectedId = radioGroup.getCheckedRadioButtonId();
            String method;
            if (selectedId == R.id.radioCreditCard)      method = "Credit / Debit Card";
            else if (selectedId == R.id.radioPayPal)     method = "PayPal";
            else if (selectedId == R.id.radioBankTransfer) method = "Bank Transfer";
            else {
                Toast.makeText(this, "Выберите способ оплаты", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, method + " добавлен!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
