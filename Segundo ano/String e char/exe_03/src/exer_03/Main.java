/*não consegui formatar uma data fornecida pelo usuário, só a data do computador xd*/
package exer_03;
    import java.text.DateFormat;
    import java.text.SimpleDateFormat;
    import java.util.Date;
    import java.util.Locale;

public class Main {

    
    public static void main(String[] args) {
        String dataForm = " ";
        Date data =  new Date();
        Locale local = new Locale("pt","BR");               
        DateFormat dtf = new SimpleDateFormat("dd 'de' MMMM 'de' yyyy",local);
        dataForm = dtf.format(data);
        System.out.println(dataForm);
        
    }
    
}
