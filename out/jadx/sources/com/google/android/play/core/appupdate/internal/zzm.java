package com.google.android.play.core.appupdate.internal;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.json.C14170v8;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public final class zzm {

    /* JADX INFO: renamed from: a */
    private final String f85542a;

    public zzm(String str) {
        this.f85542a = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    /* JADX INFO: renamed from: f */
    private static String m78945f(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e3) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e3);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + C14170v8.i.f104248e;
            }
        }
        return str + " : " + str2;
    }

    /* JADX INFO: renamed from: a */
    public final int m78946a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            return Log.d("PlayCore", m78945f(this.f85542a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m78947b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m78945f(this.f85542a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m78948c(Throwable th, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            return Log.e("PlayCore", m78945f(this.f85542a, str, objArr), th);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final int m78949d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            return Log.i("PlayCore", m78945f(this.f85542a, str, objArr));
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public final int m78950e(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            return Log.w("PlayCore", m78945f(this.f85542a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
        }
        return 0;
    }
}
