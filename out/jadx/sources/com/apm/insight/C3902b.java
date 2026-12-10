package com.apm.insight;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.p034l.C3976k;
import com.json.C14107tj;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.apm.insight.b */
/* JADX INFO: loaded from: classes6.dex */
public class C3902b implements ICrashCallback, IOOMCallback {

    /* JADX INFO: renamed from: a */
    private IOOMCallback f51878a;

    /* JADX INFO: renamed from: b */
    private ICrashCallback f51879b;

    /* JADX INFO: renamed from: c */
    private String f51880c;

    public C3902b(String str, ICrashCallback iCrashCallback) {
        this.f51880c = str;
        this.f51879b = iCrashCallback;
    }

    public C3902b(String str, IOOMCallback iOOMCallback) {
        this.f51880c = str;
        this.f51878a = iOOMCallback;
    }

    /* JADX INFO: renamed from: a */
    public void m44426a(@NonNull CrashType crashType, @Nullable String str, @Nullable String str2, String str3) {
        C3940h c3940hM44699a;
        if (this.f51879b == null || (c3940hM44699a = C3940h.m44699a(this.f51880c)) == null || !c3940hM44699a.m44713a(str3, str2)) {
            return;
        }
        this.f51879b.onCrash(crashType, str, null);
    }

    /* JADX INFO: renamed from: a */
    public void m44427a(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread, JSONArray jSONArray) {
        if (this.f51879b == null || jSONArray == null) {
            return;
        }
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            if (TextUtils.equals(C3976k.m44978b(jSONArray.optJSONObject(i3), "header", C14107tj.SESSION_HISTORY_KEY_AD_ID), this.f51880c)) {
                this.f51879b.onCrash(crashType, str, thread);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m44428a(@NonNull CrashType crashType, @Nullable Throwable th, @Nullable Thread thread, long j3, JSONArray jSONArray) {
        if (this.f51878a == null || jSONArray == null) {
            return;
        }
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            if (TextUtils.equals(C3976k.m44978b(jSONArray.optJSONObject(i3), "header", C14107tj.SESSION_HISTORY_KEY_AD_ID), this.f51880c)) {
                this.f51878a.onCrash(crashType, th, thread, j3);
            }
        }
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread) {
    }

    @Override // com.apm.insight.IOOMCallback
    public void onCrash(@NonNull CrashType crashType, @Nullable Throwable th, @Nullable Thread thread, long j3) {
    }
}
