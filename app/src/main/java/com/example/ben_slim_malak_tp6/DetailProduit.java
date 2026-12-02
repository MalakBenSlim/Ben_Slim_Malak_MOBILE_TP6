package com.example.ben_slim_malak_tp6;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailProduit extends AppCompatActivity {
    EditText etNom, etPrix;
    Button btnMod, btnSupp;
    Helper h;
    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_produit);

        etNom = findViewById(R.id.etNom);
        etPrix = findViewById(R.id.etPrix);
        btnMod = findViewById(R.id.btnMod);
        btnSupp = findViewById(R.id.btnSupp);
        h = new Helper(this);

        // récupérer l'id envoyé par listeProduit
        id = getIntent().getIntExtra("id", -1);

        Produit p = h.getOneProduct(id);
        if (p != null) {
            etNom.setText(p.getNom());
            etPrix.setText(String.valueOf(p.getPrix()));
        }

        btnMod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Produit np = new Produit(id,
                        etNom.getText().toString(),
                        Double.parseDouble(etPrix.getText().toString()));
                h.updateProduct(np);
                Toast.makeText(DetailProduit.this, "Produit modifié", Toast.LENGTH_SHORT).show();
                finish(); // retour à la liste (rafraîchie dans onResume)
            }
        });

        btnSupp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                h.deleteProduct(id);
                Toast.makeText(DetailProduit.this, "Produit supprimé", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}