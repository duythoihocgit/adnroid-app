package com.example.dangthanhtu;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

import java.util.List;

public class ProductAdapter extends ArrayAdapter<Product> {
    private final boolean isCart;

    public ProductAdapter(Context context, List<Product> products, boolean isCart) {
        super(context, 0, products);
        this.isCart = isCart;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.product_item, parent, false);
        }

        Product product = getItem(position);
        if (product == null) {
            return convertView;
        }

        TextView title = convertView.findViewById(R.id.title);
        TextView price = convertView.findViewById(R.id.price);
        ImageView image = convertView.findViewById(R.id.image);

        title.setText(product.getTitle());
        price.setText(String.format("$%.2f", product.getPrice()));
        Picasso.get().load(product.getImage()).into(image);

        if (isCart) {
            convertView.setOnClickListener(null); // Vô hiệu hóa chuyển hướng trong giỏ hàng
            View removeButton = convertView.findViewById(R.id.remove_button);
            if (removeButton != null) {
                removeButton.setVisibility(View.VISIBLE);
                removeButton.setOnClickListener(v -> {
                    CartManager.getInstance().getCartProducts().remove(product);
                    notifyDataSetChanged();
                });
            }
        } else {
            convertView.setOnClickListener(v -> {
                Intent intent = new Intent(getContext(), DetailActivity.class);
                intent.putExtra("product", product);
                getContext().startActivity(intent);
            });
        }

        return convertView;
    }
}