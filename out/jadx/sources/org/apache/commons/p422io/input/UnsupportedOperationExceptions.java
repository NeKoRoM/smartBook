package org.apache.commons.p422io.input;

/* JADX INFO: loaded from: classes5.dex */
final class UnsupportedOperationExceptions {
    /* JADX INFO: renamed from: a */
    static UnsupportedOperationException m162793a() {
        return m162794b("mark/reset");
    }

    /* JADX INFO: renamed from: b */
    static UnsupportedOperationException m162794b(String str) {
        return new UnsupportedOperationException(str + " not supported");
    }

    /* JADX INFO: renamed from: c */
    static UnsupportedOperationException m162795c() {
        return m162794b("mark/reset");
    }
}
