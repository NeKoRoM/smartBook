package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class mx0 implements rw0, sw0, e91 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ArrayList f155735a = new ArrayList();

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ArrayList f155736b = new ArrayList();

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ArrayList f155737c = new ArrayList();

    @Override // com.yandex.mobile.ads.impl.sw0
    /* JADX INFO: renamed from: a */
    public final void mo138105a() {
        Iterator it = this.f155736b.iterator();
        while (it.hasNext()) {
            ((sw0) it.next()).mo138105a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138999a(@NotNull e91 onCloseButtonListener) {
        Intrinsics.m151744j(onCloseButtonListener, "onCloseButtonListener");
        this.f155737c.add(onCloseButtonListener);
    }

    /* JADX INFO: renamed from: a */
    public final void m139000a(@NotNull rw0 mobileAdsSchemeImpressionListener) {
        Intrinsics.m151744j(mobileAdsSchemeImpressionListener, "mobileAdsSchemeImpressionListener");
        this.f155735a.add(mobileAdsSchemeImpressionListener);
    }

    /* JADX INFO: renamed from: a */
    public final void m139001a(@NotNull sw0 mobileAdsSchemeRewardListener) {
        Intrinsics.m151744j(mobileAdsSchemeRewardListener, "mobileAdsSchemeRewardListener");
        this.f155736b.add(mobileAdsSchemeRewardListener);
    }

    @Override // com.yandex.mobile.ads.impl.e91
    /* JADX INFO: renamed from: a */
    public final void mo135732a(boolean z2) {
        Iterator it = this.f155737c.iterator();
        while (it.hasNext()) {
            ((e91) it.next()).mo135732a(z2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.rw0
    /* JADX INFO: renamed from: b */
    public final void mo135450b() {
        Iterator it = this.f155735a.iterator();
        while (it.hasNext()) {
            ((rw0) it.next()).mo135450b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.e91
    /* JADX INFO: renamed from: c */
    public final void mo135733c() {
        Iterator it = this.f155737c.iterator();
        while (it.hasNext()) {
            ((e91) it.next()).mo135733c();
        }
    }

    @Override // com.yandex.mobile.ads.impl.rw0
    /* JADX INFO: renamed from: e */
    public final void mo135455e() {
        Iterator it = this.f155735a.iterator();
        while (it.hasNext()) {
            ((rw0) it.next()).mo135455e();
        }
    }
}
