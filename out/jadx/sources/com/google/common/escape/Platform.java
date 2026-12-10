package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes7.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Platform {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f87498a = new ThreadLocal<char[]>() { // from class: com.google.common.escape.Platform.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public char[] initialValue() {
            return new char[1024];
        }
    };

    /* JADX INFO: renamed from: a */
    static char[] m81243a() {
        return (char[]) f87498a.get();
    }
}
