package com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p074b;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.buffer.p069a.C5602a;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.p071d.p072a.p073a.C5612b;
import com.bykv.p040vk.openvk.preload.geckox.utils.BsPatch;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.io.File;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.a.b.d */
/* JADX INFO: loaded from: classes6.dex */
public class C5617d extends AbstractC5574d<Pair<InterfaceC5601a, UpdatePackage>, Pair<InterfaceC5601a, UpdatePackage>> {

    /* JADX INFO: renamed from: g */
    private C5598b f62772g;

    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
    private static Object a2(InterfaceC5570b<Pair<InterfaceC5601a, UpdatePackage>> interfaceC5570b, Pair<InterfaceC5601a, UpdatePackage> pair) throws Throwable {
        GeckoLogger.m56087d("gecko-debug-tag", "start merge patch single file, channel:", ((UpdatePackage) pair.second).getChannel());
        InterfaceC5601a interfaceC5601a = (InterfaceC5601a) pair.first;
        File fileMo56035f = interfaceC5601a.mo56035f();
        interfaceC5601a.mo56025a();
        interfaceC5601a.mo56034e();
        File parentFile = fileMo56035f.getParentFile().getParentFile();
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        StringBuilder sb = new StringBuilder();
        sb.append(updatePackage.getLocalVersion());
        String str = File.separator;
        sb.append(str);
        sb.append("res");
        File file = new File(parentFile, sb.toString());
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            throw new RuntimeException("can not found old full single file,:" + file.getAbsolutePath());
        }
        File file2 = fileArrListFiles[0];
        File file3 = new File(fileMo56035f.getParentFile(), "res" + str + C5612b.m56052a(updatePackage, updatePackage.getFullPackage().getUrlList().get(0)));
        C5659c.m56122a(file3);
        try {
            try {
                BsPatch.m56106a(file2, fileMo56035f, file3.getParentFile(), file3.getName());
                C5659c.m56122a(fileMo56035f);
                InterfaceC5601a interfaceC5601aM56036a = C5602a.m56036a(file3, file3.length());
                try {
                    return interfaceC5570b.mo55975a(new Pair<>(interfaceC5601aM56036a, updatePackage));
                } finally {
                    interfaceC5601aM56036a.mo56034e();
                }
            } catch (Throwable th) {
                C5659c.m56122a(fileMo56035f);
                throw th;
            }
        } catch (Exception e3) {
            throw new RuntimeException("merge patch single file failed, channel：" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getPatch().getId() + ", caused by:" + e3.getMessage(), e3);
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
        this.f62772g = (C5598b) objArr[0];
    }
}
