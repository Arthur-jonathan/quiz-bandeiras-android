package br.edu.fatecgru.quizdasbandeiras;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Tela_de_Perguntas extends AppCompatActivity {
    // Declara as variáveis
    private int numperguntas = 0;
    private int pontuacao = 0;
    private ImageView imgBandeira;
    private RadioButton rdbPrimeiraOpcao, rdbSegundaOpcao, rdbTerceiraOpcao, rdbQuartaOpcao;
    private RadioGroup rdgOpcoes;
    private Button btnResponder;
    private String nomedocaba; // Variável que vai guardar o nome recebido da Tela 1

    private int[] imagens = {
            R.drawable.eua,
            R.drawable.australia,
            R.drawable.bangladesh,
            R.drawable.butao,
            R.drawable.cuba,
            R.drawable.holanda,
            R.drawable.puertorico,
            R.drawable.brasil,
            R.drawable.reinounido,
            R.drawable.new_zeland
    };

    private String[][] alternativas = {
            {"Reino Unido","Estados Unidos", "Grã-Bretanha", "América"},
            {"Austrália", "Nova zelândia", "Reino Unido","Estados Unidos"},
            {"União Africana", "Bangladesh", "Turcomenistão","Adiguésia"},
            {"Sri Lanka", "Ilhas Chagos", "Butão","Índia"},
            {"República Dominicana", "Paraguai", "Costa Rica","Cuba"},
            {"Islândia", "Holanda", "Noruega","França"},
            {"Paraguai", "Uruguai", "Porto Rico","Costa Rica"},
            {"Brasil", "México", "Bolívia","Brasília"},
            {"Estados Unidos", "Reino Unido", "Ilhas Malvinas","Islândia"},
            {"Ilhas Pitcairn", "Ilhas Cook", "Nova Zelândia","Austrália"},
    };

    private String[] respostas = {"Estados Unidos", "Austrália", "Bangladesh", "Butão", "Cuba", "Holanda", "Porto Rico", "Brasil","Reino Unido", "Nova Zelândia"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tela_de_perguntas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Resgata o nome que foi enviado pela MainActivity
        nomedocaba = getIntent().getStringExtra("CHAVE_NOME");

        // Conexão do XML com Java
        imgBandeira = findViewById(R.id.imgBandeira);
        rdbPrimeiraOpcao = findViewById(R.id.rdbPrimeiraOpcao);
        rdbSegundaOpcao = findViewById(R.id.rdbSegundaOpcao);
        rdbTerceiraOpcao = findViewById(R.id.rdbTerceiraOpcao);
        rdbQuartaOpcao = findViewById(R.id.rdbQuartaOpcao);
        rdgOpcoes = findViewById(R.id.rdgOpcoes);
        btnResponder = findViewById(R.id.btnResponder);

        // Carrega a primeira pergunta
        quiz();

        // 2. Clique do botão configurado diretamente no Java
        btnResponder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int idrdb = rdgOpcoes.getCheckedRadioButtonId();
                if (idrdb == -1) {
                    Toast.makeText(Tela_de_Perguntas.this, "Selecione uma opção!", Toast.LENGTH_LONG).show();
                    return;
                }

                RadioButton rds = findViewById(idrdb);
                String txtSelec = rds.getText().toString();

                if (txtSelec.equals(respostas[numperguntas])) {
                    pontuacao++;
                }

                numperguntas++;

                if (numperguntas < alternativas.length) {
                    quiz();
                } else {
                    // 3. Envia os dados recolhidos para a tela final
                    Intent intent = new Intent(Tela_de_Perguntas.this, tela_de_ranking.class); // Verifique se o nome da classe é exatamente este, com 't' minúsculo
                    intent.putExtra("CHAVE_NOME", nomedocaba);
                    intent.putExtra("CHAVE_PONTOS", pontuacao);
                    intent.putExtra("CHAVE_TOTAL", imagens.length);
                    startActivity(intent);
                    finish(); // Fecha a tela do quiz para o usuário não voltar pra ela
                }
            }
        });
    }

    public void quiz() {
        rdgOpcoes.clearCheck();
        imgBandeira.setImageResource(imagens[numperguntas]);
        rdbPrimeiraOpcao.setText(alternativas[numperguntas][0]);
        rdbSegundaOpcao.setText(alternativas[numperguntas][1]);
        rdbTerceiraOpcao.setText(alternativas[numperguntas][2]);
        rdbQuartaOpcao.setText(alternativas[numperguntas][3]);
    }
}