Endpoint `/find/book/{id}`

```
{
    "id": 1,
    "name": "book 1"
}
```

Test:
App.java

"/find/book/{id}" -> new BookController(new Repo())

Class BookController

constructor (RepositoryInterface repo) {
    Repository repo = repo;
}

public String resolve(Request request)
{
    book = this.repository.find(request.id())

    return {
        "id": book.id(),
        ...
    }
}

Class Repository implements RepositoryInterface
{
    public find (id) {
        query = "SELECT * FROM BOOKS WHERE ID = ?" 
    }
}



BookControllerTest.java

itMustReturnABook() {
    repo = Mockito(RepositoryInterface)
      ->when("find")
      ->return(
        new Book("1", "book 1")
      )
    bookController = new BookController(repo)

    response = bookController.resolve("1")

    assertEquals(
        {
    "id": 1,
    "name": "book 1"
}, response
    );
}