package io.reactivex.schedulers;

import com.json.C14170v8;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class Timed<T> {

    /* JADX INFO: renamed from: a */
    final Object f175256a;

    /* JADX INFO: renamed from: b */
    final long f175257b;

    /* JADX INFO: renamed from: c */
    final TimeUnit f175258c;

    public Timed(Object obj, long j3, TimeUnit timeUnit) {
        this.f175256a = obj;
        this.f175257b = j3;
        this.f175258c = (TimeUnit) ObjectHelper.m149532d(timeUnit, "unit is null");
    }

    /* JADX INFO: renamed from: a */
    public long m150595a() {
        return this.f175257b;
    }

    /* JADX INFO: renamed from: b */
    public Object m150596b() {
        return this.f175256a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Timed)) {
            return false;
        }
        Timed timed = (Timed) obj;
        return ObjectHelper.m149531c(this.f175256a, timed.f175256a) && this.f175257b == timed.f175257b && ObjectHelper.m149531c(this.f175258c, timed.f175258c);
    }

    public int hashCode() {
        Object obj = this.f175256a;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        long j3 = this.f175257b;
        return (((iHashCode * 31) + ((int) (j3 ^ (j3 >>> 31)))) * 31) + this.f175258c.hashCode();
    }

    public String toString() {
        return "Timed[time=" + this.f175257b + ", unit=" + this.f175258c + ", value=" + this.f175256a + C14170v8.i.f104248e;
    }
}
