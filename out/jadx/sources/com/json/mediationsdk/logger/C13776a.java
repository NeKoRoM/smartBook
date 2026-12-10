package com.json.mediationsdk.logger;

import android.os.Looper;
import android.util.Log;
import com.json.C14170v8;
import com.json.environment.ContextProvider;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.logger.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13776a extends IronSourceLogger {

    /* JADX INFO: renamed from: c */
    public static final String f101769c = "console";

    /* JADX INFO: renamed from: d */
    public static final String f101770d = "ironSourceSDK: ";

    private C13776a() {
        super("console");
    }

    public C13776a(int i3) {
        super("console", i3);
    }

    @Override // com.json.mediationsdk.logger.IronSourceLogger
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i3) {
        StringBuilder sb = new StringBuilder();
        sb.append("UIThread: ");
        sb.append(Looper.getMainLooper() == Looper.myLooper());
        sb.append(" ");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Activity: ");
        sb2.append(ContextProvider.getInstance().getCurrentActiveActivity() != null ? Integer.valueOf(ContextProvider.getInstance().getCurrentActiveActivity().hashCode()) : Boolean.FALSE);
        sb2.append(" ");
        String string2 = sb2.toString();
        if (i3 == 0) {
            Log.v(f101770d + ironSourceTag, string + string2 + str);
            return;
        }
        if (i3 == 1) {
            Log.i(f101770d + ironSourceTag, str);
            return;
        }
        if (i3 == 2) {
            Log.w(f101770d + ironSourceTag, str);
            return;
        }
        if (i3 != 3) {
            return;
        }
        Log.e(f101770d + ironSourceTag, str);
    }

    @Override // com.json.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        log(ironSourceTag, str + ":stacktrace[" + Log.getStackTraceString(th) + C14170v8.i.f104248e, 3);
    }
}
