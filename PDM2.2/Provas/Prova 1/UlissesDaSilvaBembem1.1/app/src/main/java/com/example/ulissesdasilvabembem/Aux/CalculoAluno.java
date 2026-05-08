package com.example.ulissesdasilvabembem.Aux;

import com.example.ulissesdasilvabembem.model.Aluno;

import java.util.List;

public class CalculoAluno {
    public double calcularPercentual(Aluno aluno) {
        if (aluno == null ||
                aluno.getCount() == 0 ||
                aluno.getResponses() == null ||
                aluno.getSolution() == null) {
            return 0.0;
        }

        int tentativas = aluno.getCount() * 5;
        int somaDeAcertos = 0;
        List<String> respostaCorreta = aluno.getSolution();

        for (List<String> resposta : aluno.getResponses()) {
            for (int i = 0; i < 5 && i < resposta.size() && i < respostaCorreta.size(); i++) {
                if (resposta.get(i).equals(respostaCorreta.get(i))) {
                    somaDeAcertos++;
                }
            }
        }

        return (somaDeAcertos * 100.0) / tentativas;
    }
}

//Para criar mais um fragmento para mostrar a estatistica.
//Adicionar novo item de estatistica no activity_main_drawer
//        <item
//android:id="@+id/nav_estatisticas"
//android:icon="@drawable/ic_estatisticas"
//android:title="@string/estatisticas_turma" />
//
//Adicione no strings.xml:
//<string name="estatisticas_turma">Estatísticas da Turma</string>
//
//Atualizar Navigation no activity_main.xmlAdicione o novo ID no AppBarConfiguration:
//
//mAppBarConfiguration = new AppBarConfiguration.Builder(
//        R.id.nav_lista_geral,
//        R.id.nav_consulta,
//        R.id.nav_estatisticas)   // ← adicionado
//        .setOpenableLayout(drawer)
//        .build();
//
//Criar o Fragment de EstatísticasEstatisticasFragment.javajava
//
//package com.example.ulissesdasilvabembem.ui.estatisticas;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import androidx.annotation.NonNull;
//import androidx.fragment.app.Fragment;
//import androidx.lifecycle.ViewModelProvider;
//
//import com.example.ulissesdasilvabembem.SharedViewModel;
//import com.example.ulissesdasilvabembem.databinding.FragmentEstatisticasBinding;
//import com.example.ulissesdasilvabembem.model.Aluno;
//
//import java.util.List;
//import java.util.Locale;
//
//public class EstatisticasFragment extends Fragment {
//
//    private FragmentEstatisticasBinding binding;
//    private SharedViewModel sharedViewModel;
//
//    @Override
//    public View onCreateView(@NonNull LayoutInflater inflater,
//                             ViewGroup container, Bundle savedInstanceState) {
//
//        sharedViewModel = new ViewModelProvider(this).get(SharedViewModel.class);
//        binding = FragmentEstatisticasBinding.inflate(inflater, container, false);
//
//        observarEstatisticas();
//
//        // Força carregamento caso ainda não tenha sido feito
//        sharedViewModel.carregarDados();
//
//        return binding.getRoot();
//    }
//
//    private void observarEstatisticas() {
//        sharedViewModel.getAlunosLiveData().observe(getViewLifecycleOwner(), alunos -> {
//            if (alunos != null && !alunos.isEmpty()) {
//                calcularEstatisticas(alunos);
//            }
//        });
//    }
//
//    private void calcularEstatisticas(List<Aluno> alunos) {
//        int totalAlunos = alunos.size();
//        double somaPercentuais = 0.0;
//        Aluno melhorAluno = alunos.get(0);
//        Aluno piorAluno = alunos.get(0);
//
//        for (Aluno aluno : alunos) {
//            double perc = sharedViewModel.calcularPercentual(aluno); // método que vamos adicionar no ViewModel
//
//            somaPercentuais += perc;
//
//            if (perc > sharedViewModel.calcularPercentual(melhorAluno)) {
//                melhorAluno = aluno;
//            }
//            if (perc < sharedViewModel.calcularPercentual(piorAluno)) {
//                piorAluno = aluno;
//            }
//        }
//
//        double mediaTurma = somaPercentuais / totalAlunos;
//
//        // Preenche os campos
//        binding.tvTotalAlunos.setText(String.valueOf(totalAlunos));
//        binding.tvMediaTurma.setText(String.format(Locale.getDefault(), "%.2f%%", mediaTurma));
//        binding.tvMelhorAluno.setText(melhorAluno.getPerson() + " (" + String.format(Locale.getDefault(), "%.2f%%", sharedViewModel.calcularPercentual(melhorAluno)) + ")");
//        binding.tvPiorAluno.setText(piorAluno.getPerson() + " (" + String.format(Locale.getDefault(), "%.2f%%", sharedViewModel.calcularPercentual(piorAluno)) + ")");
//    }
//
//    @Override
//    public void onDestroyView() {
//        super.onDestroyView();
//        binding = null;
//    }
//}
//
//4. Layout do Fragment de Estatísticas (fragment_estatisticas.xml)xml
//
//<?xml version="1.0" encoding="utf-8"?>
//<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
//android:layout_width="match_parent"
//android:layout_height="match_parent"
//android:orientation="vertical"
//android:padding="16dp">
//
//    <TextView
//android:layout_width="match_parent"
//android:layout_height="wrap_content"
//android:text="Estatísticas da Turma"
//android:textSize="24sp"
//android:textStyle="bold"
//android:gravity="center"
//android:layout_marginBottom="24dp"/>
//
//    <androidx.cardview.widget.CardView
//android:layout_width="match_parent"
//android:layout_height="wrap_content"
//android:layout_marginBottom="16dp">
//
//        <LinearLayout android:layout_width="match_parent" android:layout_height="wrap_content"
//android:orientation="vertical" android:padding="16dp">
//
//            <TextView android:text="Total de Alunos" android:textSize="16sp"/>
//            <TextView android:id="@+id/tvTotalAlunos" android:textSize="28sp" android:textStyle="bold"/>
//        </LinearLayout>
//    </androidx.cardview.widget.CardView>
//
//    <androidx.cardview.widget.CardView
//android:layout_width="match_parent"
//android:layout_height="wrap_content"
//android:layout_marginBottom="16dp">
//
//        <LinearLayout android:layout_width="match_parent" android:layout_height="wrap_content"
//android:orientation="vertical" android:padding="16dp">
//
//            <TextView android:text="Média da Turma" android:textSize="16sp"/>
//            <TextView android:id="@+id/tvMediaTurma" android:textSize="28sp" android:textStyle="bold"/>
//        </LinearLayout>
//    </androidx.cardview.widget.CardView>
//
//    <androidx.cardview.widget.CardView
//android:layout_width="match_parent"
//android:layout_height="wrap_content"
//android:layout_marginBottom="16dp">
//
//        <LinearLayout android:layout_width="match_parent" android:layout_height="wrap_content"
//android:orientation="vertical" android:padding="16dp">
//
//            <TextView android:text="Melhor Aluno" android:textSize="16sp"/>
//            <TextView android:id="@+id/tvMelhorAluno" android:textSize="18sp" android:textStyle="bold"/>
//        </LinearLayout>
//    </androidx.cardview.widget.CardView>
//
//    <androidx.cardview.widget.CardView
//android:layout_width="match_parent"
//android:layout_height="wrap_content">
//
//        <LinearLayout android:layout_width="match_parent" android:layout_height="wrap_content"
//android:orientation="vertical" android:padding="16dp">
//
//            <TextView android:text="Pior Aluno" android:textSize="16sp"/>
//            <TextView android:id="@+id/tvPiorAluno" android:textSize="18sp" android:textStyle="bold"/>
//        </LinearLayout>
//    </androidx.cardview.widget.CardView>
//
//</LinearLayout>
//
//        5. Adicionar métodos no SharedViewModelAdicione estes métodos na classe SharedViewModel:java
//
//// Método público para o fragment usar
//public double calcularPercentual(Aluno aluno) {
//    return calculoAluno.calcularPercentual(aluno);
//}
//
//// Opcional: método para atualizar dados manualmente
//public void atualizarDados() {
//    alunosLiveData.setValue(null); // força recarregar
//    carregarDados();
//}
//
//6. Floating Action Button (FAB) + Menu de 3 pontinhosNo arquivo app_bar_main.xml (dentro da Toolbar), adicione:xml
//
//        <com.google.android.material.floatingactionbutton.FloatingActionButton
//android:id="@+id/fab"
//android:layout_width="wrap_content"
//android:layout_height="wrap_content"
//android:layout_gravity="bottom|end"
//android:layout_margin="16dp"
//android:src="@android:drawable/ic_menu_rotate"
//app:backgroundTint="@color/verde" />
//
//No MainActivity.java, adicione no onCreate:java
//
//// FAB - Atualizar dados
//binding.appBarMain.fab.setOnClickListener(v -> {
//        sharedViewModel.atualizarDados();   // você precisa expor o ViewModel ou usar outro jeito
//    Toast.makeText(this, "Atualizando dados...", Toast.LENGTH_SHORT).show();
//});
//
//Para o menu de 3 pontinhos, no onCreateOptionsMenu do MainActivity:java
//
//@Override
//public boolean onCreateOptionsMenu(Menu menu) {
//    getMenuInflater().inflate(R.menu.main, menu);
//    return true;
//}
//
//@Override
//public boolean onOptionsItemSelected(@NonNull MenuItem item) {
//    if (item.getItemId() == R.id.action_atualizar) {
//        sharedViewModel.atualizarDados();
//        return true;
//    }
//    return super.onOptionsItemSelected(item);
//}
//
//Crie o menu res/menu/main.xml:xml
//
//<?xml version="1.0" encoding="utf-8"?>
//<menu xmlns:android="http://schemas.android.com/apk/res/android"
//xmlns:app="http://schemas.android.com/apk/res-auto">
//
//    <item
//android:id="@+id/action_atualizar"
//android:title="Atualizar Dados"
//app:showAsAction="never" />
//</menu>
//
//        1. SharedViewModel atualizado (versão final recomendada)java
//
//package com.example.ulissesdasilvabembem;
//
//import androidx.lifecycle.LiveData;
//import androidx.lifecycle.MutableLiveData;
//import androidx.lifecycle.ViewModel;
//
//import com.example.ulissesdasilvabembem.Aux.CalculoAluno;
//import com.example.ulissesdasilvabembem.model.Aluno;
//import com.example.ulissesdasilvabembem.repositorio.AlunoRepository;
//
//import java.util.List;
//
//public class SharedViewModel extends ViewModel {
//
//    private final AlunoRepository repository;
//    private final CalculoAluno calculoAluno;
//
//    private final MutableLiveData<List<Aluno>> alunosLiveData = new MutableLiveData<>();
//    private final MutableLiveData<String> mensagemLiveData = new MutableLiveData<>();
//    private final MutableLiveData<Aluno> alunoSelecionado = new MutableLiveData<>();
//    private final MutableLiveData<Double> percentualAcerto = new MutableLiveData<>();
//
//    public SharedViewModel() {
//        repository = new AlunoRepository();
//        calculoAluno = new CalculoAluno();
//        carregarDados();
//    }
//
//    // ====================== LIVE DATA ======================
//    public LiveData<List<Aluno>> getAlunosLiveData() {
//        return alunosLiveData;
//    }
//
//    public LiveData<String> getMensagem() {
//        return mensagemLiveData;
//    }
//
//    public LiveData<Aluno> getAlunoSelecionado() {
//        return alunoSelecionado;
//    }
//
//    public LiveData<Double> getPercentualAcerto() {
//        return percentualAcerto;
//    }
//
//    // ====================== MÉTODOS ======================
//    public void carregarDados() {
//        repository.getAllAlunos(alunos -> {
//            if (alunos != null && !alunos.isEmpty()) {
//                alunosLiveData.postValue(alunos);
//            } else {
//                // Se não tem dados locais, baixa da internet
//                repository.carregarDoGitHub(new AlunoRepository.Callback() {
//                    @Override
//                    public void sucesso(List<Aluno> lista) {
//                        alunosLiveData.postValue(lista);
//                    }
//
//                    @Override
//                    public void erro(String msg) {
//                        mensagemLiveData.postValue(msg);
//                    }
//                });
//            }
//        });
//    }
//
//    public void atualizarDados() {
//        mensagemLiveData.postValue("Atualizando dados...");
//        repository.atualizarDoGitHub(new AlunoRepository.Callback() {
//            @Override
//            public void sucesso(List<Aluno> lista) {
//                alunosLiveData.postValue(lista);
//                mensagemLiveData.postValue("Dados atualizados com sucesso!");
//            }
//
//            @Override
//            public void erro(String msg) {
//                mensagemLiveData.postValue("Erro ao atualizar: " + msg);
//            }
//        });
//    }
//
//    public void consultarPorNumero(int numero) {
//        List<Aluno> lista = alunosLiveData.getValue();
//        if (lista == null || lista.isEmpty()) {
//            alunoSelecionado.postValue(null);
//            return;
//        }
//
//        for (Aluno aluno : lista) {
//            if (aluno.getNumber() == numero) {
//                alunoSelecionado.postValue(aluno);
//                percentualAcerto.postValue(calculoAluno.calcularPercentual(aluno));
//                return;
//            }
//        }
//        alunoSelecionado.postValue(null);
//    }
//
//    // Método público para ser usado no EstatisticasFragment
//    public double calcularPercentual(Aluno aluno) {
//        return calculoAluno.calcularPercentual(aluno);
//    }
//
//    @Override
//    protected void onCleared() {
//        super.onCleared();
//        repository.close();
//    }
//}
//
//2. Room - Configuração Completa (como opção extra)a) Adicionar dependências no build.gradle (app)gradle
//
//dependencies {
//    implementation "androidx.room:room-runtime:2.6.1"
//    annotationProcessor "androidx.room:room-compiler:2.6.1"
//    implementation "androidx.room:room-ktx:2.6.1"   // opcional, mas útil
//}
//
//b) Entityjava
//
//package com.example.ulissesdasilvabembem.model;
//
//import androidx.room.Entity;
//import androidx.room.PrimaryKey;
//import androidx.room.TypeConverters;
//import java.util.List;
//
//@Entity(tableName = "alunos")
//@TypeConverters(Converters.class)
//public class Aluno {
//
//    @PrimaryKey
//    private Integer number;
//    private String person;
//    private Integer count;
//    private List<List<String>> responses;
//    private List<String> solution;
//
//    // Getters e Setters (manter os que você já tem)
//    public Integer getNumber() { return number; }
//    public void setNumber(Integer number) { this.number = number; }
//
//    public String getPerson() { return person; }
//    public void setPerson(String person) { this.person = person; }
//
//    public Integer getCount() { return count; }
//    public void setCount(Integer count) { this.count = count; }
//
//    public List<List<String>> getResponses() { return responses; }
//    public void setResponses(List<List<String>> responses) { this.responses = responses; }
//
//    public List<String> getSolution() { return solution; }
//    public void setSolution(List<String> solution) { this.solution = solution; }
//}
//
//c) TypeConverter (para salvar Listas)java
//
//package com.example.ulissesdasilvabembem.model;
//
//import androidx.room.TypeConverter;
//import com.google.gson.Gson;
//import com.google.gson.reflect.TypeToken;
//import java.lang.reflect.Type;
//import java.util.List;
//
//public class Converters {
//
//    private static final Gson gson = new Gson();
//
//    @TypeConverter
//    public static String fromListToString(List<List<String>> list) {
//        return gson.toJson(list);
//    }
//
//    @TypeConverter
//    public static List<List<String>> fromStringToList(String value) {
//        Type type = new TypeToken<List<List<String>>>() {}.getType();
//        return gson.fromJson(value, type);
//    }
//
//    @TypeConverter
//    public static String fromStringListToString(List<String> list) {
//        return gson.toJson(list);
//    }
//
//    @TypeConverter
//    public static List<String> fromStringToStringList(String value) {
//        Type type = new TypeToken<List<String>>() {}.getType();
//        return gson.fromJson(value, type);
//    }
//}
//
//d) DAOjava
//
//package com.example.ulissesdasilvabembem.repositorio.dao;
//
//import androidx.room.Dao;
//import androidx.room.Insert;
//import androidx.room.OnConflictStrategy;
//import androidx.room.Query;
//import com.example.ulissesdasilvabembem.model.Aluno;
//import java.util.List;
//
//@Dao
//public interface AlunoDao {
//
//    @Query("SELECT * FROM alunos")
//    List<Aluno> getAll();
//
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    void insertAll(List<Aluno> alunos);
//
//    @Query("DELETE FROM alunos")
//    void deleteAll();
//}
//
//e) Databasejava
//
//package com.example.ulissesdasilvabembem.repositorio;
//
//import android.content.Context;
//import androidx.room.Database;
//import androidx.room.Room;
//import androidx.room.RoomDatabase;
//import com.example.ulissesdasilvabembem.model.Aluno;
//import com.example.ulissesdasilvabembem.repositorio.dao.AlunoDao;
//
//@Database(entities = {Aluno.class}, version = 1, exportSchema = false)
//public abstract class AppDatabase extends RoomDatabase {
//
//    public abstract AlunoDao alunoDao();
//
//    private static volatile AppDatabase INSTANCE;
//
//    public static AppDatabase getDatabase(final Context context) {
//        if (INSTANCE == null) {
//            synchronized (AppDatabase.class) {
//                if (INSTANCE == null) {
//                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
//                                    AppDatabase.class, "aluno_database")
//                            .build();
//                }
//            }
//        }
//        return INSTANCE;
//    }
//}
//
//AlunoRepository.java (versão final recomendada)java
//
//package com.example.ulissesdasilvabembem.repositorio;
//
//import android.app.Application;
//import android.util.Log;
//
//import com.example.ulissesdasilvabembem.conexao.Conexao;
//import com.example.ulissesdasilvabembem.conexao.Conversao;
//import com.example.ulissesdasilvabembem.model.Aluno;
//import com.example.ulissesdasilvabembem.repositorio.dao.AlunoDao;
//import com.google.gson.Gson;
//import com.google.gson.reflect.TypeToken;
//
//import java.io.InputStream;
//import java.lang.reflect.Type;
//import java.util.List;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//
//public class AlunoRepository {
//
//    private static final String TAG = "AlunoRepository";
//    private static final String URL = "https://raw.githubusercontent.com/ubembem/DispositivosMoveis2/main/db.json";
//
//    private final AlunoDao alunoDao;
//    private final ExecutorService executorService;
//
//    public AlunoRepository(Application application) {
//        AppDatabase db = AppDatabase.getDatabase(application);
//        this.alunoDao = db.alunoDao();
//        this.executorService = Executors.newSingleThreadExecutor();
//    }
//
//    // Interface de callback
//    public interface Callback {
//        void sucesso(List<Aluno> alunos);
//        void erro(String mensagem);
//    }
//
//    // ====================== MÉTODOS PÚBLICOS ======================
//
//    /**
//     * Tenta pegar do Room primeiro.
//     * Se não tiver dados, baixa do GitHub e salva.
//     */
//    public void getAllAlunos(Callback callback) {
//        executorService.execute(() -> {
//            try {
//                List<Aluno> alunosLocais = alunoDao.getAll();
//
//                if (alunosLocais != null && !alunosLocais.isEmpty()) {
//                    Log.i(TAG, "Dados carregados do Room (" + alunosLocais.size() + " alunos)");
//                    callback.sucesso(alunosLocais);
//                } else {
//                    Log.i(TAG, "Banco local vazio. Baixando do GitHub...");
//                    carregarDoGitHub(callback);
//                }
//            } catch (Exception e) {
//                Log.e(TAG, "Erro ao buscar no Room", e);
//                callback.erro("Erro ao acessar banco local");
//            }
//        });
//    }
//
//    /**
//     * Força atualização dos dados do GitHub e salva no Room
//     */
//    public void atualizarDoGitHub(Callback callback) {
//        executorService.execute(() -> {
//            carregarDoGitHub(lista -> {
//                if (lista != null) {
//                    // Limpa o banco antigo e insere os novos dados
//                    alunoDao.deleteAll();
//                    alunoDao.insertAll(lista);
//                    Log.i(TAG, "Dados atualizados e salvos no Room");
//                }
//                callback.sucesso(lista);
//            });
//        });
//    }
//
//    /**
//     * Carrega dados diretamente do GitHub (sem salvar)
//     */
//    public void carregarDoGitHub(Callback callback) {
//        executorService.execute(() -> {
//            InputStream inputStream = null;
//            try {
//                Conexao conexao = new Conexao();
//                inputStream = conexao.obterRespostaHTTP(URL);
//
//                if (inputStream == null) {
//                    callback.erro("Não foi possível conectar ao servidor");
//                    return;
//                }
//
//                Conversao conversao = new Conversao();
//                String jsonString = conversao.converter(inputStream);
//
//                if (jsonString == null || jsonString.trim().isEmpty()) {
//                    callback.erro("Resposta vazia do servidor");
//                    return;
//                }
//
//                Gson gson = new Gson();
//                Type type = new TypeToken<List<Aluno>>() {}.getType();
//                List<Aluno> alunos = gson.fromJson(jsonString, type);
//
//                if (alunos == null || alunos.isEmpty()) {
//                    callback.erro("Nenhum aluno encontrado");
//                    return;
//                }
//
//                // Salva no Room automaticamente
//                alunoDao.deleteAll();
//                alunoDao.insertAll(alunos);
//
//                Log.i(TAG, "Dados baixados do GitHub e salvos no Room (" + alunos.size() + " alunos)");
//                callback.sucesso(alunos);
//
//            } catch (Exception e) {
//                Log.e(TAG, "Erro ao baixar do GitHub", e);
//                callback.erro("Erro ao baixar dados: " + e.getMessage());
//            } finally {
//                if (inputStream != null) {
//                    try { inputStream.close(); } catch (Exception ignored) {}
//                }
//            }
//        });
//    }
//
//    // Fechar executor quando o ViewModel for destruído
//    public void close() {
//        executorService.shutdown();
//    }
//}
//
//Como usar no SharedViewModel (já atualizado anteriormente)No construtor do SharedViewModel:java
//
//public SharedViewModel() {
//    // repository = new AlunoRepository();   ← antiga versão
//    repository = new AlunoRepository(getApplication());  // ← nova versão com Application
//    ...
//}
//
//Importante: Como SharedViewModel agora recebe Application, você precisa mudar a criação do ViewModel no ViewModelProvider:
//        Nos fragments, use:java
//
//        sharedViewModel = new ViewModelProvider(this,
//        ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().getApplication()))
//        .get(SharedViewModel.class);
//
//1. SharedViewModel atualizado (versão final com Room + AndroidViewModel)java
//
//package com.example.ulissesdasilvabembem;
//
//import android.app.Application;
//import androidx.annotation.NonNull;
//import androidx.lifecycle.AndroidViewModel;
//import androidx.lifecycle.LiveData;
//import androidx.lifecycle.MutableLiveData;
//
//import com.example.ulissesdasilvabembem.Aux.CalculoAluno;
//import com.example.ulissesdasilvabembem.model.Aluno;
//import com.example.ulissesdasilvabembem.repositorio.AlunoRepository;
//
//import java.util.List;
//
//public class SharedViewModel extends AndroidViewModel {
//
//    private final AlunoRepository repository;
//    private final CalculoAluno calculoAluno;
//
//    private final MutableLiveData<List<Aluno>> alunosLiveData = new MutableLiveData<>();
//    private final MutableLiveData<String> mensagemLiveData = new MutableLiveData<>();
//    private final MutableLiveData<Aluno> alunoSelecionado = new MutableLiveData<>();
//    private final MutableLiveData<Double> percentualAcerto = new MutableLiveData<>();
//
//    public SharedViewModel(@NonNull Application application) {
//        super(application);
//        repository = new AlunoRepository(application);
//        calculoAluno = new CalculoAluno();
//        carregarDados();
//    }
//
//    // ====================== LIVE DATA ======================
//    public LiveData<List<Aluno>> getAlunosLiveData() {
//        return alunosLiveData;
//    }
//
//    public LiveData<String> getMensagem() {
//        return mensagemLiveData;
//    }
//
//    public LiveData<Aluno> getAlunoSelecionado() {
//        return alunoSelecionado;
//    }
//
//    public LiveData<Double> getPercentualAcerto() {
//        return percentualAcerto;
//    }
//
//    // ====================== MÉTODOS ======================
//    public void carregarDados() {
//        repository.getAllAlunos(new AlunoRepository.Callback() {
//            @Override
//            public void sucesso(List<Aluno> alunos) {
//                alunosLiveData.postValue(alunos);
//            }
//
//            @Override
//            public void erro(String mensagem) {
//                mensagemLiveData.postValue(mensagem);
//            }
//        });
//    }
//
//    public void atualizarDados() {
//        mensagemLiveData.postValue("Atualizando dados do servidor...");
//
//        repository.atualizarDoGitHub(new AlunoRepository.Callback() {
//            @Override
//            public void sucesso(List<Aluno> alunos) {
//                alunosLiveData.postValue(alunos);
//                mensagemLiveData.postValue("Dados atualizados com sucesso!");
//            }
//
//            @Override
//            public void erro(String mensagem) {
//                mensagemLiveData.postValue("Erro ao atualizar: " + mensagem);
//            }
//        });
//    }
//
//    public void consultarPorNumero(int numero) {
//        List<Aluno> lista = alunosLiveData.getValue();
//        if (lista == null || lista.isEmpty()) {
//            alunoSelecionado.postValue(null);
//            return;
//        }
//
//        for (Aluno aluno : lista) {
//            if (aluno.getNumber() == numero) {
//                alunoSelecionado.postValue(aluno);
//                percentualAcerto.postValue(calculoAluno.calcularPercentual(aluno));
//                return;
//            }
//        }
//        alunoSelecionado.postValue(null);
//    }
//
//    public double calcularPercentual(Aluno aluno) {
//        return calculoAluno.calcularPercentual(aluno);
//    }
//
//    @Override
//    protected void onCleared() {
//        super.onCleared();
//        repository.close();
//    }
//}
//
//2. MainActivity com FAB + Menu de 3 pontinhosjava
//
//package com.example.ulissesdasilvabembem;
//
//import android.os.Bundle;
//import android.view.Menu;
//import android.view.MenuItem;
//import android.widget.Toast;
//
//import androidx.annotation.NonNull;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.lifecycle.ViewModelProvider;
//import androidx.navigation.NavController;
//import androidx.navigation.Navigation;
//import androidx.navigation.ui.AppBarConfiguration;
//import androidx.navigation.ui.NavigationUI;
//
//import com.example.ulissesdasilvabembem.databinding.ActivityMainBinding;
//
//public class MainActivity extends AppCompatActivity {
//
//    private AppBarConfiguration mAppBarConfiguration;
//    private ActivityMainBinding binding;
//    private SharedViewModel sharedViewModel;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//
//        binding = ActivityMainBinding.inflate(getLayoutInflater());
//        setContentView(binding.getRoot());
//
//        setSupportActionBar(binding.appBarMain.toolbar);
//
//        // Configuração do Navigation Drawer
//        DrawerLayout drawer = binding.drawerLayout;
//        NavigationView navigationView = binding.navView;
//
//        mAppBarConfiguration = new AppBarConfiguration.Builder(
//                R.id.nav_lista_geral,
//                R.id.nav_consulta,
//                R.id.nav_estatisticas)
//                .setOpenableLayout(drawer)
//                .build();
//
//        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
//        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
//        NavigationUI.setupWithNavController(navigationView, navController);
//
//        // Inicializa o SharedViewModel
//        sharedViewModel = new ViewModelProvider(this,
//                ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication()))
//                .get(SharedViewModel.class);
//
//        // ====================== FAB ======================
//        binding.appBarMain.fab.setOnClickListener(view -> {
//            sharedViewModel.atualizarDados();
//            Toast.makeText(this, "Atualizando dados...", Toast.LENGTH_SHORT).show();
//        });
//    }
//
//    // ====================== MENU DE 3 PONTINHOS ======================
//    @Override
//    public boolean onCreateOptionsMenu(Menu menu) {
//        getMenuInflater().inflate(R.menu.main, menu);
//        return true;
//    }
//
//    @Override
//    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
//        if (item.getItemId() == R.id.action_atualizar) {
//            sharedViewModel.atualizarDados();
//            return true;
//        }
//        return super.onOptionsItemSelected(item);
//    }
//
//    @Override
//    public boolean onSupportNavigateUp() {
//        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
//        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
//                || super.onSupportNavigateUp();
//    }
//}
//
//3. Arquivos necessários adicionaisa) app_bar_main.xml (adicione o FAB)xml
//
//<com.google.android.material.floatingactionbutton.FloatingActionButton
//android:id="@+id/fab"
//android:layout_width="wrap_content"
//android:layout_height="wrap_content"
//android:layout_gravity="bottom|end"
//android:layout_margin="16dp"
//android:src="@android:drawable/ic_menu_rotate"
//app:backgroundTint="@color/verde"
//app:tint="@android:color/white" />
//
//b) main.xml (menu de 3 pontinhos)xml
//
//<?xml version="1.0" encoding="utf-8"?>
//<menu xmlns:android="http://schemas.android.com/apk/res/android"
//xmlns:app="http://schemas.android.com/apk/res-auto">
//
//    <item
//android:id="@+id/action_atualizar"
//android:title="Atualizar Dados"
//app:showAsAction="never" />
//</menu>
//
//Como usar nos Fragments (exemplo no ConsultaFragment e EstatisticasFragment)java
//
//sharedViewModel = new ViewModelProvider(this,
//                                        ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().getApplication()))
//        .get(SharedViewModel.class);