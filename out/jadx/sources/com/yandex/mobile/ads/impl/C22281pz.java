package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.yandex.div.core.images.BitmapSource;
import com.yandex.div.core.images.CachedBitmap;
import com.yandex.div.core.images.DivImageDownloadCallback;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p481t1.AbstractC27915a;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pz */
/* JADX INFO: loaded from: classes6.dex */
public final class C22281pz implements DivImageLoader {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ps1 f157021a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ro0 f157022b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pz$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a implements ff0.InterfaceC21604d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f157023a;

        a(ImageView imageView) {
            this.f157023a = imageView;
        }

        @Override // com.yandex.mobile.ads.impl.ff0.InterfaceC21604d
        /* JADX INFO: renamed from: a */
        public final void mo134407a(@Nullable ff0.C21603c c21603c, boolean z2) {
            Bitmap bitmapM136168b = c21603c.m136168b();
            if (bitmapM136168b != null) {
                this.f157023a.setImageBitmap(bitmapM136168b);
            }
        }

        @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
        /* JADX INFO: renamed from: a */
        public final void mo133953a(@Nullable sa2 sa2Var) {
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pz$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class b implements ff0.InterfaceC21604d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ DivImageDownloadCallback f157024a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f157025b;

        b(String str, DivImageDownloadCallback divImageDownloadCallback) {
            this.f157024a = divImageDownloadCallback;
            this.f157025b = str;
        }

        @Override // com.yandex.mobile.ads.impl.ff0.InterfaceC21604d
        /* JADX INFO: renamed from: a */
        public final void mo134407a(@Nullable ff0.C21603c c21603c, boolean z2) {
            Bitmap bitmapM136168b = c21603c.m136168b();
            if (bitmapM136168b != null) {
                this.f157024a.mo120050c(new CachedBitmap(bitmapM136168b, Uri.parse(this.f157025b), z2 ? BitmapSource.MEMORY : BitmapSource.NETWORK));
            }
        }

        @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
        /* JADX INFO: renamed from: a */
        public final void mo133953a(@Nullable sa2 sa2Var) {
            this.f157024a.mo120048a();
        }
    }

    public C22281pz(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f157021a = o71.f156193c.m139376a(context).m139374b();
        this.f157022b = new ro0();
    }

    /* JADX INFO: renamed from: a */
    private final LoadReference m139920a(final String str, final DivImageDownloadCallback divImageDownloadCallback) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.f157022b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.or2
            @Override // java.lang.Runnable
            public final void run() {
                C22281pz.m139924a(objectRef, this, str, divImageDownloadCallback);
            }
        });
        return new LoadReference() { // from class: com.yandex.mobile.ads.impl.pr2
            @Override // com.yandex.div.core.images.LoadReference
            public final void cancel() {
                C22281pz.m139921a(this.f156856a, objectRef);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m139921a(C22281pz this$0, final Ref.ObjectRef imageContainer) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(imageContainer, "$imageContainer");
        this$0.f157022b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.qr2
            @Override // java.lang.Runnable
            public final void run() {
                C22281pz.m139925b(imageContainer);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m139922a(Ref.ObjectRef imageContainer) {
        Intrinsics.m151744j(imageContainer, "$imageContainer");
        ff0.C21603c c21603c = (ff0.C21603c) imageContainer.f175969b;
        if (c21603c != null) {
            c21603c.m136167a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m139923a(Ref.ObjectRef imageContainer, C22281pz this$0, String imageUrl, ImageView imageView) {
        Intrinsics.m151744j(imageContainer, "$imageContainer");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(imageUrl, "$imageUrl");
        Intrinsics.m151744j(imageView, "$imageView");
        imageContainer.f175969b = this$0.f157021a.m136155a(imageUrl, new a(imageView), 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m139924a(Ref.ObjectRef imageContainer, C22281pz this$0, String imageUrl, DivImageDownloadCallback callback) {
        Intrinsics.m151744j(imageContainer, "$imageContainer");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(imageUrl, "$imageUrl");
        Intrinsics.m151744j(callback, "$callback");
        imageContainer.f175969b = this$0.f157021a.m136155a(imageUrl, new b(imageUrl, callback), 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m139925b(Ref.ObjectRef imageContainer) {
        Intrinsics.m151744j(imageContainer, "$imageContainer");
        ff0.C21603c c21603c = (ff0.C21603c) imageContainer.f175969b;
        if (c21603c != null) {
            c21603c.m136167a();
        }
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public /* bridge */ /* synthetic */ Boolean hasSvgSupport() {
        return AbstractC27915a.m167484a(this);
    }

    @NotNull
    public final LoadReference loadImage(@NotNull final String imageUrl, @NotNull final ImageView imageView) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(imageView, "imageView");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.f157022b.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.rr2
            @Override // java.lang.Runnable
            public final void run() {
                C22281pz.m139923a(objectRef, this, imageUrl, imageView);
            }
        });
        return new LoadReference() { // from class: com.yandex.mobile.ads.impl.sr2
            @Override // com.yandex.div.core.images.LoadReference
            public final void cancel() {
                C22281pz.m139922a(objectRef);
            }
        };
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    @NotNull
    public final LoadReference loadImage(@NotNull String imageUrl, @NotNull DivImageDownloadCallback callback) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(callback, "callback");
        return m139920a(imageUrl, callback);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    @NonNull
    @MainThread
    public /* bridge */ /* synthetic */ LoadReference loadImage(@NonNull String str, @NonNull DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return AbstractC27915a.m167485b(this, str, divImageDownloadCallback, i3);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    @NotNull
    public final LoadReference loadImageBytes(@NotNull String imageUrl, @NotNull DivImageDownloadCallback callback) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(callback, "callback");
        return m139920a(imageUrl, callback);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    @NonNull
    @MainThread
    public /* bridge */ /* synthetic */ LoadReference loadImageBytes(@NonNull String str, @NonNull DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return AbstractC27915a.m167486c(this, str, divImageDownloadCallback, i3);
    }
}
