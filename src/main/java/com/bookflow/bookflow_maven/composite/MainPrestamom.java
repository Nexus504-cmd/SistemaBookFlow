package com.bookflow.bookflow_maven.composite;

import com.bookflow.bookflow_maven.entidades.Estante;
import com.bookflow.bookflow_maven.entidades.Seccion;

import java.util.ArrayList;
import java.util.List;

public class MainPrestamom {

    public static void main(String[] args) {
        LectorComposite lector = new LectorComposite(1, "", "", "", "", "", "");
        for (PrestamoComponent pc : lector.listar()) {
            PrestamoComposite pcc = (PrestamoComposite) pc;
            pcc.mostrar();
            for(PrestamoComponent pca : pcc.listar()){
                pca.mostrar();
            }

        }

    }

}
