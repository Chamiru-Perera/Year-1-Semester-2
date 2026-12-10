class Link {
    int id;
    int marks;
    Link next;

    public Link(int id, int marks) {
        this.id = id;
        this.marks = marks;
        this.next = null;
    }

    public void displayLink() {
        System.out.println("ID: " + id + ", Marks: " + marks);
    }
}

class StudentList {
    private Link first;

    public StudentList() {
        first = null;
    }

    public boolean isEmpty() {
        return (first == null);
    }

    public void insertFirst(int id, int marks) {
        Link newLink = new Link(id, marks);
        newLink.next = first;
        first = newLink;
    }

    public void insertAfter(int key, int id, int marks) {
        Link current = first;

        while (current != null && current.id != key) {
            current = current.next;
        }

        if (current != null) {
            Link newLink = new Link(id, marks);
            newLink.next = current.next;
            current.next = newLink;
        } else {
            System.out.println("Student with ID " + key + " not found.");
        }
    }

    public Link find(int key) {
        Link current = first;
        while (current != null) {
            if (current.id == key) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public void deleteFirst() {
        if (!isEmpty()) {
            first = first.next;
        } else {
            System.out.println("List is empty.");
        }
    }

    public void delete(int key) {
        if (isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        if (first.id == key) {
            first = first.next;
            return;
        }

        Link current = first;
        Link previous = null;
        while (current != null && current.id != key) {
            previous = current;
            current = current.next;
        }

        if (current != null) {
            previous.next = current.next;
        } else {
            System.out.println("Student with ID " + key + " not found.");
        }
    }

    public void displayList() {
        if (isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
    }
}

class StudentLinkedList {
    public static void main(String[] args) {
        StudentList studentList = new StudentList();

        studentList.insertFirst(103, 75);
        studentList.insertFirst(101, 85);
        studentList.insertFirst(102, 90);

        System.out.println("List after insertion:");
        studentList.displayList();

        studentList.delete(102);

        System.out.println("\nList after deleting ID 102:");
        studentList.displayList();

        studentList.deleteFirst();

        System.out.println("\nList after deleting the first element:");
        studentList.displayList();
    }
}