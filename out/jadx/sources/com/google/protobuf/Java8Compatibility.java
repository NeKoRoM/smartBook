package com.google.protobuf;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes3.dex */
final class Java8Compatibility {
    /* JADX INFO: renamed from: a */
    static void m88420a(Buffer buffer) {
        buffer.clear();
    }

    /* JADX INFO: renamed from: b */
    static void m88421b(Buffer buffer, int i3) {
        buffer.limit(i3);
    }

    /* JADX INFO: renamed from: c */
    static void m88422c(Buffer buffer) {
        buffer.mark();
    }

    /* JADX INFO: renamed from: d */
    static void m88423d(Buffer buffer, int i3) {
        buffer.position(i3);
    }

    /* JADX INFO: renamed from: e */
    static void m88424e(Buffer buffer) {
        buffer.reset();
    }
}
