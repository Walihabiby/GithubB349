package Day21;

public class AudiA4 implements Engine, AC, Brake{


    @Override
    public void analog() {
        System.out.println("AudiA4 is using analog AC");
    }

    @Override
    public void digital() {
        System.out.println("AudiA4 is using digital AC");
    }

    @Override
    public void abs() {
        System.out.println("AudiA4 ABS system active");
    }

    @Override
    public void esp() {
        System.out.println("AudiA4 ESP system active");
    }

    @Override
    public void eco() {
        System.out.println("AudiA4 Eco Mode");
    }

    @Override
    public void turbo() {
        System.out.println("AudiA4 Turbo Mode");
    }

    /*

        a Common Method

        If you have a common named method on several interfaces,
        Java will keep it simple and let you override and use only one run method

     */
    @Override
    public void run() {

    }

    @Override
    public void speed() {
        System.out.println("Overriden by AudiA4 class");
    }
}
