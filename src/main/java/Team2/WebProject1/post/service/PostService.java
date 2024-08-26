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

import java.util.Collections;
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
    //------------------------------------------------------------------------
    // 해당 게시판의 해당 postId 게시글 가져오기
//    public List<PostDTO> getPostById(int boardId, int postId) {
//        // 1. Board 엔티티를 boardId로 조회
//        Board board = boardRepository.findById(boardId).orElse(null);
//
//        // 2. Post 엔티티를 board와 postId로 조회
//        List<Post> posts = postRepository.findByBoardAndPostId(boardId, postId);
//
//        // 3. 조회된 게시물 리스트를 DTO 리스트로 변환
//        return posts.stream()
//                .map(PostDTO::new)
//                .collect(Collectors.toList());
//    }
    public List<PostDTO> getPostById(Board boardId, int postId) {
        // 1. Board 엔티티를 boardId로 조회
        Optional<Board> boardOptional = boardRepository.findById(boardId.getBoardId());
        if (!boardOptional.isPresent()) {
            // Board 엔티티가 존재하지 않을 경우 처리 (예: 빈 리스트 반환)
            return Collections.emptyList();
        }
        Board board = boardOptional.get();

        // 2. Post 엔티티를 board와 postId로 조회
        List<Post> posts = postRepository.findByBoardAndPostId(boardId, postId);

        // 3. 조회된 게시물 리스트를 DTO 리스트로 변환
        return posts.stream()
                .map(PostDTO::new)
                .collect(Collectors.toList());
    }
    //-------------------------------------------------------------------------------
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

    // 8/24 18시 추가
    public List<Post> findPostsByBoardName(String boardName) {
        return postRepository.findByBoard_BrdName(boardName);
    }

    public List<Post> findPostsByBoardId(int id) {
        return postRepository.findByBoard_BoardId(id);
    }


    public void savePost(Post post) {
        postRepository.save(post);
    }
    //
}
