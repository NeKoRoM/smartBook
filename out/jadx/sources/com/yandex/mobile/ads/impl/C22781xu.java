package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.yandex.div.core.images.LoadReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xu */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class C22781xu {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ff0 f161054a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<LoadReference> f161055b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xu$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a implements ff0.InterfaceC21604d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ImageView f161056a;

        a(ImageView imageView) {
            this.f161056a = imageView;
        }

        @Override // com.yandex.mobile.ads.impl.ff0.InterfaceC21604d
        /* JADX INFO: renamed from: a */
        public final void mo134407a(@NotNull ff0.C21603c response, boolean z2) {
            Intrinsics.m151744j(response, "response");
            Bitmap bitmapM136168b = response.m136168b();
            if (bitmapM136168b != null) {
                this.f161056a.setImageBitmap(bitmapM136168b);
            }
        }

        @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
        /* JADX INFO: renamed from: a */
        public final void mo133953a(@Nullable sa2 sa2Var) {
        }
    }

    public C22781xu(@NotNull ps1 imageLoader, @NotNull List loadReferencesStorage) {
        Intrinsics.m151744j(imageLoader, "imageLoader");
        Intrinsics.m151744j(loadReferencesStorage, "loadReferencesStorage");
        this.f161054a = imageLoader;
        this.f161055b = loadReferencesStorage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m142829a(ff0.C21603c imageContainer) {
        Intrinsics.m151744j(imageContainer, "$imageContainer");
        imageContainer.m136167a();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final LoadReference m142831a(@NotNull String imageUrl, @NotNull ImageView imageView) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(imageView, "imageView");
        final ff0.C21603c c21603cM136155a = this.f161054a.m136155a(imageUrl, new a(imageView), 0, 0);
        Intrinsics.m151743i(c21603cM136155a, "get(...)");
        LoadReference loadReference = new LoadReference() { // from class: com.yandex.mobile.ads.impl.zw2
            @Override // com.yandex.div.core.images.LoadReference
            public final void cancel() {
                C22781xu.m142829a(c21603cM136155a);
            }
        };
        this.f161055b.add(loadReference);
        return loadReference;
    }

    /* JADX INFO: renamed from: a */
    public final void m142832a() {
        Iterator<T> it = this.f161055b.iterator();
        while (it.hasNext()) {
            ((LoadReference) it.next()).cancel();
        }
        this.f161055b.clear();
    }
}
