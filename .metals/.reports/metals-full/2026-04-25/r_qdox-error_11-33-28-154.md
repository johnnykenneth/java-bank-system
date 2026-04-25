error id: file://<HOME>/Projeto%20mini%20banco/Conta.java
file://<HOME>/Projeto%20mini%20banco/Conta.java
### com.thoughtworks.qdox.parser.ParseException: syntax error @[25,5]

error in qdox parser
file content:
```java
offset: 420
uri: file://<HOME>/Projeto%20mini%20banco/Conta.java
text:
```scala
import java.util.Scanner;
class Conta {
    
    String conta;
    double saldo= 0.0;

    void depositarDinheiro(double valor){
        saldo= saldo+valor;
    }

    void sacarDinheiro(double valor){
        if (valor<= saldo) {
            saldo= saldo-valor;
        } else{
            System.out.println("Saldo insuficiente");
        }
    }

    double consultarSaldo(){
        return saldo;
    }

    p

    p@@ublic static void main(String[] args) {
        Conta c1 = new Conta();

        c1.saldo= 0.0;
        c1.conta= "123456";

        System.out.println("Conta: " + c1.conta);

        Scanner scanner= new Scanner(System.in);

        int opcao= 0;
        
        while (opcao !=4) {
            System.out.println("\n====================");
            System.out.println("    MENU BANCO");
            System.out.println("====================");
            System.out.println("1- Depositar");
            System.out.println("2- Sacar");
            System.out.println("3- Consultar saldo");
            System.out.println("4- Sair");
            System.out.println("====================");
            
            opcao= scanner.nextInt();

            if (opcao==1) {
                System.out.println("Digite quanto você quer depositar:");
                double valor= scanner.nextDouble();
                c1.depositarDinheiro(valor);}

            else if (opcao==2) {
            System.out.println("Digite quanto você quer sacar:");
            double valorSaque = scanner.nextDouble();
            c1.sacarDinheiro(valorSaque);}
        
            
            else if (opcao==3) {
            System.out.println("Saldo atual: " + c1.consultarSaldo()+ " reais");
            }

            else if (opcao== 4) {
                System.out.println("Encerrando o sistema...");
            }
            else{
                System.out.println("Opção inválida, tente novamente:");
            }
    }
    scanner.close();
    }
}
```

```



#### Error stacktrace:

```
com.thoughtworks.qdox.parser.impl.Parser.yyerror(Parser.java:2025)
	com.thoughtworks.qdox.parser.impl.Parser.yyparse(Parser.java:2147)
	com.thoughtworks.qdox.parser.impl.Parser.parse(Parser.java:2006)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:232)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:190)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:94)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:89)
	com.thoughtworks.qdox.library.SortedClassLibraryBuilder.addSource(SortedClassLibraryBuilder.java:162)
	com.thoughtworks.qdox.JavaProjectBuilder.addSource(JavaProjectBuilder.java:174)
	scala.meta.internal.mtags.JavaMtags.indexRoot(JavaMtags.scala:49)
	scala.meta.internal.metals.SemanticdbDefinition$.foreachWithReturnMtags(SemanticdbDefinition.scala:99)
	scala.meta.internal.metals.Indexer.indexSourceFile(Indexer.scala:560)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3(Indexer.scala:691)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3$adapted(Indexer.scala:688)
	scala.collection.IterableOnceOps.foreach(IterableOnce.scala:630)
	scala.collection.IterableOnceOps.foreach$(IterableOnce.scala:628)
	scala.collection.AbstractIterator.foreach(Iterator.scala:1313)
	scala.meta.internal.metals.Indexer.reindexWorkspaceSources(Indexer.scala:688)
	scala.meta.internal.metals.MetalsLspService.$anonfun$onChange$2(MetalsLspService.scala:940)
	scala.runtime.java8.JFunction0$mcV$sp.apply(JFunction0$mcV$sp.scala:18)
	scala.concurrent.Future$.$anonfun$apply$1(Future.scala:691)
	scala.concurrent.impl.Promise$Transformation.run(Promise.scala:500)
	java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1144)
	java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:642)
	java.base/java.lang.Thread.run(Thread.java:1583)
```
#### Short summary: 

QDox parse error in file://<HOME>/Projeto%20mini%20banco/Conta.java