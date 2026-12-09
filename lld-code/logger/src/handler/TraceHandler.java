package handler;

import enums.LogLevel;

public class TraceHandler extends LogHandler{
    @Override
    protected boolean canHandle(LogLevel level) {
        return level == LogLevel.TRACE;
    }
}
