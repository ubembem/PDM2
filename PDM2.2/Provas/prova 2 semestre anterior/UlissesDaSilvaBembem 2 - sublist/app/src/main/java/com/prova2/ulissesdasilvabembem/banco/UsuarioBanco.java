package com.prova2.ulissesdasilvabembem.banco;

import android.app.Application;
import com.prova2.ulissesdasilvabembem.model.Usuario;
import java.util.List;

public class UsuarioBanco {
    private UsuarioDao dao;

    public UsuarioBanco(Application application) {
        Banco db = Banco.getInstance(application);
        dao = db.getUsuarioDao();
    }

    public void salvarNoBanco(Usuario usuario) {
        dao.insert(usuario);
    }

    public List<Usuario> buscarTodosDoBanco() {
        return dao.listAll();
    }
}
