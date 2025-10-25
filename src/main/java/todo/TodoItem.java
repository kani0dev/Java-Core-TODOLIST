package todo;


public class TodoItem {
    private String titulo;
    private int id;

    public String getTitulo(){ return  this.titulo; }
    public void setTitulo(String titulo){ this.titulo = titulo; }

    public void setId(int id){ this.id = id;}
    public int getId(){return  this.id;}

    public TodoItem(String titulo){
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "\t" +
                "titulo='" + titulo  + ", id= " + id +",\n";
    }
}
