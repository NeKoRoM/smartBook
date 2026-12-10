package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.im */
/* JADX INFO: loaded from: classes6.dex */
public class C24194im implements InterfaceC24530vj {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23365Ba f165069a;

    /* JADX INFO: renamed from: b */
    public final Object f165070b = new Object();

    /* JADX INFO: renamed from: c */
    public boolean f165071c = false;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23618Lk f165072d;

    public C24194im(@NonNull InterfaceC23365Ba interfaceC23365Ba, @NonNull InterfaceC23618Lk interfaceC23618Lk) {
        this.f165069a = interfaceC23365Ba;
        this.f165072d = interfaceC23618Lk;
    }

    /* JADX INFO: renamed from: a */
    public void mo144389a() {
    }

    /* JADX INFO: renamed from: b */
    public final void m145335b() {
        synchronized (this.f165070b) {
            try {
                if (!this.f165071c) {
                    m145338e();
                    mo144389a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC23365Ba m145336c() {
        return this.f165069a;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: d */
    public final InterfaceC23618Lk m145337d() {
        return this.f165072d;
    }

    /* JADX INFO: renamed from: e */
    public final void m145338e() {
        synchronized (this.f165070b) {
            try {
                if (!this.f165071c) {
                    mo144390f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void mo144390f() {
        this.f165072d.mo144351a();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24530vj
    public final void onCreate() {
        synchronized (this.f165070b) {
            try {
                if (this.f165071c) {
                    this.f165071c = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24530vj
    public final void onDestroy() {
        synchronized (this.f165070b) {
            try {
                if (!this.f165071c) {
                    mo144389a();
                    this.f165071c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
