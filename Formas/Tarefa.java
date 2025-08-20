package Formas;

public class Tarefa implements Concluivel {
    //1.Atributos:String descricao, boolean concluida.
    public String descricao;
    public boolean concluida;

    public Tarefa(String descricao, boolean concluida) {
        this.descricao = descricao;
        this.concluida = concluida;
    }

    @Override
    public void concluir() {


    }

    @Override
    public void concluir(boolean concluir) {
        if(concluir){
            System.out.println("Finalizou a trefa");
        }else{
            System.out.println("Nao finalizou a trefa");
        }

    }


    @Override
    public boolean estaConcluido() {
        return false;
    }
}
