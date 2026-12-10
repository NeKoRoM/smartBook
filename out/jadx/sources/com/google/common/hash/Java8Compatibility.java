package com.google.common.hash;

import com.google.common.annotations.GwtIncompatible;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes9.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class Java8Compatibility {
    /* JADX INFO: renamed from: a */
    static void m81465a(Buffer buffer) {
        buffer.clear();
    }

    /* JADX INFO: renamed from: b */
    static void m81466b(Buffer buffer) {
        buffer.flip();
    }

    /* JADX INFO: renamed from: c */
    static void m81467c(Buffer buffer, int i3) {
        buffer.limit(i3);
    }

    /* JADX INFO: renamed from: d */
    static void m81468d(Buffer buffer, int i3) {
        buffer.position(i3);
    }
}
