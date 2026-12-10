package com.squareup.picasso;

/* JADX INFO: loaded from: classes6.dex */
public enum MemoryPolicy {
    NO_CACHE(1),
    NO_STORE(2);


    /* JADX INFO: renamed from: b */
    final int f131006b;

    MemoryPolicy(int i3) {
        this.f131006b = i3;
    }

    /* JADX INFO: renamed from: a */
    static boolean m119582a(int i3) {
        return (i3 & NO_CACHE.f131006b) == 0;
    }

    /* JADX INFO: renamed from: b */
    static boolean m119583b(int i3) {
        return (i3 & NO_STORE.f131006b) == 0;
    }
}
