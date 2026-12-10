package androidx.core.util;

/* JADX INFO: loaded from: classes6.dex */
public class Pair<F, S> {

    /* JADX INFO: renamed from: a */
    public final Object f35869a;

    /* JADX INFO: renamed from: b */
    public final Object f35870b;

    public Pair(Object obj, Object obj2) {
        this.f35869a = obj;
        this.f35870b = obj2;
    }

    /* JADX INFO: renamed from: a */
    public static Pair m27659a(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return ObjectsCompat.m27654a(pair.f35869a, this.f35869a) && ObjectsCompat.m27654a(pair.f35870b, this.f35870b);
    }

    public int hashCode() {
        Object obj = this.f35869a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f35870b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f35869a + " " + this.f35870b + "}";
    }
}
