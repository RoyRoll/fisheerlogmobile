package com.example.projectapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class SearchDocumentActivity extends AppCompatActivity {

    private EditText searchEditText;
    private ListView documentListView;
    private DocumentAdapter documentAdapter;
    private List<String> documentList;
    private List<String> filteredDocumentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_document);

        // Inisialisasi view dari layout
        searchEditText = findViewById(R.id.searchEditText);
        documentListView = findViewById(R.id.documentListView);

        // Daftar dokumen yang tersedia (misalnya diambil dari database)
        documentList = new ArrayList<>();
        documentList.add("Dokumen Laporan Tahunan");
        documentList.add("Dokumen Pengeluaran Proyek");
        documentList.add("Dokumen Kontrak Kerja");
        documentList.add("Dokumen Pengembangan Aplikasi");

        // Inisialisasi list untuk hasil pencarian
        filteredDocumentList = new ArrayList<>(documentList);

        // Set adapter untuk menampilkan daftar dokumen
        documentAdapter = new DocumentAdapter(this, filteredDocumentList);
        documentListView.setAdapter(documentAdapter);

        // Tambahkan TextWatcher untuk mencari dokumen berdasarkan input user
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                filterDocuments(charSequence.toString());
            }

            @Override
            public void afterTextChanged(Editable editable) {
            }
        });
    }

    // Fungsi untuk memfilter daftar dokumen
    private void filterDocuments(String query) {
        filteredDocumentList.clear();
        for (String document : documentList) {
            if (document.toLowerCase().contains(query.toLowerCase())) {
                filteredDocumentList.add(document);
            }
        }
        documentAdapter.notifyDataSetChanged(); // Perbarui list view
    }
}
