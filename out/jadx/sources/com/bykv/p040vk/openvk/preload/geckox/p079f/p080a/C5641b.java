package com.bykv.p040vk.openvk.preload.geckox.p079f.p080a;

import com.bykv.p040vk.openvk.preload.geckox.logger.GeckoLogger;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.f.a.b */
/* JADX INFO: loaded from: classes14.dex */
public final class C5641b extends AbstractC5640a {
    public C5641b(File file) {
        super(file);
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.p079f.p080a.AbstractC5640a
    /* JADX INFO: renamed from: a */
    protected final InputStream mo56065a(File file, String str) throws IOException {
        GeckoLogger.m56087d("gecko-debug-tag", "MyArchiveFileLoader, file:", new File(str).getCanonicalPath());
        return null;
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.p079f.p080a.AbstractC5640a
    /* JADX INFO: renamed from: b */
    protected final boolean mo56067b(File file, String str) throws IOException {
        new File(str).getCanonicalPath();
        return false;
    }
}
