package mk.ukim.finki.wp.lab.repository;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@DependsOn("dataHolder")
public class AuthorRepository {
    private final List<Author> authors=new ArrayList<>();

    @PostConstruct
    public void init(){
        authors.add(new Author("George", "Orwell", "UK", "Author of 1984 and Animal Farm"));
        authors.add(new Author("J.K.", "Rowling", "UK", "Author of the Harry Potter series"));
        authors.add(new Author("Stephen", "King", "USA", "Author of The Shining and IT"));

        for (int i=0; i<Math.min(authors.size(), DataHolder.books.size());i++){
            authors.get(i).setId((long) i);
            DataHolder.books.get(i).setAuthor(authors.get(i));
        }
    }

    public List<Author> findAll(){
        return authors;
    }

    public Author findById(Long id){
        return authors.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }
}
