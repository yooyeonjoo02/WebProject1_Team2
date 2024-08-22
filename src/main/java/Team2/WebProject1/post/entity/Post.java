package Team2.WebProject1.post.entity;

import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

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

    @Column(name = "post_name", nullable = false, length = 50)
    private String postName;

    @Column(name = "post_content", nullable = false, columnDefinition = "TEXT")
    private String postContent;

    @Column(name = "post_date", nullable = false)
    private LocalDateTime postDate;

    @Column(name = "post_updated")
    private LocalDateTime postUpdated;

    @Column(name = "post_created")
    private LocalDateTime postCreated;

    @ManyToOne
    @JoinColumn(name = "usr_id", nullable = false)
    private User user;

//    @ManyToOne
//    @JoinColumn(name = "board_id", nullable = false)
//    private Board board;
}
