package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c6 */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C21390c6 implements x90, qs1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ViewGroup f150810a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22348r1 f150811b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22140np f150812c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22875z5 f150813d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ExtendedNativeAdView f150814e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22285q1 f150815f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final rf1 f150816g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C22326qn f150817h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final ll1 f150818i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final ArrayList f150819j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final List<C21586f6> f150820k;

    /* JADX INFO: renamed from: l */
    private final long f150821l;

    /* JADX INFO: renamed from: m */
    private int f150822m;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.c6$a */
    private final class a implements InterfaceC21386c3 {
        public a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21386c3
        /* JADX INFO: renamed from: a */
        public final void mo134695a() {
            C21390c6.this.m134722d();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21386c3
        /* JADX INFO: renamed from: b */
        public final void mo134696b() {
            int i3 = C21390c6.this.f150822m - 1;
            if (i3 == C21390c6.this.f150813d.m143504c()) {
                C21390c6.this.f150811b.mo135872b();
            }
            C21586f6 c21586f6 = (C21586f6) CollectionsKt.m151154x0(C21390c6.this.f150820k, i3);
            if ((c21586f6 != null ? c21586f6.m136102c() : null) != EnumC21717h6.f153085c || c21586f6.m136101b() == null) {
                C21390c6.this.m134722d();
            }
        }
    }

    @JvmOverloads
    public C21390c6(@NotNull Context context, @NotNull k11 nativeAdPrivate, @NotNull InterfaceC21624fr adEventListener, @NotNull wl1 closeVerificationController, @Nullable ArrayList arrayList, @Nullable d00 d00Var, @NotNull ViewGroup subAdsContainer, @NotNull InterfaceC22348r1 adBlockCompleteListener, @NotNull InterfaceC22140np contentCloseListener, @NotNull vm0 layoutDesignsControllerCreator, @NotNull C22875z5 adPod, @NotNull ExtendedNativeAdView nativeAdView, @NotNull C22285q1 adBlockBinder, @NotNull rf1 progressIncrementer, @NotNull C22326qn closeTimerProgressIncrementer, @NotNull ll1 timerViewController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(adEventListener, "adEventListener");
        Intrinsics.m151744j(closeVerificationController, "closeVerificationController");
        Intrinsics.m151744j(subAdsContainer, "subAdsContainer");
        Intrinsics.m151744j(adBlockCompleteListener, "adBlockCompleteListener");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(layoutDesignsControllerCreator, "layoutDesignsControllerCreator");
        Intrinsics.m151744j(adPod, "adPod");
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        Intrinsics.m151744j(adBlockBinder, "adBlockBinder");
        Intrinsics.m151744j(progressIncrementer, "progressIncrementer");
        Intrinsics.m151744j(closeTimerProgressIncrementer, "closeTimerProgressIncrementer");
        Intrinsics.m151744j(timerViewController, "timerViewController");
        this.f150810a = subAdsContainer;
        this.f150811b = adBlockCompleteListener;
        this.f150812c = contentCloseListener;
        this.f150813d = adPod;
        this.f150814e = nativeAdView;
        this.f150815f = adBlockBinder;
        this.f150816g = progressIncrementer;
        this.f150817h = closeTimerProgressIncrementer;
        this.f150818i = timerViewController;
        List<C21586f6> listM143503b = adPod.m143503b();
        this.f150820k = listM143503b;
        Iterator<T> it = listM143503b.iterator();
        long jM136100a = 0;
        while (it.hasNext()) {
            jM136100a += ((C21586f6) it.next()).m136100a();
        }
        this.f150821l = jM136100a;
        this.f150819j = layoutDesignsControllerCreator.m142071a(context, this.f150814e, nativeAdPrivate, adEventListener, new a(), closeVerificationController, this.f150816g, new C21522e6(this), arrayList, d00Var, this.f150813d, this.f150817h);
    }

    /* JADX INFO: renamed from: b */
    private final void m134718b() {
        this.f150810a.setContentDescription("pageIndex: " + this.f150822m);
    }

    @Override // com.yandex.mobile.ads.impl.qs1
    /* JADX INFO: renamed from: a */
    public final void mo134721a() {
        C21653g6 c21653g6M136101b;
        int i3 = this.f150822m - 1;
        if (i3 == this.f150813d.m143504c()) {
            this.f150811b.mo135872b();
        }
        if (this.f150822m < this.f150819j.size()) {
            um0 um0Var = (um0) CollectionsKt.m151154x0(this.f150819j, i3);
            if (um0Var != null) {
                um0Var.m141481b();
            }
            C21586f6 c21586f6 = (C21586f6) CollectionsKt.m151154x0(this.f150820k, i3);
            if (((c21586f6 == null || (c21653g6M136101b = c21586f6.m136101b()) == null) ? null : c21653g6M136101b.m136608b()) != at1.f150068c) {
                m134722d();
                return;
            }
            int size = this.f150819j.size() - 1;
            this.f150822m = size;
            Iterator<T> it = this.f150820k.subList(i3, size).iterator();
            long jM136100a = 0;
            while (it.hasNext()) {
                jM136100a += ((C21586f6) it.next()).m136100a();
            }
            this.f150816g.m140301a(jM136100a);
            this.f150817h.m140100b();
            int i4 = this.f150822m;
            this.f150822m = i4 + 1;
            if (((um0) this.f150819j.get(i4)).m141480a()) {
                m134718b();
                this.f150818i.m138620a(this.f150814e, this.f150821l, this.f150816g.m140300a());
            } else if (this.f150822m >= this.f150819j.size()) {
                this.f150812c.mo135197f();
            } else {
                m134722d();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.x90
    /* JADX INFO: renamed from: c */
    public final void mo134262c() {
        ViewGroup viewGroup = this.f150810a;
        ExtendedNativeAdView extendedNativeAdView = this.f150814e;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        viewGroup.removeAllViews();
        viewGroup.addView(extendedNativeAdView, layoutParams);
        if (this.f150815f.m139936a(this.f150814e)) {
            this.f150822m = 1;
            um0 um0Var = (um0) CollectionsKt.m151152w0(this.f150819j);
            if (um0Var != null && um0Var.m141480a()) {
                m134718b();
                this.f150818i.m138620a(this.f150814e, this.f150821l, this.f150816g.m140300a());
            } else if (this.f150822m >= this.f150819j.size()) {
                this.f150812c.mo135197f();
            } else {
                m134722d();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m134722d() {
        C21586f6 c21586f6 = (C21586f6) CollectionsKt.m151154x0(this.f150820k, this.f150822m - 1);
        this.f150816g.m140301a(c21586f6 != null ? c21586f6.m136100a() : 0L);
        this.f150817h.m140100b();
        if (this.f150822m < this.f150819j.size()) {
            int i3 = this.f150822m;
            this.f150822m = i3 + 1;
            if (((um0) this.f150819j.get(i3)).m141480a()) {
                m134718b();
                this.f150818i.m138620a(this.f150814e, this.f150821l, this.f150816g.m140300a());
            } else if (this.f150822m >= this.f150819j.size()) {
                this.f150812c.mo135197f();
            } else {
                m134722d();
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.x90
    public final void invalidate() {
        Iterator it = this.f150819j.iterator();
        while (it.hasNext()) {
            ((um0) it.next()).m141481b();
        }
        this.f150815f.m139935a();
    }
}
