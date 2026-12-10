package com.bykv.p040vk.openvk.preload.geckox.p071d;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.i */
/* JADX INFO: loaded from: classes14.dex */
public class C5636i extends AbstractC5574d<Pair<String, Long>, Pair<String, Long>> {
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo55971a(InterfaceC5570b<Pair<String, Long>> interfaceC5570b, Pair<String, Long> pair) throws Throwable {
        Pair<String, Long> pair2 = pair;
        GeckoLogger.m56087d("gecko-debug-tag", "update success:", pair2);
        return interfaceC5570b.mo55975a(pair2);
    }
}
