package org.itstack.design.dao;

import org.itstack.design.po.School;

public interface ISchoolDao {

    School querySchoolInfoById(Long treeId);

}
