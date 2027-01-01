package com.itxinfei.health.health.assessment.service;

import com.itxinfei.health.common.mybatis.core.page.PageQuery;
import com.itxinfei.health.common.mybatis.core.page.TableDataInfo;
import com.itxinfei.health.health.assessment.domain.Suggestion;

import java.util.List;

/**
 * 评估建议 服务层（09 §2.10）
 *
 * @author itxinfei（心飞为你飞）
 */
public interface ISuggestionService {

    TableDataInfo<Suggestion> queryPageList(Suggestion bo, PageQuery pageQuery);

    List<Suggestion> queryList(Suggestion bo);

    Suggestion queryById(Long id);

    Long insert(Suggestion entity);

    Boolean update(Suggestion entity);

    Boolean deleteById(Long id);

}
