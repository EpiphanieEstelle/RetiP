package RetiTest1;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

//import org.junit.jupiter.api.Test;

import it.unibs.ingsw4.*;

class NodoTest {
	
	@Test
	void testSeDueNodiSonoUguali() {
		String id1 ="P1";
		String id2="t2";
		String id3="P1";
		Nodo nodo1 =new Nodo(id1);
		Nodo nodo2 = new Nodo(id2);
		Nodo nodo3=new Nodo(id3);
		//nodo1.nodiUguali(nodo2);
		assertFalse(nodo1.nodiUguali(nodo2));
		assertTrue(nodo1.nodiUguali(nodo3));		
	}
	
	@Test
	void testËUnPosto() {
		String id1="P1";
		Nodo nodo1 =new Nodo(id1);
		String id2="t2";
		Nodo nodo2 = new Nodo(id2);
		assertTrue(nodo1.ËUnPosto());
		assertFalse(nodo2.ËUnPosto());	
	}
	
	@Test
	void testËUnaTransizione() {
		String id1="P1";
		Nodo nodo1 =new Nodo(id1);
		String id2="t2";
		Nodo nodo2 = new Nodo(id2);
		assertTrue(nodo2.ËUnaTransizione());
		assertFalse(nodo1.ËUnaTransizione());	
	}

}
