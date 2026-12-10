package com.yandex.mobile.ads.impl;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class lv1 extends C21462dc {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f155240h = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lv1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C22024a {
        private C22024a() {
        }

        public /* synthetic */ C22024a(int i3) {
            this();
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public static lv1 m138662a(@NotNull String packageName) {
            Intrinsics.m151744j(packageName, "packageName");
            try {
                Class<?> cls = Class.forName(packageName + ".OpenSSLSocketImpl");
                Intrinsics.m151742h(cls, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
                Class<?> cls2 = Class.forName(packageName + ".OpenSSLSocketFactoryImpl");
                Intrinsics.m151742h(cls2, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                Class<?> cls3 = Class.forName(packageName + ".SSLParametersImpl");
                Intrinsics.m151741g(cls3);
                return new lv1(cls, cls2, cls3);
            } catch (Exception e3) {
                int i3 = qb1.f157239c;
                qb1.C22308a.m140023a().getClass();
                qb1.m140020a(5, "unable to load android socket classes", e3);
                return null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv1(@NotNull Class<? super SSLSocket> sslSocketClass, @NotNull Class<? super SSLSocketFactory> sslSocketFactoryClass, @NotNull Class<?> paramClass) {
        super(sslSocketClass);
        Intrinsics.m151744j(sslSocketClass, "sslSocketClass");
        Intrinsics.m151744j(sslSocketFactoryClass, "sslSocketFactoryClass");
        Intrinsics.m151744j(paramClass, "paramClass");
    }
}
