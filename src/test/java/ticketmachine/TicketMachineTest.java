package ticketmachine;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
	// S3 : on n’imprime pas le ticket si le montant inséré est insuffisant
	void notTicketIfNoEnoughMoney(){
		machine.insertMoney(PRICE -1);
		assertFalse(machine.printTicket(), "Le ticket ne doit pas etre imprimé si l'argent est insuffisant");
	}

	@Test
	// S4 : on imprime le ticket si le montant inséré est suffisant
	void ticketIfEnoughMoney(){
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Le ticket doit etre imprimé si le montant est suffisant");
	}

	@Test
	// S5 : Quand on imprime un ticket la balance est décrémentée du prix du ticket
	void balanceDecrementeSiTicketImprime(){
		machine.insertMoney(PRICE + 2);
		machine.printTicket();
		assertEquals(2, machine.getBalance(), "La balance doit etre decremante du prix");
	}

	@Test
	// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void montantMisAJourQuandTicketImprime(){
		machine.insertMoney(PRICE);
		assertEquals(0,machine.getTotal(),"Le total ne doit pas etre mis a jour avant l'impression du ticket");
		machine.printTicket();
		assertEquals(PRICE, machine.getTotal(),"Le total est mis a jour apres l'impression");
	}

	@Test
	// S7 : refund() rend correctement la monnaie
	void refundMarcheBien(){
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(20, machine.refund(),"La machine doit rendre correctement la monnaie");
	}

	@Test 
	//S8 : refund() remet la balance à zéro
	void refundRemetBalanceAZero(){
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		machine.refund();
		assertEquals(0, machine.getBalance(),"La balance doit etre remise a zero apres le rendu de monnaie");
	}

	@Test 
	// S9 : on ne peut pas insérer un montant négatif
	void insererMontantNegatif(){
		assertThrows(IllegalArgumentException.class, () -> machine.insertMoney(-10), "On ne peut pas insérer un montant négatif");
	}

	@Test
	//S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void peutPasCreerMachineSiPrixTicketNegatif(){
		assertThrows(IllegalArgumentException.class, () -> new TicketMachine(-1),"On ne doit pas pouvoir créer une machine avec un prix négatif");
	}



}
