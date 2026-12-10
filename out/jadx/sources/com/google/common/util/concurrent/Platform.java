package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes9.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class Platform {
    /* JADX INFO: renamed from: a */
    static boolean m82182a(Throwable th, Class cls) {
        return cls.isInstance(th);
    }
}
