package Team2.WebProject1.comments.entity;

import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.user.entity.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Comments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int commentId;

    @Column(nullable = false, length = 255)
    private String content;

    @Column(nullable = false)
    private LocalDateTime date;

    @Column(nullable = false)
    private boolean registration;

//    @ManyToOne
//    @JoinColumn(name = "post_id", nullable = false)
//    private Post post;

    @ManyToOne
    @JoinColumn(name = "usr_id", nullable = false)
    private User user;
}
