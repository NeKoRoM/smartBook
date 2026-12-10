package com.bykv.p040vk.openvk.preload.geckox.p071d;

import android.net.Uri;
import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.p068b.C5599a;
import com.bykv.p040vk.openvk.preload.geckox.p068b.C5600b;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5581k;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.h */
/* JADX INFO: loaded from: classes8.dex */
public class C5635h extends AbstractC5581k<UpdatePackage, Pair<Uri, UpdatePackage>> {

    /* JADX INFO: renamed from: h */
    private int f62793h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5581k
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Pair<Uri, UpdatePackage> mo55995a() {
        UpdatePackage updatePackage = (UpdatePackage) this.f62670g;
        List<String> urlList = updatePackage.getPatch().getUrlList();
        int i3 = this.f62793h;
        this.f62793h = i3 + 1;
        return new Pair<>(Uri.parse(urlList.get(i3)), updatePackage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5581k
    /* JADX INFO: renamed from: a */
    public final boolean mo55996a(Throwable th) {
        GeckoLogger.m56090w("gecko-debug-tag", "patch update failed", th);
        if (this.f62793h >= ((UpdatePackage) this.f62670g).getPatch().getUrlList().size()) {
            return false;
        }
        return (th instanceof C5599a) || (th instanceof C5600b);
    }
}
