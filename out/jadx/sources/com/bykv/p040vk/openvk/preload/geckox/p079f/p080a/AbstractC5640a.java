package com.bykv.p040vk.openvk.preload.geckox.p079f.p080a;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.f.a.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC5640a {

    /* JADX INFO: renamed from: a */
    private File f62801a;

    public AbstractC5640a(File file) {
        this.f62801a = file;
    }

    /* JADX INFO: renamed from: a */
    protected abstract InputStream mo56065a(File file, String str) throws IOException;

    /* JADX INFO: renamed from: a */
    public final InputStream m56066a(String str) throws IOException {
        return mo56065a(this.f62801a, str);
    }

    /* JADX INFO: renamed from: b */
    protected abstract boolean mo56067b(File file, String str) throws IOException;

    /* JADX INFO: renamed from: b */
    public final boolean m56068b(String str) throws IOException {
        return mo56067b(this.f62801a, str);
    }
}
