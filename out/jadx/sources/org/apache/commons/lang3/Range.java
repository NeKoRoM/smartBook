package org.apache.commons.lang3;

import com.json.C14170v8;
import com.unity3d.mediation.LevelPlayAdError;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class Range<T> implements Serializable {

    /* JADX INFO: renamed from: b */
    private final Comparator f185373b;

    /* JADX INFO: renamed from: c */
    private transient int f185374c;

    /* JADX INFO: renamed from: d */
    private final Object f185375d;

    /* JADX INFO: renamed from: f */
    private final Object f185376f;

    /* JADX INFO: renamed from: g */
    private transient String f185377g;

    /* JADX INFO: loaded from: classes5.dex */
    private enum ComparableComparator implements Comparator {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    private Range(Object obj, Object obj2, Comparator comparator) {
        if (obj == null || obj2 == null) {
            throw new IllegalArgumentException("Elements in a range must not be null: element1=" + obj + ", element2=" + obj2);
        }
        if (comparator == null) {
            this.f185373b = ComparableComparator.INSTANCE;
        } else {
            this.f185373b = comparator;
        }
        if (this.f185373b.compare(obj, obj2) < 1) {
            this.f185376f = obj;
            this.f185375d = obj2;
        } else {
            this.f185376f = obj2;
            this.f185375d = obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Range m163083a(Comparable comparable, Comparable comparable2) {
        return m163084b(comparable, comparable2, null);
    }

    /* JADX INFO: renamed from: b */
    public static Range m163084b(Object obj, Object obj2, Comparator comparator) {
        return new Range(obj, obj2, comparator);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != Range.class) {
            return false;
        }
        Range range = (Range) obj;
        return this.f185376f.equals(range.f185376f) && this.f185375d.equals(range.f185375d);
    }

    public int hashCode() {
        int i3 = this.f185374c;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = this.f185375d.hashCode() + ((((LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW + Range.class.hashCode()) * 37) + this.f185376f.hashCode()) * 37);
        this.f185374c = iHashCode;
        return iHashCode;
    }

    public String toString() {
        if (this.f185377g == null) {
            this.f185377g = C14170v8.i.f104246d + this.f185376f + ".." + this.f185375d + C14170v8.i.f104248e;
        }
        return this.f185377g;
    }
}
