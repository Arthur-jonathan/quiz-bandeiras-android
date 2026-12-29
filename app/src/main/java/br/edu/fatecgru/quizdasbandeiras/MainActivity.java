package br.edu.fatecgru.quizdasbandeiras;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Declara as variáveis
    EditText edtNome;
    Button btnStart, btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 1. CORREÇÃO: Faltava o fechamento "});" aqui no final dessa função
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Conexão do XML com Java
        edtNome = findViewById(R.id.edtNome);
        btnStart = findViewById(R.id.btnStart);
        btnExit = findViewById(R.id.btnExit);

        // 2. CORREÇÃO: Estrutura correta do clique do botão Iniciar (o método deve se chamar onClick)
        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nomeDigitado = edtNome.getText().toString();

                // Verifica se o usuário não deixou o nome em branco
                if (nomeDigitado.trim().isEmpty()) { // .trim() evita que o usuário passe digitando apenas espaços
                    Toast.makeText(MainActivity.this, "Por favor, digite seu nome!", Toast.LENGTH_SHORT).show();
                } else {
                    Intent intent = new Intent(MainActivity.this, Tela_de_Perguntas.class);
                    intent.putExtra("CHAVE_NOME", nomeDigitado);
                    startActivity(intent);
                    finish(); // Fecha a tela de login
                }
            }
        });

        // 3. CORREÇÃO: Estrutura correta do clique do botão Sair (substituindo o método sair solto)
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finishAffinity(); // O finishAffinity é melhor aqui pois encerra o aplicativo de vez
            }
        });

    } // 4. CORREÇÃO: Faltava fechar a chave do método onCreate()
} // Faltava fechar a chave da classe MainActivity