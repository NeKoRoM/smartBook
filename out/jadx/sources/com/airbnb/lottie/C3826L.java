package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;
import com.airbnb.lottie.network.DefaultLottieNetworkFetcher;
import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import com.airbnb.lottie.network.LottieNetworkFetcher;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;
import java.io.File;

/* JADX INFO: renamed from: com.airbnb.lottie.L */
/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class C3826L {

    /* JADX INFO: renamed from: a */
    public static boolean f50868a;

    /* JADX INFO: renamed from: b */
    private static boolean f50869b;

    /* JADX INFO: renamed from: c */
    private static String[] f50870c;

    /* JADX INFO: renamed from: d */
    private static long[] f50871d;

    /* JADX INFO: renamed from: e */
    private static int f50872e;

    /* JADX INFO: renamed from: f */
    private static int f50873f;

    /* JADX INFO: renamed from: g */
    private static LottieNetworkFetcher f50874g;

    /* JADX INFO: renamed from: h */
    private static LottieNetworkCacheProvider f50875h;

    /* JADX INFO: renamed from: i */
    private static volatile NetworkFetcher f50876i;

    /* JADX INFO: renamed from: j */
    private static volatile NetworkCache f50877j;

    /* JADX INFO: renamed from: a */
    public static void m43569a(String str) {
        if (f50869b) {
            int i3 = f50872e;
            if (i3 == 20) {
                f50873f++;
                return;
            }
            f50870c[i3] = str;
            f50871d[i3] = System.nanoTime();
            TraceCompat.m27476a(str);
            f50872e++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static float m43570b(String str) {
        int i3 = f50873f;
        if (i3 > 0) {
            f50873f = i3 - 1;
            return 0.0f;
        }
        if (!f50869b) {
            return 0.0f;
        }
        int i4 = f50872e - 1;
        f50872e = i4;
        if (i4 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f50870c[i4])) {
            TraceCompat.m27477b();
            return (System.nanoTime() - f50871d[f50872e]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f50870c[f50872e] + ".");
    }

    /* JADX INFO: renamed from: c */
    public static NetworkCache m43571c(Context context) {
        final Context applicationContext = context.getApplicationContext();
        NetworkCache networkCache = f50877j;
        if (networkCache == null) {
            synchronized (NetworkCache.class) {
                try {
                    networkCache = f50877j;
                    if (networkCache == null) {
                        LottieNetworkCacheProvider lottieNetworkCacheProvider = f50875h;
                        if (lottieNetworkCacheProvider == null) {
                            lottieNetworkCacheProvider = new LottieNetworkCacheProvider() { // from class: com.airbnb.lottie.L.1
                                @Override // com.airbnb.lottie.network.LottieNetworkCacheProvider
                                /* JADX INFO: renamed from: a */
                                public File mo43573a() {
                                    return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                                }
                            };
                        }
                        networkCache = new NetworkCache(lottieNetworkCacheProvider);
                        f50877j = networkCache;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return networkCache;
    }

    /* JADX INFO: renamed from: d */
    public static NetworkFetcher m43572d(Context context) {
        NetworkFetcher networkFetcher = f50876i;
        if (networkFetcher == null) {
            synchronized (NetworkFetcher.class) {
                try {
                    networkFetcher = f50876i;
                    if (networkFetcher == null) {
                        NetworkCache networkCacheM43571c = m43571c(context);
                        LottieNetworkFetcher defaultLottieNetworkFetcher = f50874g;
                        if (defaultLottieNetworkFetcher == null) {
                            defaultLottieNetworkFetcher = new DefaultLottieNetworkFetcher();
                        }
                        networkFetcher = new NetworkFetcher(networkCacheM43571c, defaultLottieNetworkFetcher);
                        f50876i = networkFetcher;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return networkFetcher;
    }
}
