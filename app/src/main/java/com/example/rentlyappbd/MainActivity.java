package com.example.rentlyappbd;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.rentlyappbd.AvailableRentalAdapter;
import com.example.rentlyappbd.PopularRentalAdapter;
import com.example.rentlyappbd.R;
import com.example.rentlyappbd.RentalItem;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private PopularRentalAdapter popularAdapter;
    private AvailableRentalAdapter availableAdapter;
    private List<RentalItem> popularRentalList;
    private List<RentalItem> availableRentalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Setup the RecyclerViews
        setupPopularRecyclerView();
        setupAvailableRecyclerView();

        // Load data into lists
        loadDummyData();

        // Handle Bottom Navigation clicks
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav_view);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                showToast("Home clicked");
                return true;
            } else if (itemId == R.id.nav_messages) {
                showToast("Messages clicked");
                return true;
            } else if (itemId == R.id.nav_favorites) {
                showToast("Favorites clicked");
                return true;
            } else if (itemId == R.id.nav_profile) {
                showToast("Profile clicked");
                return true;
            }
            return false;
        });
    }

    private void setupPopularRecyclerView() {
        RecyclerView popularRecyclerView = findViewById(R.id.recycler_popular);
        popularRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        popularRentalList = new ArrayList<>();
        popularAdapter = new PopularRentalAdapter(this, popularRentalList);
        popularRecyclerView.setAdapter(popularAdapter);
    }

    private void setupAvailableRecyclerView() {
        RecyclerView availableRecyclerView = findViewById(R.id.recycler_available);
        availableRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        availableRentalList = new ArrayList<>();
        availableAdapter = new AvailableRentalAdapter(this, availableRentalList);
        availableRecyclerView.setAdapter(availableAdapter);
    }

    private void loadDummyData() {
        // Dummy data for Popular Rentals
        // Note: You must add images with these names to your res/drawable folder
        popularRentalList.add(new RentalItem("Luxury Downtown Apartment", "Manhattan, NY", "$2,800/month", R.drawable.placeholder_apartment, "Popular"));
        popularRentalList.add(new RentalItem("Modern Beach House", "Brooklyn, NY", "$3,200/month", R.drawable.placeholder_house, "New"));
        popularRentalList.add(new RentalItem("Cozy Suburban Home", "Queens, NY", "$2,100/month", R.drawable.placeholder_apartment_2, null));
        popularAdapter.notifyDataSetChanged();

        // Dummy data for Available Rentals
        availableRentalList.add(new RentalItem("Stylish Studio Apartment", "Chelsea, NY", "$2,100/month", R.drawable.ic_heart, null));
        availableRentalList.add(new RentalItem("Spacious Loft", "SoHo, NY", "$3,500/month", R.drawable.ic_heart, null));
        availableRentalList.add(new RentalItem("Charming Brownstone", "Harlem, NY", "$2,400/month", R.drawable.rounded_button, null));
        availableAdapter.notifyDataSetChanged();
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}