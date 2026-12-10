package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.p346my.tracker.MyTrackerConfig;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.z */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18275z<T> {

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.z$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo118924a();

        /* JADX INFO: renamed from: a */
        void mo118931a(OutputStream outputStream);
    }

    /* JADX INFO: renamed from: com.my.tracker.obfuscated.z$b */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class b<T> {

        /* JADX INFO: renamed from: a */
        boolean f130351a;

        /* JADX INFO: renamed from: b */
        T f130352b;

        /* JADX INFO: renamed from: c */
        String f130353c;

        private b() {
        }

        /* JADX INFO: renamed from: c */
        static <T> b<T> m119111c() {
            return new b<>();
        }

        /* JADX INFO: renamed from: a */
        public T m119112a() {
            return this.f130352b;
        }

        /* JADX INFO: renamed from: b */
        public boolean m119113b() {
            return this.f130351a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC18275z<String> m119108a(MyTrackerConfig.OkHttpClientProvider okHttpClientProvider) {
        if (okHttpClientProvider != null) {
            try {
                return new C18212m0(okHttpClientProvider);
            } catch (Throwable th) {
                C18276z0.m119115a("HttpRequest error: error while creating OkHttpPostRequest", th);
            }
        }
        return new C18266x();
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC18275z<String> m119109a(a aVar, MyTrackerConfig.OkHttpClientProvider okHttpClientProvider, boolean z2) {
        if (okHttpClientProvider != null) {
            try {
                return new C18217n0(aVar, okHttpClientProvider, z2);
            } catch (Throwable th) {
                C18276z0.m119115a("HttpRequest error: error while creating OkHttpPostRequest", th);
            }
        }
        return new C18271y(aVar, z2);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m119110a(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: a */
    public abstract b<T> mo118725a(String str);
}
