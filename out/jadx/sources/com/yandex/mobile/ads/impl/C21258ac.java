package com.yandex.mobile.ads.impl;

import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ac */
/* JADX INFO: loaded from: classes10.dex */
public final class C21258ac extends Handler {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C21258ac f149882a = new C21258ac();

    private C21258ac() {
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(@NotNull LogRecord record) {
        int i3;
        Intrinsics.m151744j(record, "record");
        int i4 = C22883zb.f161864c;
        String loggerName = record.getLoggerName();
        Intrinsics.m151743i(loggerName, "getLoggerName(...)");
        int iIntValue = record.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i3 = 5;
        } else {
            i3 = record.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = record.getMessage();
        Intrinsics.m151743i(message, "getMessage(...)");
        C22883zb.m143536a(loggerName, i3, message, record.getThrown());
    }
}
