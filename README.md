# 3ach
automated clearinghouse system design

I was inspired to put together this working draft in just a matter of hours! It leverages Java and SWE principles like authentication/authorization, least privilege, encapsulation, inheritance with abstract classes, and (in the future!) synchronization + streaming to implement a functional automated clearinghouse that tracks financial transactions between ODFIs and RDFIs. The highlight of this project, which is to be implemented in the future, is the use of Java streaming to manage batch transaction requests atomically and in accordance with business logic.

For this project, I did not outsource any development to AI — I kept system design and implementation in my own hands to continue to deepen my understanding of these Java concepts and principles, and used AI/the Internet as a learning resource for new material. I wanted to share what I've put together so far because I think it showcases effective system design for the context — as I implement the final pieces (automated checking and handling of transactions, à la Spring Boot!) I will push them to this repository.

For this project, I compiled and ran these files in the VS Code terminal.
