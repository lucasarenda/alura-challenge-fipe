package com.example.TabelaFipe.Principal;

import com.example.TabelaFipe.models.Dados;
import com.example.TabelaFipe.models.DadosModelos;
import com.example.TabelaFipe.models.Veiculo;
import com.example.TabelaFipe.service.ConsumoApi;
import com.example.TabelaFipe.service.ConverteDados;
import java.util.List;

import java.awt.*;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {

        private ConsumoApi consumoApi = new ConsumoApi();

        private ConverteDados conversor = new ConverteDados();


        private Scanner leitura = new Scanner(System.in);


        private final String ENDERECO = "https://parallelum.com.br/fipe/api/v1/";
        private String endereco;
    public void exibeMenu(){
        System.out.println("digite se vc deseja buscar por carros motos ou caminhoes");
        var busca  =  leitura.nextLine();
        if (busca.equalsIgnoreCase("Carros")||busca.equalsIgnoreCase("carros")){
            endereco = ENDERECO+ "carros/marcas/";
        } else if (busca.equalsIgnoreCase("Motos")||busca.equalsIgnoreCase("motos")) {
            endereco = ENDERECO+ "motos/marcas/";
        }else{
            endereco = ENDERECO+ "caminhoes/marcas/";
        }
        var json = consumoApi.obterDados(endereco);
        List<Dados> dados = conversor.obterLista(json, Dados.class);
        dados.forEach(System.out::println);
        System.out.println("Digite o código da marca que vc deseja");
        var codigoMarca  =  leitura.nextLine();
         var enderecoModelos = endereco + codigoMarca + "/modelos";
        json= consumoApi.obterDados(enderecoModelos);
        var dadosModelos = conversor.obterDados(json, DadosModelos.class);
        dadosModelos.modelos().stream()
                .forEach(System.out::println);
        System.out.println("Digite o nome do veiculo que vc deseja");
        var veiculo  =  leitura.nextLine();
        List<Dados> modelos = dadosModelos.modelos().stream()
                .filter(m -> m.nomeMarca().contains(veiculo.toUpperCase()))
                .collect(Collectors.toList());
                modelos.forEach(System.out::println);
        System.out.println("Digite o codigo do veiculo para buscar o valor");
        var codigoVeiculo  =  leitura.nextLine();
        var enderecoAno = endereco + codigoMarca + "/modelos/" +codigoVeiculo+"/anos";
        json= consumoApi.obterDados(enderecoAno);
        List<Dados> anos = conversor.obterLista(json, Dados.class);
        anos.forEach(System.out::println);
        for (int i = 1; i < anos.size(); i++) {
           String codigoAno = anos.get(i).cod();
            var enderecoPreco = endereco + codigoMarca + "/modelos/" +codigoVeiculo+"/anos/" + codigoAno;
            json= consumoApi.obterDados(enderecoPreco);
            Veiculo veiculos = conversor.obterDados(json,Veiculo.class);
            System.out.println(veiculos);
        }
    }
}
