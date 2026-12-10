package com.bykv.p040vk.openvk.preload.geckox.p066a.p067a;

import com.bykv.p040vk.openvk.preload.geckox.p066a.C5597c;
import com.bykv.p040vk.openvk.preload.geckox.utils.C5659c;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.e */
/* JADX INFO: loaded from: classes4.dex */
final class C5594e extends AbstractC5591b {
    C5594e() {
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.p066a.p067a.AbstractC5591b
    /* JADX INFO: renamed from: a */
    public final void mo56009a() {
        Iterator<String> it = this.f62710f.iterator();
        while (it.hasNext()) {
            List<File> listM56123b = C5659c.m56123b(new File(this.f62709e, it.next()));
            if (listM56123b != null && listM56123b.size() > this.f62708d.f62699a) {
                for (File file : listM56123b.subList(0, listM56123b.size() - this.f62708d.f62699a)) {
                    C5597c.m56017b(file.getAbsolutePath());
                    if (this.f62708d.f62701c != null) {
                        file.getName();
                    }
                }
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.p066a.p067a.AbstractC5591b
    /* JADX INFO: renamed from: a */
    public final void mo56010a(C5590a c5590a, File file, List<String> list) {
        super.mo56010a(c5590a, file, list);
    }
}
