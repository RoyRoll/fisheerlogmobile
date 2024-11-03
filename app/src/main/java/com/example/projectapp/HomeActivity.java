package com.example.projectapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    // Inisialisasi variabel untuk ikon navigasi bawah
    private ImageView navHome, navEditIncome, navAdd, navHistory, navProfile;
    // Inisialisasi variabel untuk elemen lain di layout
    private TextView userNameText, dailyMessageSeeAll, todayMessage;
    private ImageView notificationIcon, searchIcon, taskListIcon;
    private LinearLayout searchDocumentLayout, modulLayout, pemasukanLayout, pengeluaranLayout, gudangLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Hubungkan ikon navigasi bawah dengan XML
        navHome = findViewById(R.id.navHome);
        navEditIncome = findViewById(R.id.navEditIncome);
        navAdd = findViewById(R.id.navAdd);
        navHistory = findViewById(R.id.navHistory);
        navProfile = findViewById(R.id.navProfile);

        // Hubungkan elemen lain di layout
        userNameText = findViewById(R.id.userNameText);
        notificationIcon = findViewById(R.id.notificationIcon);
        taskListIcon = findViewById(R.id.taskListIcon);
        dailyMessageSeeAll = findViewById(R.id.dailyMessageSeeAll);
        todayMessage = findViewById(R.id.todayMessage);
        searchDocumentLayout = findViewById(R.id.searchLayout);
        modulLayout = findViewById(R.id.modulLayout);
        pemasukanLayout = findViewById(R.id.pemasukanLayout);
        pengeluaranLayout = findViewById(R.id.pengeluaranLayout);
        gudangLayout = findViewById(R.id.gudangLayout);

        // Ambil nama pengguna dari Intent
        String userName = getIntent().getStringExtra("USER_NAME");

        // Log untuk memastikan nama pengguna diterima di HomeActivity
        Log.d("HomeActivity", "Nama pengguna yang diterima: " + userName);

        // Tampilkan pesan selamat datang
        setWelcomeMessage(userName);

        // Set listener untuk ikon-ikon navigasi bawah
        setBottomNavListeners();
        // Set listener untuk elemen lainnya
        setClickListeners();
    }

    // Fungsi untuk menetapkan klik navigasi bawah
    private void setBottomNavListeners() {
        navHome.setOnClickListener(view -> {
            Toast.makeText(HomeActivity.this, "Kembali ke Home", Toast.LENGTH_SHORT).show();
        });

        navEditIncome.setOnClickListener(view -> {
            Toast.makeText(HomeActivity.this, "Edit Pemasukan", Toast.LENGTH_SHORT).show();
        });

        navAdd.setOnClickListener(view -> {
            Toast.makeText(HomeActivity.this, "Tambah Barang/Pemasukan", Toast.LENGTH_SHORT).show();
        });

        navHistory.setOnClickListener(view -> {
            Toast.makeText(HomeActivity.this, "Buka Riwayat", Toast.LENGTH_SHORT).show();
        });

        navProfile.setOnClickListener(view -> {
            Toast.makeText(HomeActivity.this, "Buka Profil", Toast.LENGTH_SHORT).show();
        });
    }

    private void setWelcomeMessage(String name) {
        if (name != null && !name.isEmpty()) {
            userNameText.setText("Selamat datang, " + name + "!");
        } else {
            userNameText.setText("Selamat datang!");
        }
    }

    private void setClickListeners() {
        notificationIcon.setOnClickListener(view -> Toast.makeText(HomeActivity.this, "Notifikasi diklik", Toast.LENGTH_SHORT).show());
        searchDocumentLayout.setOnClickListener(view -> Toast.makeText(HomeActivity.this, "Mencari dokumen...", Toast.LENGTH_SHORT).show());
        taskListIcon.setOnClickListener(view -> Toast.makeText(HomeActivity.this, "Daftar tugas diklik", Toast.LENGTH_SHORT).show());
        dailyMessageSeeAll.setOnClickListener(view -> Toast.makeText(HomeActivity.this, "Menampilkan semua pesan harian...", Toast.LENGTH_SHORT).show());
        modulLayout.setOnClickListener(view -> Toast.makeText(HomeActivity.this, "Modul diklik", Toast.LENGTH_SHORT).show());
        pemasukanLayout.setOnClickListener(view -> Toast.makeText(HomeActivity.this, "Pemasukan diklik", Toast.LENGTH_SHORT).show());
        pengeluaranLayout.setOnClickListener(view -> Toast.makeText(HomeActivity.this, "Pengeluaran diklik", Toast.LENGTH_SHORT).show());

        // Membuka halaman Gudang ketika icon Gudang diklik
        gudangLayout.setOnClickListener(view -> {
            Intent intent = new Intent(HomeActivity.this, GudangActivity.class);
            startActivity(intent);  // Membuka halaman Gudang tanpa menutup aplikasi
        });
    }
}
