package com.bytedance.adsdk.p085Sg.p088tN;

import android.util.Pair;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DSW<T> {

    /* JADX INFO: renamed from: Sg */
    T f63175Sg;
    T YFl;

    /* JADX INFO: renamed from: Sg */
    private static boolean m56279Sg(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public void YFl(T t2, T t3) {
        this.YFl = t2;
        this.f63175Sg = t3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return m56279Sg(pair.first, this.YFl) && m56279Sg(pair.second, this.f63175Sg);
    }

    public int hashCode() {
        T t2 = this.YFl;
        int iHashCode = t2 == null ? 0 : t2.hashCode();
        T t3 = this.f63175Sg;
        return iHashCode ^ (t3 != null ? t3.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.YFl + " " + this.f63175Sg + "}";
    }
}
