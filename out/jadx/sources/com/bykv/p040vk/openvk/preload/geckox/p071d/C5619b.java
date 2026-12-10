package com.bykv.p040vk.openvk.preload.geckox.p071d;

import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5580j;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.b */
/* JADX INFO: loaded from: classes3.dex */
public class C5619b extends AbstractC5580j<UpdatePackage, UpdatePackage> {
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5580j
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String mo55992a(UpdatePackage updatePackage) {
        UpdatePackage updatePackage2 = updatePackage;
        UpdatePackage.Package patch = updatePackage2.getPatch();
        if (patch == null) {
            GeckoLogger.m56087d("gecko-debug-tag", "start full update, channel:", updatePackage2.getChannel());
            return "full";
        }
        List<String> urlList = patch.getUrlList();
        if (urlList == null || urlList.isEmpty()) {
            GeckoLogger.m56087d("gecko-debug-tag", "start full update, channel:", updatePackage2.getChannel());
            return "full";
        }
        GeckoLogger.m56087d("gecko-debug-tag", "start full update, channel:", updatePackage2.getChannel());
        return "patch";
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5580j
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String mo55993a(UpdatePackage updatePackage, Throwable th, String str) {
        UpdatePackage updatePackage2 = updatePackage;
        if ("patch".equals(str)) {
            GeckoLogger.m56087d("gecko-debug-tag", "start full update, channel:", updatePackage2.getChannel());
            return "full";
        }
        throw new RuntimeException("full update failed, caused by:" + th.getMessage(), th);
    }
}
