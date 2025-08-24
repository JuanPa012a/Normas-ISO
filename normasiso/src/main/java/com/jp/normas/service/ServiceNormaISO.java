package com.jp.normas.service;

import java.util.List;

import com.jp.normas.model.NormaISO;

public interface ServiceNormaISO {
    void guardarNorma(NormaISO norma);
    NormaISO leerNorma(String codigo);
    void eliminarNorma(String codigo);
    List<NormaISO> obtenerNormas();
}
