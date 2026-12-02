package com.example.ben_slim_malak_tp6;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;

import androidx.appcompat.app.AppCompatActivity;

public class listeProduit extends AppCompatActivity {
    ListView listView;
    Helper h;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_produit);

        listView = findViewById(R.id.listView);
        h = new Helper(this);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // avec un CursorAdapter, "id" = valeur de la colonne _id
                Intent i = new Intent(listeProduit.this, DetailProduit.class);
                i.putExtra("id", (int) id);
                startActivity(i);
            }
        });
    }

    // onResume : la liste est rafraîchie au retour de DetailProduit
    @Override
    protected void onResume() {
        super.onResume();
        Cursor c = h.getAllProducts();
        String[] from = {"_id", "nom", "prix"};
        int[] to = {R.id.tvId, R.id.tvNom, R.id.tvPrix};
        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this, R.layout.item_produit, c, from, to, 0);
        listView.setAdapter(adapter);
    }
}