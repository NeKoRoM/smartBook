package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class u50 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ViewGroup f159117a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private InterfaceC21624fr f159118b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final s62 f159119c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final m50 f159120d;

    /* JADX INFO: renamed from: e */
    private C22186oh f159121e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ViewTreeObserver.OnPreDrawListener f159122f;

    public /* synthetic */ u50(C21645g3 c21645g3, ViewGroup viewGroup, InterfaceC21624fr interfaceC21624fr, s62 s62Var) {
        this(c21645g3, viewGroup, interfaceC21624fr, s62Var, new m50(c21645g3));
    }

    public u50(@NotNull C21645g3 adConfiguration, @NotNull ViewGroup view, @NotNull InterfaceC21624fr adEventListener, @NotNull s62 videoEventController, @NotNull m50 contentControllerCreator) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(adEventListener, "adEventListener");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        Intrinsics.m151744j(contentControllerCreator, "contentControllerCreator");
        this.f159117a = view;
        this.f159118b = adEventListener;
        this.f159119c = videoEventController;
        this.f159120d = contentControllerCreator;
        this.f159122f = new ViewTreeObserver.OnPreDrawListener() { // from class: com.yandex.mobile.ads.impl.lu2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return u50.m141362a();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final boolean m141362a() {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m141364a(@NotNull Context context, @NotNull C21976l7 response, @NotNull ht1 nativeAdPrivate, @NotNull List preloadedDivKitDesigns) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(response, "response");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(preloadedDivKitDesigns, "preloadedDivKitDesigns");
        C22186oh c22186ohM138805a = this.f159120d.m138805a(context, response, nativeAdPrivate, preloadedDivKitDesigns, this.f159117a, this.f159118b, this.f159122f, this.f159119c);
        this.f159121e = c22186ohM138805a;
        c22186ohM138805a.m139434a(null, new t50());
    }

    /* JADX INFO: renamed from: b */
    public final void m141365b() {
        C22186oh c22186oh = this.f159121e;
        if (c22186oh == null) {
            Intrinsics.m151734B("contentController");
            c22186oh = null;
        }
        c22186oh.m139433a();
    }
}
