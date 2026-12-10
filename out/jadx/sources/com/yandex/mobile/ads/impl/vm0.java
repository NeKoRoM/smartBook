package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class vm0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f159962a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22140np f159963b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21305b1 f159964c;

    /* JADX INFO: renamed from: d */
    private final int f159965d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final InterfaceC21639g1 f159966e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C21645g3 f159967f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C21442cz f159968g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final wm0 f159969h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final InterfaceC22269pt f159970i;

    public /* synthetic */ vm0(Context context, C21976l7 c21976l7, InterfaceC22140np interfaceC22140np, C21305b1 c21305b1, int i3, C22157o1 c22157o1, C21645g3 c21645g3, C21442cz c21442cz) {
        this(context, c21976l7, interfaceC22140np, c21305b1, i3, c22157o1, c21645g3, c21442cz, new wm0(), new C22406rt(context, c21645g3, new rk1().m140385b(c21976l7, c21645g3)).m140493a());
    }

    public vm0(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull InterfaceC22140np contentCloseListener, @NotNull C21305b1 eventController, int i3, @NotNull C22157o1 adActivityListener, @NotNull C21645g3 adConfiguration, @NotNull C21442cz divConfigurationProvider, @NotNull wm0 layoutDesignsProvider, @NotNull InterfaceC22269pt debugEventsReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(eventController, "eventController");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(layoutDesignsProvider, "layoutDesignsProvider");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        this.f159962a = adResponse;
        this.f159963b = contentCloseListener;
        this.f159964c = eventController;
        this.f159965d = i3;
        this.f159966e = adActivityListener;
        this.f159967f = adConfiguration;
        this.f159968g = divConfigurationProvider;
        this.f159969h = layoutDesignsProvider;
        this.f159970i = debugEventsReporter;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final um0<ExtendedNativeAdView> m142070a(@NotNull Context context, @NotNull ViewGroup container, @NotNull k11 nativeAdPrivate, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull InterfaceC21386c3 adCompleteListener, @NotNull wl1 closeVerificationController, @NotNull ay1 timeProviderContainer, @NotNull InterfaceC22414rz divKitActionHandlerDelegate, @Nullable d00 d00Var, @Nullable C21586f6 c21586f6) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(nativeAdEventListener, "adEventListener");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(closeVerificationController, "closeVerificationController");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(divKitActionHandlerDelegate, "divKitActionHandlerDelegate");
        C21645g3 adConfiguration = this.f159967f;
        C21976l7<?> adResponse = this.f159962a;
        InterfaceC21639g1 adActivityListener = this.f159966e;
        int i3 = this.f159965d;
        C21442cz divConfigurationProvider = this.f159968g;
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        List<da0> designCreators = (adResponse.m138425n() == EnumC21747hq.f153293f ? new cm1(adConfiguration, adActivityListener, divConfigurationProvider, new yl1(adConfiguration, adActivityListener, i3, divConfigurationProvider)) : new pl0(adConfiguration, adActivityListener, divConfigurationProvider, new ol0(adConfiguration, adActivityListener, i3, divConfigurationProvider), new yz0())).mo134972a(context, this.f159962a, nativeAdPrivate, this.f159963b, nativeAdEventListener, this.f159964c, this.f159970i, adCompleteListener, closeVerificationController, timeProviderContainer, divKitActionHandlerDelegate, d00Var, c21586f6);
        wm0 wm0Var = this.f159969h;
        C21976l7<?> adResponse2 = this.f159962a;
        InterfaceC22140np contentCloseListener = this.f159963b;
        C21305b1 eventController = this.f159964c;
        wm0Var.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse2, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(eventController, "eventController");
        Intrinsics.m151744j(designCreators, "designCreators");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(designCreators, 10));
        Iterator<T> it = designCreators.iterator();
        while (it.hasNext()) {
            arrayList.add(((da0) it.next()).mo135296a(context, adResponse2, nativeAdPrivate, contentCloseListener, nativeAdEventListener, eventController));
        }
        return new um0<>(context, container, arrayList, new tm0(arrayList), new rm0(), new qm0());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ArrayList m142071a(@NotNull Context context, @NotNull ExtendedNativeAdView container, @NotNull k11 nativeAdPrivate, @NotNull InterfaceC21624fr adEventListener, @NotNull InterfaceC21386c3 adCompleteListener, @NotNull wl1 closeVerificationController, @NotNull rf1 progressIncrementer, @NotNull C21522e6 divKitActionHandlerDelegate, @Nullable ArrayList arrayList, @Nullable d00 d00Var, @NotNull C22875z5 adPod, @NotNull C22326qn closeTimerProgressIncrementer) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(adEventListener, "adEventListener");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(closeVerificationController, "closeVerificationController");
        Intrinsics.m151744j(progressIncrementer, "progressIncrementer");
        Intrinsics.m151744j(divKitActionHandlerDelegate, "divKitActionHandlerDelegate");
        Intrinsics.m151744j(adPod, "adPod");
        Intrinsics.m151744j(closeTimerProgressIncrementer, "closeTimerProgressIncrementer");
        int i3 = 0;
        if (!(nativeAdPrivate instanceof ht1)) {
            List<C21586f6> listM143503b = adPod.m143503b();
            ArrayList arrayList2 = new ArrayList();
            C21248a6 c21248a6 = new C21248a6(listM143503b);
            C21586f6 c21586f6 = (C21586f6) CollectionsKt.m151152w0(listM143503b);
            arrayList2.add(m142070a(context, container, nativeAdPrivate, adEventListener, adCompleteListener, closeVerificationController, new ay1(progressIncrementer, c21248a6, new C21453d6(c21586f6 != null ? c21586f6.m136100a() : 0L), new C21312b6(adPod, 0), closeTimerProgressIncrementer), divKitActionHandlerDelegate, arrayList != null ? (d00) CollectionsKt.m151152w0(arrayList) : null, (C21586f6) CollectionsKt.m151152w0(listM143503b)));
            C21586f6 c21586f7 = (C21586f6) CollectionsKt.m151154x0(listM143503b, 1);
            um0<ExtendedNativeAdView> um0VarM142070a = d00Var != null ? m142070a(context, container, nativeAdPrivate, adEventListener, adCompleteListener, closeVerificationController, new ay1(progressIncrementer, new C21248a6(listM143503b), new C21453d6(c21586f7 != null ? c21586f7.m136100a() : 0L), new y91()), divKitActionHandlerDelegate, d00Var, c21586f7) : null;
            if (um0VarM142070a != null) {
                arrayList2.add(um0VarM142070a);
            }
            return arrayList2;
        }
        ht1 ht1Var = (ht1) nativeAdPrivate;
        List<C21586f6> listM143503b2 = adPod.m143503b();
        ArrayList arrayListMo135680d = ht1Var.mo135680d();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayListMo135680d.size();
        while (i3 < size) {
            C21586f6 c21586f8 = (C21586f6) CollectionsKt.m151154x0(listM143503b2, i3);
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = arrayListMo135680d;
            int i4 = size;
            int i5 = i3;
            List<C21586f6> list = listM143503b2;
            arrayList4.add(m142070a(context, container, (k11) arrayList5.get(i5), new hw1(adEventListener), adCompleteListener, closeVerificationController, new ay1(progressIncrementer, new C21248a6(listM143503b2), new C21453d6(c21586f8 != null ? c21586f8.m136100a() : 0L), new C21312b6(adPod, i3), closeTimerProgressIncrementer), divKitActionHandlerDelegate, arrayList != null ? (d00) CollectionsKt.m151154x0(arrayList, i5) : null, c21586f8));
            i3 = i5 + 1;
            arrayListMo135680d = arrayList5;
            listM143503b2 = list;
            arrayList3 = arrayList4;
            size = i4;
        }
        ArrayList arrayList6 = arrayList3;
        List<C21586f6> list2 = listM143503b2;
        C21586f6 c21586f9 = (C21586f6) CollectionsKt.m151154x0(list2, arrayListMo135680d.size());
        um0<ExtendedNativeAdView> um0VarM142070a2 = d00Var != null ? m142070a(context, container, ht1Var, adEventListener, adCompleteListener, closeVerificationController, new ay1(progressIncrementer, new C21248a6(list2), new C21453d6(c21586f9 != null ? c21586f9.m136100a() : 0L), new y91(), closeTimerProgressIncrementer), divKitActionHandlerDelegate, d00Var, c21586f9) : null;
        if (um0VarM142070a2 != null) {
            arrayList6.add(um0VarM142070a2);
        }
        return arrayList6;
    }
}
