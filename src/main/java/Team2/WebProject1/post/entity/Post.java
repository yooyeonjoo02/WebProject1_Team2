package Team2.WebProject1.post.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "post_id")
    private int postId;

    @Column(name = "post_name", nullable = false, length = 50)
    private String postName;

    @Column(name = "post_content", nullable = false, columnDefinition = "TEXT")
    private String postContent;

    @Column(name = "post_date", nullable = false)
    private LocalDateTime postDate;

    @Column(name = "post_updated")
    private LocalDateTime postUpdated;

//    @ManyToOne
//    @JoinColumn(name = "user_id", nullable = false)
//    private Users userId;
//
//    @ManyToOne
//    @JoinColumn(name = "board_id", nullable = false)
//    private Board boardId;

}
