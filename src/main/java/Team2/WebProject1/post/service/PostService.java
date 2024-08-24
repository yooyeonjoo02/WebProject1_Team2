package Team2.WebProject1.post.service;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.post.dto.PostDTO;
import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.post.mapper.PostMapper;
import Team2.WebProject1.post.repository.PostRepository;
import Team2.WebProject1.board.repository.BoardRepository;
import Team2.WebProject1.user.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Team2.WebProject1.user.repository.UserRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final BoardRepository boardRepository;

    @Autowired
    public PostService(PostRepository postRepository, UserRepository userRepository, BoardRepository boardRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.boardRepository = boardRepository;
    }


    //-------------------------------------------------------------------------
    // 모든 게시글 가져오기
    public List<PostDTO> getAllPosts() {
        return postRepository.findAll().stream()
                .map(PostMapper::toDTO)
                .collect(Collectors.toList());
    }

    // 해당 게시판의 모든 게시글 가져오기
    public List<PostDTO> getAllPostsByBoardId(int boardId) {
//        // Board 엔티티를 생성하거나 가져오기
//        Board board = new Board();
//        board.setBoardId(boardId);

        // Board 엔티티를 사용하여 게시글 조회
        List<Post> posts = postRepository.findByBoard_BoardId(boardId);

        // DTO로 변환
        return posts.stream()
                .map(PostDTO::new)
                .collect(Collectors.toList());
    }

//    // 해당 게시판의 해당 postId 게시글 가져오기
//    public PostDTO getPostById(int boardId, int postId) {
////        // Board 엔티티를 생성하거나 가져오기
////        Board board = new Board();
////        board.setBoardId(boardId);
//
//        // Board 엔티티와 postId를 사용하여 게시물 조회
//        Optional<Post> post = postRepository.findByBoardIdAndId(boardId, postId);
//
//        // DTO로 변환
//        return post.map(PostDTO::new).orElse(null);
//    }

    // 특정 게시글 가져오기
    public PostDTO getPostById(int postId) {
        return postRepository.findById(postId)
                .map(PostMapper::toDTO)
                .orElse(null);
    }
    //-------------------------------------------------------------------------------

//    public PostDTO savePost(PostDTO postDTO) {
//        Post post = PostMapper.toEntity(postDTO);
//        return PostMapper.toDTO(postRepository.save(post));
//    }
    public Post savePost(String title, String detail, Board boardId) {
        Post post = new Post();
        post.setPostName(title);
        post.setPostContent(detail);
        post.setBoard(boardId);
        return postRepository.save(post);
    }

    public PostDTO updatePost(int id, PostDTO postDetails) {
        return postRepository.findById(id).map(post -> {
            post.setPostName(postDetails.getPostName());
            post.setPostContent(postDetails.getPostContent());
            post.setPostDate(postDetails.getPostDate());
            post.setPostUpdated(postDetails.getPostUpdated());
//            post.setPostCreated(postDetails.getPostCreated());
            return PostMapper.toDTO(postRepository.save(post));
        }).orElse(null);
    }

    public boolean deletePost(int id) {
        return postRepository.findById(id).map(post -> {
            postRepository.delete(post);
            return true;
        }).orElse(false);
    }

    @Transactional
    public void createPost(PostDTO postDTO) {
        // 사용자 정보를 조회
        User user = userRepository.findById(postDTO.getUsrId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid user ID"));

        // Board 엔티티를 boardId를 통해 조회
        Board board = boardRepository.findById(postDTO.getBoardId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid board ID"));

        // 새 게시글 객체 생성 및 설정
        Post post = new Post();
        post.setPostName(postDTO.getPostName());
        post.setPostContent(postDTO.getPostContent());
        post.setPostDate(postDTO.getPostDate()); // 게시글 작성일
        post.setUser(user); // 게시글 작성자 설정
        post.setBoard(board); // 게시글이 속한 게시판 설정

        // 게시글 객체를 데이터베이스에 저장
        postRepository.save(post);
    }
}
