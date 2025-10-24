package ticketmachine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
		assertEquals(10 + 20, machine.getBalance(), "La balance n'a pas changé après insertion d'argent.");
	}

	@Test
	// S3 : on n’imprime pas le ticket si le montant inséré est insuffisant
	void notPrintTicketIfPayementInsufficient() {
		machine.insertMoney(PRICE -10);
		assertFalse(machine.printTicket(), "Le ticket ne doit pas être imprimé si le montant est insuffisant.");
	}

	@Test
	// S4 : on imprime le ticket si le montant inséré est suffisant
	void printTicketIfPaymentSufficient() {
		machine.insertMoney(PRICE);
		assertTrue(machine.printTicket(), "Le ticket doit être imprimé si le montant est suffisant.");
	}

	@Test
	// S5 : Quand on imprime un ticket la balance est décrémentée du prix du ticket
	void balanceDecreasesWhenTicketIsPrinted() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(20, machine.getBalance(), "La balance n'est pas correctement mise à jour après l'impression du ticket.");
	}

	@Test
	// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void totalIncreasePrint() {
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		assertEquals(PRICE, machine.getTotal(), "Le montant n'est pas correctement mis à jour après l'impression du ticket.");
	}

	// S6 suite : le montant collecté ne change pas si le ticket n’est pas imprimé
	@Test
	void notPrintedtotalNotChange() {
		machine.insertMoney(PRICE - 10);
		machine.printTicket();
		assertEquals(0, machine.getTotal(), "Le total ne devrait pas changer si le ticket n'est pas imprimé");
	}

	@Test
	// S7 et S8 : refund() rend correctement la monnaie et refund() remet la balance à zéro
	void refund() {
		machine.insertMoney(30);
		int refund = machine.refund();
		assertEquals(30, refund, "Le montant remboursé est incorrect");
		assertEquals(0, machine.getBalance(), "La balance doit être remise à zéro après remboursement.");
	}

	@Test
	// S9 : on ne peut pas insérer un montant négatif
	void noInsertNegative() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			machine.insertMoney(0);
		});
		assertEquals("Montant doit être positif.", exception.getMessage());

		exception = assertThrows(IllegalArgumentException.class, () -> {
			machine.insertMoney(-10);
		});
		assertEquals("Montant doit être positif.", exception.getMessage());
	}

	@Test
	// S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void priceNotNegative() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
			new TicketMachine(0);
		});
		assertEquals("Ticket doit être positif.", exception.getMessage());

		exception = assertThrows(IllegalArgumentException.class, () -> {
			new TicketMachine(-10);
		});
		assertEquals("Ticket doit être positif.", exception.getMessage());
	}
}
