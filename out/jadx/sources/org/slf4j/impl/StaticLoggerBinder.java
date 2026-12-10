package org.slf4j.impl;

import org.slf4j.ILoggerFactory;
import org.slf4j.spi.LoggerFactoryBinder;

/* JADX INFO: loaded from: classes11.dex */
public class StaticLoggerBinder implements LoggerFactoryBinder {

    /* JADX INFO: renamed from: b */
    private static final StaticLoggerBinder f187568b = new StaticLoggerBinder();

    /* JADX INFO: renamed from: c */
    public static String f187569c = "1.6.99";

    /* JADX INFO: renamed from: d */
    private static final String f187570d = AndroidLoggerFactory.class.getName();

    /* JADX INFO: renamed from: a */
    private final ILoggerFactory f187571a = new AndroidLoggerFactory();

    private StaticLoggerBinder() {
    }

    /* JADX INFO: renamed from: c */
    public static StaticLoggerBinder m165341c() {
        return f187568b;
    }

    /* JADX INFO: renamed from: a */
    public ILoggerFactory m165342a() {
        return this.f187571a;
    }

    /* JADX INFO: renamed from: b */
    public String m165343b() {
        return f187570d;
    }
}
