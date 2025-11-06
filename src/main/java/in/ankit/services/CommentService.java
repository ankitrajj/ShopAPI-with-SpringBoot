package in.ankit.services;

import java.util.List;

import in.ankit.dto.CommentDTO;
import in.ankit.exceptions.DataNotFoundException;
import in.ankit.models.Comment;
import in.ankit.responses.CommentResponse;

public interface CommentService {
    Comment insertComment(CommentDTO comment);

    void deleteComment(Long id);

    void updateComment(Long id, CommentDTO comment) throws DataNotFoundException;

    List<CommentResponse> getCommentByUserAndProduct(Long userId, Long productId);

    List<CommentResponse> getCommentByProduct(Long productId);
}
