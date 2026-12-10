package com.squareup.picasso;

/* JADX INFO: loaded from: classes5.dex */
public enum NetworkPolicy {
    NO_CACHE(1),
    NO_STORE(2),
    OFFLINE(4);


    /* JADX INFO: renamed from: b */
    final int f131011b;

    NetworkPolicy(int i3) {
        this.f131011b = i3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m119584a(int i3) {
        return (i3 & OFFLINE.f131011b) != 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m119585b(int i3) {
        return (i3 & NO_CACHE.f131011b) == 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m119586c(int i3) {
        return (i3 & NO_STORE.f131011b) == 0;
    }
}
