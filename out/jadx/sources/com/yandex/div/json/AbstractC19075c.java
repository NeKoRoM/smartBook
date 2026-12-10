package com.yandex.div.json;

import com.yandex.div.internal.Assert;
import com.yandex.div.internal.Log;

/* JADX INFO: renamed from: com.yandex.div.json.c */
/* JADX INFO: loaded from: classes14.dex */
public abstract /* synthetic */ class AbstractC19075c {
    static {
        ParsingErrorLogger parsingErrorLogger = ParsingErrorLogger.f136306a;
    }

    /* JADX INFO: renamed from: a */
    public static void m124175a(ParsingErrorLogger parsingErrorLogger, Exception exc, String str) {
        parsingErrorLogger.mo123477a(exc);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m124176b(Exception exc) {
        if (Log.m123256e()) {
            Log.m123254c("ParsingErrorLogger", "An error occurred during parsing process", exc);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m124177c(Exception exc) {
        if (Assert.m123228q()) {
            Assert.m123223l(exc.getMessage(), exc);
        }
    }
}
