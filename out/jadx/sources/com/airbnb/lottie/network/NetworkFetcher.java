package com.airbnb.lottie.network;

import android.util.Pair;
import androidx.annotation.RestrictTo;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.utils.Logger;
import com.json.C13832nb;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class NetworkFetcher {

    /* JADX INFO: renamed from: a */
    private final NetworkCache f51658a;

    /* JADX INFO: renamed from: b */
    private final LottieNetworkFetcher f51659b;

    public NetworkFetcher(NetworkCache networkCache, LottieNetworkFetcher lottieNetworkFetcher) {
        this.f51658a = networkCache;
        this.f51659b = lottieNetworkFetcher;
    }

    /* JADX INFO: renamed from: a */
    private LottieComposition m44145a(String str, String str2) {
        Pair pairM44142a;
        if (str2 == null || (pairM44142a = this.f51658a.m44142a(str)) == null) {
            return null;
        }
        FileExtension fileExtension = (FileExtension) pairM44142a.first;
        InputStream inputStream = (InputStream) pairM44142a.second;
        LottieResult lottieResultM43658y = fileExtension == FileExtension.ZIP ? LottieCompositionFactory.m43658y(new ZipInputStream(inputStream), str) : LottieCompositionFactory.m43648o(inputStream, str);
        if (lottieResultM43658y.m43773b() != null) {
            return (LottieComposition) lottieResultM43658y.m43773b();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private LottieResult m44146b(String str, String str2) {
        Logger.m44307a("Fetching " + str);
        Closeable closeable = null;
        try {
            try {
                LottieFetchResult lottieFetchResultMo44137a = this.f51659b.mo44137a(str);
                if (!lottieFetchResultMo44137a.isSuccessful()) {
                    LottieResult lottieResult = new LottieResult((Throwable) new IllegalArgumentException(lottieFetchResultMo44137a.mo44134A()));
                    try {
                        lottieFetchResultMo44137a.close();
                    } catch (IOException e3) {
                        Logger.m44310d("LottieFetchResult close failed ", e3);
                    }
                    return lottieResult;
                }
                LottieResult lottieResultM44147d = m44147d(str, lottieFetchResultMo44137a.mo44136g1(), lottieFetchResultMo44137a.mo44135d1(), str2);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(lottieResultM44147d.m43773b() != null);
                Logger.m44307a(sb.toString());
                try {
                    lottieFetchResultMo44137a.close();
                } catch (IOException e4) {
                    Logger.m44310d("LottieFetchResult close failed ", e4);
                }
                return lottieResultM44147d;
            } catch (Exception e5) {
                LottieResult lottieResult2 = new LottieResult((Throwable) e5);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException e6) {
                        Logger.m44310d("LottieFetchResult close failed ", e6);
                    }
                }
                return lottieResult2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException e7) {
                    Logger.m44310d("LottieFetchResult close failed ", e7);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private LottieResult m44147d(String str, InputStream inputStream, String str2, String str3) {
        FileExtension fileExtension;
        LottieResult lottieResultM44149f;
        if (str2 == null) {
            str2 = C13832nb.f102270L;
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            Logger.m44307a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            lottieResultM44149f = m44149f(str, inputStream, str3);
        } else {
            Logger.m44307a("Received json response.");
            fileExtension = FileExtension.JSON;
            lottieResultM44149f = m44148e(str, inputStream, str3);
        }
        if (str3 != null && lottieResultM44149f.m43773b() != null) {
            this.f51658a.m44143e(str, fileExtension);
        }
        return lottieResultM44149f;
    }

    /* JADX INFO: renamed from: e */
    private LottieResult m44148e(String str, InputStream inputStream, String str2) {
        return str2 == null ? LottieCompositionFactory.m43648o(inputStream, null) : LottieCompositionFactory.m43648o(new FileInputStream(this.f51658a.m44144f(str, inputStream, FileExtension.JSON).getAbsolutePath()), str);
    }

    /* JADX INFO: renamed from: f */
    private LottieResult m44149f(String str, InputStream inputStream, String str2) {
        return str2 == null ? LottieCompositionFactory.m43658y(new ZipInputStream(inputStream), null) : LottieCompositionFactory.m43658y(new ZipInputStream(new FileInputStream(this.f51658a.m44144f(str, inputStream, FileExtension.ZIP))), str);
    }

    /* JADX INFO: renamed from: c */
    public LottieResult m44150c(String str, String str2) {
        LottieComposition lottieCompositionM44145a = m44145a(str, str2);
        if (lottieCompositionM44145a != null) {
            return new LottieResult(lottieCompositionM44145a);
        }
        Logger.m44307a("Animation for " + str + " not found in cache. Fetching from network.");
        return m44146b(str, str2);
    }
}
