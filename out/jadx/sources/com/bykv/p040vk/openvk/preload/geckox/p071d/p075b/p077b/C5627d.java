package com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p077b;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.buffer.p069a.C5602a;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.utils.BsPatch;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.io.File;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.b.b.d */
/* JADX INFO: loaded from: classes7.dex */
public class C5627d extends AbstractC5574d<Pair<InterfaceC5601a, UpdatePackage>, Pair<InterfaceC5601a, UpdatePackage>> {

    /* JADX INFO: renamed from: g */
    private C5598b f62777g;

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(InterfaceC5570b<Pair<InterfaceC5601a, UpdatePackage>> interfaceC5570b, Pair<InterfaceC5601a, UpdatePackage> pair) throws Throwable {
        GeckoLogger.m56087d("gecko-debug-tag", "start merge patch zip file, channel:", ((UpdatePackage) pair.second).getChannel());
        InterfaceC5601a interfaceC5601a = (InterfaceC5601a) pair.first;
        File fileMo56035f = interfaceC5601a.mo56035f();
        interfaceC5601a.mo56025a();
        interfaceC5601a.mo56034e();
        File parentFile = fileMo56035f.getParentFile().getParentFile();
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        File file = new File(parentFile, updatePackage.getLocalVersion() + File.separator + "res.zip");
        File file2 = new File(fileMo56035f.getParentFile(), "res.zip");
        C5659c.m56122a(file2);
        try {
            try {
                BsPatch.m56106a(file, fileMo56035f, file2.getParentFile(), file2.getName());
                C5659c.m56122a(fileMo56035f);
                InterfaceC5601a interfaceC5601aM56036a = C5602a.m56036a(file2, file2.length());
                try {
                    return interfaceC5570b.mo55975a(new Pair<>(interfaceC5601aM56036a, updatePackage));
                } finally {
                    interfaceC5601aM56036a.mo56034e();
                }
            } catch (Exception e3) {
                throw new RuntimeException("merged patch zip file failed, channel：" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getPatch().getId() + ", caused by:" + e3.getMessage(), e3);
            }
        } catch (Throwable th) {
            C5659c.m56122a(fileMo56035f);
            throw th;
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo55971a(InterfaceC5570b<Pair<InterfaceC5601a, UpdatePackage>> interfaceC5570b, Pair<InterfaceC5601a, UpdatePackage> pair) throws Throwable {
        return a2(interfaceC5570b, pair);
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final void mo55986a(Object... objArr) {
        super.mo55986a(objArr);
        this.f62777g = (C5598b) objArr[0];
    }
}
