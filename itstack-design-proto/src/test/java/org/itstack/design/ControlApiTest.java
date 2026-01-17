package org.itstack.design;

import org.itstack.design.controller.QuestionBankController;
import org.junit.Test;

public class ControlApiTest {

    @Test
    public void test_questionBankController() {
        QuestionBankController questionBankController = new QuestionBankController();
        System.out.println(questionBankController.createPaper("花花", "1000001921032"));
        System.out.println(questionBankController.createPaper("豆豆", "1000001921051"));
        System.out.println(questionBankController.createPaper("大宝", "1000001921987"));
    }
}
