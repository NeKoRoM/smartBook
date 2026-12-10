package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.tracker.interaction.model.FalseClick;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.he */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class C21727he {

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final AtomicBoolean f153172f = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f153173a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f153174b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final wp1 f153175c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f153176d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final t40 f153177e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C21727he(Context context, lo1 lo1Var) {
        this(context, lo1Var, wp1.C22708a.m142505a(), lo1Var.mo138625b(), t40.C22482a.m140972a(context));
        int i3 = wp1.f160607l;
    }

    public C21727he(@NotNull Context appContext, @NotNull lo1 sdkEnvironmentModule, @NotNull wp1 settings, @NotNull hj1 metricaReporter, @NotNull t40 falseClickDataStorage) {
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(settings, "settings");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(falseClickDataStorage, "falseClickDataStorage");
        this.f153173a = appContext;
        this.f153174b = sdkEnvironmentModule;
        this.f153175c = settings;
        this.f153176d = metricaReporter;
        this.f153177e = falseClickDataStorage;
    }

    /* JADX INFO: renamed from: a */
    public final void m136970a() {
        un1 un1VarM142488a = this.f153175c.m142488a(this.f153173a);
        if (un1VarM142488a == null || !un1VarM142488a.m141533f0() || f153172f.getAndSet(true)) {
            return;
        }
        for (r40 r40Var : this.f153177e.m140971b()) {
            if (r40Var.m140236d() != null) {
                FalseClick falseClickM140236d = r40Var.m140236d();
                new x40(this.f153173a, new C21645g3(r40Var.m140235c(), this.f153174b), falseClickM140236d).m142661a(falseClickM140236d.getInterval());
            }
            this.f153177e.m140969a(r40Var.m140238f());
            long jCurrentTimeMillis = System.currentTimeMillis() - r40Var.m140238f();
            Map reportData = MapsKt.m151205F(r40Var.m140237e());
            reportData.put("interval", rl0.m140388a(jCurrentTimeMillis));
            dj1.EnumC21483b reportType = dj1.EnumC21483b.f151539M;
            C21576f c21576fM140233a = r40Var.m140233a();
            Intrinsics.m151744j(reportType, "reportType");
            Intrinsics.m151744j(reportData, "reportData");
            this.f153176d.mo137040a(new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), c21576fM140233a));
        }
        this.f153177e.m140968a();
    }
}
