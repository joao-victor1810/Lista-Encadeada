package br.edu.faseh.lista;
public class FasehList<T> {
    // Hold the reference to the first node of this List.
    private Node<T> firstNode;
    private int totalElements;

    public void insertAtBeginning(T value) {
        Node<T> newNode = new Node<>(value);
        newNode.setNext(firstNode);
        firstNode = newNode;
        totalElements++;
    }

    public Node<T> removeAtBeginning() {
        Node<T> aux = firstNode;
        firstNode = firstNode.getNext();
        totalElements--;
        return aux;
    }


    public void insertAtEnd(T value) {
        Node<T> newNode = new Node<>(value);

        if (firstNode == null) {
            firstNode = newNode;
        } else {
            Node<T> currentNode = firstNode;
            while (currentNode.getNext() != null) {
                currentNode = currentNode.getNext();
            }
            currentNode.setNext(newNode);
        }

        totalElements++;
    }

    public Node<T> removeElement(T key) {
        if (firstNode == null) {
            return null;
        }

        if (firstNode.getValue().equals(key)) {
            return removeAtBeginning();
        }
        Node<T> previousNode = firstNode;
        Node<T> currentNode = firstNode.getNext();

        while (currentNode != null) {
            if (currentNode.getValue().equals(key)) {
                previousNode.setNext(currentNode.getNext());
                totalElements--;
                return currentNode;
            }
            previousNode = currentNode;
            currentNode = currentNode.getNext();
        }

        return null;
    }


    public void inserirNoFim(T valor) {
        insertAtEnd(valor);
    }

    public Node<T> removerElemento(T chave) {
        return removeElement(chave);
    }

    @Override
    public String toString() {
        if(this.totalElements == 0) {
            return "[ ]";
        }

        Node<T> currentNode = firstNode;
        StringBuilder builder = new StringBuilder("[");

        for (int i = 0; i < totalElements; i++) {
            builder.append(currentNode.getValue());
            builder.append(", ");

            currentNode = currentNode.getNext();

        }

        builder.append("]");

        return  builder.toString();
    }

    // Design the other list methods.
//    Insert at the end, in order, remove at the end,
//    remove elements by value, search an element.
}