package com.bykv.p040vk.openvk.preload.geckox.p066a.p067a;

import android.annotation.SuppressLint;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.b */
/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"CI_StaticFieldLeak"})
public abstract class AbstractC5591b {

    /* JADX INFO: renamed from: a */
    public static final AbstractC5591b f62705a = new C5593d();

    /* JADX INFO: renamed from: b */
    public static final AbstractC5591b f62706b = new C5595f();

    /* JADX INFO: renamed from: c */
    public static final AbstractC5591b f62707c = new C5594e();

    /* JADX INFO: renamed from: d */
    protected C5590a f62708d;

    /* JADX INFO: renamed from: e */
    protected File f62709e;

    /* JADX INFO: renamed from: f */
    protected List<String> f62710f;

    /* JADX INFO: renamed from: a */
    public abstract void mo56009a();

    /* JADX INFO: renamed from: a */
    public void mo56010a(C5590a c5590a, File file, List<String> list) {
        this.f62708d = c5590a;
        this.f62709e = file;
        this.f62710f = list;
    }
}
