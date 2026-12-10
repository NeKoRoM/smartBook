package com.yandex.mobile.ads.impl;

import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fo */
/* JADX INFO: loaded from: classes14.dex */
final class C21621fo {
    @CanIgnoreReturnValue
    /* JADX INFO: renamed from: a */
    static int m136251a(int i3, String str) {
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i3);
    }
}
