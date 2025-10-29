package com.example.aula_24_10_2025;

import android.os.Bundle;
import android.database.Cursor;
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

    DatabaseHelper myDb;
    EditText edit_ID, edit_nome, edit_telefone;
    Button btn_add, btn_view, btn_update, btn_delete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        myDb = new DatabaseHelper(this);

        edit_ID = findViewById(R.id.edit_ID);
        edit_nome = findViewById(R.id.edit_nome);
        edit_telefone = findViewById((R.id.edit_telefone));


        btn_add = findViewById((R.id.btn_add));
        btn_view = findViewById((R.id.btn_view));
        btn_update = findViewById((R.id.btn_update));
        btn_delete = findViewById((R.id.btn_delete));

        addData();
        viewData();
        updateData();
        deleteData();

        /*
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
         */


    }

    public void addData(){

        btn_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isInserted = myDb.inserirDados(edit_nome.getText().toString(), edit_telefone.getText().toString());
                if (isInserted)
                    Toast.makeText(MainActivity.this, "Dados Inseridos", Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(MainActivity.this, "Erro ao Inserir Dados", Toast.LENGTH_LONG).show();
            }
        });

    }


    public void viewData(){
        btn_view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Cursor res = myDb.listarDados();
                if (res.getCount()==0){

                    showMessage("Erro", "Nada Encontrado");
                    return;
                }

                StringBuffer buffer = new StringBuffer();
                while (res.moveToNext()){
                    buffer.append("Id: "+ res.getString(0)+"\n");
                    buffer.append("Nome: "+ res.getString(1)+"\n");
                    buffer.append("Telefone: "+ res.getString(2)+"\n\n");

                }

                showMessage("Contatos", buffer.toString());
            }
        });
    }


    public  void  updateData(){
        btn_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isUpdate = myDb.atualizarDados(edit_ID.getText().toString(),
                        edit_nome.getText().toString(),
                        edit_telefone.getText().toString());
                if (isUpdate)
                    Toast.makeText(MainActivity.this, "Dados Atualizados", Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(MainActivity.this, "Erro ao Atualizar Dados", Toast.LENGTH_LONG).show();

            }
        });
    }

    public  void  deleteData(){
        btn_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Integer deletedRows = myDb.deletarDados(edit_ID.getText().toString());
                if (deletedRows > 0)
                    Toast.makeText(MainActivity.this, "Contato deletado", Toast.LENGTH_LONG).show();
                else
                    Toast.makeText(MainActivity.this, "Erro ao deletar", Toast.LENGTH_LONG).show();
            }
        });
    }


    /*
    Coloquei só pra testar sem o erro.
     */
    private void showMessage(String title, String message) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.show();
    }




}