package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class dg0 implements i80, w62, ig0, rw0, ri1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LinkedHashSet f151507a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final LinkedHashSet f151508b = new LinkedHashSet();

    /* JADX INFO: renamed from: c */
    @NotNull
    private final LinkedHashSet f151509c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    @NotNull
    private final LinkedHashSet f151510d = new LinkedHashSet();

    /* JADX INFO: renamed from: e */
    @NotNull
    private final LinkedHashSet f151511e = new LinkedHashSet();

    @Override // com.yandex.mobile.ads.impl.i80
    /* JADX INFO: renamed from: a */
    public final void mo135446a() {
        Iterator it = this.f151507a.iterator();
        while (it.hasNext()) {
            ((i80) it.next()).mo135446a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135447a(@NotNull eg0 impressionTrackingListener) {
        Intrinsics.m151744j(impressionTrackingListener, "impressionTrackingListener");
        this.f151510d.add(impressionTrackingListener);
    }

    /* JADX INFO: renamed from: a */
    public final void m135448a(@NotNull i80 forceImpressionTrackingListener) {
        Intrinsics.m151744j(forceImpressionTrackingListener, "forceImpressionTrackingListener");
        this.f151507a.add(forceImpressionTrackingListener);
    }

    /* JADX INFO: renamed from: a */
    public final void m135449a(@NotNull rw0 mobileAdsSchemeImpressionListener) {
        Intrinsics.m151744j(mobileAdsSchemeImpressionListener, "mobileAdsSchemeImpressionListener");
        this.f151511e.add(mobileAdsSchemeImpressionListener);
    }

    @Override // com.yandex.mobile.ads.impl.rw0
    /* JADX INFO: renamed from: b */
    public final void mo135450b() {
        Iterator it = this.f151511e.iterator();
        while (it.hasNext()) {
            ((rw0) it.next()).mo135450b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m135451b(@NotNull eg0 impressionTrackingListener) {
        Intrinsics.m151744j(impressionTrackingListener, "impressionTrackingListener");
        this.f151509c.add(impressionTrackingListener);
    }

    @Override // com.yandex.mobile.ads.impl.ig0
    /* JADX INFO: renamed from: c */
    public final void mo135452c() {
        Iterator it = this.f151510d.iterator();
        while (it.hasNext()) {
            ((ig0) it.next()).mo135452c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m135453c(@NotNull eg0 videoImpressionTrackingListener) {
        Intrinsics.m151744j(videoImpressionTrackingListener, "videoImpressionTrackingListener");
        this.f151508b.add(videoImpressionTrackingListener);
    }

    @Override // com.yandex.mobile.ads.impl.w62
    /* JADX INFO: renamed from: d */
    public final void mo135454d() {
        Iterator it = this.f151508b.iterator();
        while (it.hasNext()) {
            ((w62) it.next()).mo135454d();
        }
    }

    @Override // com.yandex.mobile.ads.impl.rw0
    /* JADX INFO: renamed from: e */
    public final void mo135455e() {
        Iterator it = this.f151511e.iterator();
        while (it.hasNext()) {
            ((rw0) it.next()).mo135455e();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ri1
    /* JADX INFO: renamed from: f */
    public final void mo135456f() {
        Iterator it = this.f151509c.iterator();
        while (it.hasNext()) {
            ((ri1) it.next()).mo135456f();
        }
    }

    @Override // com.yandex.mobile.ads.impl.ig0
    /* JADX INFO: renamed from: g */
    public final void mo135457g() {
        Iterator it = this.f151510d.iterator();
        while (it.hasNext()) {
            ((ig0) it.next()).mo135457g();
        }
    }

    @Override // com.yandex.mobile.ads.impl.w62
    /* JADX INFO: renamed from: h */
    public final void mo135458h() {
        Iterator it = this.f151508b.iterator();
        while (it.hasNext()) {
            ((w62) it.next()).mo135458h();
        }
    }
}
