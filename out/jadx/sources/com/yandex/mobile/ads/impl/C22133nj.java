package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nj */
/* JADX INFO: loaded from: classes13.dex */
public final class C22133nj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ExecutorService f155927a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nj$a */
    /* JADX INFO: loaded from: classes8.dex */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final Bitmap f155928b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final b f155929c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final Handler f155930d;

        /* JADX INFO: renamed from: e */
        @NotNull
        private final C22505tj f155931e;

        public a(@NotNull Bitmap originalBitmap, @NotNull ui1 listener, @NotNull Handler handler, @NotNull C22505tj blurredBitmapProvider) {
            Intrinsics.m151744j(originalBitmap, "originalBitmap");
            Intrinsics.m151744j(listener, "listener");
            Intrinsics.m151744j(handler, "handler");
            Intrinsics.m151744j(blurredBitmapProvider, "blurredBitmapProvider");
            this.f155928b = originalBitmap;
            this.f155929c = listener;
            this.f155930d = handler;
            this.f155931e = blurredBitmapProvider;
        }

        /* JADX INFO: renamed from: a */
        private final void m139159a(final Bitmap bitmap) {
            this.f155930d.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ko2
                @Override // java.lang.Runnable
                public final void run() {
                    C22133nj.a.m139160a(this.f154736b, bitmap);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m139160a(a this$0, Bitmap blurredBitmap) {
            Intrinsics.m151744j(this$0, "this$0");
            Intrinsics.m151744j(blurredBitmap, "$blurredBitmap");
            this$0.f155929c.mo139162a(blurredBitmap);
        }

        @Override // java.lang.Runnable
        public final void run() {
            C22505tj c22505tj = this.f155931e;
            Bitmap bitmap = this.f155928b;
            c22505tj.getClass();
            m139159a(C22505tj.m141107a(bitmap));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nj$b */
    /* JADX INFO: loaded from: classes9.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo139162a(@NotNull Bitmap bitmap);
    }

    public C22133nj() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.m151743i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.f155927a = executorServiceNewSingleThreadExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final void m139158a(@NotNull Bitmap bitmap, @NotNull ui1 listener) {
        Intrinsics.m151744j(bitmap, "bitmap");
        Intrinsics.m151744j(listener, "listener");
        this.f155927a.execute(new a(bitmap, listener, new Handler(Looper.getMainLooper()), new C22505tj()));
    }
}
