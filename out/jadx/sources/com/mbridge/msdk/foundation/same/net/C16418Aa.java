package com.mbridge.msdk.foundation.same.net;

import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C16528z;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.Aa */
/* JADX INFO: loaded from: classes5.dex */
public class C16418Aa {
    private static final String C_END = "_mv_end";
    private static final String C_START = "mv_channel_";

    /* JADX INFO: renamed from: a */
    private static String f123195a = "";

    /* JADX INFO: renamed from: a */
    public static String m112559a() {
        return f123195a;
    }

    /* JADX INFO: renamed from: b */
    public static String m112560b() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static void m112561b(String str) {
        String strM113184a;
        Integer numM112562c;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            strM113184a = C16528z.m113184a(str);
        } catch (Throwable th) {
            th.printStackTrace();
            strM113184a = null;
        }
        if (!TextUtils.isEmpty(strM113184a) && strM113184a.startsWith(C_START) && strM113184a.endsWith(C_END) && (numM112562c = m112562c(strM113184a)) != null) {
            f123195a = String.valueOf(numM112562c);
        } else {
            if (MBridgeConstans.DEBUG) {
                m112563g();
                throw new RuntimeException("please don't update this value");
            }
            f123195a = "";
        }
    }

    /* JADX INFO: renamed from: c */
    private static Integer m112562c(String str) {
        Throwable th;
        Integer numValueOf;
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(C_START);
        int iIndexOf2 = str.indexOf(C_END);
        if (iIndexOf == -1 || iIndexOf2 == -1 || iIndexOf2 <= iIndexOf) {
            return null;
        }
        try {
            numValueOf = Integer.valueOf(str.substring(iIndexOf + 11, iIndexOf2));
            try {
                if (numValueOf.intValue() > 0) {
                    return numValueOf;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                return numValueOf;
            }
        } catch (Throwable th3) {
            th = th3;
            numValueOf = null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m112563g() {
        new Handler().postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.same.net.Aa.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Process.killProcess(Process.myPid());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }, 500L);
    }
}
