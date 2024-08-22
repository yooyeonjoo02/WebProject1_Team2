package Team2.WebProject1.post.service;

import Team2.WebProject1.post.dto.PostDTO;
import Team2.WebProject1.post.entity.Post;
import Team2.WebProject1.post.mapper.PostMapper;
import Team2.WebProject1.post.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<PostDTO> getAllPosts() {
        return postRepository.findAll().stream()
                .map(PostMapper::toDTO)
                .collect(Collectors.toList());
    }

    public PostDTO getPostById(int id) {
        return postRepository.findById(id)
                .map(PostMapper::toDTO)
                .orElse(null);
    }

    public PostDTO savePost(PostDTO postDTO) {
        Post post = PostMapper.toEntity(postDTO);
        return PostMapper.toDTO(postRepository.save(post));
    }

    public PostDTO updatePost(int id, PostDTO postDetails) {
        return postRepository.findById(id).map(post -> {
            post.setPostName(postDetails.getPostName());
            post.setPostContent(postDetails.getPostContent());
            post.setPostDate(postDetails.getPostDate());
            post.setPostUpdated(postDetails.getPostUpdated());
            post.setPostCreated(postDetails.getPostCreated());
            return PostMapper.toDTO(postRepository.save(post));
        }).orElse(null);
    }

    public boolean deletePost(int id) {
        return postRepository.findById(id).map(post -> {
            postRepository.delete(post);
            return true;
        }).orElse(false);
    }
}
