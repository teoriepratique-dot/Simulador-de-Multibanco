# Simulador de Multibanco


Nos últimos anos, com o crescimento da empregabilidade, quer seja no sector público ou privado, bem como o crescimento do comércio, impulsionaram drasticamente a necessidade da circulação das notas financeiras. Facto este que levou à instalação de caixas automáticos, também chamados ATM ou multibanco.
Neste trabalho apresentamos a lógica computacional por trás do funcionamento dos multibancos, baseados em uma linguagem de programação, descrevemos de forma concreta as operações abstratas fornecidas pelo caixa automático.

--I - Fundamentação Teórica
O Multibanco é uma rede interbancária portuguesa que permite realizar operações financeiras como levantamentos, pagamentos e transferências através des caixas automáticos e terminais de pagamento.
O ATM é um aparelho eletrónico que permite a realização de operações bancárias de forma abstrata, interativa, amigável e segura.
I.1- Breve historial do Multibanco
O sistema Multibanco surgiu em SIBS, uma empresa criada pelos bancos portugueses para modernizar os serviços financeiros.
• 1985 – O Multibanco começou a funcionar oficialmente a 2 de setembro de 1985, com cerca de 9 a 12 máquinas instaladas em cidades como Lisboa e Porto. 
• Inicialmente, permitia apenas operações básicas, como: 
1.	Levantar dinheiro; 
2.	Consultar saldo; 
3.	Alterar o PIN; 
• Décadas seguintes – O sistema expandiu rapidamente: 
1.	Introdução de terminais de pagamento em lojas em 1987; 
2.	Crescimento do número de caixas automáticas por todo o país; 
3.	Inclusão de novos serviços como pagamento de contas, carregamento de telemóveis e transferências; 
• Anos 2000 em diante – Tornou-se um dos sistemas mais avançados do mundo: 
1.	Mais de 60 funcionalidades disponíveis; 
2.	Integração com serviços digitais como internet banking e apps móveis;
• Atualidade – O Multibanco evoluiu para além das máquinas físicas: 
1.	Permite pagamentos online;
2.	Uso através de aplicações como Multicaixa Express;
3.	Continua a ser essencial no dia-a-dia dos utilizadores;

O Multibanco revolucionou a forma como as pessoas lidam com o dinheiro, tornando os serviços bancários mais rápidos, acessíveis e disponíveis 24 horas por dia. Hoje, é considerado um dos sistemas interbancários mais completos e inovadores da Europa.
A segurança financeira oferecida pelo ATM está intimamente ligada ao facto de certas operações dependerem de condições previamente estabelecidas, por exemplo, só é possível o levantamento de um montante inferior ou igual ao saldo da conta bancária em questão, impossibilitando a existência de saldo negativo, ou por outra, não é valido depósito de quantias negativas. Tal tratamento é de extrema importância para a estabilidade financeira das populações e instituições.

--I.2- Definição de Conceitos

 Java é uma linguagem de programação orientada a objetos, de alto nível, desenvolvida pela Sun Microsystems (agora parte da Oracle) no início dos anos 90. Foi projetada com o objetivo de ser "Write Once, Run Anywhere" (WORA), o que significa que o código Java compilado pode ser executado em qualquer plataforma que suporte Java, sem a necessidade de recompilação. Esta portabilidade é uma das suas características mais distintivas e valiosas. A filosofia por trás do Java inclui a simplicidade, a orientação a objetos, a robustez, a segurança, a arquitetura neutra, a portabilidade, o alto desempenho, a multithreading e a natureza distribuída. Estas características tornaram o Java uma escolha popular para uma vasta gama de aplicações, desde sistemas empresariais de grande escala até aplicações móveis (Android) e dispositivos embarcados.

 • Java Virtual Machine (JVM): A JVM é uma máquina virtual abstrata que fornece um ambiente de tempo de execução para o bytecode Java. É a JVM que permite que o Java seja independente de plataforma. Quando um programa Java é compilado, ele é transformado em bytecode (código de máquina para a JVM), e a JVM interpreta e executa esse bytecode na plataforma específica onde está a ser executado.

 • Java Runtime Environment (JRE): O JRE é um pacote que contém a JVM, as bibliotecas de classes Java e outros componentes necessários para executar aplicações Java. Se o seu objetivo é apenas executar programas Java, o JRE é suficiente.
 
• Java Development Kit (JDK): O JDK é um superconjunto do JRE e inclui todas as ferramentas necessárias para desenvolver, compilar, depurar e executar aplicações Java. Além do JRE, o JDK contém o compilador Java (javac), o depurador (jdb) e outras ferramentas de desenvolvimento. Para programadores Java, o JDK é essencial. 

Programação Orientada a Objectos (POO):  é um paradigma de programação que organiza o design de software em torno de objectos, em vês de funções e lógica. 

Classe: uma classe é um modelo ou planta para criar objectos. Ela define a estrutura (atributos/campos) e o comportamento (métodos) que todos os objectos dessa classe terão.
Uma classe é o “molde” para criar objetos.
Exemplo básico:
public class Pessoa {
    String nome;
    int idade;
}

Objecto: é uma instância de uma classe. É uma entidade concreta que existe na memória e possui os atributos e comportamentos definidos pela sua classe. A criação de um objecto é chamado de instanciação.
Criando um objeto:
Pessoa p = new Pessoa();
p.nome = "Ana";
p.idade = 25;

Método: são as operações que podem actuar sobre sobre os dados e que expressam as “mensagens” às quais os objectos respondem. Definem o comportamento dos objectos de uma classe.
Como criar e implementar um método
Um método é uma função dentro da classe.
Exemplo:
    public class Pessoa {
    String nome;
    int idade;

    public void apresentar() {
        System.out.println("Olá, meu nome é " + nome);
    }
}
     Chamando o método:
     Pessoa p = new Pessoa();
     p.nome = "Carlos";
     p.apresentar();

Encapsulamento: é o princípio de agrupar os dados (atributos) e os métodos que operam sobre esses dados numa única unidade (a classe), e restringir o acesso direto dos dados. Isso é feito usando modificadores de acesso. 
Modificadores de Acesso:

public: acessível de qualquer lugar.

private: acessível apenas dentro da própria classe. É o modificador de acesso mais comum para atributos, para a implementação de encapsulamentos.

default (nenhum modificador): acessível apenas por classes no mesmo pacote.

Excessão: uma exceção é um evento que ocorre durante a execução de um programa e que interrompe o fluxo normal das instruções. Quando ocorre uma exceção, o programa cria um objeto de exceção, que contém informações sobre o erro, como o tipo da exceção e o estado do programa quando o erro ocorreu.

Em linguagens orientadas a objectos, como Java, as exceções são vistas como objectos.
Em Java, exceções são lançadas por trechos de código que detectam algum tipo de condição inesperada. Podem também ser lançadas pelo ambiente de execução de Java se este encontra uma situação imprevista, como, por exemplo, execução além da memória de um objecto. Uma exceção é capturada por trechos de código capazes de tratar a exceção de alguma forma, ou então, o programa é encerrado de maneira inesperada.
O tratamento de exceções é um mecanismo poderoso em Java para lidar com erros em tempo de execução de forma controlada, evitando que o programa termine abruptamente.

Tipos de exceções
Em Java, existem principalmente dois tipos:
1. Checked Exceptions (verificadas)
•	O compilador obriga que sejam tratar. 
•	Exemplo: 
    import java.io.File;
    import java.io.FileReader;

    FileReader fr = new FileReader("arquivo.txt");  // pode gerar exceção
2. Unchecked Exceptions (não verificadas)
•	Não precisam ser tratadas obrigatoriamente. 
•	São subclasses de RuntimeException. 
•	Exemplo: 
    int x = 10 / 0; // ArithmeticException


Estrutura básica: try-catch-finally
2.1 Try
Bloco onde o código pode gerar exceção.
2.2 catch
Captura e trata a exceção.
2.3 finally
Executa sempre (com ou sem erro).
    try {
       int resultado = 10 / 0;
    } catch (ArithmeticException e) {
       System.out.println("Erro: divisão por zero!");
    } finally {
       System.out.println("Fim do bloco");
    }

 Como criar uma interface
Uma interface define um “contrato” (o que deve ser feito, mas não como).
Exemplo:
    public interface Animal {
    void fazerSom();
   }



II – Implementação Prática
II.1- Apresentação do Projeto
No nosso projeto desenvolvemos um projeto que faz a simulação de transações bancárias e segurança de dados, criamos um simulador de caixa multibanco que permite aos utilizadores consultar saldo, depositar e levantar montantes financeiros. Através da implementação e captura de exceções, garantimos que as transações são seguras.
Criamos uma classe ContaBancaria com private saldo e numeroConta. Implementamos os métodos depositar (double valor) e levantamento (double valor). Utilizamos exceções personalizadas SaldoInsuficienteException e ValorInválidoException.
Criamos uma classe ATM que simula a interface do multibanco, com métodos para interação com a ContaBancaria.

II.2- Instruções de Execução 
Para a execução do código são necessários os seguintes passos:
  Instalação e Configuração do JDK A instalação do JDK, varia ligeiramente dependendo do sistema operativo. Geralmente, envolve os seguintes passos:
Instalação e Configuração do JDK
A instalação do JDK varia ligeiramente dependendo do sistema operativo. Geralmente, envolve
os seguintes passos:
• Download: Visite o site oficial da Oracle ou OpenJDK para descarregar a versão mais
recente do JDK compatível com o seu sistema operativo.
• Instalação: Execute o instalador e siga as instruções. É recomendável instalar na
localização padrão.
• Configuração das Variáveis de Ambiente:
◦ JAVA_HOME: Defina esta variável para o diretório de instalação do JDK (ex:
C:\Program Files\Java\jdk-17 no Windows ou /usr/lib/jvm/java-17-openjdk no
Linux).
◦ Path: Adicione o diretório bin do JDK à variável de ambiente Path do seu
sistema (ex: %JAVA_HOME%\bin no Windows ou $JAVA_HOME/bin no
Linux/macOS). Isto permite executar comandos Java (como java e javac) a
partir de qualquer diretório na linha de comandos.
Para verificar a instalação, abra um terminal ou linha de comandos e execute:
java - version
javac - version
Se a instalação estiver correta, verá a versão do Java e do compilador.

Outra ferramenta que também pode ser usada para e execução do código é o Visual Estudio  Code, mas   a sua utilização exige a instalação prévia do pacote Java.
Basta fazer o download, escrevendo Visual Studio exe no navegador, selecionar a versão mais recente, escolher o sistema operativo e fazer o download, depois de fazer o download é só seguir todas as instruções do instalador, após instalar, clique no quinto ícone a direita e escrever na barra extensões a extensão java.

Com base o projeto desenvolvido, concluímos que os conceitos da Linguagem Java, como classes, métodos, objectos, interfaces e exceções, com os seus princípios e funcionalidades, fazem dela uma linguagem eficiente e eficaz para o desenvolvimento de sistemas amigáveis, interativos, abstratos e seguro. Nas palavras do Mestre Moyo: Java é uma linguagem poderosa e versátil, utilizada em uma vasta gama de aplicações, desde desenvolvimento Web e Móvel até sistemas empresariais e Big Data. Dominar Java abrirá portas para inúmeras oportunidades no mundo da Tecnologia (KANIVENGIDIO, Moyo; Sebenta de Linguagem de Programação Java, 2026).  


REFERÊNCIAS BIBLIOGRÁFICAS
KANIVENGIDIO, Moyo; Sebenta de Linguagem de Programação Java, 2026.
GOODRICH e TAMASSIA; Estruturas de Dados e Algoritmos em Java, 4.ed.


Os autores:
1.	António Tomatala Dongala
2.	Afonso Ricardo
3.	Zolana Alberto Ndombele Eduardo
4.	Makaya Helena A ntónio
5.	Fernando Joaquim José
6.	Batusolele Eduardo

