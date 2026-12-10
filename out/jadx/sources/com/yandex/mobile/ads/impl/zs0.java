package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.mediation.base.C17678a;
import com.monetization.ads.mediation.base.MediatedAdapterInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class zs0<T extends C17678a, L> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f162003a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22874z4 f162004b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final et0<T, L> f162005c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final mt0 f162006d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final at0<T> f162007e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ka1 f162008f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final jt0 f162009g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private ys0<T> f162010h;

    public /* synthetic */ zs0(C21645g3 c21645g3, C22874z4 c22874z4, et0 et0Var, mt0 mt0Var, at0 at0Var, ka1 ka1Var) {
        this(c21645g3, c22874z4, et0Var, mt0Var, at0Var, ka1Var, new jt0());
    }

    public zs0(@NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull et0<T, L> mediatedAdLoader, @NotNull mt0 mediatedAdapterReporter, @NotNull at0<T> mediatedAdCreator, @NotNull ka1 passbackAdLoader, @NotNull jt0 mediatedAdapterInfoReportDataProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(mediatedAdLoader, "mediatedAdLoader");
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(mediatedAdCreator, "mediatedAdCreator");
        Intrinsics.m151744j(passbackAdLoader, "passbackAdLoader");
        Intrinsics.m151744j(mediatedAdapterInfoReportDataProvider, "mediatedAdapterInfoReportDataProvider");
        this.f162003a = adConfiguration;
        this.f162004b = adLoadingPhasesManager;
        this.f162005c = mediatedAdLoader;
        this.f162006d = mediatedAdapterReporter;
        this.f162007e = mediatedAdCreator;
        this.f162008f = passbackAdLoader;
        this.f162009g = mediatedAdapterInfoReportDataProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ys0<T> m143606a() {
        return this.f162010h;
    }

    /* JADX INFO: renamed from: a */
    public final void m143607a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        ys0<T> ys0Var = this.f162010h;
        if (ys0Var != null) {
            try {
                this.f162005c.mo116359a(ys0Var.m143332a());
            } catch (Throwable th) {
                MediationNetwork mediationNetworkM143334b = ys0Var.m143334b();
                String networkName = ys0Var.m143332a().getAdapterInfo().getNetworkName();
                dl0.m135498c(new Object[0]);
                this.f162006d.m138974a(context, mediationNetworkM143334b, MapsKt.m151196g(TuplesKt.m150704a("reason", MapsKt.m151196g(TuplesKt.m150704a("exception_in_adapter", th.toString())))), networkName);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143608a(@NotNull Context context, @Nullable C21976l7<String> c21976l7) {
        C17678a c17678aM143332a;
        MediatedAdapterInfo adapterInfo;
        Intrinsics.m151744j(context, "context");
        ys0<T> ys0Var = this.f162010h;
        String networkName = null;
        MediationNetwork mediationNetworkM143334b = ys0Var != null ? ys0Var.m143334b() : null;
        if (mediationNetworkM143334b != null) {
            mt0 mt0Var = this.f162006d;
            ys0<T> ys0Var2 = this.f162010h;
            if (ys0Var2 != null && (c17678aM143332a = ys0Var2.m143332a()) != null && (adapterInfo = c17678aM143332a.getAdapterInfo()) != null) {
                networkName = adapterInfo.getNetworkName();
            }
            mt0Var.m138972a(context, mediationNetworkM143334b, c21976l7, networkName);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143609a(@NotNull Context context, @NotNull C22224p3 adFetchRequestError, L l2) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
        ys0<T> ys0Var = this.f162010h;
        if (ys0Var != null) {
            this.f162006d.m138980f(context, ys0Var.m143334b(), MapsKt.m151210o(TuplesKt.m150704a("status", "error"), TuplesKt.m150704a("error_code", Integer.valueOf(adFetchRequestError.m139730b()))), ys0Var.m143332a().getAdapterInfo().getNetworkName());
        }
        m143607a(context);
        m143610a(context, l2);
    }

    /* JADX INFO: renamed from: a */
    public final void m143610a(@NotNull Context context, L l2) {
        MediationNetwork mediationNetworkM143334b;
        Intrinsics.m151744j(context, "context");
        ys0<T> ys0VarMo134089a = this.f162007e.mo134089a(context);
        this.f162010h = ys0VarMo134089a;
        if (ys0VarMo134089a == null) {
            this.f162008f.m138109a();
            return;
        }
        this.f162003a.m136543a(ys0VarMo134089a.m143334b());
        this.f162003a.m136557c(ys0VarMo134089a.m143332a().getAdapterInfo().getNetworkName());
        C22874z4 c22874z4 = this.f162004b;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161256c;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        MediationNetwork mediationNetworkM143334b2 = ys0VarMo134089a.m143334b();
        String networkName = ys0VarMo134089a.m143332a().getAdapterInfo().getNetworkName();
        this.f162006d.m138975b(context, mediationNetworkM143334b2, networkName);
        try {
            this.f162005c.mo116358a(context, ys0VarMo134089a.m143332a(), l2, ys0VarMo134089a.m143333a(context), ys0VarMo134089a.m143335c());
        } catch (Throwable th) {
            dl0.m135498c(new Object[0]);
            this.f162006d.m138974a(context, mediationNetworkM143334b2, MapsKt.m151196g(TuplesKt.m150704a("reason", MapsKt.m151196g(TuplesKt.m150704a("exception_in_adapter", th.toString())))), networkName);
            ys0<T> ys0Var = this.f162010h;
            C22429s9 parametersProvider = new C22429s9(dj1.EnumC21484c.f151579d, (ys0Var == null || (mediationNetworkM143334b = ys0Var.m143334b()) == null) ? null : mediationNetworkM143334b.getAdapter());
            C22874z4 c22874z5 = this.f162004b;
            EnumC22809y4 adLoadingPhaseType2 = EnumC22809y4.f161256c;
            c22874z5.getClass();
            Intrinsics.m151744j(adLoadingPhaseType2, "adLoadingPhaseType");
            Intrinsics.m151744j(parametersProvider, "parametersProvider");
            c22874z5.m143498a(adLoadingPhaseType2, parametersProvider, null);
            m143610a(context, l2);
        }
    }

    @JvmOverloads
    /* JADX INFO: renamed from: a */
    public final void m143611a(@NotNull Context context, @NotNull Map<String, ? extends Object> additionalReportData) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        ys0<T> ys0Var = this.f162010h;
        if (ys0Var != null) {
            MediationNetwork mediationNetworkM143334b = ys0Var.m143334b();
            String networkName = ys0Var.m143332a().getAdapterInfo().getNetworkName();
            List<String> listM116053g = mediationNetworkM143334b.m116053g();
            if (listM116053g != null) {
                Iterator<String> it = listM116053g.iterator();
                while (it.hasNext()) {
                    new C22428s8(context, this.f162003a).m140665a(it.next());
                }
            }
            Map<String, ? extends Object> mapF = MapsKt.m151205F(additionalReportData);
            mapF.put("click_type", "default");
            this.f162006d.m138977c(context, mediationNetworkM143334b, mapF, networkName);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m143612b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        ys0<T> ys0Var = this.f162010h;
        if (ys0Var != null) {
            Map<String, ? extends Object> mapG = MapsKt.m151196g(TuplesKt.m150704a("status", "success"));
            this.f162006d.m138980f(context, ys0Var.m143334b(), mapG, ys0Var.m143332a().getAdapterInfo().getNetworkName());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m143613b(@NotNull Context context, @NotNull C22224p3 adFetchRequestError, L l2) {
        MediationNetwork mediationNetworkM143334b;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
        ys0<T> ys0Var = this.f162010h;
        C22429s9 parametersProvider = new C22429s9(dj1.EnumC21484c.f151579d, (ys0Var == null || (mediationNetworkM143334b = ys0Var.m143334b()) == null) ? null : mediationNetworkM143334b.getAdapter());
        C22874z4 c22874z4 = this.f162004b;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161256c;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        Intrinsics.m151744j(parametersProvider, "parametersProvider");
        c22874z4.m143498a(adLoadingPhaseType, parametersProvider, null);
        Map<String, ? extends Object> mapR = MapsKt.m151213r(TuplesKt.m150704a("status", "error"), TuplesKt.m150704a("error_code", Integer.valueOf(adFetchRequestError.m139730b())), TuplesKt.m150704a("error_description", adFetchRequestError.m139731c()));
        ys0<T> ys0Var2 = this.f162010h;
        if (ys0Var2 != null) {
            C17678a c17678aM143332a = ys0Var2.m143332a();
            this.f162009g.getClass();
            mapR.putAll(jt0.m137846a(c17678aM143332a));
            this.f162006d.m138981g(context, ys0Var2.m143334b(), mapR, ys0Var2.m143332a().getAdapterInfo().getNetworkName());
        }
        m143607a(context);
        m143610a(context, l2);
    }

    @JvmOverloads
    /* JADX INFO: renamed from: b */
    public final void m143614b(@NotNull Context context, @NotNull Map<String, ? extends Object> additionalReportData) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        ys0<T> ys0Var = this.f162010h;
        if (ys0Var != null) {
            MediationNetwork mediationNetworkM143334b = ys0Var.m143334b();
            String networkName = ys0Var.m143332a().getAdapterInfo().getNetworkName();
            List<String> listM116054h = mediationNetworkM143334b.m116054h();
            if (listM116054h != null) {
                Iterator<String> it = listM116054h.iterator();
                while (it.hasNext()) {
                    new C22428s8(context, this.f162003a).m140665a(it.next());
                }
            }
            this.f162006d.m138978d(context, mediationNetworkM143334b, additionalReportData, networkName);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m143615b() {
        C17678a c17678aM143332a;
        ys0<T> ys0Var = this.f162010h;
        if (ys0Var == null || (c17678aM143332a = ys0Var.m143332a()) == null) {
            return true;
        }
        return c17678aM143332a.getShouldTrackImpressionAutomatically();
    }

    /* JADX INFO: renamed from: c */
    public final void m143616c(@NotNull Context context) {
        C17678a c17678aM143332a;
        MediatedAdapterInfo adapterInfo;
        Intrinsics.m151744j(context, "context");
        ys0<T> ys0Var = this.f162010h;
        String networkName = null;
        MediationNetwork mediationNetworkM143334b = ys0Var != null ? ys0Var.m143334b() : null;
        if (mediationNetworkM143334b != null) {
            mt0 mt0Var = this.f162006d;
            ys0<T> ys0Var2 = this.f162010h;
            if (ys0Var2 != null && (c17678aM143332a = ys0Var2.m143332a()) != null && (adapterInfo = c17678aM143332a.getAdapterInfo()) != null) {
                networkName = adapterInfo.getNetworkName();
            }
            mt0Var.m138973a(context, mediationNetworkM143334b, networkName);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m143617c(@NotNull Context context, @NotNull Map<String, ? extends Object> mediatedReportData) {
        MediationNetwork mediationNetworkM143334b;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediatedReportData, "mediatedReportData");
        ys0<T> ys0Var = this.f162010h;
        List<String> listM116050d = (ys0Var == null || (mediationNetworkM143334b = ys0Var.m143334b()) == null) ? null : mediationNetworkM143334b.m116050d();
        C22428s8 c22428s8 = new C22428s8(context, this.f162003a);
        if (listM116050d != null) {
            Iterator<T> it = listM116050d.iterator();
            while (it.hasNext()) {
                c22428s8.m140665a((String) it.next());
            }
        }
        Map<String, ? extends Object> mapF = MapsKt.m151205F(mediatedReportData);
        mapF.put("status", "success");
        ys0<T> ys0Var2 = this.f162010h;
        if (ys0Var2 != null) {
            C17678a c17678aM143332a = ys0Var2.m143332a();
            this.f162009g.getClass();
            mapF.putAll(jt0.m137846a(c17678aM143332a));
            this.f162006d.m138981g(context, ys0Var2.m143334b(), mapF, ys0Var2.m143332a().getAdapterInfo().getNetworkName());
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m143618d(@NotNull Context context, @NotNull Map<String, ? extends Object> additionalReportData) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        ys0<T> ys0Var = this.f162010h;
        if (ys0Var != null) {
            this.f162006d.m138979e(context, ys0Var.m143334b(), additionalReportData, ys0Var.m143332a().getAdapterInfo().getNetworkName());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m143619e(@NotNull Context context, @NotNull Map<String, ? extends Object> additionalReportData) {
        C17678a c17678aM143332a;
        MediatedAdapterInfo adapterInfo;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(additionalReportData, "additionalReportData");
        ys0<T> ys0Var = this.f162010h;
        String networkName = null;
        MediationNetwork mediationNetworkM143334b = ys0Var != null ? ys0Var.m143334b() : null;
        if (mediationNetworkM143334b != null) {
            mt0 mt0Var = this.f162006d;
            ys0<T> ys0Var2 = this.f162010h;
            if (ys0Var2 != null && (c17678aM143332a = ys0Var2.m143332a()) != null && (adapterInfo = c17678aM143332a.getAdapterInfo()) != null) {
                networkName = adapterInfo.getNetworkName();
            }
            mt0Var.m138976b(context, mediationNetworkM143334b, additionalReportData, networkName);
        }
    }
}
