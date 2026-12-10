package com.apm.insight.p021a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.runtime.C4026p;

/* JADX INFO: renamed from: com.apm.insight.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C3899a implements ICrashCallback {

    /* JADX INFO: renamed from: d */
    private static volatile C3899a f51872d;

    /* JADX INFO: renamed from: a */
    private volatile String f51873a;

    /* JADX INFO: renamed from: b */
    private volatile InterfaceC3900b f51874b;

    /* JADX INFO: renamed from: c */
    private volatile InterfaceC3901c f51875c;

    /* JADX INFO: renamed from: e */
    private volatile boolean f51876e = false;

    private C3899a() {
    }

    /* JADX INFO: renamed from: a */
    public static C3899a m44421a() {
        if (f51872d == null) {
            synchronized (C3899a.class) {
                try {
                    if (f51872d == null) {
                        f51872d = new C3899a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f51872d;
    }

    /* JADX INFO: renamed from: a */
    public void m44422a(CrashType crashType, long j3, String str) {
    }

    /* JADX INFO: renamed from: a */
    public void m44423a(String str) {
    }

    /* JADX INFO: renamed from: a */
    public void m44424a(String str, InterfaceC3900b interfaceC3900b, InterfaceC3901c interfaceC3901c) {
        this.f51873a = str;
        this.f51874b = interfaceC3900b;
        this.f51875c = interfaceC3901c;
        if (this.f51876e) {
            return;
        }
        this.f51876e = true;
        C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.a.a.1
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m44425b() {
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }
}
