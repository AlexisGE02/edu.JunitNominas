package edu.gestorBibliotecas;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GestorBibliotecasTest {
 GestorBiblioteca GB = new GestorBiblioteca(100);
 GestorBiblioteca GB0 = new GestorBiblioteca(0);
 GestorBiblioteca GBNeg = new GestorBiblioteca(-1);
	@Test
	void getStockTest() {
		//Debe devolver 100 porque es el stock que se le ha indicado como parámetro
		assertEquals(100,GB.getStock());
		//Debe devolver 0 porque es el stock que se le ha indicado como parámetro
		assertEquals(0,GB0.getStock());
		//Debe devolver 0 porque porque el programa controla la entrada de parametros negativos
		assertEquals(0,GBNeg.getStock());
	}
	@Test
	void prestarLibroTest() {
		// debe devolver true si hay libros en stock, si no devuelve false
		assertTrue(GB.prestarLibro());
		assertFalse(GB0.prestarLibro());
	}
	
	@Test
	void devolverLibroTest() {
		
		/*Si entrega el libro antes del plazo, no recibe un premio a la responsabilidad,
		como mucho dos plamaditas a la espalda
		*/
		assertEquals(0, GB.devolverLibro(-2, false ), 0.001);
		//Sin retraso la multa debe ser 0
		assertEquals(0, GB.devolverLibro(0, false ), 0.001);
		assertEquals(0, GB.devolverLibro(0, true ), 0.001);
		
		// if (!esSocio) {
		//Con un retraso minimo la multa tiene que ser de 0,50 por dia de retraso
		assertEquals(1*0.50, GB.devolverLibro(1, false), 0.001);
		//Con retraso de 10 dias la multa suma 5 euros adicionales
		assertEquals(10*0.50+5, GB.devolverLibro(10, false), 0.001);
		//Con retraso de más 10 dias la multa suma 5 euros adicionales
		assertEquals(12*0.50+5, GB.devolverLibro(12, false), 0.001);
		//}
		
		// if (esSocio) {
		// Se aplica 10% en todos los casos por ser un socio{
		//Con un retraso minimo la multa tiene que ser de 0,50 por dia de retraso
		assertEquals((1*0.50)*0.9, GB.devolverLibro(1, true), 0.001);
		//Con retraso de 10 dias la multa suma 5 euros adicionales
		assertEquals((10*0.50+5)*0.9, GB.devolverLibro(10, true), 0.001);
		//Con retraso de más 10 dias la multa suma 5 euros adicionales
		assertEquals((12*0.50+5)*0.9, GB.devolverLibro(12, true), 0.001);
		//}
		//}
		
	}
	

}
