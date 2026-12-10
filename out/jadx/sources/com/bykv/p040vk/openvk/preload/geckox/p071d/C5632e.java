package com.bykv.p040vk.openvk.preload.geckox.p071d;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5666j;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.e */
/* JADX INFO: loaded from: classes4.dex */
public class C5632e extends AbstractC5574d<String, Map<String, List<Pair<String, Long>>>> {

    /* JADX INFO: renamed from: g */
    private File f62790g;

    /* JADX INFO: renamed from: h */
    private List<String> f62791h;

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo55971a(InterfaceC5570b<Map<String, List<Pair<String, Long>>>> interfaceC5570b, String str) throws Throwable {
        Long lM56132a;
        GeckoLogger.m56087d("gecko-debug-tag", "get local channel version:", str);
        HashMap map = new HashMap();
        for (String str2 : this.f62791h) {
            File file = new File(this.f62790g, str2);
            String[] list = file.list();
            ArrayList arrayList = new ArrayList();
            if (list != null && list.length > 0) {
                for (String str3 : list) {
                    File file2 = new File(file, str3);
                    if (file2.isDirectory() && (lM56132a = C5666j.m56132a(file2)) != null) {
                        arrayList.add(new Pair<>(str3, lM56132a));
                    }
                }
            }
            map.put(str2, arrayList);
        }
        return interfaceC5570b.mo55975a(map);
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final void mo55986a(Object... objArr) {
        super.mo55986a(objArr);
        this.f62790g = (File) objArr[0];
        this.f62791h = (List) objArr[1];
    }
}
