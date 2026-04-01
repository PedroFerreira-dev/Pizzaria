package br.edu.pizza; // <-- Certifique-se de que este é o seu pacote

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // 1. Declarar variáveis para as quantidades de cada pizza
    private int qtdBrocolis = 0;
    private int qtdFrango = 0;
    private int qtdMucarela = 0;
    private int qtdPepperoni = 0;

    // 2. Declarar variáveis para os componentes da tela (TextViews e Botões)
    private TextView qntdBrocolis, qntdFrango, qntdMucarela, qntdPepperoni;
    private Button btnAddBrocolis, btnDelBrocolis, btnAddFrango, btnDelFrango,
            btnAddMucarela, btnDelMucarela, btnAddPepperoni, btnDelPepperoni,
            btnPedido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 3. Conectar as variáveis Java com os componentes do XML
        setupViews();

        // 4. Configurar as ações de clique para todos os botões
        setupListeners();

        // 5. Garantir que as quantidades iniciais apareçam como "0" na tela
        atualizarQuantidadesNaTela();
    }

    // Método para organizar a inicialização dos componentes
    private void setupViews() {
        // TextViews das quantidades
        qntdBrocolis = findViewById(R.id.qntdBrocolis);
        qntdFrango = findViewById(R.id.qntdFrango);
        qntdMucarela = findViewById(R.id.qntdMucarela);
        qntdPepperoni = findViewById(R.id.qntdPepperoni);

        // Botões de Adicionar
        btnAddBrocolis = findViewById(R.id.btnAddBrocolis);
        btnAddFrango = findViewById(R.id.btnAddFrango);
        btnAddMucarela = findViewById(R.id.btnAddMucarela);
        btnAddPepperoni = findViewById(R.id.btnAddPepperoni);

        // Botões de Remover
        btnDelBrocolis = findViewById(R.id.btnDelBrocolis);
        btnDelFrango = findViewById(R.id.btnDelFrango);
        btnDelMucarela = findViewById(R.id.btnDelMucarela);
        btnDelPepperoni = findViewById(R.id.btnDelPepperoni);

        // Botão de Pedido
        btnPedido = findViewById(R.id.btnPedido);
    }

    // Método para configurar todos os OnClickListeners
    private void setupListeners() {
        // --- Lógica para Brócolis ---
        btnAddBrocolis.setOnClickListener(v -> {
            qtdBrocolis++;
            atualizarQuantidadesNaTela();
        });
        btnDelBrocolis.setOnClickListener(v -> {
            if (qtdBrocolis > 0) {
                qtdBrocolis--;
                atualizarQuantidadesNaTela();
            }
        });

        // --- Lógica para Frango ---
        btnAddFrango.setOnClickListener(v -> {
            qtdFrango++;
            atualizarQuantidadesNaTela();
        });
        btnDelFrango.setOnClickListener(v -> {
            if (qtdFrango > 0) {
                qtdFrango--;
                atualizarQuantidadesNaTela();
            }
        });

        // --- Lógica para Muçarela ---
        btnAddMucarela.setOnClickListener(v -> {
            qtdMucarela++;
            atualizarQuantidadesNaTela();
        });
        btnDelMucarela.setOnClickListener(v -> {
            if (qtdMucarela > 0) {
                qtdMucarela--;
                atualizarQuantidadesNaTela();
            }
        });

        // --- Lógica para Pepperoni ---
        btnAddPepperoni.setOnClickListener(v -> {
            qtdPepperoni++;
            atualizarQuantidadesNaTela();
        });
        btnDelPepperoni.setOnClickListener(v -> {
            if (qtdPepperoni > 0) {
                qtdPepperoni--;
                atualizarQuantidadesNaTela();
            }
        });

        // --- Lógica para o Botão de Pedido ---
        btnPedido.setOnClickListener(v -> {
            int totalPizzas = qtdBrocolis + qtdFrango + qtdMucarela + qtdPepperoni;

            if (totalPizzas == 0) {
                // Se não houver pizzas, mostra um aviso
                Toast.makeText(MainActivity.this, "Adicione ao menos uma pizza para realizar o pedido!", Toast.LENGTH_SHORT).show();
            } else {
                // Se houver pizzas, realiza o pedido e zera o placar
                Toast.makeText(MainActivity.this, "Pedido realizado!", Toast.LENGTH_SHORT).show();
                resetarPedido();
            }
        });
    }

    // Método auxiliar para atualizar os textos na tela
    private void atualizarQuantidadesNaTela() {
        qntdBrocolis.setText(String.valueOf(qtdBrocolis));
        qntdFrango.setText(String.valueOf(qtdFrango));
        qntdMucarela.setText(String.valueOf(qtdMucarela));
        qntdPepperoni.setText(String.valueOf(qtdPepperoni));
    }

    // Método para zerar as quantidades após o pedido
    private void resetarPedido() {
        qtdBrocolis = 0;
        qtdFrango = 0;
        qtdMucarela = 0;
        qtdPepperoni = 0;
        atualizarQuantidadesNaTela();
    }
}