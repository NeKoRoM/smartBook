package com.bykv.p040vk.openvk.preload.geckox.p071d.p075b.p076a;

import android.net.Uri;
import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.C5598b;
import com.bykv.p040vk.openvk.preload.geckox.buffer.InterfaceC5601a;
import com.bykv.p040vk.openvk.preload.geckox.buffer.p069a.C5602a;
import com.bykv.p040vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import com.bykv.p040vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.p040vk.openvk.preload.geckox.p068b.C5599a;
import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.io.File;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.d.b.a.b */
/* JADX INFO: loaded from: classes11.dex */
public class C5621b extends AbstractC5574d<Pair<Uri, UpdatePackage>, Pair<InterfaceC5601a, UpdatePackage>> {

    /* JADX INFO: renamed from: g */
    private C5598b f62773g;

    /* JADX INFO: renamed from: h */
    private File f62774h;

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public Object mo55971a(InterfaceC5570b<Pair<InterfaceC5601a, UpdatePackage>> interfaceC5570b, Pair<Uri, UpdatePackage> pair) throws Throwable {
        GeckoLogger.m56087d("gecko-debug-tag", "start download full zip file, channel:", ((UpdatePackage) pair.second).getChannel());
        UpdatePackage updatePackage = (UpdatePackage) pair.second;
        String string = ((Uri) pair.first).toString();
        long length = updatePackage.getFullPackage().getLength();
        File file = this.f62774h;
        StringBuilder sb = new StringBuilder();
        sb.append(updatePackage.getAccessKey());
        String str = File.separator;
        sb.append(str);
        sb.append(updatePackage.getChannel());
        sb.append(str);
        sb.append(updatePackage.getVersion());
        sb.append("--updating");
        File file2 = new File(file, sb.toString());
        file2.mkdirs();
        InterfaceC5601a interfaceC5601aM56036a = C5602a.m56036a(new File(file2, "res.zip"), length);
        try {
            this.f62773g.f62719d.downloadFile(string, length, new BufferOutputStream(interfaceC5601aM56036a));
            try {
                return interfaceC5570b.mo55975a(new Pair<>(interfaceC5601aM56036a, updatePackage));
            } finally {
                interfaceC5601aM56036a.mo56034e();
            }
        } catch (Throwable th) {
            interfaceC5601aM56036a.mo56034e();
            throw new C5599a("download full zip file failed, url:" + string + ", channel:" + updatePackage.getChannel() + ", pkg id:" + updatePackage.getFullPackage().getId() + ", caused by:" + th.getMessage(), th);
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final void mo55986a(Object... objArr) {
        super.mo55986a(objArr);
        this.f62773g = (C5598b) objArr[0];
        this.f62774h = (File) objArr[1];
    }
}
