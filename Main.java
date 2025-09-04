class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public double area() {
        return 0.0; 
    }

    public String describir() {
        return "Soy una figura llamada " + nombre + " y mi área es " + area();
    }
}

class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        super("Círculo");
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * Math.pow(radio, 2);
    }
}

class Triangulo extends Figura {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        super("Triángulo");
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return (base * altura) / 2;
    }
}

class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(double lado) {
        super("Cuadrado");
        this.lado = lado;
    }

    @Override
    public double area() {
        return Math.pow(lado, 2);
    }
}


public class Main {
    public static void main(String[] args) {
        Figura[] figuras = {
            new Circulo(5),
            new Triangulo(10, 6),
            new Cuadrado(4)
        };

        for (Figura figura : figuras) {
            System.out.println(figura.describir());
        }
    }
}