package com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.io.File;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.a.b.e */
/* JADX INFO: loaded from: classes9.dex */
public class C5618e extends AbstractC5574d<Pair<File, UpdatePackage>, Pair<String, Long>> {
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo55971a(InterfaceC5570b<Pair<String, Long>> interfaceC5570b, Pair<File, UpdatePackage> pair) throws Throwable {
        Pair<File, UpdatePackage> pair2 = pair;
        GeckoLogger.m56087d("gecko-debug-tag", "start active merged single file,channel:", ((UpdatePackage) pair2.second).getChannel());
        File parentFile = ((File) pair2.first).getParentFile().getParentFile();
        long version = ((UpdatePackage) pair2.second).getVersion();
        File file = new File(parentFile.getParentFile(), String.valueOf(version));
        C5659c.m56122a(file);
        if (parentFile.renameTo(file)) {
            return interfaceC5570b.mo55975a(new Pair<>(((UpdatePackage) pair2.second).getChannel(), Long.valueOf(version)));
        }
        throw new RuntimeException("active merged single file failed:" + parentFile.getAbsolutePath());
    }
}
