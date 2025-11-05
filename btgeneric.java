
class Book {
    private String title;
    public Book(String title) {
        this.title = title;
    }
    
    @Override
    public String toString() {
        return "Sách: " + this.title;
    }
}

class Phone {
    private String model;
    public Phone(String model) {
        this.model = model;
    }
    
    @Override
    public String toString() {
        return "Điện thoại: " + this.model;
    }
}

class Food {
    private String name;
    public Food(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return "Thực phẩm: " + this.name;
    }
}

class Block<T> {
    private T hanghoa;

    public Block() {
        this.hanghoa = null;
    }

    public void addItem(T item) {
        if (this.hanghoa == null) {
            this.hanghoa = item;
            System.out.println(item.toString());
        } else {
            System.out.println("LỖI");
        }
    }

    public T getItem() {
        if (this.hanghoa != null) {
            T itemToReturn = this.hanghoa;
            this.hanghoa = null; 
            System.out.println(itemToReturn.toString());
            return itemToReturn;
        } else {
            System.out.println("0");
            return null;
        }
    }

    public void displayContents() {
        if (this.hanghoa != null) {
            System.out.println(this.hanghoa.toString());
        } else {
            System.out.println("null");
        }
    }
}

public class btgeneric {
    
    public static void main(String[] args) {

        Book book1 = new Book("DSA");
        Phone phone1 = new Phone("iPhone 15 Pro");
        Food food1 = new Food("Bánh mì");

        Block<Book> bookBlock = new Block<Book>();
        
        Block<Phone> phoneBlock = new Block<Phone>();

        bookBlock.addItem(book1);
        bookBlock.displayContents();

        phoneBlock.addItem(phone1);
        phoneBlock.displayContents();
        
        Phone myPhone = phoneBlock.getItem();
        
        if (myPhone != null) {
            System.out.println("Vật phẩm lấy ra: " + myPhone.toString());
        }
        
        phoneBlock.displayContents();
    }
}