package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class g11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fz0 f152598a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hf0 f152599b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final o61 f152600c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final bf0 f152601d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final tf0 f152602e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final mz0 f152603f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final Set<InterfaceC21748hr> f152604g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g11$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C21641a implements vf0 {
        C21641a() {
        }

        @Override // com.yandex.mobile.ads.impl.vf0
        /* JADX INFO: renamed from: a */
        public final void mo136528a(@NotNull Map<String, Bitmap> images) {
            Intrinsics.m151744j(images, "images");
            g11.this.f152599b.mo136988a(images);
            g11.this.f152600c.mo135987a();
            Iterator it = g11.this.f152604g.iterator();
            while (it.hasNext()) {
                ((InterfaceC21748hr) it.next()).onFinishLoadingImages();
            }
        }
    }

    public /* synthetic */ g11(Context context, fz0 fz0Var, hf0 hf0Var, o61 o61Var) {
        this(context, fz0Var, hf0Var, o61Var, new bf0(context), new tf0(), new mz0(hf0Var), new CopyOnWriteArraySet());
    }

    @JvmOverloads
    public g11(@NotNull Context context, @NotNull fz0 nativeAd, @NotNull hf0 imageProvider, @NotNull o61 nativeAdViewRenderer, @NotNull bf0 imageLoadManager, @NotNull tf0 imageValuesProvider, @NotNull mz0 nativeAdAssetsCreator, @NotNull Set<InterfaceC21748hr> imageLoadingListeners) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAd, "nativeAd");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdViewRenderer, "nativeAdViewRenderer");
        Intrinsics.m151744j(imageLoadManager, "imageLoadManager");
        Intrinsics.m151744j(imageValuesProvider, "imageValuesProvider");
        Intrinsics.m151744j(nativeAdAssetsCreator, "nativeAdAssetsCreator");
        Intrinsics.m151744j(imageLoadingListeners, "imageLoadingListeners");
        this.f152598a = nativeAd;
        this.f152599b = imageProvider;
        this.f152600c = nativeAdViewRenderer;
        this.f152601d = imageLoadManager;
        this.f152602e = imageValuesProvider;
        this.f152603f = nativeAdAssetsCreator;
        this.f152604g = imageLoadingListeners;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21563er m136522a() {
        return this.f152603f.m139004a(this.f152598a);
    }

    /* JADX INFO: renamed from: a */
    public final void m136523a(@NotNull InterfaceC21748hr listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f152604g.add(listener);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final tk1 m136524b() {
        return this.f152598a.m136496g();
    }

    /* JADX INFO: renamed from: b */
    public final void m136525b(@NotNull InterfaceC21748hr listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f152604g.remove(listener);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m136526c() {
        return this.f152598a.m136493d();
    }

    /* JADX INFO: renamed from: d */
    public final void m136527d() {
        List<fz0> nativeAds = CollectionsKt.m151033e(this.f152598a);
        tf0 tf0Var = this.f152602e;
        tf0Var.getClass();
        Intrinsics.m151744j(nativeAds, "nativeAds");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(nativeAds, 10));
        for (fz0 fz0Var : nativeAds) {
            arrayList.add(tf0Var.m141073a(fz0Var.m136491b(), fz0Var.m136494e()));
        }
        this.f152601d.m134401a(CollectionsKt.m151147t1(CollectionsKt.m151054A(arrayList)), new C21641a());
    }
}
