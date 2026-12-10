package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Zd */
/* JADX INFO: loaded from: classes4.dex */
public final class C20481Zd {

    /* JADX INFO: renamed from: a */
    private boolean f146911a = true;

    /* JADX INFO: renamed from: b */
    private final Context f146912b;

    /* JADX INFO: renamed from: c */
    private final C20456Yd f146913c;

    /* JADX INFO: renamed from: d */
    private final C20431Xd f146914d;

    @VisibleForTesting
    public C20481Zd(@NotNull Context context, @NotNull C20456Yd c20456Yd, @NotNull C20431Xd c20431Xd) {
        this.f146912b = context;
        this.f146913c = c20456Yd;
        this.f146914d = c20431Xd;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final HttpsURLConnection m131714a(@NotNull String str) throws IOException {
        this.f146913c.getClass();
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection());
        if (!(uRLConnection instanceof HttpsURLConnection)) {
            uRLConnection = null;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnection;
        if (httpsURLConnection == null) {
            return null;
        }
        if (this.f146911a) {
            this.f146914d.getClass();
        }
        return httpsURLConnection;
    }

    /* JADX INFO: renamed from: a */
    public void m131715a(@NotNull C20262Qi c20262Qi) {
        Boolean bool = c20262Qi.m131054f().f148690y;
        this.f146911a = bool != null ? bool.booleanValue() : true;
    }
}
