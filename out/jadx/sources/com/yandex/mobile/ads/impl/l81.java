package com.yandex.mobile.ads.impl;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l81 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final ConcurrentHashMap<m81, k81> f155016a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final a02 f155017b = new a02();

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f155018c = 0;

    @NotNull
    /* JADX INFO: renamed from: a */
    public static k81 m138496a(int i3, int i4, @Nullable SSLSocketFactory sSLSocketFactory) throws NoSuchAlgorithmException, KeyStoreException {
        f155017b.getClass();
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        SSLSocketFactory sSLSocketFactory2 = null;
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        Intrinsics.m151741g(trustManagers);
        ArrayList arrayList = new ArrayList();
        for (TrustManager trustManager : trustManagers) {
            if (trustManager instanceof X509TrustManager) {
                arrayList.add(trustManager);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) CollectionsKt.m151152w0(arrayList);
        if (sSLSocketFactory != null && x509TrustManager != null) {
            sSLSocketFactory2 = sSLSocketFactory;
        }
        m81 m81Var = new m81(i3, i4, sSLSocketFactory2);
        ConcurrentHashMap<m81, k81> concurrentHashMap = f155016a;
        if (!concurrentHashMap.containsKey(m81Var)) {
            k81.C21913a c21913a = new k81.C21913a();
            long j3 = i3;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            k81.C21913a c21913aM138074a = c21913a.m138075a(j3, timeUnit).m138078b(i4, timeUnit).m138074a();
            if (sSLSocketFactory != null && x509TrustManager != null) {
                c21913aM138074a = c21913aM138074a.m138076a(sSLSocketFactory, x509TrustManager);
            }
            concurrentHashMap.put(m81Var, new k81(c21913aM138074a));
        }
        k81 k81Var = concurrentHashMap.get(m81Var);
        if (k81Var != null) {
            return k81Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
