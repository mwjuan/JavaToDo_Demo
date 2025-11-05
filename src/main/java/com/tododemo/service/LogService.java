package com.tododemo.service;

import com.tododemo.common.CurrentLocal;
import com.tododemo.entity.Log;
import com.tododemo.enu.LogType;
import com.tododemo.repository.LogRepository;
import com.tododemo.service.impl.LogServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class LogService implements LogServiceImpl {
    @Autowired
    LogRepository logRepository;

    @Override
    public Log getLogById(Long id) {
        return logRepository.findById(id).get();
    }

    public void info(String content) {
        this.saveLog(String.format("【%s】%s", LogType.Info, content), LogType.Info.getType());
    }

    public void error(String content) {
        this.saveLog(String.format("【%s】%s", LogType.Error, content), LogType.Error.getType());
    }

    public void warn(String content) {
        this.saveLog(String.format("【%s】%s", LogType.Warn, content), LogType.Warn.getType());
    }

    private void saveLog(String content, String type) {
        Log log = new Log();
        log.setContent(content);
        log.setType(type);
        log.setCreatedAt(new Date());
        log.setUpdatedAt(new Date());

        if (null != CurrentLocal.getThreadLocal() && null != CurrentLocal.getThreadLocal().get()) {
            log.setUser(CurrentLocal.getThreadLocal().get().getId());
        }
        logRepository.save(log);
    }
}
