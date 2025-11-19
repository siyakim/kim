package kr.co.sysoft.myrestfulservice.repository;

import kr.co.sysoft.myrestfulservice.bean.Post;
import kr.co.sysoft.myrestfulservice.bean.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
}
