package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class bf0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ff0 f150371a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final o71.InterfaceC22168c f150372b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bf0$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C21338a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final ff0 f150373a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final Set<mf0> f150374b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final vf0 f150375c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final Handler f150376d;

        /* JADX INFO: renamed from: e */
        @NotNull
        private final AtomicInteger f150377e;

        /* JADX INFO: renamed from: f */
        @NotNull
        private final jv0 f150378f;

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bf0$a$a */
        /* JADX INFO: loaded from: classes5.dex */
        public static final class a implements ff0.InterfaceC21604d {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Map<String, Bitmap> f150380b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ mf0 f150381c;

            a(Map<String, Bitmap> map, mf0 mf0Var) {
                this.f150380b = map;
                this.f150381c = mf0Var;
            }

            @Override // com.yandex.mobile.ads.impl.ff0.InterfaceC21604d
            /* JADX INFO: renamed from: a */
            public final void mo134407a(@NotNull ff0.C21603c response, boolean z2) {
                Intrinsics.m151744j(response, "response");
                String strM138870e = this.f150381c.m138870e();
                Bitmap bitmapM136168b = response.m136168b();
                if (bitmapM136168b != null) {
                    if (strM138870e != null) {
                        this.f150380b.put(strM138870e, bitmapM136168b);
                    }
                    C21338a.m134403a(C21338a.this, this.f150380b);
                }
            }

            @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
            /* JADX INFO: renamed from: a */
            public final void mo133953a(@NotNull sa2 error) {
                Intrinsics.m151744j(error, "error");
                dl0.m135495a(error);
                C21338a.m134403a(C21338a.this, this.f150380b);
            }
        }

        public C21338a(@NotNull ff0 imageLoader, @NotNull Set<mf0> imageValues, @NotNull vf0 imagesFetchListener, @NotNull Handler handler, @NotNull AtomicInteger imageCounter, @NotNull jv0 memoryUtils) {
            Intrinsics.m151744j(imageLoader, "imageLoader");
            Intrinsics.m151744j(imageValues, "imageValues");
            Intrinsics.m151744j(imagesFetchListener, "imagesFetchListener");
            Intrinsics.m151744j(handler, "handler");
            Intrinsics.m151744j(imageCounter, "imageCounter");
            Intrinsics.m151744j(memoryUtils, "memoryUtils");
            this.f150373a = imageLoader;
            this.f150374b = imageValues;
            this.f150375c = imagesFetchListener;
            this.f150376d = handler;
            this.f150377e = imageCounter;
            this.f150378f = memoryUtils;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m134402a(C21338a this$0, String fetchUrl, int i3, int i4, Map loadedImages, mf0 imageValue) {
            Intrinsics.m151744j(this$0, "this$0");
            Intrinsics.m151744j(fetchUrl, "$fetchUrl");
            Intrinsics.m151744j(loadedImages, "$loadedImages");
            Intrinsics.m151744j(imageValue, "$imageValue");
            this$0.f150373a.m136155a(fetchUrl, this$0.new a(loadedImages, imageValue), i3, i4);
        }

        /* JADX INFO: renamed from: a */
        public static final void m134403a(C21338a c21338a, Map map) {
            if (c21338a.f150377e.decrementAndGet() == 0) {
                c21338a.f150375c.mo136528a(map);
            }
        }

        /* JADX INFO: renamed from: a */
        private final boolean m134404a(mf0 mf0Var) {
            int iM138866a = mf0Var.m138866a();
            int iM138871f = mf0Var.m138871f();
            this.f150378f.getClass();
            if (jv0.m137861a() >= (iM138866a * iM138871f * 4) + 1048576.0f) {
                return true;
            }
            dl0.m135499d(new Object[0]);
            return false;
        }

        /* JADX INFO: renamed from: a */
        public final void m134406a() {
            final HashMap map = new HashMap();
            for (final mf0 mf0Var : this.f150374b) {
                final String strM138870e = mf0Var.m138870e();
                final int iM138866a = mf0Var.m138866a();
                final int iM138871f = mf0Var.m138871f();
                dl0.m135500e(strM138870e);
                if (m134404a(mf0Var)) {
                    this.f150376d.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.bi2
                        @Override // java.lang.Runnable
                        public final void run() {
                            bf0.C21338a.m134402a(this.f150440b, strM138870e, iM138871f, iM138866a, map, mf0Var);
                        }
                    });
                } else if (this.f150377e.decrementAndGet() == 0) {
                    this.f150375c.mo136528a(map);
                }
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ bf0(Context context) {
        o71 o71VarM139376a = o71.f156193c.m139376a(context);
        this(context, o71VarM139376a, o71VarM139376a.m139374b(), o71VarM139376a.m139375c());
    }

    @JvmOverloads
    public bf0(@NotNull Context context, @NotNull o71 networkingImage, @NotNull ff0 imageLoader, @NotNull o71.InterfaceC22168c urlBitmapCache) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(networkingImage, "networkingImage");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        Intrinsics.m151744j(urlBitmapCache, "urlBitmapCache");
        this.f150371a = imageLoader;
        this.f150372b = urlBitmapCache;
    }

    /* JADX INFO: renamed from: a */
    public final void m134400a(@NotNull LinkedHashMap images) {
        Intrinsics.m151744j(images, "images");
        for (Map.Entry entry : images.entrySet()) {
            this.f150372b.mo136070a((String) entry.getKey(), (Bitmap) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134401a(@NotNull Set<mf0> imageValuesToLoad, @NotNull vf0 imagesFetchListener) {
        Intrinsics.m151744j(imageValuesToLoad, "imageValuesToLoad");
        Intrinsics.m151744j(imagesFetchListener, "imagesFetchListener");
        if (imageValuesToLoad.isEmpty()) {
            imagesFetchListener.mo136528a(MapsKt.m151206k());
        } else {
            new C21338a(this.f150371a, imageValuesToLoad, imagesFetchListener, new Handler(Looper.getMainLooper()), new AtomicInteger(imageValuesToLoad.size()), new jv0()).m134406a();
        }
    }
}
