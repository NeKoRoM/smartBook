package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import com.monetization.ads.base.model.BiddingSettings;
import com.monetization.ads.base.model.MediationNetwork;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bi */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC21342bi<T> implements ib1.InterfaceC21783b, InterfaceC21875jm, AbstractC22190oi.a<C21976l7<T>> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f150402a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22874z4 f150403b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21645g3 f150404c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Executor f150405d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final CoroutineScope f150406e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final Handler f150407f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final g12 f150408g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final rq1 f150409h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final InterfaceC21733hg f150410i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final pn0 f150411j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final yo1 f150412k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final jb0 f150413l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final fe1 f150414m;

    /* JADX INFO: renamed from: n */
    @NotNull
    private final gw1 f150415n;

    /* JADX INFO: renamed from: o */
    @NotNull
    private final hk1 f150416o;

    /* JADX INFO: renamed from: p */
    @NotNull
    private final ib1 f150417p;

    /* JADX INFO: renamed from: q */
    @NotNull
    private final C22350r3 f150418q;

    /* JADX INFO: renamed from: r */
    @NotNull
    private EnumC21388c5 f150419r;

    /* JADX INFO: renamed from: s */
    private boolean f150420s;

    /* JADX INFO: renamed from: t */
    private long f150421t;

    /* JADX INFO: renamed from: u */
    @Nullable
    private InterfaceC22038m3 f150422u;

    /* JADX INFO: renamed from: v */
    @Nullable
    private C21976l7<T> f150423v;

    public /* synthetic */ AbstractC21342bi(Context context, C22874z4 c22874z4, C21645g3 c21645g3, Executor executor, CoroutineScope coroutineScope) {
        Handler handler = new Handler(Looper.getMainLooper());
        C21778i9 c21778i9 = new C21778i9();
        rq1 rq1Var = new rq1();
        C21868jg c21868jgM137462a = C21795ig.m137462a();
        pn0 pn0Var = new pn0(context, c21645g3);
        yo1 yo1Var = new yo1(context, c21645g3.m136573q(), executor, c22874z4, null, null, 131056);
        jb0 jb0Var = new jb0(c21645g3);
        fe1 fe1Var = new fe1(c21645g3);
        int i3 = gw1.f153014d;
        this(context, c22874z4, c21645g3, executor, coroutineScope, handler, c21778i9, rq1Var, c21868jgM137462a, pn0Var, yo1Var, jb0Var, fe1Var, gw1.C21703a.m136856a(), new hk1(), ib1.f153703g.m137412a(context), new C22419s3());
    }

    @JvmOverloads
    protected AbstractC21342bi(@NotNull Context context, @NotNull C22874z4 adLoadingPhasesManager, @NotNull C21645g3 adConfiguration, @NotNull Executor threadExecutor, @NotNull CoroutineScope coroutineScope, @NotNull Handler handler, @NotNull g12 adUrlConfigurator, @NotNull rq1 sensitiveModeChecker, @NotNull InterfaceC21733hg autograbLoader, @NotNull pn0 loadStateValidator, @NotNull yo1 sdkInitializer, @NotNull jb0 headerBiddingDataLoader, @NotNull fe1 prefetchedMediationDataLoader, @NotNull gw1 strongReferenceKeepingManager, @NotNull hk1 resourceUtils, @NotNull ib1 phoneStateTracker, @NotNull C22419s3 adFetcherFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(threadExecutor, "threadExecutor");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(adUrlConfigurator, "adUrlConfigurator");
        Intrinsics.m151744j(sensitiveModeChecker, "sensitiveModeChecker");
        Intrinsics.m151744j(autograbLoader, "autograbLoader");
        Intrinsics.m151744j(loadStateValidator, "loadStateValidator");
        Intrinsics.m151744j(sdkInitializer, "sdkInitializer");
        Intrinsics.m151744j(headerBiddingDataLoader, "headerBiddingDataLoader");
        Intrinsics.m151744j(prefetchedMediationDataLoader, "prefetchedMediationDataLoader");
        Intrinsics.m151744j(strongReferenceKeepingManager, "strongReferenceKeepingManager");
        Intrinsics.m151744j(resourceUtils, "resourceUtils");
        Intrinsics.m151744j(phoneStateTracker, "phoneStateTracker");
        Intrinsics.m151744j(adFetcherFactory, "adFetcherFactory");
        this.f150402a = context;
        this.f150403b = adLoadingPhasesManager;
        this.f150404c = adConfiguration;
        this.f150405d = threadExecutor;
        this.f150406e = coroutineScope;
        this.f150407f = handler;
        this.f150408g = adUrlConfigurator;
        this.f150409h = sensitiveModeChecker;
        this.f150410i = autograbLoader;
        this.f150411j = loadStateValidator;
        this.f150412k = sdkInitializer;
        this.f150413l = headerBiddingDataLoader;
        this.f150414m = prefetchedMediationDataLoader;
        this.f150415n = strongReferenceKeepingManager;
        this.f150416o = resourceUtils;
        this.f150417p = phoneStateTracker;
        adFetcherFactory.getClass();
        this.f150418q = C22419s3.m140606a(this);
        this.f150419r = EnumC21388c5.f150769c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134444a(AbstractC21342bi this$0, g12 urlConfigurator) {
        boolean z2;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(urlConfigurator, "$urlConfigurator");
        synchronized (this$0) {
            z2 = this$0.f150420s;
        }
        if (z2) {
            return;
        }
        String strMo136531a = urlConfigurator.mo136531a(this$0.f150404c);
        if (strMo136531a == null || strMo136531a.length() == 0) {
            this$0.mo134465b(C22485t6.m141011s());
            return;
        }
        C22874z4 c22874z4 = this$0.f150403b;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161270q;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        this$0.f150404c.m136545a(urlConfigurator.mo136529a());
        C21645g3 c21645g3 = this$0.f150404c;
        hk1 hk1Var = this$0.f150416o;
        Context context = this$0.f150402a;
        hk1Var.getClass();
        Intrinsics.m151744j(context, "context");
        c21645g3.m136542a(context.getResources().getConfiguration().orientation);
        AbstractC22839yh<T> abstractC22839yhMo133673a = this$0.mo133673a(strMo136531a, urlConfigurator.mo136530a(this$0.f150402a, this$0.f150404c, this$0.f150409h));
        abstractC22839yhMo133673a.m138246b((Object) C21850j9.m137711a(this$0));
        this$0.f150418q.m140226a(abstractC22839yhMo133673a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134445a(AbstractC21342bi this$0, g12 urlConfigurator, String str) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(urlConfigurator, "$urlConfigurator");
        this$0.f150403b.m143497a(EnumC22809y4.f161260g);
        this$0.f150404c.m136555b(str);
        Intrinsics.m151744j(urlConfigurator, "urlConfigurator");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(this$0.f150402a);
        BiddingSettings biddingSettingsM141546m = un1VarM142488a != null ? un1VarM142488a.m141546m() : null;
        if (biddingSettingsM141546m == null) {
            this$0.m134457a(urlConfigurator);
            return;
        }
        C22874z4 c22874z4 = this$0.f150403b;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161261h;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        BuildersKt__Builders_commonKt.m158294d(this$0.f150406e, null, null, new C21278ai(this$0, urlConfigurator, biddingSettingsM141546m, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134446a(AbstractC21342bi this$0, C22224p3 error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        this$0.mo133678a(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134447a(AbstractC21342bi this$0, C22422s6 c22422s6, g12 urlConfigurator) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(urlConfigurator, "$urlConfigurator");
        this$0.f150404c.m136549a(c22422s6);
        C22224p3 c22224p3Mo133683v = this$0.mo133683v();
        if (c22224p3Mo133683v == null) {
            this$0.f150412k.m143303a(new C22893zh(this$0, urlConfigurator));
        } else {
            this$0.mo134465b(c22224p3Mo133683v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m134449b(final AbstractC21342bi this$0, final g12 urlConfigurator) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(urlConfigurator, "$urlConfigurator");
        this$0.f150410i.mo136990a(this$0.f150402a, new InterfaceC22003lg() { // from class: com.yandex.mobile.ads.impl.ki2
            @Override // com.yandex.mobile.ads.impl.InterfaceC22003lg
            /* JADX INFO: renamed from: a */
            public final void mo138230a(String str) {
                AbstractC21342bi.m134445a(this.f154670a, urlConfigurator, str);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected abstract AbstractC22839yh<T> mo133673a(@NotNull String str, @NotNull String str2);

    /* JADX INFO: renamed from: a */
    public final void m134455a(@Nullable C21341bh c21341bh) {
        this.f150422u = c21341bh;
    }

    /* JADX INFO: renamed from: a */
    protected final synchronized void m134456a(@NotNull EnumC21388c5 state) {
        Intrinsics.m151744j(state, "state");
        Objects.toString(state);
        dl0.m135495a(new Object[0]);
        this.f150419r = state;
    }

    @Override // com.yandex.mobile.ads.impl.ib1.InterfaceC21783b
    /* JADX INFO: renamed from: a */
    public void mo133884a(@NotNull fb1 phoneState) {
        Intrinsics.m151744j(phoneState, "phoneState");
        Objects.toString(phoneState);
        dl0.m135499d(new Object[0]);
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public final synchronized void m134457a(@NotNull final g12 urlConfigurator) {
        Intrinsics.m151744j(urlConfigurator, "urlConfigurator");
        this.f150405d.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.hi2
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC21342bi.m134444a(this.f153225b, urlConfigurator);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public synchronized void mo133680a(@NotNull C21976l7<T> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f150403b.m143497a(EnumC22809y4.f161270q);
        this.f150423v = adResponse;
    }

    /* JADX INFO: renamed from: a */
    public final void m134458a(@NotNull la1 urlConfigurator) {
        Intrinsics.m151744j(urlConfigurator, "urlConfigurator");
        m134460a(this.f150404c.m136541a(), urlConfigurator);
    }

    /* JADX INFO: renamed from: a */
    public final void m134459a(@Nullable ms1 ms1Var) {
        this.f150404c.m136546a(ms1Var);
    }

    /* JADX INFO: renamed from: a */
    protected synchronized void mo133678a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        InterfaceC22038m3 interfaceC22038m3 = this.f150422u;
        if (interfaceC22038m3 != null) {
            interfaceC22038m3.mo134441a(error);
        }
    }

    /* JADX INFO: renamed from: a */
    protected final synchronized void m134460a(@Nullable final C22422s6 c22422s6, @NotNull final g12 urlConfigurator) {
        Intrinsics.m151744j(urlConfigurator, "urlConfigurator");
        m134456a(EnumC21388c5.f150770d);
        this.f150407f.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.li2
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC21342bi.m134447a(this.f155141b, c22422s6, urlConfigurator);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
    /* JADX INFO: renamed from: a */
    public final void mo133953a(@NotNull sa2 error) {
        Intrinsics.m151744j(error, "error");
        if (error instanceof C21898k3) {
            mo134465b(C22350r3.a.m140228a(this.f150404c, ((C21898k3) error).m137914a()));
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo134461a(@Nullable String str) {
        this.f150404c.m136552a(str);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21875jm
    /* JADX INFO: renamed from: a */
    public final synchronized boolean mo134462a() {
        return this.f150420s;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX INFO: renamed from: a */
    protected synchronized boolean mo133681a(@Nullable C22422s6 c22422s6) {
        boolean z2;
        try {
            C21976l7<T> c21976l7 = this.f150423v;
            if (this.f150419r == EnumC21388c5.f150772f || c21976l7 == null || this.f150421t <= 0 || SystemClock.elapsedRealtime() - this.f150421t > c21976l7.m138420i() || (c22422s6 != null && !Intrinsics.m151739e(c22422s6, this.f150404c.m136541a()))) {
                z2 = true;
            } else if (C22853yp.m143307a(this.f150402a).m139082a() != this.f150404c.m136571o()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z2;
    }

    /* JADX INFO: renamed from: b */
    protected final void m134463b() {
        this.f150410i.mo136989a();
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public final void m134464b(@NotNull final g12 urlConfigurator) {
        Intrinsics.m151744j(urlConfigurator, "urlConfigurator");
        C22874z4 c22874z4 = this.f150403b;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161260g;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        this.f150405d.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.ii2
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC21342bi.m134449b(this.f153793b, urlConfigurator);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void mo134465b(@NotNull final C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        tk0.m141124c(error.m139732d(), new Object[0]);
        m134456a(EnumC21388c5.f150772f);
        dj1.EnumC21484c enumC21484c = dj1.EnumC21484c.f151579d;
        MediationNetwork mediationNetworkM136565i = this.f150404c.m136565i();
        C22429s9 parametersProvider = new C22429s9(enumC21484c, mediationNetworkM136565i != null ? mediationNetworkM136565i.getAdapter() : null);
        C22874z4 c22874z4 = this.f150403b;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161256c;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        Intrinsics.m151744j(parametersProvider, "parametersProvider");
        c22874z4.m143498a(adLoadingPhaseType, parametersProvider, null);
        this.f150403b.m143497a(EnumC22809y4.f161258e);
        this.f150415n.m136854a(hm0.f153260b, this);
        this.f150407f.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ji2
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC21342bi.m134446a(this.f154216b, error);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public synchronized void mo133682b(@Nullable C22422s6 c22422s6) {
        try {
            Objects.toString(this.f150419r);
            dl0.m135495a(new Object[0]);
            if (this.f150419r != EnumC21388c5.f150770d) {
                if (mo133681a(c22422s6)) {
                    this.f150403b.m143496a();
                    C22874z4 c22874z4 = this.f150403b;
                    EnumC22809y4 enumC22809y4 = EnumC22809y4.f161256c;
                    c22874z4.m143501c();
                    this.f150415n.m136855b(hm0.f153260b, this);
                    m134467c(c22422s6);
                } else {
                    mo134480p();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void mo134466c() {
        if (!mo134462a()) {
            this.f150420s = true;
            m134485u();
            this.f150412k.m143302a();
            this.f150410i.mo136989a();
            this.f150418q.m140227b();
            this.f150407f.removeCallbacksAndMessages(null);
            this.f150415n.m136854a(hm0.f153260b, this);
            this.f150423v = null;
            CoroutineScopeKt.m158412f(this.f150406e, null, 1, null);
            dl0.m135501f(getClass().toString());
        }
    }

    /* JADX INFO: renamed from: c */
    protected final synchronized void m134467c(@Nullable C22422s6 c22422s6) {
        m134460a(c22422s6, this.f150408g);
    }

    /* JADX INFO: renamed from: d */
    public void mo134468d() {
        mo134466c();
        getClass().toString();
        dl0.m135499d(new Object[0]);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C21645g3 m134469e() {
        return this.f150404c;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    protected final C22350r3 m134470f() {
        return this.f150418q;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m134471g() {
        return this.f150419r == EnumC21388c5.f150768b;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final C22874z4 m134472h() {
        return this.f150403b;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final C21976l7<T> m134473i() {
        return this.f150423v;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final Context m134474j() {
        return this.f150402a;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    protected final Handler m134475k() {
        return this.f150407f;
    }

    @NotNull
    /* JADX INFO: renamed from: l */
    protected final pn0 m134476l() {
        return this.f150411j;
    }

    /* JADX INFO: renamed from: m */
    protected final boolean m134477m() {
        return !this.f150417p.m137411b();
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    protected final yo1 m134478n() {
        return this.f150412k;
    }

    @Nullable
    /* JADX INFO: renamed from: o */
    public final ms1 m134479o() {
        return this.f150404c.m136574r();
    }

    /* JADX INFO: renamed from: p */
    protected void mo134480p() {
        mo134481q();
    }

    /* JADX INFO: renamed from: q */
    protected synchronized void mo134481q() {
        dl0.m135499d(new Object[0]);
        InterfaceC22038m3 interfaceC22038m3 = this.f150422u;
        if (interfaceC22038m3 != null) {
            interfaceC22038m3.onAdLoaded();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m134482r() {
        dj1.EnumC21484c enumC21484c = dj1.EnumC21484c.f151578c;
        MediationNetwork mediationNetworkM136565i = this.f150404c.m136565i();
        C22429s9 parametersProvider = new C22429s9(enumC21484c, mediationNetworkM136565i != null ? mediationNetworkM136565i.getAdapter() : null);
        C22874z4 c22874z4 = this.f150403b;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161256c;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        Intrinsics.m151744j(parametersProvider, "parametersProvider");
        c22874z4.m143498a(adLoadingPhaseType, parametersProvider, null);
        this.f150403b.m143497a(EnumC22809y4.f161258e);
        this.f150415n.m136854a(hm0.f153260b, this);
        m134456a(EnumC21388c5.f150771e);
        this.f150421t = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: s */
    public void mo134483s() {
        C22478t3.m140945a(this.f150404c.m136554b().m137087a());
        m134482r();
        mo134481q();
    }

    /* JADX INFO: renamed from: t */
    public final void m134484t() {
        getClass().toString();
        dl0.m135499d(new Object[0]);
        this.f150417p.m137409a(this);
    }

    /* JADX INFO: renamed from: u */
    public final void m134485u() {
        getClass().toString();
        dl0.m135499d(new Object[0]);
        this.f150417p.m137410b(this);
    }

    @VisibleForTesting
    @Nullable
    /* JADX INFO: renamed from: v */
    protected C22224p3 mo133683v() {
        return this.f150411j.m139845b();
    }
}
