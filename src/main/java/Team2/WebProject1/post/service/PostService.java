package Team2.WebProject1.post.service;

import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.post.repository.PostRepository;
import Team2.WebProject1.user.entity.User;
import Team2.WebProject1.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository){
        this.postRepository = postRepository;
    }

    @Autowired
    private UserRepository userRepository;

    // 게시물 생성
    public Post createPost(Post post, int usrId) {
        User user = userRepository.findById(usrId).orElseThrow(()-> new IllegalArgumentException("Invalid user ID"));
        post.setUser(user);
        return postRepository.save(post);
    }

    // 게시물 ID로 조회
    public Optional<Post> getPostById(int postId) {
        return postRepository.findById(postId);
    }

    // 모든 게시물 조회
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    // 게시물 업데이트
    public Post updatePost(int postId, Post updatedPost) {
        if (postRepository.existsById(postId)) {
            updatedPost.setPostId(postId);
            return postRepository.save(updatedPost);
        } else {
            return null;
        }
    }

    // 게시물 삭제
    public void deletePost(int postId) {
        postRepository.deleteById(postId);
    }
}