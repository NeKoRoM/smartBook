package io.appmetrica.analytics.impl;

import android.util.Pair;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.b0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C23984b0 {

    /* JADX INFO: renamed from: a */
    public C24393qc f164376a;

    /* JADX INFO: renamed from: b */
    public long f164377b;

    /* JADX INFO: renamed from: c */
    public boolean f164378c;

    /* JADX INFO: renamed from: d */
    public final C24453sk f164379d;

    public C23984b0(String str, long j3, C24453sk c24453sk) {
        this.f164377b = j3;
        try {
            this.f164376a = new C24393qc(str);
        } catch (Throwable unused) {
            this.f164376a = new C24393qc();
        }
        this.f164379d = c24453sk;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C23957a0 m144884a() {
        try {
            if (this.f164378c) {
                this.f164377b++;
                this.f164378c = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return new C23957a0(AbstractC23995bb.m144926b(this.f164376a), this.f164377b);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144885a(Pair pair) {
        if (this.f164379d.m145805b(this.f164376a, (String) pair.first, (String) pair.second)) {
            this.f164378c = true;
        }
    }

    public final synchronized String toString() {
        return "Map size " + this.f164376a.size() + ". Is changed " + this.f164378c + ". Current revision " + this.f164377b;
    }
}
