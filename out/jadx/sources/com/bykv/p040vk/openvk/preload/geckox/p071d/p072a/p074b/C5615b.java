package com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.buffer.stream.C5605a;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.p068b.C5600b;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5663g;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.a.b.b */
/* JADX INFO: loaded from: classes14.dex */
public class C5615b extends AbstractC5574d<Pair<InterfaceC5601a, UpdatePackage>, Pair<InterfaceC5601a, UpdatePackage>> {
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(InterfaceC5570b<Pair<InterfaceC5601a, UpdatePackage>> interfaceC5570b, Pair<InterfaceC5601a, UpdatePackage> pair) throws Throwable {
        GeckoLogger.m56087d("gecko-debug-tag", "start check patch single file, channel:", ((UpdatePackage) pair.second).getChannel());
        InterfaceC5601a interfaceC5601a = (InterfaceC5601a) pair.first;
        interfaceC5601a.mo56031b(0L);
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        try {
            C5663g.m56129a(new C5605a(interfaceC5601a), updatePackage.getPatch().getMd5());
            return interfaceC5570b.mo55975a(pair);
        } catch (Throwable th) {
            throw new C5600b("check patch single file failed, channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getPatch().getId() + ", caused by:" + th.getMessage(), th);
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo55971a(InterfaceC5570b<Pair<InterfaceC5601a, UpdatePackage>> interfaceC5570b, Pair<InterfaceC5601a, UpdatePackage> pair) throws Throwable {
        return a2(interfaceC5570b, pair);
    }
}
