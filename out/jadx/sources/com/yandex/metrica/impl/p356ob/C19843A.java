package com.yandex.metrica.impl.p356ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.A */
/* JADX INFO: loaded from: classes10.dex */
public class C19843A {

    /* JADX INFO: renamed from: a */
    private C20016Gm f144779a;

    /* JADX INFO: renamed from: b */
    private long f144780b;

    /* JADX INFO: renamed from: c */
    private boolean f144781c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20142Ln f144782d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.A$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f144783a;

        /* JADX INFO: renamed from: b */
        public final long f144784b;

        public a(String str, long j3) {
            this.f144783a = str;
            this.f144784b = j3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f144784b != aVar.f144784b) {
                return false;
            }
            String str = this.f144783a;
            String str2 = aVar.f144783a;
            if (str != null) {
                if (str.equals(str2)) {
                    return true;
                }
            } else if (str2 == null) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            String str = this.f144783a;
            int iHashCode = str != null ? str.hashCode() : 0;
            long j3 = this.f144784b;
            return (iHashCode * 31) + ((int) (j3 ^ (j3 >>> 32)));
        }
    }

    public C19843A(String str, long j3, @NonNull C20066Im c20066Im) {
        this(str, j3, new C20142Ln(c20066Im, "[App Environment]"));
    }

    @VisibleForTesting
    C19843A(String str, long j3, @NonNull C20142Ln c20142Ln) {
        this.f144780b = j3;
        try {
            this.f144779a = new C20016Gm(str);
        } catch (Throwable unused) {
            this.f144779a = new C20016Gm();
        }
        this.f144782d = c20142Ln;
    }

    /* JADX INFO: renamed from: a */
    public synchronized a m130012a() {
        try {
            if (this.f144781c) {
                this.f144780b++;
                this.f144781c = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return new a(C21166ym.m133504g(this.f144779a), this.f144780b);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m130013a(@NonNull Pair<String, String> pair) {
        if (this.f144782d.m130732b(this.f144779a, (String) pair.first, (String) pair.second)) {
            this.f144781c = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m130014b() {
        this.f144779a = new C20016Gm();
    }

    public synchronized String toString() {
        return "Map size " + this.f144779a.size() + ". Is changed " + this.f144781c + ". Current revision " + this.f144780b;
    }
}
