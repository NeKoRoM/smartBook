package com.google.common.eventbus;

import com.google.common.base.MoreObjects;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
public class EventBus {

    /* JADX INFO: renamed from: b */
    private static final Logger f87503b = Logger.getLogger(EventBus.class.getName());

    /* JADX INFO: renamed from: a */
    private final String f87504a;

    /* JADX INFO: loaded from: classes.dex */
    static final class LoggingHandler implements SubscriberExceptionHandler {

        /* JADX INFO: renamed from: a */
        static final LoggingHandler f87505a = new LoggingHandler();

        LoggingHandler() {
        }
    }

    public String toString() {
        return MoreObjects.m79259c(this).m79270j(this.f87504a).toString();
    }
}
