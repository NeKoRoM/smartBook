package com.bykv.p040vk.openvk.preload.geckox.utils;

import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.utils.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C5658b {
    /* JADX INFO: renamed from: a */
    public static void m56119a(Throwable th) {
        if (C5660d.m56126a()) {
            GeckoLogger.m56088e("gecko-debug-tag", "throwIfDebug:", th);
            throw new RuntimeException(th);
        }
        GeckoLogger.m56090w("gecko-debug-tag", "throwIfDebug:", th);
    }
}
