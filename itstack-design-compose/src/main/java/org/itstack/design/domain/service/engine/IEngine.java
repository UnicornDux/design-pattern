package org.itstack.design.domain.service.engine;

import org.itstack.design.domain.model.aggregates.TreeRich;
import org.itstack.design.domain.model.vo.EngineResult;

import java.util.Map;

public interface IEngine {

    EngineResult process(final Long treeId, final String userId, TreeRich treeRich, final Map<String, String> decisionMatter);

}
