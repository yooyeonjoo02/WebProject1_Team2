package Team2.WebProject1.board.entity;

import Team2.WebProject1.posts.entity.Post;
import Team2.WebProject1.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Board {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "board_id")
    private int boardId; // id

    @Column(name = "brd_name", nullable = false, length = 50)
    private String brdName; // title


    @Column(name = "brd_intro", nullable = false, length = 255)
    private String brdIntro; // content

    @Column(name = "brd_date", nullable = false)
    private LocalDateTime brdDate;

    @ManyToOne
    @JoinColumn(name = "usr_id", nullable = false)
    private User user; // User 엔티티와의 관계

    @PrePersist
    protected void onCreate() {
        this.brdDate = LocalDateTime.now();
    }
    // 게시판 수정을 위해 추가한 코딩
    @PreUpdate
    protected void onUpdate() {
        if (this.brdDate == null) {
            this.brdDate = LocalDateTime.now();
        }
    }

    @OneToMany(mappedBy = "board", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Post> posts;

}
