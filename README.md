# Factory Method Pattern - Sistema de Transportes 🚚✈️🚢🚴

Um projeto educativo em **Java puro** desenvolvido para aprender e demonstrar na prática o padrão de projeto **Factory Method** (Padrão de Criação).

## 📋 Sobre o Projeto

Este é um **projeto de estudos** que implementa um sistema de logística de transportes utilizando o padrão Factory Method. O objetivo é entender como este padrão funciona no mundo real e seus benefícios práticos.

### O que aprendi com Factory Method?

O padrão Factory Method resolve o problema de criar objetos sem acoplamento direto às classes concretas. Neste projeto consegui aprender:

- ✅ **Desacoplamento**: Separar a criação do uso de objetos
- ✅ **Flexibilidade**: Adicionar novos tipos sem modificar código existente
- ✅ **Princípio Open/Closed**: Aberto para extensão, fechado para modificação
- ✅ **Polimorfismo**: Como interfaces simplificam a vida

## 🏗️ Arquitetura

### Estrutura de Classes

```
Transport (Interface)
    ├── Bicycle (Entrega local)
    ├── Truck (Distribuição regional)
    ├── Airplane (Entrega rápida)
    └── Ship (Carga pesada/internacional)

TransportFactory
    └── createTransport(String type) → Transport

Main
    └── Demonstração prática
```

### Componentes

| Componente | Descrição |
|---|---|
| **Transport** | Interface que define o contrato para todos os transportes |
| **Bicycle** | Transporte leve para entregas locais (R$ 10) |
| **Truck** | Transporte para grande volume (R$ 150) |
| **Airplane** | Transporte rápido para entregas urgentes (R$ 500) |
| **Ship** | Transporte econômico para cargas internacionais (R$ 50) |
| **TransportFactory** | Factory que cria instâncias de transportes |
| **Main** | Aplicação de console com cenários práticos |

## 🚀 Como Executar

### Pré-requisitos
- Java 8 ou superior
- Um compilador Java (javac)

### Compilação
```bash
cd src
javac *.java
```

### Execução
```bash
java Main
```

## 📊 Saída Esperada

O programa exibe:

1. **Criação de Transportes**: Demonstra como a factory cria cada tipo
2. **Comparação de Opções**: Tabela comparativa de custo, tempo e aplicação
3. **Cenários Práticos**: Casos de uso reais de cada transporte

```
=== FACTORY METHOD PATTERN ===

--- Criando diferentes transportes via Factory ---

Tipo: BICYCLE
🚴 Bicicleta entregando Pacote para Destino
   Carga: Leve | Rota: Via cicloviária (sustentável)
Custo: R$ 10.0
Tempo: 2 horas

[... mais transportes ...]

--- Comparação de Opções ---

Transporte  | Custo    | Tempo  | Melhor para
----------- | -------- | ------ | ---------------
Bicycle     | R$ 10    | 2h     | Leve/Local
Truck       | R$ 150   | 48h    | Grande volume
Airplane    | R$ 500   | 6h     | Rápido/Urgente
Ship        | R$ 50    | 120h   | Internacional
```

## 💡 Conceitos Demonstrados

### 1. **Encapsulamento da Criação**
```java
Transport transporte = TransportFactory.createTransport("truck");
```
O cliente não conhece a classe concreta `Truck`, apenas interage com a interface `Transport`.

### 2. **Polimorfismo**
Cada implementação de `Transport` tem seu próprio comportamento:
```java
transporte.deliver(pacote, destino);  // Comportamento varia por tipo
transporte.getCost();                  // Custo diferente para cada transporte
```

### 3. **Extensibilidade**
Para adicionar novo transporte (ex: Drone):
1. Criar classe `Drone implements Transport`
2. Adicionar case na `TransportFactory`
3. Nenhuma mudança no código cliente! ✨

## 🎓 O que Aprendi Desenvolvendo Este Projeto

- ✅ Como implementar corretamente o padrão Factory Method
- ✅ Interfaces em Java e seu poder de abstração
- ✅ Polimorfismo em ação com diferentes implementações
- ✅ Encapsulamento da lógica de criação
- ✅ Princípios SOLID (especialmente Open/Closed Principle)
- ✅ Design Patterns aplicado a um exemplo real e prático

## 📚 Exemplo de Uso

```java
// Simples assim!
Transport bicicleta = TransportFactory.createTransport("bicycle");
bicicleta.deliver("Documento urgente", "Centro da cidade");

Transport caminhao = TransportFactory.createTransport("truck");
caminhao.deliver("1000 unidades", "Rio de Janeiro");
```

## 🔧 Estendendo o Projeto

Adicionar um novo tipo de transporte é muito simples:

```java
// 1. Criar a classe
public class Drone implements Transport {
    public void deliver(String packageName, String destination) {
        System.out.println("🛸 Drone entregando " + packageName);
    }
    public double getCost() { return 200.0; }
    public int getEstimatedTime() { return 1; }
}

// 2. Adicionar ao Factory
case "drone":
    return new Drone();

// 3. Pronto! Funciona automaticamente
```