package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ca0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f150854a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ViewGroup f150855b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22140np f150856c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21645g3 f150857d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21442cz f150858e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final InterfaceC21624fr f150859f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final vm0 f150860g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C21449d3 f150861h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca0(Context context, C21976l7 c21976l7, RelativeLayout relativeLayout, InterfaceC22140np interfaceC22140np, C21305b1 c21305b1, int i3, C22157o1 c22157o1, C21645g3 c21645g3, C21442cz c21442cz) {
        this(context, c21976l7, relativeLayout, interfaceC22140np, c21305b1, c22157o1, c21645g3, c21442cz, new o31(c22157o1, new u90(wp1.C22708a.m142505a().m142488a(context))), new vm0(context, c21976l7, interfaceC22140np, c21305b1, i3, c22157o1, c21645g3, c21442cz), new C21449d3(c22157o1));
        int i4 = wp1.f160607l;
    }

    @JvmOverloads
    public ca0(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull RelativeLayout container, @NotNull InterfaceC22140np contentCloseListener, @NotNull C21305b1 eventController, @NotNull C22157o1 adActivityListener, @NotNull C21645g3 adConfiguration, @NotNull C21442cz divConfigurationProvider, @NotNull InterfaceC21624fr adEventListener, @NotNull vm0 layoutDesignsControllerCreator, @NotNull C21449d3 adCompleteListenerCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(eventController, "eventController");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(adEventListener, "adEventListener");
        Intrinsics.m151744j(layoutDesignsControllerCreator, "layoutDesignsControllerCreator");
        Intrinsics.m151744j(adCompleteListenerCreator, "adCompleteListenerCreator");
        this.f150854a = adResponse;
        this.f150855b = container;
        this.f150856c = contentCloseListener;
        this.f150857d = adConfiguration;
        this.f150858e = divConfigurationProvider;
        this.f150859f = adEventListener;
        this.f150860g = layoutDesignsControllerCreator;
        this.f150861h = adCompleteListenerCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final x90 m134751a(@NotNull Context context, @NotNull k11 nativeAdPrivate, @NotNull InterfaceC22140np contentCloseListener) {
        ArrayList arrayList;
        d00 d00Var;
        d00 d00VarPrevious;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        wl1 wl1Var = new wl1(context, new c00(nativeAdPrivate, contentCloseListener, this.f150858e, this.f150857d.m136573q().mo138625b(), new j00(), new p00()), contentCloseListener);
        InterfaceC22348r1 interfaceC22348r1M135209a = this.f150861h.m135209a(this.f150854a, wl1Var);
        List<d00> listMo135218c = nativeAdPrivate.mo135218c();
        if (listMo135218c != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listMo135218c) {
                if (Intrinsics.m151739e(((d00) obj).m135177e(), EnumC22216oy.f156524c.m139718a())) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        List<d00> listMo135218c2 = nativeAdPrivate.mo135218c();
        if (listMo135218c2 != null) {
            ListIterator<d00> listIterator = listMo135218c2.listIterator(listMo135218c2.size());
            do {
                if (!listIterator.hasPrevious()) {
                    d00VarPrevious = null;
                    break;
                }
                d00VarPrevious = listIterator.previous();
            } while (!Intrinsics.m151739e(d00VarPrevious.m135177e(), EnumC22216oy.f156525d.m139718a()));
            d00Var = d00VarPrevious;
        } else {
            d00Var = null;
        }
        s11 s11VarMo135210a = nativeAdPrivate.mo135210a();
        C22875z5 c22875z5M140595a = s11VarMo135210a != null ? s11VarMo135210a.m140595a() : null;
        if (Intrinsics.m151739e(this.f150854a.m138435x(), EnumC22028ly.AD_POD.m138680a()) && c22875z5M140595a != null && ((nativeAdPrivate instanceof ht1) || d00Var != null)) {
            InterfaceC21624fr interfaceC21624fr = this.f150859f;
            return new C21390c6(context, nativeAdPrivate, interfaceC21624fr, wl1Var, arrayList, d00Var, this.f150855b, interfaceC22348r1M135209a, contentCloseListener, this.f150860g, c22875z5M140595a, new ExtendedNativeAdView(context), new C22285q1(nativeAdPrivate, contentCloseListener, interfaceC21624fr), new rf1(), new C22326qn(), new ll1(new iy1()));
        }
        return new ba0(this.f150860g.m142070a(context, this.f150855b, nativeAdPrivate, this.f150859f, new og1(interfaceC22348r1M135209a), wl1Var, new ay1(new rf1(), new bs1(this.f150854a), new fs1(this.f150854a), new es1(), new C22326qn()), new gs1(), arrayList != null ? (d00) CollectionsKt.m151152w0(arrayList) : null, null), contentCloseListener);
    }
}
