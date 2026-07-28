package sait.sll.utility;

import java.io.Serializable;

/**
 * Represents a single node in a singly linked list.
 * @version 2025
 *
 */
public class Node implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * The data stored in this node.
	 */
	private Object data;

	/**
	 * Reference to the next node in the list. Null if this is the last node.
	 */
	private Node next;

	/**
	 * Initializes a Node object.
	 * @param data Data to store in the node.
	 */
	public Node(Object data) {
		this.data = data;
		this.next = null;
	}

	/**
	 * Gets the data stored in this node.
	 * @return Data.
	 */
	public Object getData() {
		return this.data;
	}

	/**
	 * Sets the data stored in this node.
	 * @param data Data to store.
	 */
	public void setData(Object data) {
		this.data = data;
	}

	/**
	 * Gets the next node in the list.
	 * @return Next node, or null if there isn't one.
	 */
	public Node getNext() {
		return this.next;
	}

	/**
	 * Sets the next node in the list.
	 * @param next Node to set as the next node.
	 */
	public void setNext(Node next) {
		this.next = next;
	}
}
