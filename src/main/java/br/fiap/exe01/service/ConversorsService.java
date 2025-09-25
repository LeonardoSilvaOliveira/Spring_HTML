package br.fiap.exe01.service;


import org.springframework.stereotype.Service;

@Service
public class ConversorsService {
    public double logicaConversao(double celsius) {
        return celsius * 9 / 5 + 32;
    }
}
