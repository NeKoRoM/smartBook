package kotlin.reflect.jvm.internal.impl.types;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TypeProjectionBase implements TypeProjection {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeProjection)) {
            return false;
        }
        TypeProjection typeProjection = (TypeProjection) obj;
        return mo157263b() == typeProjection.mo157263b() && mo157264c() == typeProjection.mo157264c() && getType().equals(typeProjection.getType());
    }

    public int hashCode() {
        int iHashCode = mo157264c().hashCode();
        if (TypeUtils.m157408w(getType())) {
            return (iHashCode * 31) + 19;
        }
        return (iHashCode * 31) + (mo157263b() ? 17 : getType().hashCode());
    }

    public String toString() {
        if (mo157263b()) {
            return "*";
        }
        if (mo157264c() == Variance.INVARIANT) {
            return getType().toString();
        }
        return mo157264c() + " " + getType();
    }
}
