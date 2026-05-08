package com.prova2.ulissesdasilvabembem.banco;

import android.app.Application;
import com.prova2.ulissesdasilvabembem.model.Personagem;
import java.util.List;

public class PersonagemBanco {
    private PersonagemDao dao;

    public PersonagemBanco(Application application) {
        Banco db = Banco.getInstance(application);
        dao = db.getPersonagemDao();
    }

    public void salvarNoBanco(List<Personagem> lista) {
        dao.insertAll(lista);
    }

    public List<Personagem> buscarTodosDoBanco() {
        return dao.listAll();
    }
}
