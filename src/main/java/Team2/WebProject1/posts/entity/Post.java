package Team2.WebProject1.posts.entity;
import Team2.WebProject1.comments.entity.Comments;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@Table(name = "Posts")

public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "post_id", nullable = false)
    private int postId;

    @Column(nullable = false, length = 50)
    private String postName;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String postContent;

    @Column(nullable = false)
    private LocalDateTime postDate;

    @Column
    private LocalDateTime postUpdated;

    @ManyToOne
    @JoinColumn(name = "usr_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "board_id", nullable = false)
    private Board board;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comments> comments;  // Comments와의 관계 설정
}
