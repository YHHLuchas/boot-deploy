package com.smhrd.boot.repository;

import com.smhrd.boot.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository                    // <테이블로 만들어지는 객체(class)의 이름, >
public interface MovieRepository extends JpaRepository<Movie,Long> {

}
