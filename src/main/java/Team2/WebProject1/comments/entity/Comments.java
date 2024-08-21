package Team2.WebProject1.comments.entity;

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
    private int comment_id;

    @Column(nullable = false, length = 255)
    private String cmt_content;

    @Column(nullable = false)
    private LocalDateTime cmt_date;

    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean is_registeration = false;
    /*
    @ManyToOne
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;

    @ManyToOne
    @JoinColumn(name = "usr_id", nullable = false)
    private User user;
    */

}
