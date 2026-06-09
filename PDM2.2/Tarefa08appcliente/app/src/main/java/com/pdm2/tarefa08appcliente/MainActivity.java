package com.pdm2.tarefa08appcliente;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import com.pdm2.tarefa08appcliente.databinding.ActivityMainBinding;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

//A opçao de deletar e atualizar o contato deixei ao clicar no item exibe um dialog com as opções
// atualizar ou deletar.

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener{
    private ArrayAdapter<Contato> dadosAdapter;
    private ActivityMainBinding binding;
    private MainViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        setContentView(binding.getRoot());
        dadosAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1);
        binding.lvListaContatos.setAdapter(dadosAdapter);

        binding.lvListaContatos.setOnItemClickListener(this);

        //fiquei na dúvida se a senhora disse pra criar um botao para carregar os contatos,
        // esse método era para carregar autormaticamente ao criar a view, daí vou deixar comentado
        //e só vai exibir ao clicar no botão -> exibir contatos

        //viewModel.atualizarLista();

        viewModel.getListaDeContatos().observe(this, contatos -> {
            dadosAdapter.clear();
            dadosAdapter.addAll(contatos);
        });

        binding.btnAdicionar.setOnClickListener(v -> {
            Contato contato = new Contato();
            contato.setNome("contato");
            contato.setTelefone("123456789");
            viewModel.adicionarContato(contato);
            binding.lvListaContatos.setAdapter(dadosAdapter);
        });

        binding.btnMostrar.setOnClickListener(v -> {
            viewModel.atualizarLista();
        });
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Contato contato = viewModel.getContato(position);
        if(contato == null){
            return;
        }

        AlertDialogHelper.mostrarOpcoes(this, contato, new AlertDialogHelper.CallBackAlertUsuario(){
            @Override
            public void atualizar(Contato contado) {
                viewModel.atualizarContato(contato);
            }

            @Override
            public void remover(Contato contato) {
                viewModel.removerContato(contato);
            }
        });
    }
}