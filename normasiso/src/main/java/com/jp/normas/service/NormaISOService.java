package com.jp.normas.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.jp.normas.model.NormaISO;

public class NormaISOService implements ServiceNormaISO{
    private static final String CARPETA = "normas";

    public NormaISOService(){
        File carpeta = new File(CARPETA);
        if(!carpeta.exists()){
            carpeta.mkdir();
        }
    }

    @Override
    public void guardarNorma(NormaISO norma){
        String nombreArchivo = CARPETA + "/" +norma.getCodigo() + ".niso";
        try(ObjectOutputStream writer = new ObjectOutputStream(new FileOutputStream(nombreArchivo))){
            writer.writeObject(norma);
        } catch (IOException e) {
         
        }
    }
    @Override
    public NormaISO leerNorma(String codigo) {
        String nombreArchivo = CARPETA + "/" + codigo + ".niso";
        try {
            NormaISO norma;
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(nombreArchivo))) {
                norma = (NormaISO) ois.readObject();
            }
            return norma;
        } catch (IOException | ClassNotFoundException e) {
            
        }
        return null;
    }
    @Override
    public void eliminarNorma(String codigo) {
        try {
            Files.deleteIfExists(Paths.get(CARPETA + "/" + codigo + ".niso"));
        } catch (IOException e) {
             
        }
    }

    @Override
    public List<NormaISO> obtenerNormas() {
        List<NormaISO> normas = new ArrayList<>();
        File carpeta = new File(CARPETA);
        if(carpeta.exists() && carpeta.isDirectory()){
            for(File archivo : carpeta.listFiles()){
                if(archivo.getName().endsWith(".niso")){
                    try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))){
                        NormaISO norma = (NormaISO) ois.readObject();
                        normas.add(norma);
                    } catch (FileNotFoundException e) {
                       e.printStackTrace();
                    } catch (IOException | ClassNotFoundException e) {
                        e.printStackTrace();
                    }
                }
            }
        }   
        return normas;
    }


}
