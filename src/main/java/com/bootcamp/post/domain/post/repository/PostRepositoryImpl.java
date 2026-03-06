package com.bootcamp.post.domain.post.repository;

import com.bootcamp.post.domain.post.dto.SearchCond;
import com.bootcamp.post.domain.post.dto.SearchType;
import com.bootcamp.post.domain.post.entity.Post;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

import static com.bootcamp.post.domain.post.entity.QPost.post;

@RequiredArgsConstructor
public class PostRepositoryImpl implements CustomPostRepository{

    private final JPAQueryFactory queryFactory;

    @Override
    public Page<Post> search(SearchCond searchCond, Pageable pageable) {
        List<Post> content = queryFactory.selectFrom(post)
                .where(hasCondition(searchCond))
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .orderBy(post.createdAt.desc())
                .fetch();

        JPAQuery<Long> countQuery = queryFactory.select(post.count())
                .from(post)
                .where();


        return PageableExecutionUtils.getPage(content,pageable,countQuery::fetchOne);
    }

    private BooleanExpression hasCondition(SearchCond searchCond){
        if (searchCond == null || !StringUtils.hasText(searchCond.keyword())){
            return null;
        }

        String keyword = searchCond.keyword();

        return switch (searchCond.searchType()){
            //검색조건 미적용시 전체 조회
            case null -> post.author.containsIgnoreCase(keyword)
                    .or(post.title.containsIgnoreCase(keyword))
                    .or(post.content.containsIgnoreCase(keyword));
            case SearchType.AUTHOR -> post.author.containsIgnoreCase(keyword);
            case SearchType.TITLE -> post.title.containsIgnoreCase(keyword);
            case SearchType.TITLE_CONTENT -> post.title.containsIgnoreCase(keyword)
                    .or(post.content.containsIgnoreCase(keyword));
            default -> null;
        };
    }
}
