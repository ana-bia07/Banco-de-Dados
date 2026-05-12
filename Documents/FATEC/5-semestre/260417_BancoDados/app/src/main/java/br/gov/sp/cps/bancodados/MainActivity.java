package br.gov.sp.cps.bancodados;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    TextView textResultado;
    TextInputEditText textNome, textIdade;
    Button btnGravar, btnConsultar, btnAtualizar, btnDeletar;
    DatabaseHelper dbHelper;
    TextInputEditText textPeso, textAltura;
    Button btnCalcularIMC;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        textResultado   = findViewById(R.id.textResultado);
        textNome        = findViewById(R.id.textNome);
        textIdade       = findViewById(R.id.textIdade);
        btnDeletar      = findViewById(R.id.btnDeletar);
        btnAtualizar    = findViewById(R.id.btnAtualizar);
        btnConsultar    = findViewById(R.id.btnConsultar);
        btnGravar       = findViewById(R.id.btnGravar);

        btnGravar.setOnClickListener(v -> {
            // Entrada de dados:
            String nome = textNome.getText().toString();
            String idade = textIdade.getText().toString();
            String peso = textPeso.getText().toString();
            String altura = textAltura.getText().toString();


            // Validação dos dados:
            if(nome.isEmpty() || idade.isEmpty()){
                Toast.makeText(MainActivity.this,
                        "Preencha todos os dados",
                        Toast.LENGTH_LONG).show();
                return;
            }

            // Caso seja sucesso (apresenta nome e idade corretamente):
            try{
                // Converte idade de String para Numerico (Int):
                int numIdade = Integer.parseInt(idade);
                double pesoDouble = Double.parseDouble(peso);
                double alturaDouble = Double.parseDouble(altura);


                // Chama o DB e o metodo Inserir Dados:
                if(dbHelper.inserirDados(nome, numIdade, pesoDouble, alturaDouble)){
                    // Caso a gravação foi realizdas com sucesso:
                    Toast.makeText(MainActivity.this,
                            "Dados Inseridos com Sucesso",
                            Toast.LENGTH_LONG).show();
                }else{
                    // Caso a gravação não foi concluida:
                    Toast.makeText(MainActivity.this,
                            "Erro ao inserir Dados.",
                            Toast.LENGTH_LONG).show();
                }

            }catch (NumberFormatException e){
                Toast.makeText(MainActivity.this,
                        "Erro ao inserir Dados.",
                        Toast.LENGTH_LONG).show();
            }

        });

        btnConsultar.setOnClickListener(v -> {
            // Entrada de dados:
            String nome = textNome.getText().toString();

            // Validação de dados:
            if(nome.isEmpty()){
                Toast.makeText(MainActivity.this,
                        "Digite o nome",
                        Toast.LENGTH_LONG).show();
                return;
            }

            // Consulta o nome do DB:
            Cursor cursor = dbHelper.obterIdadePorNome(nome);
            if(cursor != null && cursor.moveToFirst()){
                String idade = cursor.getString(0);
                textResultado.setText("Idade: " + idade);
            }else{
                Toast.makeText(MainActivity.this,
                        "Nome não Encontrado.",
                        Toast.LENGTH_LONG).show();
            }
        });

        btnAtualizar.setOnClickListener(v -> {
            // Entrada de dados:
            String nome = textNome.getText().toString();
            String idade = textIdade.getText().toString();
            String peso = textPeso.getText().toString();
            String altura = textAltura.getText().toString();


            // Validação de Dados:
            if(nome.isEmpty() ||  idade.isEmpty()){
                Toast.makeText(MainActivity.this,
                        "Preencha todos os dados",
                        Toast.LENGTH_LONG).show();
                return;
            }

            try{
                int numIdade = Integer.parseInt(idade);
                double pesoDouble = Double.parseDouble(peso);
                double alturaDouble = Double.parseDouble(altura);

                if(dbHelper.atualizarDados(nome, numIdade, pesoDouble, alturaDouble)){
                    Toast.makeText(MainActivity.this,
                            "Dados Atualizados com Sucesso.",
                            Toast.LENGTH_LONG).show();
                }else{
                    Toast.makeText(MainActivity.this,
                            "Nome não encontrado",
                            Toast.LENGTH_LONG).show();
                }
            }catch (NumberFormatException e){
                Toast.makeText(MainActivity.this,
                        "Idade Inválida",
                        Toast.LENGTH_LONG).show();
            }
        });

        btnDeletar.setOnClickListener(v -> {
            // Entrada de dados:
            String nome = textNome.getText().toString();

            // Validação dos dados:
            if(nome.isEmpty()){
                Toast.makeText(MainActivity.this,
                        "Digite seu nome..",
                        Toast.LENGTH_LONG).show();
                return;
            }

            // Deletando os dados pelo nome:
            if (dbHelper.deletaDados(nome)) {
                Toast.makeText(MainActivity.this,
                        "Dados Deletado com sucesso",
                        Toast.LENGTH_LONG).show();
            }else{
                Toast.makeText(MainActivity.this,
                        "Nome não encontrado.",
                        Toast.LENGTH_LONG).show();
            }
        });

// Dentro do onCreate
        textPeso = findViewById(R.id.textPeso);
        textAltura = findViewById(R.id.textAltura);
        btnCalcularIMC = findViewById(R.id.btnCalcularIMC);

        btnCalcularIMC.setOnClickListener(v -> {
            String sPeso = textPeso.getText().toString();
            String sAltura = textAltura.getText().toString();

            if(sPeso.isEmpty() || sAltura.isEmpty()){
                Toast.makeText(this, "Preencha peso e altura", Toast.LENGTH_SHORT).show();
                return;
            }

            double peso = Double.parseDouble(sPeso);
            double altura = Double.parseDouble(sAltura);

            // Fórmula: peso / (altura * altura)
            double imc = peso / (altura * altura);

            // Navegar para a próxima tela
            Intent intent = new Intent(MainActivity.this, ResultadoActivity.class);
            intent.putExtra("IMC_VALOR", imc);
            startActivity(intent);
        });
    }
}