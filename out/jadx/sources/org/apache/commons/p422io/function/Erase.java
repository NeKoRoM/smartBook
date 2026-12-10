package org.apache.commons.p422io.function;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class Erase {
    /* JADX INFO: renamed from: a */
    static void m162520a(IOConsumer iOConsumer, Object obj) throws Throwable {
        try {
            iOConsumer.accept(obj);
        } catch (IOException e3) {
            m162521b(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    static RuntimeException m162521b(Throwable th) throws Throwable {
        throw th;
    }

    /* JADX INFO: renamed from: c */
    static void m162522c(IORunnable iORunnable) {
        try {
            iORunnable.run();
        } catch (IOException e3) {
            throw m162521b(e3);
        }
    }
}
