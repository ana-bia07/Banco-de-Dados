package br.gov.sp.cps.bancodados;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Constantes que representam os dados do DB e da Tabela:
    public static final String DATABASE_NAME = "dados.db";
    public static final String TABLE_NAME = "pessoas";
    public static final String COL_1 = "ID";
    public static final String COL_2 = "NOME";
    public static final String COL_3 = "IDADE";
    // ... constantes anteriores
    public static final String COL_4 = "PESO";
    public static final String COL_5 = "ALTURA";

    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE " + TABLE_NAME +
                " (ID INTEGER PRIMARY KEY AUTOINCREMENT, NOME TEXT, IDADE INTEGER, PESO REAL, ALTURA REAL)");
    }

    // Atualize o método inserirDados
    public boolean inserirDados(String nome, int idade, double peso, double altura){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_2, nome);
        contentValues.put(COL_3, idade);
        contentValues.put(COL_4, peso);
        contentValues.put(COL_5, altura);

        long resultado = db.insert(TABLE_NAME, null, contentValues);
        db.close();
        return resultado != -1;
    }

    // Construtor da Classe que chama o construtor da Superclasse
    // passando o contexto, o nome e a versao do DB:
    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, 1);
    }

    // Metodo chamado quando o DB é atualizado para uma nova versão.
    // Nesse caso, ele recria a tebal "pessoas"
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // METODO CONSULTAR:
    public Cursor obterIdadePorNome(String nome){
        // Obter o DB no modo Leitura:
        SQLiteDatabase db = this.getReadableDatabase();

        // Especificar a coluna IDADE para retorno:
        String[] columns = {COL_3};

        // Define a condição de Seleção (Filtra pelo Nome):
        String selection = COL_2 + " = ?";

        // Argumento da condição:
        String[] selectionArgs = {nome};

        // Execução da Consulta no DB:
        return db.query(TABLE_NAME,
                columns,
                selection,
                selectionArgs,
                null,
                null,
                null);
    }

    // METODO ATUALIZAR:
    public boolean atualizarDados(String nome, int novaIdade, double peso, double altura){
        // Obter o DB em modo Escrita:
        SQLiteDatabase db = this.getWritableDatabase();

        // Armazena o novo valor para a coluna IDADE:
        ContentValues valores = new ContentValues();
        valores.put(COL_3, novaIdade);
        valores.put(COL_4, peso);
        valores.put(COL_5, altura);


        // Atualiza a Tabela com a nova Idade:
        int linhasAfetadas = db.update(
                TABLE_NAME,
                valores,
                COL_2 + " = ?",

                new String[]{nome});

        // Fecha o DB:
        db.close();

        // Retorna True se pelo menos uma linha foi afetada:
        return linhasAfetadas > 0;
    }

    // METODO DELETAR:
    public boolean deletaDados(String nome){
        // Obter o DB em modo Escrita:
        SQLiteDatabase db = this.getWritableDatabase();

        // Deleta o registro pelo nome:
        int linhasAfetadas = db.delete(
                TABLE_NAME,
                COL_2 + " = ?",
                new String[]{nome}
        );

        // Fehca o DB:
        db.close();

        // Returna true se pelo menos uma linha foi afetada:
        return linhasAfetadas > 0;
    }

}
