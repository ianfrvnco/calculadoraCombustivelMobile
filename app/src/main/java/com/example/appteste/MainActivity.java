package com.example.appteste;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtNome, edtPlaca, edtConsumo, edtPreco, edtDistancia;
    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        edtNome = findViewById(R.id.edtNome);
        edtPlaca = findViewById(R.id.edtPlaca);
        edtConsumo = findViewById(R.id.edtConsumo);
        edtPreco = findViewById(R.id.edtPreco);
        edtDistancia = findViewById(R.id.edtDistancia);
        btnCalcular = findViewById(R.id.btnCalcular);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int distancia;
                double consumo, preco;
                String nome, placa;

                distancia = Integer.parseInt(edtDistancia.getText().toString());
                consumo = Double.parseDouble(edtConsumo.getText().toString());
                preco = Double.parseDouble(edtPreco.getText().toString());
                nome = edtNome.getText().toString();
                placa = edtPlaca.getText().toString();

                double litrosNecessarios = distancia / consumo;
                double custoViagem = litrosNecessarios * preco;

                String mensagem = "Motorista: " + nome +
                        "\nPlaca: " + placa +
                        "\n\nLitros necessários: " + String.format("%.2f", litrosNecessarios) +
                        "\nCusto da viagem: R$ " + String.format("%.2f", custoViagem);

                AlertDialog.Builder builder = new AlertDialog.Builder(v.getContext());
                builder.setTitle("Resultado da Viagem");
                builder.setMessage(mensagem);
                builder.setPositiveButton("OK", null);
                builder.show();
            }


        });
    }
}