package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class az1 extends ic0 implements eg0.InterfaceC21545a, InterfaceC22102n0 {

    /* JADX INFO: renamed from: e */
    @NotNull
    private final InterfaceC22304q9 f150156e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final dg0 f150157f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final dy0 f150158g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final eg0 f150159h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final C21963l0 f150160i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final ii1 f150161j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.az1$a */
    /* JADX INFO: loaded from: classes6.dex */
    public final class C21302a implements cz1 {
        public C21302a() {
        }

        @Override // com.yandex.mobile.ads.impl.cz1
        @NotNull
        /* JADX INFO: renamed from: a */
        public final c22 mo134139a(int i3) {
            c22.EnumC21385a enumC21385a;
            if (az1.m134128a(az1.this)) {
                enumC21385a = c22.EnumC21385a.f150752m;
            } else if (az1.this.mo134137l()) {
                enumC21385a = !az1.this.mo134136k() ? c22.EnumC21385a.f150749j : c22.EnumC21385a.f150742c;
            } else {
                enumC21385a = c22.EnumC21385a.f150754o;
            }
            return new c22(enumC21385a);
        }

        @Override // com.yandex.mobile.ads.impl.cz1
        @NotNull
        /* JADX INFO: renamed from: b */
        public final c22 mo134140b(int i3) {
            c22.EnumC21385a enumC21385a;
            if (az1.this.m142780f()) {
                enumC21385a = c22.EnumC21385a.f150743d;
            } else if (az1.m134128a(az1.this)) {
                enumC21385a = c22.EnumC21385a.f150752m;
            } else if (az1.this.mo134137l()) {
                enumC21385a = (az1.this.mo134132a(i3) && az1.this.mo134136k()) ? c22.EnumC21385a.f150742c : c22.EnumC21385a.f150749j;
            } else {
                enumC21385a = c22.EnumC21385a.f150754o;
            }
            return new c22(enumC21385a);
        }
    }

    public /* synthetic */ az1(Context context, InterfaceC22304q9 interfaceC22304q9, C21976l7 c21976l7, C21645g3 c21645g3) {
        this(context, interfaceC22304q9, c21976l7, c21645g3, new dg0(), new C22040m4(new jc0(c21976l7)), new hg0(context, c21976l7, c21645g3, c21976l7.m138395A()), new ji1(), new y71(), new fg0(), new w71());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    protected az1(@NotNull Context context, @NotNull InterfaceC22304q9 adVisibilityValidator, @NotNull C21976l7<String> adResponse, @NotNull C21645g3 adConfiguration, @NotNull dg0 impressionEventsObservable, @NotNull C22040m4 adIdStorageManager, @NotNull hg0 impressionReporter, @NotNull ji1 renderTrackingManagerFactory, @NotNull y71 noticeTrackingManagerProvider, @NotNull fg0 impressionManagerCreator, @NotNull w71 noticeTrackerForceImpressionListenerFactory) {
        super(context, adResponse);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adVisibilityValidator, "adVisibilityValidator");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(adIdStorageManager, "adIdStorageManager");
        Intrinsics.m151744j(impressionReporter, "impressionReporter");
        Intrinsics.m151744j(renderTrackingManagerFactory, "renderTrackingManagerFactory");
        Intrinsics.m151744j(noticeTrackingManagerProvider, "noticeTrackingManagerProvider");
        Intrinsics.m151744j(impressionManagerCreator, "impressionManagerCreator");
        Intrinsics.m151744j(noticeTrackerForceImpressionListenerFactory, "noticeTrackerForceImpressionListenerFactory");
        this.f150156e = adVisibilityValidator;
        this.f150157f = impressionEventsObservable;
        this.f150160i = new C21963l0(context, adConfiguration, adResponse, this, adResponse.m138436y());
        C21302a c21302a = new C21302a();
        impressionManagerCreator.getClass();
        this.f150159h = fg0.m136172a(context, this, impressionReporter, adIdStorageManager, impressionEventsObservable);
        dy0 dy0VarM143101a = noticeTrackingManagerProvider.m143101a(context, adConfiguration, impressionReporter, c21302a, C21850j9.m137711a(this), EnumC22231p8.f156622b);
        this.f150158g = dy0VarM143101a;
        dy0VarM143101a.mo135606a(impressionEventsObservable);
        noticeTrackerForceImpressionListenerFactory.getClass();
        impressionEventsObservable.m135448a(w71.m142309a(dy0VarM143101a));
        renderTrackingManagerFactory.getClass();
        this.f150161j = ji1.m137787a(context, adResponse, adConfiguration, adIdStorageManager, adVisibilityValidator, impressionEventsObservable);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m134128a(az1 az1Var) {
        return !az1Var.f150156e.mo137678b();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21837j3
    /* JADX INFO: renamed from: a */
    public void mo134130a(int i3, @Nullable Bundle bundle) {
        dl0.m135499d(new Object[0]);
        if (i3 == 14) {
            this.f150157f.mo135455e();
        }
        if (i3 == 15) {
            this.f150157f.mo135450b();
            return;
        }
        switch (i3) {
            case 6:
                onLeftApplication();
                this.f150160i.m138346g();
                break;
            case 7:
                onLeftApplication();
                this.f150160i.m138344e();
                break;
            case 8:
                this.f150160i.m138345f();
                break;
            case 9:
                dl0.m135499d(new Object[0]);
                this.f150160i.m138339a();
                this.f150157f.mo135446a();
                break;
        }
    }

    @Override // com.yandex.mobile.ads.impl.ib1.InterfaceC21783b
    /* JADX INFO: renamed from: a */
    public final void mo133884a(@NotNull fb1 phoneState) {
        Intrinsics.m151744j(phoneState, "phoneState");
        this.f150156e.mo137678b();
        Objects.toString(phoneState);
        dl0.m135499d(new Object[0]);
        this.f150158g.m135605a(phoneState, this.f150156e.mo137678b());
    }

    /* JADX INFO: renamed from: a */
    public final void m134131a(@Nullable Map<String, String> map) {
        toString();
        dl0.m135499d(new Object[0]);
        ArrayList arrayListM137713a = C21850j9.m137713a(m142778d(), map);
        this.f150159h.m135789a(arrayListM137713a, m142778d().m138395A());
        this.f150158g.mo135607a(m142778d(), arrayListM137713a);
        m134138m();
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo134132a(int i3);

    @Override // com.yandex.mobile.ads.impl.ic0, com.yandex.mobile.ads.impl.AbstractC22762xh
    /* JADX INFO: renamed from: b */
    public final void mo134133b() {
        toString();
        dl0.m135499d(new Object[0]);
        super.mo134133b();
        this.f150158g.mo135604a();
        this.f150161j.m137492c();
    }

    /* JADX INFO: renamed from: b */
    public final void m134134b(int i3) {
        dl0.m135499d(new Object[0]);
        int i4 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(m142779e());
        if (un1VarM142488a == null || !un1VarM142488a.m141520Y()) {
            if (this.f150156e.mo137678b()) {
                this.f150158g.mo135609b();
            } else {
                this.f150158g.mo135604a();
            }
        } else if (i3 == 0) {
            this.f150158g.mo135609b();
        } else {
            this.f150158g.mo135604a();
        }
        dl0.m135499d(getClass().toString(), Integer.valueOf(i3));
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final dg0 m134135j() {
        return this.f150157f;
    }

    /* JADX INFO: renamed from: k */
    protected abstract boolean mo134136k();

    /* JADX INFO: renamed from: l */
    protected abstract boolean mo134137l();

    /* JADX INFO: renamed from: m */
    public final synchronized void m134138m() {
        toString();
        dl0.m135499d(new Object[0]);
        this.f150158g.mo135609b();
        this.f150161j.m137491b();
    }
}
