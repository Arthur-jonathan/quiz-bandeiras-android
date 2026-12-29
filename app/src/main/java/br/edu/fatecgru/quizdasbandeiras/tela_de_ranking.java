package br.edu.fatecgru.quizdasbandeiras;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class tela_de_ranking extends AppCompatActivity {

    // Declaração dos componentes da tela
    private TextView txtResultado;
    private Button btnResponderNovamente, btnSair;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_de_ranking); // Verifique se o nome do seu layout XML é este

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Conexão do XML com o Java
        txtResultado = findViewById(R.id.txtResultado);
        btnResponderNovamente = findViewById(R.id.btnResponderNovamente);
        btnSair = findViewById(R.id.btnSair);

        // 2. Resgata os dados enviados pela Tela de Perguntas
        String nome = getIntent().getStringExtra("CHAVE_NOME");
        int pontos = getIntent().getIntExtra("CHAVE_PONTOS", 0);
        int total = getIntent().getIntExtra("CHAVE_TOTAL", 10);

        // 3. Monta a frase final e joga no TextView
        // Se o nome vier vazio por algum motivo, colocamos um padrão
        if (nome == null || nome.isEmpty()) {
            nome = "Jogador";
        }

        String fraseFinal = "Fim de Jogo, " + nome + "!\n\nVocê acertou " + pontos + " de " + total + " bandeiras.";
        txtResultado.setText(fraseFinal);

        // 4. Configuração do botão para jogar de novo (Volta para a MainActivity)
        btnResponderNovamente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(tela_de_ranking.this, Tela_de_Perguntas.class);
                startActivity(intent);
                finish(); // Fecha a tela de ranking
            }
        });


        // 5. Configuração do segundo botão para voltar para a tela inicial
        btnSair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Cria o caminho de volta para a MainActivity
                Intent intent = new Intent(tela_de_ranking.this, MainActivity.class);
                startActivity(intent);
                finish(); // Fecha a tela de ranking
            }
        });
    }
}