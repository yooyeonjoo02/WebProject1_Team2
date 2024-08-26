package Team2.WebProject1.posts.service;

import Team2.WebProject1.comments.repository.CommentsRepository;
import Team2.WebProject1.posts.dto.PostDTO;
import Team2.WebProject1.posts.entity.Post;
import Team2.WebProject1.posts.mapper.PostMapper;
import Team2.WebProject1.posts.repository.PostRepository;
import Team2.WebProject1.user.entity.User;
import Team2.WebProject1.user.repository.UserRepository;
import Team2.WebProject1.board.entity.Board;
import Team2.WebProject1.board.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final BoardRepository boardRepository;
    private final CommentsRepository commentsRepository;

    @Autowired
    public PostService(PostRepository postRepository, UserRepository userRepository, BoardRepository boardRepository, CommentsRepository commentsRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.boardRepository = boardRepository;
        this.commentsRepository = commentsRepository;
    }

    public List<PostDTO> getAllPosts() {
        return postRepository.findAll().stream()
                .map(PostMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<PostDTO> getAllPostsByBoardId(int boardId) {
        return postRepository.findByBoard_BoardId(boardId).stream()
                .map(PostMapper::toDTO)
                .collect(Collectors.toList());
    }

    public PostDTO getPostById(int id) {
        return postRepository.findById(id)
                .map(PostMapper::toDTO)
                .orElse(null);
    }

    public PostDTO savePost(PostDTO postDTO) {
        User user = userRepository.findById(postDTO.getUsrId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid user ID"));

        Board board = boardRepository.findById(postDTO.getBoardId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid board ID"));

        Post post = PostMapper.toEntity(postDTO, user, board);

        Post savedPost = postRepository.save(post);
        return PostMapper.toDTO(savedPost);
    }

    public PostDTO updatePost(int id, PostDTO postDetails) {
        return postRepository.findById(id).map(post -> {
            post.setPostName(postDetails.getPostName());
            post.setPostContent(postDetails.getPostContent());
            post.setPostUpdated(postDetails.getPostUpdated());
            return PostMapper.toDTO(postRepository.save(post));
        }).orElse(null);
    }


//    public boolean deletePost(int id) {
//        return postRepository.findById(id).map(post -> {
//            postRepository.delete(post);
//            return true;
//        }).orElse(false);
//    }
    public PostDTO deletePost(int id) {
        return postRepository.findById(id).map(post -> {
            commentsRepository.deleteByPost_PostId(id); // 참조된 댓글 먼저 삭제
            postRepository.delete(post);
            return PostMapper.toDTO(post);
        }).orElse(null);
    }




}
