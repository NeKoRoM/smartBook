package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.p504lifecycle.Lifecycle;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4360fe;
import com.applovin.impl.AbstractC5166ue;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4434he;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C4545kf;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5188v;
import com.applovin.impl.InterfaceC4465i8;
import com.applovin.impl.mediation.C4660b;
import com.applovin.impl.mediation.C4666d;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.sdk.C4958a;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes14.dex */
public class MaxFullscreenAdImpl extends AbstractC4640a implements C4958a.a, C5188v.b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4633b f56397a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f56398b;

    /* JADX INFO: renamed from: c */
    private final C4634c f56399c;

    /* JADX INFO: renamed from: d */
    private final C4660b f56400d;

    /* JADX INFO: renamed from: e */
    private final Object f56401e;

    /* JADX INFO: renamed from: f */
    private C4434he f56402f;

    /* JADX INFO: renamed from: g */
    private EnumC4635d f56403g;

    /* JADX INFO: renamed from: h */
    private final AtomicBoolean f56404h;

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f56405i;

    /* JADX INFO: renamed from: j */
    private boolean f56406j;

    /* JADX INFO: renamed from: k */
    private boolean f56407k;

    /* JADX INFO: renamed from: l */
    private String f56408l;

    /* JADX INFO: renamed from: m */
    private String f56409m;

    /* JADX INFO: renamed from: n */
    private WeakReference f56410n;

    /* JADX INFO: renamed from: o */
    private WeakReference f56411o;

    /* JADX INFO: renamed from: p */
    private WeakReference f56412p;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$a */
    class C4632a implements InterfaceC4636e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Activity f56413a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f56414b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4666d.b f56415c;

        C4632a(Activity activity, Context context, C4666d.b bVar) {
            this.f56413a = activity;
            this.f56414b = context;
            this.f56415c = bVar;
        }

        @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
        /* JADX INFO: renamed from: a */
        public void mo49875a() {
            Context contextM52072m0 = this.f56413a;
            if (contextM52072m0 == null && (contextM52072m0 = this.f56414b) == null) {
                contextM52072m0 = MaxFullscreenAdImpl.this.sdk.m52072m0() != null ? MaxFullscreenAdImpl.this.sdk.m52072m0() : C5018j.m51984m();
            }
            Context context = contextM52072m0;
            MediationServiceImpl mediationServiceImplM52011P = MaxFullscreenAdImpl.this.sdk.m52011P();
            MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
            mediationServiceImplM52011P.loadAd(maxFullscreenAdImpl.adUnitId, null, maxFullscreenAdImpl.adFormat, this.f56415c, maxFullscreenAdImpl.localExtraParameters, maxFullscreenAdImpl.extraParameters, context, maxFullscreenAdImpl.f56399c);
        }

        @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
        /* JADX INFO: renamed from: a */
        public void mo49876a(MaxError maxError) {
            if (((Boolean) MaxFullscreenAdImpl.this.sdk.m52027a(AbstractC5166ue.f59574F7)).booleanValue()) {
                C5030n c5030n = MaxFullscreenAdImpl.this.logger;
                if (C5030n.m52216a()) {
                    MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                    maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + MaxFullscreenAdImpl.this.adUnitId + ", error=" + maxError + "), listener=" + MaxFullscreenAdImpl.this.adListener);
                }
                MaxFullscreenAdImpl maxFullscreenAdImpl2 = MaxFullscreenAdImpl.this;
                AbstractC4358fc.m47846a(maxFullscreenAdImpl2.adListener, maxFullscreenAdImpl2.adUnitId, maxError, true);
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface InterfaceC4633b {
        Activity getActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c */
    /* JADX INFO: loaded from: classes10.dex */
    class C4634c implements MaxAdListener, MaxRewardedAdListener, MaxAdRevenueListener, AbstractC4640a.a {
        private C4634c() {
        }

        /* synthetic */ C4634c(MaxFullscreenAdImpl maxFullscreenAdImpl, C4632a c4632a) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m49877a() {
            MaxFullscreenAdImpl.this.f56407k = true;
            MaxFullscreenAdImpl.this.loadAd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m49878a(C4434he c4434he) {
            if (c4434he.m48007w().get()) {
                return;
            }
            MaxFullscreenAdImpl.this.sdk.m51997D().m49502a(C4540ka.f55744L, c4434he);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m49880a(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.m49849a(maxAd);
            C5030n c5030n = MaxFullscreenAdImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxAdListener.onAdHidden(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            AbstractC4358fc.m47922e(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m49881a(MaxAd maxAd, boolean z2, C4434he c4434he, MaxError maxError) {
            MaxFullscreenAdImpl.this.m49849a(maxAd);
            if (!z2 && c4434he.m48531u0() && MaxFullscreenAdImpl.this.sdk.m52004J().m49938d(MaxFullscreenAdImpl.this.adUnitId)) {
                AppLovinSdkUtils.runOnUiThread(true, new Runnable() { // from class: com.applovin.impl.mediation.ads.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56483b.m49877a();
                    }
                });
                return;
            }
            C5030n c5030n = MaxFullscreenAdImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxAdListener.onAdDisplayFailed(ad=" + maxAd + ", error=" + maxError + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            AbstractC4358fc.m47841a(MaxFullscreenAdImpl.this.adListener, maxAd, maxError, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m49882a(String str, MaxError maxError) {
            C5030n c5030n = MaxFullscreenAdImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxAdListener.onAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            AbstractC4358fc.m47846a(MaxFullscreenAdImpl.this.adListener, str, maxError, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m49884b(MaxAd maxAd) {
            if (MaxFullscreenAdImpl.this.f56407k) {
                MaxFullscreenAdImpl.this.m49865d();
                return;
            }
            C5030n c5030n = MaxFullscreenAdImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxAdListener.onAdLoaded(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            AbstractC4358fc.m47927f(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            C5030n c5030n = MaxFullscreenAdImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxAdListener.onAdClicked(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            AbstractC4358fc.m47844a(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(final MaxAd maxAd, final MaxError maxError) {
            final boolean z2 = MaxFullscreenAdImpl.this.f56407k;
            MaxFullscreenAdImpl.this.f56407k = false;
            final C4434he c4434he = (C4434he) maxAd;
            MaxFullscreenAdImpl.this.m49845a(EnumC4635d.IDLE, new InterfaceC4636e() { // from class: com.applovin.impl.mediation.ads.o
                @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
                /* JADX INFO: renamed from: a */
                public final void mo49875a() {
                    this.f56476a.m49881a(maxAd, z2, c4434he, maxError);
                }

                @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
                /* JADX INFO: renamed from: a */
                public /* synthetic */ void mo49876a(MaxError maxError2) {
                    AbstractC4658s.m49913a(this, maxError2);
                }
            });
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            final C4434he c4434he = (C4434he) maxAd;
            MaxFullscreenAdImpl.this.f56407k = false;
            MaxFullscreenAdImpl.this.sdk.m52056f().m51608a(c4434he);
            Integer num = (Integer) MaxFullscreenAdImpl.this.sdk.m52027a(AbstractC5166ue.f59576G7);
            if (num.intValue() > 0) {
                MaxFullscreenAdImpl.this.sdk.m52066i0().m52704b(new C4516jn(MaxFullscreenAdImpl.this.sdk, "ReportAdHiddenCallbackNotCalled", new Runnable() { // from class: com.applovin.impl.mediation.ads.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f56481b.m49878a(c4434he);
                    }
                }), C5137tm.b.TIMEOUT, TimeUnit.SECONDS.toMillis(num.intValue()));
            }
            C5030n c5030n = MaxFullscreenAdImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxAdListener.onAdDisplayed(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            AbstractC4358fc.m47905c(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(final MaxAd maxAd) {
            MaxFullscreenAdImpl.this.f56407k = false;
            MaxFullscreenAdImpl.this.m49845a(EnumC4635d.IDLE, new InterfaceC4636e() { // from class: com.applovin.impl.mediation.ads.r
                @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
                /* JADX INFO: renamed from: a */
                public final void mo49875a() {
                    this.f56484a.m49880a(maxAd);
                }

                @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
                /* JADX INFO: renamed from: a */
                public /* synthetic */ void mo49876a(MaxError maxError) {
                    AbstractC4658s.m49913a(this, maxError);
                }
            });
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(final String str, final MaxError maxError) {
            MaxFullscreenAdImpl.this.m49860c();
            MaxFullscreenAdImpl.this.m49845a(EnumC4635d.IDLE, new InterfaceC4636e() { // from class: com.applovin.impl.mediation.ads.m
                @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
                /* JADX INFO: renamed from: a */
                public final void mo49875a() {
                    this.f56471a.m49882a(str, maxError);
                }

                @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
                /* JADX INFO: renamed from: a */
                public /* synthetic */ void mo49876a(MaxError maxError2) {
                    AbstractC4658s.m49913a(this, maxError2);
                }
            });
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
            C5030n c5030n = MaxFullscreenAdImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxAdRequestListener.onAdRequestStarted(adUnitId=" + str + "), listener=" + MaxFullscreenAdImpl.this.requestListener);
            }
            AbstractC4358fc.m47848a(MaxFullscreenAdImpl.this.requestListener, str, true);
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            C5030n c5030n = MaxFullscreenAdImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.revenueListener);
            }
            AbstractC4358fc.m47850a(MaxFullscreenAdImpl.this.revenueListener, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            C5030n c5030n = MaxFullscreenAdImpl.this.logger;
            if (C5030n.m52216a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m52227a(maxFullscreenAdImpl.tag, "MaxRewardedAdListener.onUserRewarded(ad=" + maxAd + ", reward=" + maxReward + "), listener=" + MaxFullscreenAdImpl.this.adListener);
            }
            AbstractC4358fc.m47843a(MaxFullscreenAdImpl.this.adListener, maxAd, maxReward, true);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$d */
    /* JADX INFO: loaded from: classes5.dex */
    public enum EnumC4635d {
        IDLE,
        LOADING,
        READY,
        SHOWING,
        DESTROYED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$e */
    /* JADX INFO: loaded from: classes10.dex */
    interface InterfaceC4636e {
        /* JADX INFO: renamed from: a */
        void mo49875a();

        /* JADX INFO: renamed from: a */
        void mo49876a(MaxError maxError);
    }

    public MaxFullscreenAdImpl(String str, MaxAdFormat maxAdFormat, InterfaceC4633b interfaceC4633b, String str2, C5018j c5018j, Context context) {
        super(str, maxAdFormat, str2, c5018j);
        this.f56401e = new Object();
        this.f56402f = null;
        this.f56403g = EnumC4635d.IDLE;
        this.f56404h = new AtomicBoolean();
        this.f56405i = new AtomicBoolean();
        this.f56410n = new WeakReference(null);
        this.f56411o = new WeakReference(null);
        this.f56412p = new WeakReference(null);
        this.f56397a = interfaceC4633b;
        this.f56399c = new C4634c(this, null);
        this.f56400d = new C4660b(c5018j);
        this.f56398b = new WeakReference(context);
        c5018j.m52065i().m53077a(this);
        C5030n.m52222g(str2, "Created new " + str2 + " (" + this + ")");
    }

    /* JADX INFO: renamed from: a */
    private void m49843a() {
        C4434he c4434he;
        synchronized (this.f56401e) {
            c4434he = this.f56402f;
            this.f56402f = null;
        }
        this.sdk.m52011P().destroyAd(c4434he);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49844a(C4434he c4434he) {
        if (!this.sdk.m52056f().m51610a(c4434he, this)) {
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "Loaded an expired ad, running expire logic...");
            }
            onAdExpired(c4434he);
            return;
        }
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Handle ad loaded for regular ad: " + c4434he);
        }
        this.f56402f = c4434he;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49845a(EnumC4635d enumC4635d, InterfaceC4636e interfaceC4636e) {
        boolean z2;
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1);
        EnumC4635d enumC4635d2 = this.f56403g;
        synchronized (this.f56401e) {
            try {
                EnumC4635d enumC4635d3 = EnumC4635d.IDLE;
                if (enumC4635d2 != enumC4635d3) {
                    EnumC4635d enumC4635d4 = EnumC4635d.LOADING;
                    if (enumC4635d2 == enumC4635d4) {
                        if (enumC4635d != enumC4635d3) {
                            if (enumC4635d == enumC4635d4) {
                                maxErrorImpl = new MaxErrorImpl(-26, "An ad is already loading");
                                C5030n.m52223h(this.tag, maxErrorImpl.getMessage());
                            } else if (enumC4635d != EnumC4635d.READY) {
                                if (enumC4635d == EnumC4635d.SHOWING) {
                                    C5030n.m52223h(this.tag, "An ad is not ready to be shown yet");
                                } else if (enumC4635d != EnumC4635d.DESTROYED) {
                                    if (C5030n.m52216a()) {
                                        this.logger.m52230b(this.tag, "Unable to transition to: " + enumC4635d);
                                    }
                                }
                            }
                            z2 = false;
                        }
                        z2 = true;
                    } else {
                        EnumC4635d enumC4635d5 = EnumC4635d.READY;
                        if (enumC4635d2 == enumC4635d5) {
                            if (enumC4635d != enumC4635d3) {
                                if (enumC4635d == enumC4635d4) {
                                    C5030n.m52223h(this.tag, "An ad is already loaded");
                                } else if (enumC4635d == enumC4635d5) {
                                    if (C5030n.m52216a()) {
                                        this.logger.m52230b(this.tag, "An ad is already marked as ready");
                                    }
                                } else if (enumC4635d != EnumC4635d.SHOWING && enumC4635d != EnumC4635d.DESTROYED) {
                                    if (C5030n.m52216a()) {
                                        this.logger.m52230b(this.tag, "Unable to transition to: " + enumC4635d);
                                    }
                                }
                                z2 = false;
                            }
                            z2 = true;
                        } else {
                            EnumC4635d enumC4635d6 = EnumC4635d.SHOWING;
                            if (enumC4635d2 == enumC4635d6) {
                                if (enumC4635d != enumC4635d3) {
                                    if (enumC4635d == enumC4635d4) {
                                        maxErrorImpl = new MaxErrorImpl(-27, "Can not load another ad while the ad is showing");
                                        C5030n.m52223h(this.tag, maxErrorImpl.getMessage());
                                    } else if (enumC4635d == enumC4635d5) {
                                        if (C5030n.m52216a()) {
                                            this.logger.m52230b(this.tag, "An ad is already showing, ignoring");
                                        }
                                    } else if (enumC4635d == enumC4635d6) {
                                        C5030n.m52223h(this.tag, "The ad is already showing, not showing another one");
                                    } else if (enumC4635d != EnumC4635d.DESTROYED) {
                                        if (C5030n.m52216a()) {
                                            this.logger.m52230b(this.tag, "Unable to transition to: " + enumC4635d);
                                        }
                                    }
                                }
                                z2 = true;
                            } else if (enumC4635d2 == EnumC4635d.DESTROYED) {
                                C5030n.m52223h(this.tag, "No operations are allowed on a destroyed instance");
                            } else if (C5030n.m52216a()) {
                                this.logger.m52230b(this.tag, "Unknown state: " + this.f56403g);
                            }
                            z2 = false;
                        }
                    }
                } else if (enumC4635d == EnumC4635d.LOADING || enumC4635d == EnumC4635d.DESTROYED) {
                    z2 = true;
                } else {
                    if (enumC4635d == EnumC4635d.SHOWING) {
                        C5030n.m52223h(this.tag, "No ad is loading or loaded");
                    } else if (C5030n.m52216a()) {
                        this.logger.m52230b(this.tag, "Unable to transition to: " + enumC4635d);
                    }
                    z2 = false;
                }
                if (z2) {
                    if (C5030n.m52216a()) {
                        this.logger.m52227a(this.tag, "Transitioning from " + this.f56403g + " to " + enumC4635d + "...");
                    }
                    this.f56403g = enumC4635d;
                } else if (C5030n.m52216a()) {
                    this.logger.m52234k(this.tag, "Not allowed to transition from " + this.f56403g + " to " + enumC4635d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            interfaceC4636e.mo49875a();
        } else {
            interfaceC4636e.mo49876a(maxErrorImpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m49849a(MaxAd maxAd) {
        this.sdk.m52056f().m51608a((C4434he) maxAd);
        this.f56400d.m49917a();
        m49843a();
        this.sdk.m52016S().m52390a((AbstractC4360fe) maxAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49850a(String str) {
        if (this.f56405i.compareAndSet(true, false)) {
            C5030n.m52223h(this.tag, "Failed to show an ad. Failed to load an ad in time to show.");
            this.sdk.m51995B().m52206c(this.adUnitId);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, "Failed to show an ad. Failed to load an ad in time to show.");
            C4545kf c4545kf = new C4545kf(this.adUnitId, this.adFormat, str);
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c4545kf + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
            }
            AbstractC4358fc.m47841a(this.adListener, (MaxAd) c4545kf, (MaxError) maxErrorImpl, true);
            if (this.f56402f != null) {
                this.sdk.m52011P().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f56402f);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m49851a(String str, String str2) {
        this.f56400d.m49919e(this.f56402f);
        this.f56402f.m50527g(str);
        this.f56402f.m50525f(str2);
        this.f56408l = str;
        this.f56409m = str2;
        this.sdk.m52089v().m53704d(this.f56402f);
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Showing ad for '" + this.adUnitId + "'; loaded ad: " + this.f56402f + "...");
        }
        m49908a((AbstractC4360fe) this.f56402f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49852a(String str, String str2, Activity activity) {
        m49851a(str, str2);
        this.f56406j = false;
        this.f56410n = new WeakReference(activity);
        this.sdk.m52011P().showFullscreenAd(this.f56402f, activity, this.f56399c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49853a(String str, String str2, Activity activity, ViewGroup viewGroup, Lifecycle lifecycle) {
        m49851a(str, str2);
        this.f56406j = true;
        this.f56410n = new WeakReference(activity);
        this.f56411o = new WeakReference(viewGroup);
        this.f56412p = new WeakReference(lifecycle);
        this.sdk.m52011P().showFullscreenAd(this.f56402f, viewGroup, lifecycle, activity, this.f56399c);
    }

    /* JADX INFO: renamed from: a */
    private boolean m49854a(Activity activity, final String str) {
        if (activity == null && MaxAdFormat.APP_OPEN != this.adFormat) {
            throw new IllegalArgumentException("Attempting to show ad without a valid activity.");
        }
        if (this.f56403g == EnumC4635d.DESTROYED) {
            boolean zM54263c = AbstractC5325yp.m54263c(this.sdk);
            this.sdk.m51997D().m49510a(C4540ka.f55754V, "attemptingToShowDestroyedAd", (Map) CollectionUtils.hashMap("details", "debug=" + zM54263c));
            if (zM54263c) {
                throw new IllegalStateException("Attempting to show ad that is destroyed for ad unit ID: " + this.adUnitId);
            }
        }
        if (!isReady()) {
            String str2 = "Attempting to show ad before it is ready - please check ad readiness using " + this.tag + "#isReady()";
            C5030n.m52223h(this.tag, str2);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, str2);
            C4545kf c4545kf = new C4545kf(this.adUnitId, this.adFormat, str);
            if (C5030n.m52216a()) {
                this.logger.m52227a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c4545kf + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
            }
            AbstractC4358fc.m47841a(this.adListener, (MaxAd) c4545kf, (MaxError) maxErrorImpl, true);
            if (this.f56402f != null) {
                this.sdk.m52011P().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f56402f);
            }
            return false;
        }
        Long l2 = (Long) this.sdk.m52027a(AbstractC5166ue.f59614k7);
        Long l3 = (Long) this.sdk.m52027a(AbstractC5166ue.f59607d7);
        if (l2.longValue() > 0 && (this.f56402f.getTimeToLiveMillis() < l3.longValue() || this.f56404h.get())) {
            this.f56405i.set(true);
            this.sdk.m52066i0().m52700a(new C4516jn(this.sdk, "handleShowOnLoadTimeoutError", new Runnable() { // from class: com.applovin.impl.mediation.ads.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56462b.m49850a(str);
                }
            }), C5137tm.b.TIMEOUT, l2.longValue());
            return false;
        }
        if (AbstractC5325yp.m54195a(C5018j.m51984m()) != 0 && this.sdk.m52058f0().shouldFailAdDisplayIfDontKeepActivitiesIsEnabled()) {
            if (AbstractC5325yp.m54263c(this.sdk)) {
                throw new IllegalStateException("Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
            }
            if (((Boolean) this.sdk.m52027a(AbstractC5166ue.f59626w7)).booleanValue()) {
                C5030n.m52223h(this.tag, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                MaxErrorImpl maxErrorImpl2 = new MaxErrorImpl(-5602, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                if (C5030n.m52216a()) {
                    this.logger.m52227a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.f56402f + ", error=" + maxErrorImpl2 + "), listener=" + this.adListener);
                }
                AbstractC4358fc.m47841a(this.adListener, (MaxAd) this.f56402f, (MaxError) maxErrorImpl2, true);
                this.sdk.m52011P().processAdDisplayErrorPostbackForUserError(maxErrorImpl2, this.f56402f);
                return false;
            }
        }
        if (!this.sdk.m51995B().m52208d() && !this.sdk.m51995B().m52207c()) {
            return true;
        }
        C5030n.m52223h(this.tag, "Attempting to show ad when another fullscreen ad is already showing");
        MaxErrorImpl maxErrorImpl3 = new MaxErrorImpl(-23, "Attempting to show ad when another fullscreen ad is already showing");
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + this.f56402f + ", error=" + maxErrorImpl3 + "), listener=" + this.adListener);
        }
        AbstractC4358fc.m47841a(this.adListener, (MaxAd) this.f56402f, (MaxError) maxErrorImpl3, true);
        this.sdk.m52011P().processAdDisplayErrorPostbackForUserError(maxErrorImpl3, this.f56402f);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m49856b() {
        synchronized (this.f56401e) {
            try {
                if (this.f56402f != null) {
                    if (C5030n.m52216a()) {
                        this.logger.m52227a(this.tag, "Destroying ad for '" + this.adUnitId + "'; current ad: " + this.f56402f + "...");
                    }
                    this.sdk.m52011P().destroyAd(this.f56402f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.sdk.m52065i().m53078b(this);
        this.f56400d.m49917a();
        super.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m49858b(String str) {
        C4434he c4434he = this.f56402f;
        m49849a((MaxAd) c4434he);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, str);
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c4434he + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
        }
        AbstractC4358fc.m47841a(this.adListener, (MaxAd) c4434he, (MaxError) maxErrorImpl, true);
        this.sdk.m52011P().processAdDisplayErrorPostbackForUserError(maxErrorImpl, c4434he);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m49860c() {
        C4434he c4434he;
        if (this.f56404h.compareAndSet(true, false)) {
            synchronized (this.f56401e) {
                c4434he = this.f56402f;
                this.f56402f = null;
            }
            this.sdk.m52011P().destroyAd(c4434he);
            this.extraParameters.remove("expired_ad_ad_unit_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m49863c(String str) {
        C4434he c4434he = this.f56402f;
        m49849a((MaxAd) c4434he);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, str);
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "MaxAdListener.onAdDisplayFailed(ad=" + c4434he + ", error=" + maxErrorImpl + "), listener=" + this.adListener);
        }
        AbstractC4358fc.m47841a(this.adListener, (MaxAd) c4434he, (MaxError) maxErrorImpl, true);
        this.sdk.m52011P().processAdDisplayErrorPostbackForUserError(maxErrorImpl, c4434he);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m49865d() {
        Activity activityM52072m0 = (Activity) this.f56410n.get();
        if (activityM52072m0 == null) {
            activityM52072m0 = this.sdk.m52072m0();
        }
        Activity activity = activityM52072m0;
        if (this.f56406j) {
            showAd(this.f56408l, this.f56409m, (ViewGroup) this.f56411o.get(), (Lifecycle) this.f56412p.get(), activity);
        } else {
            showAd(this.f56408l, this.f56409m, activity);
        }
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC4640a
    public void destroy() {
        m49845a(EnumC4635d.DESTROYED, new InterfaceC4636e() { // from class: com.applovin.impl.mediation.ads.j
            @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
            /* JADX INFO: renamed from: a */
            public final void mo49875a() {
                this.f56464a.m49856b();
            }

            @Override // com.applovin.impl.mediation.ads.MaxFullscreenAdImpl.InterfaceC4636e
            /* JADX INFO: renamed from: a */
            public /* synthetic */ void mo49876a(MaxError maxError) {
                AbstractC4658s.m49913a(this, maxError);
            }
        });
    }

    public boolean isReady() {
        boolean z2;
        synchronized (this.f56401e) {
            try {
                C4434he c4434he = this.f56402f;
                z2 = c4434he != null && c4434he.m47996a0() && this.f56403g == EnumC4635d.READY;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            this.sdk.m51995B().m52206c(this.adUnitId);
        }
        return z2;
    }

    public void loadAd() {
    }

    public void loadAd(C4666d.b bVar) {
    }

    @Override // com.applovin.impl.sdk.C4958a.a
    public void onAdExpired(InterfaceC4465i8 interfaceC4465i8) {
        if (C5030n.m52216a()) {
            this.logger.m52227a(this.tag, "Ad expired " + getAdUnitId());
        }
        this.f56404h.set(true);
        InterfaceC4633b interfaceC4633b = this.f56397a;
        Activity activity = interfaceC4633b != null ? interfaceC4633b.getActivity() : null;
        if (activity == null && (activity = this.sdk.m52054e().m50754b()) == null) {
            m49860c();
            this.f56399c.onAdLoadFailed(this.adUnitId, MaxAdapterError.MISSING_ACTIVITY);
        } else {
            this.extraParameters.put("expired_ad_ad_unit_id", getAdUnitId());
            this.sdk.m52011P().loadAd(this.adUnitId, null, this.adFormat, C4666d.b.EXPIRED, this.localExtraParameters, this.extraParameters, activity, this.f56399c);
        }
    }

    @Override // com.applovin.impl.C5188v.b
    public void onCreativeIdGenerated(String str, String str2) {
        C4434he c4434he = this.f56402f;
        if (c4434he == null || !c4434he.m47982R().equalsIgnoreCase(str)) {
            return;
        }
        this.f56402f.m48002h(str2);
        AbstractC4358fc.m47885b(this.adReviewListener, str2, this.f56402f);
    }

    public void showAd(String str, String str2, Activity activity) {
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity) {
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.tag);
        sb.append("{adUnitId='");
        sb.append(this.adUnitId);
        sb.append('\'');
        sb.append(", adListener=");
        Object obj = this.adListener;
        if (obj == this.f56397a) {
            obj = "this";
        }
        sb.append(obj);
        sb.append(", revenueListener=");
        sb.append(this.revenueListener);
        sb.append(", requestListener");
        sb.append(this.requestListener);
        sb.append(", adReviewListener");
        sb.append(this.adReviewListener);
        sb.append(", isReady=");
        sb.append(isReady());
        sb.append('}');
        return sb.toString();
    }
}
