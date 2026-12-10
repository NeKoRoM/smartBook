package com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p076a;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.buffer.stream.C5605a;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5667k;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.io.File;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.b.a.d */
/* JADX INFO: loaded from: classes.dex */
public class C5623d extends AbstractC5574d<Pair<InterfaceC5601a, UpdatePackage>, Pair<File, UpdatePackage>> {
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(InterfaceC5570b<Pair<File, UpdatePackage>> interfaceC5570b, Pair<InterfaceC5601a, UpdatePackage> pair) throws Throwable {
        GeckoLogger.m56087d("gecko-debug-tag", "start unzip full zip file, channel:", ((UpdatePackage) pair.second).getChannel());
        InterfaceC5601a interfaceC5601a = (InterfaceC5601a) pair.first;
        interfaceC5601a.mo56031b(0L);
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        File parentFile = interfaceC5601a.mo56035f().getParentFile();
        try {
            C5667k.m56134a(new C5605a(interfaceC5601a), parentFile.getAbsolutePath(), updatePackage.getChannel());
            interfaceC5601a.mo56025a();
            File file = new File(parentFile, "res");
            C5659c.m56122a(file);
            if (new File(parentFile, updatePackage.getChannel()).renameTo(file)) {
                return interfaceC5570b.mo55975a(new Pair<>(interfaceC5601a.mo56035f(), updatePackage));
            }
            throw new RuntimeException("rename unziped full zip file failed:" + parentFile.getAbsolutePath() + ", dest:" + file.getAbsolutePath() + ", exist?" + file.exists());
        } catch (Exception e3) {
            throw new RuntimeException("unzip full zip file failed, channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getFullPackage().getId() + ", dir:" + parentFile.getAbsolutePath() + ", caused by:" + e3.getMessage(), e3);
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo55971a(InterfaceC5570b<Pair<File, UpdatePackage>> interfaceC5570b, Pair<InterfaceC5601a, UpdatePackage> pair) throws Throwable {
        return a2(interfaceC5570b, pair);
    }
}
