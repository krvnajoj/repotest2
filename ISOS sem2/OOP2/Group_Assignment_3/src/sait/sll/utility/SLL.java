package sait.sll.utility;

import java.io.Serializable;

/**
 * Singly linked list implementation of the LinkedListADT interface.
 * @version 2025
 *
 */
public class SLL implements LinkedListADT, Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * Reference to the first node in the list.
	 */
	private Node head;

	/**
	 * Reference to the last node in the list.
	 */
	private Node tail;

	/**
	 * Number of elements currently in the list.
	 */
	private int size;

	/**
	 * Initializes an empty SLL.
	 */
	public SLL() {
		this.head = null;
		this.tail = null;
		this.size = 0;
	}

	@Override
	public boolean isEmpty() {
		return this.size == 0;
	}

	@Override
	public void clear() {
		this.head = null;
		this.tail = null;
		this.size = 0;
	}

	@Override
	public void append(Object data) {
		Node node = new Node(data);

		if (this.isEmpty()) {
			this.head = node;
			this.tail = node;
		} else {
			this.tail.setNext(node);
			this.tail = node;
		}

		this.size++;
	}

	@Override
	public void prepend(Object data) {
		Node node = new Node(data);

		if (this.isEmpty()) {
			this.head = node;
			this.tail = node;
		} else {
			node.setNext(this.head);
			this.head = node;
		}

		this.size++;
	}

	@Override
	public void insert(Object data, int index) throws IndexOutOfBoundsException {
		if (index < 0 || index > this.size)
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + this.size);

		if (index == 0) {
			this.prepend(data);
		} else if (index == this.size) {
			this.append(data);
		} else {
			Node previous = this.getNode(index - 1);
			Node node = new Node(data);

			node.setNext(previous.getNext());
			previous.setNext(node);

			this.size++;
		}
	}

	@Override
	public void replace(Object data, int index) throws IndexOutOfBoundsException {
		Node node = this.getNode(index);

		node.setData(data);
	}

	@Override
	public int size() {
		return this.size;
	}

	@Override
	public void delete(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= this.size)
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + this.size);

		if (index == 0) {
			this.head = this.head.getNext();

			if (this.head == null)
				this.tail = null;
		} else {
			Node previous = this.getNode(index - 1);
			Node toDelete = previous.getNext();

			previous.setNext(toDelete.getNext());

			if (toDelete == this.tail)
				this.tail = previous;
		}

		this.size--;
	}

	@Override
	public Object retrieve(int index) throws IndexOutOfBoundsException {
		return this.getNode(index).getData();
	}

	@Override
	public int indexOf(Object data) {
		Node current = this.head;
		int index = 0;

		while (current != null) {
			if (current.getData() == null ? data == null : current.getData().equals(data))
				return index;

			current = current.getNext();
			index++;
		}

		return -1;
	}

	@Override
	public boolean contains(Object data) {
		return this.indexOf(data) != -1;
	}

	/**
	 * Gets the node at the specified index.
	 * @param index Index of node to get.
	 * @return Node at index.
	 * @exception IndexOutOfBoundsException Thrown if index is negative or larger than size - 1 of the list.
	 */
	private Node getNode(int index) throws IndexOutOfBoundsException {
		if (index < 0 || index >= this.size)
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + this.size);

		Node current = this.head;

		for (int i = 0; i < index; i++)
			current = current.getNext();

		return current;
	}
}
