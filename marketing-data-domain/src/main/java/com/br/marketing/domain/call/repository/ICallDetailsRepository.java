package com.br.marketing.domain.call.repository;

import com.br.marketing.domain.call.model.entity.CallDetailsEntity;
import java.util.List;

/**
 * @ClassName ICallDetailsRepository
 * @Description TODO
 * @Author kongbx
 * @Date 2024/5/14 19:40
 */
public interface ICallDetailsRepository {

    CallDetailsEntity getCallDetailsById(Long id);
}
