package com.airbnb.lottie.model;

import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public class MutablePair<T> {

    /* JADX INFO: renamed from: a */
    Object f51392a;

    /* JADX INFO: renamed from: b */
    Object f51393b;

    /* JADX INFO: renamed from: a */
    private static boolean m43941a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* JADX INFO: renamed from: b */
    public void m43942b(Object obj, Object obj2) {
        this.f51392a = obj;
        this.f51393b = obj2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return m43941a(pair.f35869a, this.f51392a) && m43941a(pair.f35870b, this.f51393b);
    }

    public int hashCode() {
        Object obj = this.f51392a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f51393b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f51392a + " " + this.f51393b + "}";
    }
}
