package com.example.mvvmakoa;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

public class ProductViewModel extends ViewModel {
    private MutableLiveData<List<Product>> products;

    public LiveData<List<Product>> getProducts() {
        if (products == null) {
            products = new MutableLiveData<>();
            loadProducts();
        }
        return products;
    }

    private void loadProducts() {
        List<Product> productList = new ArrayList<>();
        productList.add(new Product("Linwood Jacket Shark", "Mine - 700", "Grab - 1,000", "Steal - 1,500", R.drawable.chtt_2242_1));
        productList.add(new Product("The North Face", "Mine - 300", "Grab - 500", "Steal - 800", R.drawable.the_north_face_s_s_redbox_tee_t_shirt_detail_2));
        productList.add(new Product("NBA Short", "Mine - 400", "Grab - 600", "Steal - 800", R.drawable._1239_93_001_800x));
        productList.add(new Product("Baggy Pants", "Mine - 400", "Grab - 500", "Steal - 700", R.drawable._bdb45c561bce54104e68f30f0f9e938));
        products.setValue(productList);
    }
}
