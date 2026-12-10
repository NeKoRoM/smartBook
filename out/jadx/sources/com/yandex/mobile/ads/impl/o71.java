package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.util.LruCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o71 {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C22166a f156193c = new C22166a(0);

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile o71 f156194d;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ps1 f156195a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final f12 f156196b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o71$a */
    /* JADX INFO: loaded from: classes4.dex */
    @SourceDebugExtension
    public static final class C22166a {
        private C22166a() {
        }

        public /* synthetic */ C22166a(int i3) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final o71 m139376a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            o71 o71Var = o71.f156194d;
            if (o71Var == null) {
                synchronized (this) {
                    o71Var = o71.f156194d;
                    if (o71Var == null) {
                        o71Var = new o71(context);
                        o71.f156194d = o71Var;
                    }
                }
            }
            return o71Var;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o71$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C22167b implements ff0.InterfaceC21602b {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final LruCache<String, Bitmap> f156197a;

        public C22167b(@NotNull p71 imageCache) {
            Intrinsics.m151744j(imageCache, "imageCache");
            this.f156197a = imageCache;
        }

        @Override // com.yandex.mobile.ads.impl.ff0.InterfaceC21602b
        @Nullable
        /* JADX INFO: renamed from: a */
        public final Bitmap mo136163a(@NotNull String key) {
            Intrinsics.m151744j(key, "key");
            return this.f156197a.get(key);
        }

        @Override // com.yandex.mobile.ads.impl.ff0.InterfaceC21602b
        /* JADX INFO: renamed from: a */
        public final void mo136164a(@NotNull String key, @NotNull Bitmap bitmap) {
            Intrinsics.m151744j(key, "key");
            Intrinsics.m151744j(bitmap, "bitmap");
            this.f156197a.put(key, bitmap);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o71$c */
    /* JADX INFO: loaded from: classes8.dex */
    public interface InterfaceC22168c {
        /* JADX INFO: renamed from: a */
        void mo136070a(@NotNull String str, @NotNull Bitmap bitmap);
    }

    /* synthetic */ o71(Context context) {
        this(context, new ze0());
    }

    private o71(Context context, ze0 ze0Var) {
        p71 p71VarM139371a = m139371a(context);
        wj1 wj1VarM139373b = m139373b(context);
        C22167b c22167b = new C22167b(p71VarM139371a);
        this.f156196b = new f12(p71VarM139371a, ze0Var);
        this.f156195a = new ps1(wj1VarM139373b, c22167b, ze0Var);
    }

    /* JADX INFO: renamed from: a */
    private static p71 m139371a(Context context) {
        int iH;
        Intrinsics.m151744j(context, "context");
        try {
            int iMaxMemory = (int) (Runtime.getRuntime().maxMemory() / ((long) 1024));
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            iH = RangesKt.m151907h(iMaxMemory / 8, ((int) (((displayMetrics.widthPixels * displayMetrics.heightPixels) * displayMetrics.density) / 1024)) * 3);
        } catch (IllegalArgumentException unused) {
            Object[] args = new Object[0];
            int i3 = dl0.f151601b;
            Intrinsics.m151744j(args, "args");
            iH = 5120;
        }
        return new p71(RangesKt.m151903d(iH, 5120));
    }

    /* JADX INFO: renamed from: b */
    private static wj1 m139373b(Context context) {
        wj1 wj1VarM142794a = xj1.m142794a(context, 4);
        wj1VarM142794a.m142442a();
        return wj1VarM142794a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final ps1 m139374b() {
        return this.f156195a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final f12 m139375c() {
        return this.f156196b;
    }
}
