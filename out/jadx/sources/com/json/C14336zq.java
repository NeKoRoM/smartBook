package com.json;

import android.util.Log;
import com.json.mediationsdk.logger.C13779d;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.server.HttpFunctions;
import com.json.mediationsdk.server.ServerURL;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.zq */
/* JADX INFO: loaded from: classes5.dex */
public class C14336zq {

    /* JADX INFO: renamed from: com.ironsource.zq$a */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f104939a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f104940b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f104941c;

        a(String str, boolean z2, int i3) {
            this.f104939a = str;
            this.f104940b = z2;
            this.f104941c = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14336zq.m99229c(this.f104939a, this.f104940b, this.f104941c);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m99228b(String str, boolean z2, int i3) {
        Thread thread = new Thread(new a(str, z2, i3), "callAsyncRequestURL");
        thread.setUncaughtExceptionHandler(new C13779d());
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m99229c(String str, boolean z2, int i3) {
        try {
            new JSONObject(HttpFunctions.getStringFromURL(ServerURL.getRequestURL(str, z2, i3)));
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.NETWORK, "callRequestURL(reqUrl:" + str + ", hit:" + z2 + ")", 1);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            StringBuilder sb = new StringBuilder("callRequestURL(reqUrl:");
            if (str == null) {
                str = "null";
            }
            sb.append(str);
            sb.append(", hit:");
            sb.append(z2);
            sb.append(")");
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.NETWORK, sb.toString() + ", e:" + Log.getStackTraceString(th), 0);
        }
    }
}
