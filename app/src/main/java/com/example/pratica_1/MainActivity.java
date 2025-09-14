package com.example.pratica_1;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Spinner spinner;
    private CheckBox checkBox1;
    private CheckBox checkBox2;
    private CheckBox checkBox3;
    private CheckBox checkBox4;
    private CheckBox checkBox5;
    private EditText edt_Quantidade;
    private TextView textResultado;
    private Button btn_Calcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spinner = findViewById(R.id.spinner);
        checkBox1 = findViewById(R.id.checkBox1);
        checkBox2 = findViewById(R.id.checkBox2);
        checkBox3 = findViewById(R.id.checkBox3);
        checkBox4 = findViewById(R.id.checkBox4);
        checkBox5 = findViewById(R.id.checkBox5);
        edt_Quantidade = findViewById(R.id.edt_Quantidade);
        textResultado = findViewById(R.id.textResultado);
        btn_Calcular = findViewById(R.id.btn_Calcular);
        carregarDados();

        btn_Calcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double valor = 0.0;

                if (checkBox1.isChecked()) {
                    valor = valor + 1.00;
                }
                if (checkBox2.isChecked()) {
                    valor = valor + 1.50;
                }
                if (checkBox3.isChecked()) {
                    valor = valor + 1.50;
                }
                if (checkBox4.isChecked()) {
                    valor = valor + 2.00;
                }
                if (checkBox5.isChecked()) {
                    valor = valor + 2.50;
                }

                String quantidadeString = edt_Quantidade.getText().toString();
                int quantidade = Integer.parseInt(quantidadeString);
                double valorFinal = valor * quantidade;

                String tipoPao = spinner.getSelectedItem().toString();
                StringBuilder resultado = new StringBuilder();
                resultado.append("Pão: ").append(tipoPao).append("\n");
                resultado.append("Quantidade: ").append(quantidade).append("\n");
                resultado.append("Valor total: R$ ").append(String.format("%.2f", valorFinal));
                textResultado.setText(resultado.toString());
            }
        });
    }
    private void carregarDados(){
        String [] tipos = {"Brioche", "Australiano", "Integral"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tipos);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }
}