import java.util.Scanner;

interface Transporte {
    double calcularFrete(double peso, double altura, double largura, double distancia);
}

abstract class Veiculo implements Transporte {
    private int anoFabricacao;
    private String marca;
    private String modelo;
    private String propulsao;

    public int getAnoFabricacao() { return anoFabricacao; }
    public void setAnoFabricacao(int anoFabricacao) { this.anoFabricacao = anoFabricacao; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getPropulsao() { return propulsao; }
    public void setPropulsao(String propulsao) { this.propulsao = propulsao; }
}

class VeiculoTerrestre extends Veiculo {
    private int qtdeRodas;
    private int qtdePortas;
    private String placa;
    private String chassi;

    public int getQtdeRodas() { return qtdeRodas; }
    public void setQtdeRodas(int qtdeRodas) { this.qtdeRodas = qtdeRodas; }

    public int getQtdePortas() { return qtdePortas; }
    public void setQtdePortas(int qtdePortas) { this.qtdePortas = qtdePortas; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getChassi() { return chassi; }
    public void setChassi(String chassi) { this.chassi = chassi; }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return 0;
    }
}

class VeiculoAereo extends Veiculo {
    private String registroAeronauticoBrasileiro;
    private int qtdeMotores;

    public String getRegistroAeronauticoBrasileiro() { return registroAeronauticoBrasileiro; }
    public void setRegistroAeronauticoBrasileiro(String rab) { this.registroAeronauticoBrasileiro = rab; }

    public int getQtdeMotores() { return qtdeMotores; }
    public void setQtdeMotores(int qtdeMotores) { this.qtdeMotores = qtdeMotores; }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return 0;
    }
}

class VeiculoFluvial extends Veiculo {
    private String numeroRegistroMarinha;
    private double boca;
    private double caladoAereo;

    public String getNumeroRegistroMarinha() { return numeroRegistroMarinha; }
    public void setNumeroRegistroMarinha(String numero) { this.numeroRegistroMarinha = numero; }

    public double getBoca() { return boca; }
    public void setBoca(double boca) { this.boca = boca; }

    public double getCaladoAereo() { return caladoAereo; }
    public void setCaladoAereo(double caladoAereo) { this.caladoAereo = caladoAereo; }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return 0;
    }
}

class Caminhao extends VeiculoTerrestre {
    private static final double PRECO_DIESEL = 6.99;

    private int qtdeEixos;
    private double capacidade;
    private String carroceria;

    public int getQtdeEixos() { return qtdeEixos; }
    public void setQtdeEixos(int qtdeEixos) { this.qtdeEixos = qtdeEixos; }

    public double getCapacidade() { return capacidade; }
    public void setCapacidade(double capacidade) { this.capacidade = capacidade; }

    public String getCarroceria() { return carroceria; }
    public void setCarroceria(String carroceria) { this.carroceria = carroceria; }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return (peso + (altura * largura)) * (distancia * PRECO_DIESEL);
    }
}

class Aviao extends VeiculoAereo {
    private static final double PRECO_QUEROSENE = 9.99;

    private double capacidadeCarga;
    private double mtow;

    public double getCapacidadeCarga() { return capacidadeCarga; }
    public void setCapacidadeCarga(double capacidadeCarga) { this.capacidadeCarga = capacidadeCarga; }

    public double getMtow() { return mtow; }
    public void setMtow(double mtow) { this.mtow = mtow; }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return ((peso * peso) * (altura * largura)) * (distancia * PRECO_QUEROSENE);
    }
}

class PortaContainer extends VeiculoFluvial {
    private double capacidadeCargaTeu;
    private String categoria;

    public double getCapacidadeCargaTeu() { return capacidadeCargaTeu; }
    public void setCapacidadeCargaTeu(double capacidadeCargaTeu) { this.capacidadeCargaTeu = capacidadeCargaTeu; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return peso + (altura * largura) * distancia;
    }
}

public class Transportadora {

    public double calcularFretePorVeiculo(Transporte veiculo, double peso, double altura, double largura, double distancia) {
        return veiculo.calcularFrete(peso, altura, largura, distancia);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Transportadora transportadora = new Transportadora();

        System.out.println("=== Sistema de Fretes - Transportadora ===");
        System.out.print("Peso (kg): ");
        double peso = scanner.nextDouble();

        System.out.print("Altura (m): ");
        double altura = scanner.nextDouble();

        System.out.print("Largura (m): ");
        double largura = scanner.nextDouble();

        System.out.print("Distância (km): ");
        double distancia = scanner.nextDouble();

        Caminhao caminhao = new Caminhao();
        Aviao aviao = new Aviao();
        PortaContainer portaContainer = new PortaContainer();

        double freteCaminhao = transportadora.calcularFretePorVeiculo(caminhao, peso, altura, largura, distancia);
        double freteAviao = transportadora.calcularFretePorVeiculo(aviao, peso, altura, largura, distancia);
        double fretePortaContainer = transportadora.calcularFretePorVeiculo(portaContainer, peso, altura, largura, distancia);

        System.out.println("\n=== Resultado dos Fretes ===");
        System.out.printf("Caminhão:       R$ %,.2f%n", freteCaminhao);
        System.out.printf("Avião:          R$ %,.2f%n", freteAviao);
        System.out.printf("Porta-Container:R$ %,.2f%n", fretePortaContainer);

        scanner.close();
    }
}
