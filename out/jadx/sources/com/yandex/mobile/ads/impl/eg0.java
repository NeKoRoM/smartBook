package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.common.AdImpressionData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class eg0 implements ig0, rw0, w62, ri1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21545a f151934a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22040m4 f151935b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final gg0 f151936c;

    /* JADX INFO: renamed from: d */
    private final Context f151937d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private List<kr1> f151938e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private AdImpressionData f151939f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.eg0$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC21545a {
        /* JADX INFO: renamed from: a */
        void mo135790a(@Nullable AdImpressionData adImpressionData);
    }

    public eg0(@NotNull Context context, @NotNull InterfaceC21545a impressionListener, @NotNull hg0 impressionReporter, @NotNull C22040m4 adIdStorageManager, @NotNull gg0 impressionReportController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(impressionListener, "impressionListener");
        Intrinsics.m151744j(impressionReporter, "impressionReporter");
        Intrinsics.m151744j(adIdStorageManager, "adIdStorageManager");
        Intrinsics.m151744j(impressionReportController, "impressionReportController");
        this.f151934a = impressionListener;
        this.f151935b = adIdStorageManager;
        this.f151936c = impressionReportController;
        this.f151937d = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m135787a() {
        int i3 = wp1.f160607l;
        wp1 wp1VarM142505a = wp1.C22708a.m142505a();
        Context context = this.f151937d;
        Intrinsics.m151743i(context, "context");
        un1 un1VarM142488a = wp1VarM142505a.m142488a(context);
        return un1VarM142488a == null || un1VarM142488a.m141510O();
    }

    /* JADX INFO: renamed from: i */
    private final boolean m135788i() {
        List<kr1> list = this.f151938e;
        return (list == null || list.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final void m135789a(@NotNull List<kr1> showNotices, @Nullable AdImpressionData adImpressionData) {
        Intrinsics.m151744j(showNotices, "showNotices");
        this.f151938e = showNotices;
        this.f151939f = adImpressionData;
        this.f151936c.m136686a();
    }

    @Override // com.yandex.mobile.ads.impl.rw0
    /* JADX INFO: renamed from: b */
    public final void mo135450b() {
        if (m135788i()) {
            return;
        }
        this.f151936c.m136688c();
        if (m135787a()) {
            this.f151935b.m138799a();
            this.f151934a.mo135790a(this.f151939f);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ig0
    /* JADX INFO: renamed from: c */
    public final void mo135452c() {
        if (!m135788i() || m135787a()) {
            return;
        }
        this.f151935b.m138799a();
        this.f151934a.mo135790a(this.f151939f);
    }

    @Override // com.yandex.mobile.ads.impl.w62
    /* JADX INFO: renamed from: d */
    public final void mo135454d() {
        if (m135788i()) {
            return;
        }
        this.f151936c.m136687b();
        if (m135787a()) {
            return;
        }
        this.f151935b.m138799a();
        this.f151934a.mo135790a(this.f151939f);
    }

    @Override // com.yandex.mobile.ads.impl.rw0
    /* JADX INFO: renamed from: e */
    public final void mo135455e() {
        if (m135788i()) {
            return;
        }
        this.f151936c.m136687b();
        if (m135787a()) {
            return;
        }
        this.f151935b.m138799a();
        this.f151934a.mo135790a(this.f151939f);
    }

    @Override // com.yandex.mobile.ads.impl.ri1
    /* JADX INFO: renamed from: f */
    public final void mo135456f() {
    }

    @Override // com.yandex.mobile.ads.impl.ig0
    /* JADX INFO: renamed from: g */
    public final void mo135457g() {
        if (m135788i() && m135787a()) {
            this.f151935b.m138799a();
            this.f151934a.mo135790a(this.f151939f);
        }
    }

    @Override // com.yandex.mobile.ads.impl.w62
    /* JADX INFO: renamed from: h */
    public final void mo135458h() {
        if (m135788i()) {
            return;
        }
        this.f151936c.m136688c();
        if (m135787a()) {
            this.f151935b.m138799a();
            this.f151934a.mo135790a(this.f151939f);
        }
    }
}
