package com.mbridge.msdk.p244e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.common.GoogleApiAvailability;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16491ah;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.e.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C16300c {

    /* JADX INFO: renamed from: a */
    public static String f122653a = "";

    /* JADX INFO: renamed from: b */
    private static boolean f122654b;

    /* JADX INFO: renamed from: a */
    public static void m111874a() {
        if (C16491ah.m112977a().m112988a("cronet_env_check", false)) {
            try {
                GoogleApiAvailability.getInstance().getApkVersion(C16315c.m112030m().m111984c());
                GoogleApiAvailability.getInstance().verifyGooglePlayServicesIsAvailable(C16315c.m112030m().m111984c(), 11925000);
                try {
                    String strM111875b = m111875b();
                    boolean zIsEmpty = TextUtils.isEmpty(strM111875b);
                    f122654b = !zIsEmpty;
                    if (zIsEmpty) {
                        return;
                    }
                    f122653a = strM111875b;
                } catch (Throwable th) {
                    C16489af.m112967b("CronetEnvCheckUtil", th.getMessage());
                }
            } catch (Throwable th2) {
                C16489af.m112967b("CronetEnvCheckUtil", th2.getMessage());
                f122654b = false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m111875b() {
        ArrayList<Pair> arrayList = new ArrayList();
        arrayList.add(Pair.create(1, "org.chromium.net.impl.JavaCronetProvider"));
        arrayList.add(Pair.create(2, "org.chromium.net.impl.NativeCronetProvider"));
        arrayList.add(Pair.create(3, "com.google.android.gms.net.PlayServicesCronetProvider"));
        arrayList.add(Pair.create(4, "com.google.android.gms.net.GmsCoreCronetProvider"));
        try {
            StringBuilder sb = new StringBuilder();
            ClassLoader classLoader = C16315c.m112030m().m111984c().getClassLoader();
            for (Pair pair : arrayList) {
                try {
                    if (!TextUtils.isEmpty(classLoader.loadClass((String) pair.second).getConstructor(Context.class).newInstance(C16315c.m112030m().m111984c()).getClass().getName())) {
                        if (sb.length() > 0) {
                            sb.append(StringUtils.COMMA);
                        }
                        sb.append(pair.first);
                    }
                } catch (Throwable th) {
                    C16489af.m112967b("CronetEnvCheckUtil", th.getMessage());
                }
            }
            return sb.toString();
        } catch (Throwable th2) {
            C16489af.m112967b("CronetEnvCheckUtil", th2.getMessage());
            return "";
        }
    }
}
