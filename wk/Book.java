class Book {
    int bookId;
    String title;
    String author;
    double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}

// Removed 'public' so this class can live inside any file (e.g. Main.java)
class LibraryManagementSystem {

    // Task 1: Remove Duplicate Books In-Place (O(1) auxiliary space)
    public static int removeDuplicates(Book[] books, int n) {
        if (n == 0 || n == 1) {
            return n;
        }

        int j = 0; // Index for storing unique elements
        for (int i = 0; i < n - 1; i++) {
            if (books[i].bookId != books[i + 1].bookId) {
                books[j++] = books[i];
            }
        }
        books[j++] = books[n - 1]; // Store the last element

        return j;
    }

    // Task 2: Partial Title Search (Case-insensitive)
    public static void searchByTitle(Book[] books, int count, String query) {
        System.out.println("Search Results for '" + query + "':");
        boolean found = false;
        String lowerCaseQuery = query.toLowerCase();

        for (int i = 0; i < count; i++) {
            if (books[i].title.toLowerCase().contains(lowerCaseQuery)) {
                System.out.println("Found: " + books[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    // Task 3: Sort by Price using Selection Sort & count swaps
    public static void sortByPrice(Book[] books, int count) {
        int swapCount = 0;

        for (int i = 0; i < count - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < count; j++) {
                if (books[j].price < books[minIdx].price) {
                    minIdx = j;
                }
            }

            // Swap if a smaller price is found
            if (minIdx != i) {
                Book temp = books[i];
                books[i] = books[minIdx];
                books[minIdx] = temp;
                swapCount++;
            }
        }

        System.out.println("Books Sorted by Price:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
        System.out.println("Total Swaps: " + swapCount);
    }

    // Task 4: Search Book by Price using Binary Search (O(log N))
    public static int searchByPrice(Book[] books, int count, double targetPrice) {
        int low = 0;
        int high = count - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (books[mid].price == targetPrice) {
                return mid;
            } else if (books[mid].price < targetPrice) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    // Task 5: Sliding Window Minimum Subarray for Target Cost S (O(N) time, O(1) space)
    public static int minBooksForTargetCost(Book[] books, int count, double targetCost) {
        int minLen = Integer.MAX_VALUE;
        double currentSum = 0.0;
        int left = 0;

        for (int right = 0; right < count; right++) {
            currentSum += books[right].price;

            // Shrink window while sum meets or exceeds targetCost
            while (currentSum >= targetCost) {
                minLen = Math.min(minLen, right - left + 1);
                currentSum -= books[left].price;
                left++;
            }
        }

        return (minLen == Integer.MAX_VALUE) ? -1 : minLen;
    }

    // Main method executing the sample test case
    public static void main(String[] args) {
        // Initial Input Array (6 Books with 1 Duplicate ID=101)
        Book[] books = new Book[] {
                new Book(101, "Data Structures", "Mark", 400.0),
                new Book(101, "Data Structures", "Mark", 400.0), // Duplicate
                new Book(102, "Java Basics", "James", 300.0),
                new Book(103, "Python Guide", "Guido", 600.0),
                new Book(104, "Database Systems", "Raghu", 500.0),
                new Book(105, "Computer Networks", "Andrew", 700.0)
        };

        int count = books.length;

        // Task 1
        System.out.println("--- Task 1: Remove Duplicates ---");
        count = removeDuplicates(books, count);
        System.out.println("Unique Books Count: " + count);
        for (int i = 0; i < count; i++) {
            System.out.println(books[i]);
        }
        System.out.println();

        // Task 2
        System.out.println("--- Task 2: Partial Title Search ---");
        searchByTitle(books, count, "data");
        System.out.println();

        // Task 3
        System.out.println("--- Task 3: Sort by Price ---");
        sortByPrice(books, count);
        System.out.println();

        // Task 4
        System.out.println("--- Task 4: Search by Price ---");
        double searchTarget = 500.0;
        System.out.println("Searching for Price Rs. " + searchTarget + "...");
        int index = searchByPrice(books, count, searchTarget);
        if (index != -1) {
            System.out.println("Result: Book found at index " + index + ": " + books[index]);
        } else {
            System.out.println("Result: Book with price Rs. " + searchTarget + " not found.");
        }
        System.out.println();

        // Task 5
        System.out.println("--- Task 5: Sliding Window Target Cost ---");
        double targetCost = 1000.0;
        System.out.println("Finding minimum consecutive books whose total price >= Rs. " + targetCost + "...");
        int minBooks = minBooksForTargetCost(books, count, targetCost);
        System.out.println("Minimum Consecutive Books Needed: " + minBooks);
    }
}