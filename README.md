# Java Stream API Practice (Practical Coding Only)

A hands-on set of Java Stream API **coding problems** commonly asked in practical interview rounds. No theory here, just problems to solve with code.

**Java version:** Java 8 is enough for everything. Items marked *(Java 16+)* are optional.

## Table of Contents

1. [Employee Problems](#1-employee-problems)
2. [Student, Product, Order and Customer Problems](#2-student-product-order-and-customer-problems)
3. [String Problems](#3-string-problems)
4. [Number and List Problems](#4-number-and-list-problems)
5. [Map and Collection Problems](#5-map-and-collection-problems)
6. [Lambda, Functional Interface and Optional Tasks](#6-lambda-functional-interface-and-optional-tasks)
7. [Parallel Stream Tasks](#7-parallel-stream-tasks)
8. [Bug-Fixing Tasks](#8-bug-fixing-tasks)

---

## How to Practice

- [ ] Solve each problem with a plain loop first, then with streams.
- [ ] Predict the output before running the code.
- [ ] Test with an empty list, one element, duplicates, and `null` values.
- [ ] Redo hard problems a week later without looking at your old solution.

**Suggested folder layout:**

```
java-stream-api-practice/
├── employee_problems/
├── order_and_product_problems/
├── string_problems/
├── number_and_list_problems/
├── map_and_collection_problems/
├── lambda_and_optional/
├── parallel_streams/
└── bug_fixing/
```

**Sample models used in the problems:**

```java
class Employee {
    private int id;
    private String name;
    private String department;
    private String city;
    private String gender;
    private int age;
    private double salary;
    // constructor, getters
}

class Student { private String name; private Map<String, Integer> marks; }
class Product { private String name; private String category; private double price; }
class Order   { private int id; private Customer customer; private List<Product> products; private LocalDate date; }
```

---

## Worked Example: Find the 2nd Highest Salary

Try it yourself first, then compare.

```java
Optional<Double> secondHighest = employees.stream()
        .map(Employee::getSalary)
        .distinct()                          // handles duplicate salaries
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst();
```

**Get the employee(s) who earn it:**

```java
secondHighest.ifPresent(s ->
    employees.stream()
             .filter(e -> e.getSalary() == s)
             .forEach(System.out::println));
```

**Try these variations:**

- [ ] Two people share the highest salary.
- [ ] Fewer than two employees in the list.
- [ ] Make it the Nth highest.
- [ ] Find the 2nd highest salary in each department.

---

## Practice Questions

### 1. Employee Problems

- [Find the **2nd highest salary** (worked example above).](employee_problem/Second_Highest_Salary.java)
- [Find the **Nth highest salary**.](employee_problem/Nth_Highest_Salary.java)
- [Find the highest-paid employee in each department.](employee_problem/Highest_Paid_Employee_By_Department.java)
- [Find the top 3 highest-paid employees.](employee_problem/Top_3_Highest_Paid_Employee.java)
- [Find the average salary of each department.](employee_problem/Average_Salary_Of_Department.java)
- [Find the department with the highest average salary.](employee_problem/Department_With_Highest_Average_Salary.java)
- [Count the employees in each department.](employee_problem/Employee_Count_By_Department.java)
- [Find the department with the most employees.](employee_problem/Department_With_Most_Employee.java)
- [Count male and female employees, and find the average salary of each gender.](employee_problem/Average_Salary_By_Gender.java)
- [Find the youngest and the oldest employee.](employee_problem/Youngest_And_Oldest_Employee.java)
- [Group employees by city and print their names.](employee_problem/Group_Employee_By_City.java)
- [Print the distinct department names in sorted order.](employee_problem/Department_Name_Sorted.java)
- [Find the total salary paid by each department.](employee_problem/Total_Salary_By_Department.java)
- [Group employees by age range (20s, 30s, 40s).](employee_problem/Group_By_Age.java)
- [ ] Convert the list to a `Map<Integer, Employee>` (id to employee), handling duplicate ids.
- [ ] Give a 10% raise to one department without changing the original list.
- [Print all employee names as one comma-separated string.](employee_problem/Print_All_Employee_Name.java)

### 2. Student, Product, Order and Customer Problems

- [ ] Find the student with the highest average marks.
- [ ] Find students who failed in at least one subject.
- [ ] Rank students by total marks.
- [ ] Find the top 5 best-selling products.
- [ ] Find the most expensive product in each category.
- [ ] Find the total price of all products in an order.
- [ ] Find the customer with the highest total order value.
- [ ] Find customers who have never placed an order.
- [ ] Get all distinct product names across all orders (`flatMap`).
- [ ] Build a monthly sales total grouped by category.
- [ ] Calculate a shopping cart total with a discount and tax.
- [ ] Join two lists like SQL: inner join and left join (for example, customers and orders).

### 3. String Problems

- [ ] Find the first non-repeating character.
- [ ] Find the first repeating character.
- [ ] Count the frequency of each character.
- [ ] Find all duplicate characters.
- [ ] Remove duplicate characters, keeping the order.
- [ ] Check if a string is a palindrome.
- [ ] Check if two strings are anagrams.
- [ ] Reverse each word in a sentence, and reverse the order of the words.
- [ ] Count vowels, consonants, digits, and special characters.
- [ ] Find the longest word in a sentence.
- [ ] Count how many times each word appears in a sentence.
- [ ] Convert all strings in a list to uppercase and join them.
- [ ] Find the most frequent character.
- [ ] Check if a sentence is a pangram.
- [ ] Find the longest common prefix of a list of strings.

### 4. Number and List Problems

- [ ] Find the second largest and second smallest number.
- [ ] Find the max, min, sum, and average of a list.
- [ ] Separate even and odd numbers.
- [ ] Find the numbers that start with a given digit.
- [ ] Find duplicate elements, and elements that appear only once.
- [ ] Remove duplicates from a list.
- [ ] Sort a list in descending order.
- [ ] Find the common elements of two lists.
- [ ] Merge two lists without duplicates.
- [ ] Find the sum of the squares of the even numbers.
- [ ] Generate the first N Fibonacci numbers.
- [ ] Find the first N prime numbers.
- [ ] Find the factorial of a number using `reduce()`.
- [ ] Find the missing number in 1..N.
- [ ] Find all pairs in an array whose sum equals a target.
- [ ] Calculate a running (cumulative) sum.
- [ ] Rotate a list by N positions.
- [ ] Skip the first N and take the next M elements (pagination).
- [ ] Flatten a list of lists into one list.
- [ ] Get count, sum, min, max, and average in one pass.
- [ ] Convert `int[]` to `List<Integer>` and back.
- [ ] Generate 5 random 6-digit OTPs.

### 5. Map and Collection Problems

- [ ] Find the key with the maximum value in a map.
- [ ] Sort a map by value (high to low) and by key.
- [ ] Count how many times each element appears in a list.
- [ ] Group anagrams together from a list of words.
- [ ] Invert a `Map<String, Integer>` into `Map<Integer, List<String>>`.
- [ ] Merge two maps and resolve conflicting keys.
- [ ] Join names as `[Asha, Ravi, Meera]` using prefix, suffix, and delimiter.
- [ ] Find the union, intersection, and difference of two lists.
- [ ] Split a list into chunks of size N.
- [ ] Find the top N most frequent words in a text.
- [ ] Check if two lists contain the same elements, ignoring order.
- [ ] Find the min and max price in a single pass using `teeing()` *(Java 12+)*.

### 6. Lambda, Functional Interface and Optional Tasks

- [ ] Write a lambda for a `Runnable` and for a `Comparator`.
- [ ] Convert an anonymous inner class into a lambda.
- [ ] Write a custom `@FunctionalInterface` and use it.
- [ ] Combine predicates with `and()`, `or()`, and `negate()`.
- [ ] Chain functions with `andThen()` and `compose()`.
- [ ] Rewrite code using all four kinds of method references.
- [ ] Write `Function<Integer, Integer> multiplyBy(int n)`.
- [ ] Write `retry(Supplier<T>, int times)`.
- [ ] Write `findById()` that returns `Optional<User>`, and handle the result in three ways.
- [ ] Rewrite `if (user != null && user.getAddress() != null && ...)` as an `Optional` chain.
- [ ] Show `orElse()` vs `orElseGet()` using a method that prints something.

### 7. Parallel Stream Tasks

- [ ] Print the thread names used by a parallel stream.
- [ ] Add numbers to a shared `ArrayList` from a parallel stream, see the problem, then fix it with `collect()`.
- [ ] Compare the output order of `forEach()` and `forEachOrdered()` on a parallel stream.
- [ ] Time a sequential and a parallel stream on a small list and on a large list.
- [ ] Try `reduce()` with subtraction on a parallel stream and see why the result is wrong.

### 8. Bug-Fixing Tasks

Each one is a small program that breaks. Reproduce the error, then fix it.

- [ ] Reuse a stream (`IllegalStateException`).
- [ ] Modify a list while streaming it.
- [ ] `toMap()` with duplicate keys, and with a `null` value.
- [ ] Modify the result of `Stream.toList()` *(Java 16+)*.
- [ ] `Arrays.asList(int[])` returning `List<int[]>`.
- [ ] A stream pipeline with no terminal operation that does nothing.
- [ ] Refactor one unreadable pipeline into a readable one.

---

**Repository:** `java-stream-api-practice`

**Happy coding!** 🚀