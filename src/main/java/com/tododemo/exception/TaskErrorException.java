package com.tododemo.exception;

public class TaskErrorException {
    public static final String[] TASK_QUERY_ERROR = {
            "task.query.error",
            "task query error"
    };

    public static final String[] TASK_CREATE_ERROR = {
            // content 不能为空
            "task.create.error",
            "task content cannot be empty"
    };

    public static final String[] TASK_DELETE_ERROR = {
            "task.delete.error",
            "task delete id cannot be found"
    };
}
