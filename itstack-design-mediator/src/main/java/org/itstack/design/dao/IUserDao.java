package org.itstack.design.dao;

import org.itstack.design.po.User;

public interface IUserDao {

     User queryUserInfoById(Long id);

}
