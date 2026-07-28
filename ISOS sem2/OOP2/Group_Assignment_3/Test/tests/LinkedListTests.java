package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import sait.sll.utility.*;
import sait.sll.problemdomain.*;


class LinkedListTests {
	/**
	 * Contains the linked list that is manipulated in each test.
	 */
	private LinkedListADT linkedList;
	
	/**
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() throws Exception {
		this.linkedList = new SLL();
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterEach
	void tearDown() throws Exception {
		this.linkedList.clear();
	}

	/**
	 * Test the linked list is empty.
	 */
	@Test
	void testIsEmpty() {
		assertTrue(this.linkedList.isEmpty());
		assertEquals(0, this.linkedList.size());
	}
	
	/**
	 * Tests appending elements to the linked list.
	 */
	@Test
	void testAppendNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> c -> d
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(4, this.linkedList.size());

		// Test the first node value is a
		assertEquals("a", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("b", this.linkedList.retrieve(1));
		
		// Test the third node value is c
		assertEquals("c", this.linkedList.retrieve(2));
		
		// Test the fourth node value is d
		assertEquals("d", this.linkedList.retrieve(3));
	}

	/**
	 * Tests prepending nodes to linked list.
	 */
	@Test
	void testPrependNodes() {
		this.linkedList.prepend("a");
		this.linkedList.prepend("b");
		this.linkedList.prepend("c");
		this.linkedList.prepend("d");
		
		/**
		 * Linked list should now be:
		 * 
		 * d -> c -> b -> a
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(4, this.linkedList.size());

		// Test the first node value is a
		assertEquals("d", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("c", this.linkedList.retrieve(1));
		
		// Test the third node value is c
		assertEquals("b", this.linkedList.retrieve(2));
		
		// Test the fourth node value is d
		assertEquals("a", this.linkedList.retrieve(3));
	}
	
	/**
	 * Tests inserting node at valid index.
	 */
	@Test
	void testInsertNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		this.linkedList.insert("e", 2);
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> e -> c -> d
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(5, this.linkedList.size());

		// Test the first node value is a
		assertEquals("a", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("b", this.linkedList.retrieve(1));
		
		// Test the third node value is e
		assertEquals("e", this.linkedList.retrieve(2));
		
		// Test the third node value is c
		assertEquals("c", this.linkedList.retrieve(3));
		
		// Test the fourth node value is d
		assertEquals("d", this.linkedList.retrieve(4));
	}
	
	/**
	 * Tests replacing existing nodes data.
	 */
	@Test
	void testReplaceNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		this.linkedList.replace("e", 2);
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> e -> d
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(4, this.linkedList.size());

		// Test the first node value is a
		assertEquals("a", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("b", this.linkedList.retrieve(1));
		
		// Test the third node value is e
		assertEquals("e", this.linkedList.retrieve(2));
		
		// Test the fourth node value is d
		assertEquals("d", this.linkedList.retrieve(3));
	}
	
	/**
	 * Tests deleting node from linked list.
	 */
	@Test
	void testDeleteNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		this.linkedList.delete(2);
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> d
		 */
		
		// Test the linked list is not empty.
		assertFalse(this.linkedList.isEmpty());
		
		// Test the size is 4
		assertEquals(3, this.linkedList.size());

		// Test the first node value is a
		assertEquals("a", this.linkedList.retrieve(0));

		// Test the second node value is b
		assertEquals("b", this.linkedList.retrieve(1));
		
		// Test the fourth node value is d
		assertEquals("d", this.linkedList.retrieve(2));
	}
	
	/**
	 * Tests finding and retrieving node in linked list.
	 */
	@Test
	void testFindNode() {
		this.linkedList.append("a");
		this.linkedList.append("b");
		this.linkedList.append("c");
		this.linkedList.append("d");
		
		/**
		 * Linked list should now be:
		 * 
		 * a -> b -> c -> d
		 */
		
		boolean contains = this.linkedList.contains("b");
		assertTrue(contains);
		
		int index = this.linkedList.indexOf("b");
		assertEquals(1, index);
		
		String value = (String) this.linkedList.retrieve(1);
		assertEquals("b", value);
	}

	// =========================================================
	// Additional test cases (Object variants)
	// =========================================================

	/**
	 * Tests appending Object (Integer) elements to the linked list.
	 */
	@Test
	void testAppendobject() {
		this.linkedList.append(1);
		this.linkedList.append(2);
		this.linkedList.append(3);

		assertFalse(this.linkedList.isEmpty());
		assertEquals(3, this.linkedList.size());
		assertEquals(1, this.linkedList.retrieve(0));
		assertEquals(2, this.linkedList.retrieve(1));
		assertEquals(3, this.linkedList.retrieve(2));
	}

	/**
	 * Tests prepending Object (Integer) elements to the linked list.
	 */
	@Test
	void testPrependObicet() {
		this.linkedList.prepend(1);
		this.linkedList.prepend(2);
		this.linkedList.prepend(3);

		assertFalse(this.linkedList.isEmpty());
		assertEquals(3, this.linkedList.size());
		assertEquals(3, this.linkedList.retrieve(0));
		assertEquals(2, this.linkedList.retrieve(1));
		assertEquals(1, this.linkedList.retrieve(2));
	}

	/**
	 * Tests inserting an Object at a specific index.
	 */
	@Test
	void testInsertObject() {
		this.linkedList.append(1);
		this.linkedList.append(2);
		this.linkedList.append(4);

		this.linkedList.insert(3, 2);

		assertEquals(4, this.linkedList.size());
		assertEquals(1, this.linkedList.retrieve(0));
		assertEquals(2, this.linkedList.retrieve(1));
		assertEquals(3, this.linkedList.retrieve(2));
		assertEquals(4, this.linkedList.retrieve(3));
	}

	/**
	 * Tests replacing an Object at a specific index.
	 */
	@Test
	void testReplaceObject() {
		this.linkedList.append(1);
		this.linkedList.append(2);
		this.linkedList.append(3);

		this.linkedList.replace(99, 1);

		assertEquals(3, this.linkedList.size());
		assertEquals(1, this.linkedList.retrieve(0));
		assertEquals(99, this.linkedList.retrieve(1));
		assertEquals(3, this.linkedList.retrieve(2));
	}

	/**
	 * Tests deleting an Object from the linked list.
	 */
	@Test
	void testDeleteObject() {
		this.linkedList.append(1);
		this.linkedList.append(2);
		this.linkedList.append(3);

		this.linkedList.delete(0);

		assertEquals(2, this.linkedList.size());
		assertEquals(2, this.linkedList.retrieve(0));
		assertEquals(3, this.linkedList.retrieve(1));
	}

	/**
	 * Tests finding an Object in the linked list.
	 */
	@Test
	void testFindObject() {
		this.linkedList.append(1);
		this.linkedList.append(2);
		this.linkedList.append(3);

		assertTrue(this.linkedList.contains(2));
		assertEquals(1, this.linkedList.indexOf(2));
		assertFalse(this.linkedList.contains(99));
		assertEquals(-1, this.linkedList.indexOf(99));
	}

	// =========================================================
	// Additional test cases (User variants)
	// =========================================================

	/**
	 * Tests creating and retrieving a User object from the linked list.
	 */
	@Test
	void testUser() {
		User user = new User(1, "Joe Blow", "jblow@gmail.com", "password");
		this.linkedList.append(user);

		User actual = (User) this.linkedList.retrieve(0);

		assertEquals(1, actual.getId());
		assertEquals("Joe Blow", actual.getName());
		assertEquals("jblow@gmail.com", actual.getEmail());
		assertTrue(actual.isCorrectPassword("password"));
	}

	/**
	 * Tests appending User objects to the linked list.
	 */
	@Test
	void testAppendUser() {
		User user1 = new User(1, "Joe Blow", "jblow@gmail.com", "password");
		User user2 = new User(2, "Joe Schmoe", "joe.schmoe@outlook.com", "abcdef");

		this.linkedList.append(user1);
		this.linkedList.append(user2);

		assertEquals(2, this.linkedList.size());
		assertEquals(user1, this.linkedList.retrieve(0));
		assertEquals(user2, this.linkedList.retrieve(1));
	}

	/**
	 * Tests prepending User objects to the linked list.
	 */
	@Test
	void testPrependUser() {
		User user1 = new User(1, "Joe Blow", "jblow@gmail.com", "password");
		User user2 = new User(2, "Joe Schmoe", "joe.schmoe@outlook.com", "abcdef");

		this.linkedList.prepend(user1);
		this.linkedList.prepend(user2);

		assertEquals(2, this.linkedList.size());
		assertEquals(user2, this.linkedList.retrieve(0));
		assertEquals(user1, this.linkedList.retrieve(1));
	}

	/**
	 * Tests inserting a User object at a specific index.
	 */
	@Test
	void testInsertUser() {
		User user1 = new User(1, "Joe Blow", "jblow@gmail.com", "password");
		User user2 = new User(2, "Joe Schmoe", "joe.schmoe@outlook.com", "abcdef");
		User user3 = new User(3, "Colonel Sanders", "chickenlover1890@gmail.com", "kfc5555");

		this.linkedList.append(user1);
		this.linkedList.append(user3);
		this.linkedList.insert(user2, 1);

		assertEquals(3, this.linkedList.size());
		assertEquals(user1, this.linkedList.retrieve(0));
		assertEquals(user2, this.linkedList.retrieve(1));
		assertEquals(user3, this.linkedList.retrieve(2));
	}

	/**
	 * Tests replacing a User object at a specific index.
	 */
	@Test
	void testReplaceUser() {
		User user1 = new User(1, "Joe Blow", "jblow@gmail.com", "password");
		User user2 = new User(2, "Joe Schmoe", "joe.schmoe@outlook.com", "abcdef");

		this.linkedList.append(user1);
		this.linkedList.replace(user2, 0);

		assertEquals(1, this.linkedList.size());
		assertEquals(user2, this.linkedList.retrieve(0));
	}

	/**
	 * Tests deleting a User object from the linked list.
	 */
	@Test
	void testDeleteUser() {
		User user1 = new User(1, "Joe Blow", "jblow@gmail.com", "password");
		User user2 = new User(2, "Joe Schmoe", "joe.schmoe@outlook.com", "abcdef");

		this.linkedList.append(user1);
		this.linkedList.append(user2);
		this.linkedList.delete(0);

		assertEquals(1, this.linkedList.size());
		assertEquals(user2, this.linkedList.retrieve(0));
	}

	/**
	 * Tests finding a User object in the linked list.
	 */
	@Test
	void testFindUser() {
		User user1 = new User(1, "Joe Blow", "jblow@gmail.com", "password");
		User user2 = new User(2, "Joe Schmoe", "joe.schmoe@outlook.com", "abcdef");

		this.linkedList.append(user1);
		this.linkedList.append(user2);

		assertTrue(this.linkedList.contains(user2));
		assertEquals(1, this.linkedList.indexOf(user2));
	}
}
