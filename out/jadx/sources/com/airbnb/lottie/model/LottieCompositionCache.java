package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;
import androidx.collection.LruCache;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class LottieCompositionCache {

    /* JADX INFO: renamed from: b */
    private static final LottieCompositionCache f51387b = new LottieCompositionCache();

    /* JADX INFO: renamed from: a */
    private final LruCache f51388a = new LruCache(20);

    LottieCompositionCache() {
    }

    /* JADX INFO: renamed from: b */
    public static LottieCompositionCache m43937b() {
        return f51387b;
    }

    /* JADX INFO: renamed from: a */
    public LottieComposition m43938a(String str) {
        if (str == null) {
            return null;
        }
        return (LottieComposition) this.f51388a.get(str);
    }

    /* JADX INFO: renamed from: c */
    public void m43939c(String str, LottieComposition lottieComposition) {
        if (str == null) {
            return;
        }
        this.f51388a.put(str, lottieComposition);
    }
}
