package com.example.dangthanhtu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class CartProductActivity extends AppCompatActivity {
    private ListView lvCartProducts;
    private ProductAdapter adapter;
    private List<Product> cartProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart_product);

        lvCartProducts = findViewById(R.id.cart_list);
        cartProducts = CartManager.getInstance().getCartProducts();
        adapter = new ProductAdapter(this, cartProducts, true);
        lvCartProducts.setAdapter(adapter);

        // Cập nhật tổng giá khi danh sách sản phẩm thay đổi
        adapter.registerDataSetObserver(new android.database.DataSetObserver() {
            @Override
            public void onChanged() {
                super.onChanged();
                updateTotalPrice();
            }
        });

        // Xử lý nút "Mua hàng"
        Button buyButton = findViewById(R.id.button);
        buyButton.setOnClickListener(v -> {
            if (cartProducts.isEmpty()) {
                android.widget.Toast.makeText(this, "Giỏ hàng trống!", android.widget.Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(CartProductActivity.this, OrderSuccessActivity.class);
            intent.putExtra("total_price", updateTotalPrice());
            cartProducts.clear(); // Xóa giỏ hàng sau khi đặt hàng
            adapter.notifyDataSetChanged(); // Cập nhật giao diện
            startActivity(intent);
        });

        updateTotalPrice();
    }

    private float updateTotalPrice() {
        float totalPrice = 0;
        for (Product product : cartProducts) {
            totalPrice += product.getPrice(); // Tính tổng giá của tất cả sản phẩm
        }

        TextView tvTotal = findViewById(R.id.tv_total);
        tvTotal.setText(String.format("$%.2f", totalPrice)); // Định dạng tổng giá
        return totalPrice;
    }
}