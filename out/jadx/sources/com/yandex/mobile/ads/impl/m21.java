package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.mediation.base.MediatedAdRequestError;
import com.monetization.ads.mediation.nativeads.MediatedNativeAd;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdAssets;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdImage;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdapter;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.yooprofiler.YooProfilerImpl;

/* JADX INFO: loaded from: classes6.dex */
public final class m21 implements MediatedNativeAdapterListener {

    /* JADX INFO: renamed from: o */
    static final /* synthetic */ KProperty<Object>[] f155351o = {C22170o9.m139387a(m21.class, "nativeAdLoadManager", "getNativeAdLoadManager()Lcom/monetization/ads/nativeads/NativeAdLoadManager;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<s11> f155352a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final zs0<MediatedNativeAdapter, MediatedNativeAdapterListener> f155353b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ct0 f155354c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ut0 f155355d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final cg0 f155356e;

    /* JADX INFO: renamed from: f */
    private final Context f155357f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final vh1 f155358g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final LinkedHashMap f155359h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final LinkedHashMap f155360i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final bf0 f155361j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final tt0 f155362k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final gt0 f155363l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final du0 f155364m;

    /* JADX INFO: renamed from: n */
    private boolean f155365n;

    public /* synthetic */ m21(C21976l7 c21976l7, a11 a11Var, zs0 zs0Var) {
        this(c21976l7, a11Var, zs0Var, new ct0(), new ut0(), new cg0(zs0Var));
    }

    @JvmOverloads
    public m21(@NotNull C21976l7<s11> adResponse, @NotNull a11 nativeAdLoadManager, @NotNull zs0<MediatedNativeAdapter, MediatedNativeAdapterListener> mediatedAdController, @NotNull ct0 nativeAdEventObservable, @NotNull ut0 mediatedImagesExtractor, @NotNull cg0 impressionDataProvider) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdLoadManager, "nativeAdLoadManager");
        Intrinsics.m151744j(mediatedAdController, "mediatedAdController");
        Intrinsics.m151744j(nativeAdEventObservable, "nativeAdEventObservable");
        Intrinsics.m151744j(mediatedImagesExtractor, "mediatedImagesExtractor");
        Intrinsics.m151744j(impressionDataProvider, "impressionDataProvider");
        this.f155352a = adResponse;
        this.f155353b = mediatedAdController;
        this.f155354c = nativeAdEventObservable;
        this.f155355d = mediatedImagesExtractor;
        this.f155356e = impressionDataProvider;
        Context applicationContext = nativeAdLoadManager.m134474j().getApplicationContext();
        this.f155357f = applicationContext;
        this.f155358g = wh1.m142438a(nativeAdLoadManager);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f155359h = linkedHashMap;
        this.f155360i = new LinkedHashMap();
        bf0 bf0Var = new bf0(nativeAdLoadManager.m134474j());
        this.f155361j = bf0Var;
        tt0 tt0Var = new tt0(nativeAdLoadManager.m134474j());
        this.f155362k = tt0Var;
        this.f155363l = new gt0(nativeAdLoadManager.m134474j(), bf0Var, tt0Var);
        Intrinsics.m151743i(applicationContext, "applicationContext");
        this.f155364m = new du0(applicationContext, mediatedAdController, linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138784a(MediatedNativeAd mediatedNativeAd, final m21 this$0, a11 a11Var, C21976l7 convertedAdResponse) {
        Intrinsics.m151744j(mediatedNativeAd, "$mediatedNativeAd");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(convertedAdResponse, "convertedAdResponse");
        ku0 ku0Var = new ku0(mediatedNativeAd, this$0.f155364m, new iq1());
        a11Var.m133676a((C21976l7<s11>) convertedAdResponse, new n01(new dt0(this$0.f155352a, this$0.f155353b.m143606a()), new bt0(new bt0.InterfaceC21370a() { // from class: com.yandex.mobile.ads.impl.nn2
            @Override // com.yandex.mobile.ads.impl.bt0.InterfaceC21370a
            /* JADX INFO: renamed from: a */
            public final void mo134619a(k01 k01Var) {
                m21.m138786a(this.f155968a, k01Var);
            }
        }), ku0Var, new xt0(), new ju0()));
    }

    /* JADX INFO: renamed from: a */
    private final void m138785a(final MediatedNativeAd mediatedNativeAd, tk1 tk1Var) {
        final a11 a11Var = (a11) this.f155358g.getValue(this, f155351o[0]);
        if (a11Var != null) {
            this.f155359h.put("native_ad_type", tk1Var.m141125a());
            this.f155353b.m143617c(a11Var.m134474j(), this.f155359h);
            this.f155360i.putAll(MapsKt.m151196g(TuplesKt.m150704a("title", mediatedNativeAd.getMediatedNativeAdAssets().getTitle())));
            this.f155355d.getClass();
            Intrinsics.m151744j(mediatedNativeAd, "mediatedNativeAd");
            MediatedNativeAdAssets mediatedNativeAdAssets = mediatedNativeAd.getMediatedNativeAdAssets();
            List<MediatedNativeAdImage> listS = CollectionsKt.m151047s(mediatedNativeAdAssets.getFavicon(), mediatedNativeAdAssets.getIcon(), mediatedNativeAdAssets.getImage());
            this.f155361j.m134400a(this.f155362k.m141177b(listS));
            this.f155363l.m136816a(mediatedNativeAd, tk1Var, listS, new gt0.InterfaceC21692a() { // from class: com.yandex.mobile.ads.impl.mn2
                @Override // com.yandex.mobile.ads.impl.gt0.InterfaceC21692a
                /* JADX INFO: renamed from: a */
                public final void mo136817a(C21976l7 c21976l7) {
                    m21.m138784a(mediatedNativeAd, this, a11Var, c21976l7);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138786a(m21 this$0, k01 controller) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(controller, "controller");
        this$0.f155354c.m135069a(controller);
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdClicked() {
        zs0<MediatedNativeAdapter, MediatedNativeAdapterListener> zs0Var = this.f155353b;
        Context applicationContext = this.f155357f;
        Intrinsics.m151743i(applicationContext, "applicationContext");
        zs0Var.m143611a(applicationContext, this.f155359h);
        Context applicationContext2 = this.f155357f;
        Intrinsics.m151743i(applicationContext2, "applicationContext");
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151529C;
        ej1 ej1Var = new ej1(this.f155359h, 2);
        ej1Var.m135833b(enumC21483b.m135479a(), YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME);
        ej1Var.m135833b(this.f155360i, "ad_info");
        ej1Var.m135830a(this.f155352a.m138413b());
        Map<String, Object> mapM138430s = this.f155352a.m138430s();
        if (mapM138430s != null) {
            ej1Var.m135831a((Map<String, ? extends Object>) mapM138430s);
        }
        this.f155353b.m143618d(applicationContext2, ej1Var.m135832b());
        this.f155354c.m135067a();
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdClosed() {
        this.f155354c.m135070b();
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdFailedToLoad(@NotNull MediatedAdRequestError error) {
        Intrinsics.m151744j(error, "error");
        a11 a11Var = (a11) this.f155358g.getValue(this, f155351o[0]);
        if (a11Var != null) {
            this.f155353b.m143613b(a11Var.m134474j(), new C22224p3(error.getCode(), error.getDescription(), error.getDescription(), null), this);
        }
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdImpression() {
        if (this.f155365n) {
            return;
        }
        this.f155365n = true;
        zs0<MediatedNativeAdapter, MediatedNativeAdapterListener> zs0Var = this.f155353b;
        Context applicationContext = this.f155357f;
        Intrinsics.m151743i(applicationContext, "applicationContext");
        zs0Var.m143614b(applicationContext, this.f155359h);
        Context applicationContext2 = this.f155357f;
        Intrinsics.m151743i(applicationContext2, "applicationContext");
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151575y;
        ej1 ej1Var = new ej1(this.f155359h, 2);
        ej1Var.m135833b(enumC21483b.m135479a(), YooProfilerImpl.EVENT_TYPE_ATTRIBUTE_NAME);
        ej1Var.m135833b(this.f155360i, "ad_info");
        ej1Var.m135830a(this.f155352a.m138413b());
        Map<String, Object> mapM138430s = this.f155352a.m138430s();
        if (mapM138430s != null) {
            ej1Var.m135831a((Map<String, ? extends Object>) mapM138430s);
        }
        this.f155353b.m143618d(applicationContext2, ej1Var.m135832b());
        this.f155354c.m135068a(this.f155356e.m134919a());
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdLeftApplication() {
        this.f155354c.m135071c();
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAdOpened() {
        this.f155354c.m135072d();
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onAppInstallAdLoaded(@NotNull MediatedNativeAd mediatedNativeAd) {
    }

    @Override // com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener
    public final void onContentAdLoaded(@NotNull MediatedNativeAd mediatedNativeAd) {
    }
}
