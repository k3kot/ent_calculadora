public class CalculadoraTest {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        assert calc.sumar(2, 3) == 5 : "Error en sumar()";
        assert calc.restar(5, 2) == 3 : "Error en restar()";
	assert calc.multiplica(5, 2) == 10 : "Error en multiplica()";
	assert calc.divide(10, 2) == 5 : "Error en divide()";	

        System.out.println("Todos los tests pasaron correctamente.");
    }
}