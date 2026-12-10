package com.bykv.p040vk.openvk.preload.geckox.p071d;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5666j;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.d */
/* JADX INFO: loaded from: classes4.dex */
public class C5631d extends AbstractC5574d<List<String>, List<Pair<String, Long>>> {

    /* JADX INFO: renamed from: g */
    private File f62788g;

    /* JADX INFO: renamed from: h */
    private String f62789h;

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo55971a(InterfaceC5570b<List<Pair<String, Long>>> interfaceC5570b, List<String> list) throws Throwable {
        List<String> list2 = list;
        GeckoLogger.m56087d("gecko-debug-tag", "get local channel version:", list2);
        File file = new File(this.f62788g, this.f62789h);
        ArrayList arrayList = new ArrayList();
        for (String str : list2) {
            Long lM56132a = C5666j.m56132a(new File(file, str));
            arrayList.add(new Pair<>(str, Long.valueOf(lM56132a == null ? 0L : lM56132a.longValue())));
        }
        return interfaceC5570b.mo55975a(arrayList);
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final void mo55986a(Object... objArr) {
        super.mo55986a(objArr);
        this.f62788g = (File) objArr[0];
        this.f62789h = (String) objArr[1];
    }
}
