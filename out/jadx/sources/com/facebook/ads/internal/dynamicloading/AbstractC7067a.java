package com.facebook.ads.internal.dynamicloading;

import dalvik.system.InMemoryDexClassLoader;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.internal.dynamicloading.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC7067a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InMemoryDexClassLoader m61694a(ByteBuffer byteBuffer, ClassLoader classLoader) {
        return new InMemoryDexClassLoader(byteBuffer, classLoader);
    }
}
