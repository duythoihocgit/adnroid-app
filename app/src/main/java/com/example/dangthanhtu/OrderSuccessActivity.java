package com.example.dangthanhtu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OrderSuccessActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_success);

        // Lấy tổng giá từ Intent
        float totalPrice = getIntent().getFloatExtra("total_price", 0f);
        TextView tvMessage = findViewById(R.id.tv_success_message);
        tvMessage.setText(String.format("Đặt hàng thành công!\nTổng thanh toán: $%.2f", totalPrice));

        // Nút quay lại trang chính
        Button btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(OrderSuccessActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}