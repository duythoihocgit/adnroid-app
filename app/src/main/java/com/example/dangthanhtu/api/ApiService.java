package com.example.dangthanhtu.api;

import com.example.dangthanhtu.Product;
import com.example.dangthanhtu.User;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {
    @GET("users")
    Call<List<User>> getListUsers(@Query("sortBy") String sortBy, @Query("order") String order);

    @GET("products")
    Call<List<Product>> getProducts();
}