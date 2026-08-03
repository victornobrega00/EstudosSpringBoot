package com.victor.estudos.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}
