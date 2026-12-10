package com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p073a;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.buffer.stream.C5605a;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.p068b.C5600b;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5663g;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.io.File;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.a.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C5611a extends AbstractC5574d<Pair<InterfaceC5601a, UpdatePackage>, Pair<File, UpdatePackage>> {
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(InterfaceC5570b<Pair<File, UpdatePackage>> interfaceC5570b, Pair<InterfaceC5601a, UpdatePackage> pair) throws Throwable {
        GeckoLogger.m56087d("gecko-debug-tag", "start check full single file channel:", ((UpdatePackage) pair.second).getChannel());
        InterfaceC5601a interfaceC5601a = (InterfaceC5601a) pair.first;
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        interfaceC5601a.mo56031b(0L);
        try {
            C5663g.m56129a(new C5605a(interfaceC5601a), updatePackage.getFullPackage().getMd5());
            interfaceC5601a.mo56025a();
            return interfaceC5570b.mo55975a(new Pair<>(interfaceC5601a.mo56035f(), updatePackage));
        } catch (Throwable th) {
            throw new C5600b("check full single file failed, channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo55971a(InterfaceC5570b<Pair<File, UpdatePackage>> interfaceC5570b, Pair<InterfaceC5601a, UpdatePackage> pair) throws Throwable {
        return a2(interfaceC5570b, pair);
    }
}
