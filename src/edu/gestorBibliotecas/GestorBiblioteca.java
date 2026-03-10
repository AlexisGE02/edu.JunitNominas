package edu.gestorBibliotecas;



public class GestorBiblioteca{

    private int stockLibros;

    public GestorBiblioteca(int stockInicial) {
        // Control de stock negativo
    	if(!(stockInicial<0)) {
    		this.stockLibros = stockInicial;
    	}else {
    		this.stockLibros = 0;
    	}
    	
    }

    public int getStock() {
        return stockLibros;
    }

    /**
     * Intenta prestar un libro.
     * REGLAS:
     * 1. Solo se presta si hay al menos 1 libro disponible (stock > 0).
     * 2. Reduce el stock en 1 y devuelve true.
     * 3. Si no hay stock, devuelve false y no modifica el stock.
     */
    public boolean prestarLibro() {
    	
       // if (stockLibros >= 0) { devolvería true si no hay libros en stock
    	if (stockLibros > 0) {
            stockLibros--;
            return true;
        }else {//Falta else para cuando no se cumple la condición
        return false;
        }
    }
 
    /**
     * Gestiona la devolución y cálculo de multas.
     * REGLAS:
     * 1. Incrementa el stock de libros en 1 (el libro vuelve al estante).
     * 2. Calcula la multa base: 0.50 euros por día de retraso.
     * 3. Penalización extra: Si el retraso es mayor a 10 días, suma 5 euros fijos.
     * 4. Descuento Socio: Si esSocio es true, se aplica un 10% de descuento sobre el total calculado.
     * @param diasRetraso Días que se ha tardado de más.
     * @param esSocio Indica si el usuario tiene carnet de socio.
     * @return (double) El importe total a pagar.
     */
    public double devolverLibro(int diasRetraso, boolean esSocio) {
    	// no se devuelve el libro segun el método
    	stockLibros++;
    	// control de negativos en diasRetraso
    	double multa = 0.0;
    	if(diasRetraso<0) {
    		diasRetraso = 0;
    	}
    		
        

        if (diasRetraso > 0) {
            multa = diasRetraso * 0.50;

            if (diasRetraso >= 10) {
                multa += 5.0;
            }

            if (esSocio) {
            	//multa = multa * 1.10; Aquí no se aplicaría el descuento, al socio  
                multa *= 0.90;
            }
        }

        // return (int) multa No esta en el sitio, porque debe devolver el valor siempre y el cast no debe hacerse
    	return multa;
    }
    
}
