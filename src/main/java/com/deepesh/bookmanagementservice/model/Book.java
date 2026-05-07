package com.deepesh.bookmanagementservice.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdDate;

    @LastModifiedDate
    private LocalDateTime lastModifiedDate;

}

/**
 *
 * Let’s decode **every annotation** you see and why you no longer need getters/setters 👇
 *
 * ---
 *
 * # 🔍 THE ANNOTATIONS (Plain English)
 *
 * ### ✔️ `@Entity`
 *
 * Tells Spring + JPA:
 *
 * > “This class maps to a table in the database.”
 *
 * ---
 *
 * ### ✔️ `@Id`
 *
 * Marks the **primary key** column.
 *
 * ---
 *
 * ### ✔️ `@GeneratedValue`
 *
 * Lets the DB auto-generate the ID (auto-increment).
 *
 * ---
 *
 * ### ✔️ Lombok magic ✨
 *
 * ## 🍃 `@Data`
 *
 * Auto-generates ALL of this for you:
 * ✔ getters
 * ✔ setters
 * ✔ `toString()`
 * ✔ `equals()` and `hashCode()`
 * ✔ required args constructor
 *
 * So **no need to manually write getters/setters** anymore 🎉
 *
 * ### 🧱 `@NoArgsConstructor`
 *
 * Creates:
 *
 * ```java
 * public Book() {}
 * ```
 *
 * Required by:
 *
 * * JPA
 * * JSON serialization
 *
 * ### 🧱 `@AllArgsConstructor`
 *
 * Creates:
 *
 * ```java
 * public Book(Long id, String title, String author) {}
 * ```
 *
 * Useful when constructing objects easily.
 *
 * ### 🧱 `@Builder`
 *
 * Adds **builder pattern**, so you can write:
 *
 * ```java
 * Book b = Book.builder()
 *         .title("1984")
 *         .author("Orwell")
 *         .build();
 * ```
 *
 * Clean, readable, safe from constructor chaos.
 *
 * ---
 *
 * # 🧠 Why **so many**?
 *
 * Different annotations solve different problems:
 *
 * | Annotation                                  | Responsibility         |
 * | ------------------------------------------- | ---------------------- |
 * | `@Entity`                                   | DB mapping             |
 * | `@Id`, `@GeneratedValue`                    | Primary key config     |
 * | `@Data`                                     | Auto getters/setters   |
 * | `@NoArgsConstructor`, `@AllArgsConstructor` | Object creation        |
 * | `@Builder`                                  | Fluent object creation |
 *
 * They **replace 60–70 lines of boilerplate code** with 5 lines of annotations 🔥
 *
 * ---
 *
 * # 🤝 JPA + Lombok = Best Friends
 *
 * Without Lombok, this class would look like:
 *
 * ```java
 * @Entity
 * public class Book {
 *  private Long id;
 *  private String title;
 *  private String author;
 *
 *  public Book() {}
 *  public Book(Long id, String title, String author) { ... }
 *
 *  public Long getId() { ... }
 *  public void setId(Long id) { ... }
 *  public String getTitle() { ... }
 *  public void setTitle(String title) { ... }
 *  public String getAuthor() { ... }
 *  public void setAuthor(String author) { ... }
 *
 *  @Override public String toString() { ... }
 *  @Override public boolean equals(Object o) { ... }
 *  @Override public int hashCode() { ... }
 * }
 * ```
 *
 * Lombok converts that entire blob ⬆️
 * into the small class you wrote 👇
 *
 * ```java
 * @Data
 * @NoArgsConstructor
 * @AllArgsConstructor
 * @Builder
 * public class Book { ... }
 * ```
 *
 * Massive win 👍
 *
 * ---
 *
 * # 💡 TL;DR
 *
 * ### Why many annotations?
 *
 * Because each solves a different concern:
 *
 * * DB mapping
 * * Auto ID
 * * Generate boilerplate code
 * * Builder pattern
 *
 * ### Why no getters/setters?
 *
 * Because `@Data` automatically generates them **at compile time** 💥

 */