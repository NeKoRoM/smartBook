package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import com.monetization.ads.mediation.nativeads.MediatedNativeAd;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdImage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class gt0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final bf0 f152938a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tt0 f152939b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final b01 f152940c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gt0$a */
    public interface InterfaceC21692a {
        /* JADX INFO: renamed from: a */
        void mo136817a(@NotNull C21976l7<s11> c21976l7);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gt0$b */
    public static final class C21693b implements vf0 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MediatedNativeAd f152942b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ tk1 f152943c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC21692a f152944d;

        C21693b(MediatedNativeAd mediatedNativeAd, tk1 tk1Var, InterfaceC21692a interfaceC21692a) {
            this.f152942b = mediatedNativeAd;
            this.f152943c = tk1Var;
            this.f152944d = interfaceC21692a;
        }

        @Override // com.yandex.mobile.ads.impl.vf0
        /* JADX INFO: renamed from: a */
        public final void mo136528a(@NotNull Map<String, Bitmap> images) {
            Intrinsics.m151744j(images, "images");
            gt0.m136815a(gt0.this, this.f152942b, images, this.f152943c, this.f152944d);
        }
    }

    public /* synthetic */ gt0(Context context, bf0 bf0Var, tt0 tt0Var) {
        this(context, bf0Var, tt0Var, new b01(context));
    }

    @JvmOverloads
    public gt0(@NotNull Context context, @NotNull bf0 imageLoadManager, @NotNull tt0 mediatedImagesDataExtractor, @NotNull b01 nativeAdConverter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(imageLoadManager, "imageLoadManager");
        Intrinsics.m151744j(mediatedImagesDataExtractor, "mediatedImagesDataExtractor");
        Intrinsics.m151744j(nativeAdConverter, "nativeAdConverter");
        this.f152938a = imageLoadManager;
        this.f152939b = mediatedImagesDataExtractor;
        this.f152940c = nativeAdConverter;
    }

    /* JADX INFO: renamed from: a */
    public static final void m136815a(gt0 gt0Var, MediatedNativeAd mediatedNativeAd, Map map, tk1 tk1Var, InterfaceC21692a interfaceC21692a) {
        interfaceC21692a.mo136817a(gt0Var.f152940c.m134144a(mediatedNativeAd, map, tk1Var));
    }

    /* JADX INFO: renamed from: a */
    public final void m136816a(@NotNull MediatedNativeAd mediatedNativeAd, @NotNull tk1 responseNativeType, @NotNull List<MediatedNativeAdImage> mediatedImages, @NotNull InterfaceC21692a listener) {
        Intrinsics.m151744j(mediatedNativeAd, "mediatedNativeAd");
        Intrinsics.m151744j(responseNativeType, "responseNativeType");
        Intrinsics.m151744j(mediatedImages, "mediatedImages");
        Intrinsics.m151744j(listener, "listener");
        this.f152938a.m134401a(this.f152939b.m141176a(mediatedImages), new C21693b(mediatedNativeAd, responseNativeType, listener));
    }
}
