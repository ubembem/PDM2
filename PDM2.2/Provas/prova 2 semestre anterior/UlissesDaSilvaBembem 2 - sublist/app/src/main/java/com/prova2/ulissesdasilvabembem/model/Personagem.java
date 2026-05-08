package com.prova2.ulissesdasilvabembem.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

@Entity(tableName = "personagem")
public class Personagem {

    @PrimaryKey
    @SerializedName("_id")
    @Expose
    private Integer id;
    @SerializedName("name")
    @Expose
    private String name;
    @SerializedName("imageUrl")
    @Expose
    private String imageUrl;

    /**
     * No args constructor for use in serialization
     *
     */
    public Personagem() {
    }

    public Personagem(Integer id, String name, String imageUrl) {
        super();
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

//    public int calcularValorDaHabilidade(){
//        int valor = 0;
//        String nomeProvisorio = name.toLowerCase().trim();
//        //terminar depois o metodo se eu nao lembra qual é certinho fazer com um arraydeString e um for
//        if(nomeProvisorio.contains("a") || nomeProvisorio.contains("e") || nomeProvisorio.contains("i") || nomeProvisorio.contains("o") || nomeProvisorio.contains("u")){
//            valor = valor+5;
//        }else{
//            valor = valor+10;
//        }
//        return valor;
//    }

}