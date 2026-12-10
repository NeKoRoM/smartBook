package com.google.common.primitives;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes8.dex */
@Immutable
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ImmutableDoubleArray implements Serializable {

    /* JADX INFO: renamed from: f */
    private static final ImmutableDoubleArray f88090f = new ImmutableDoubleArray(new double[0]);

    /* JADX INFO: renamed from: b */
    private final double[] f88091b;

    /* JADX INFO: renamed from: c */
    private final transient int f88092c;

    /* JADX INFO: renamed from: d */
    private final int f88093d;

    /* JADX INFO: loaded from: classes.dex */
    static class AsList extends AbstractList<Double> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        private final ImmutableDoubleArray f88094b;

        private AsList(ImmutableDoubleArray immutableDoubleArray) {
            this.f88094b = immutableDoubleArray;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double get(int i3) {
            return Double.valueOf(this.f88094b.m81680f(i3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.f88094b.equals(((AsList) obj).f88094b);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i3 = this.f88094b.f88092c;
            for (Object obj2 : list) {
                if (obj2 instanceof Double) {
                    int i4 = i3 + 1;
                    if (ImmutableDoubleArray.m81678d(this.f88094b.f88091b[i3], ((Double) obj2).doubleValue())) {
                        i3 = i4;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f88094b.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Double) {
                return this.f88094b.m81681g(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Double) {
                return this.f88094b.m81683j(((Double) obj).doubleValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88094b.m81684k();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            return this.f88094b.m81685m(i3, i4).m81679e();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f88094b.toString();
        }
    }

    @CanIgnoreReturnValue
    public static final class Builder {
    }

    private ImmutableDoubleArray(double[] dArr) {
        this(dArr, 0, dArr.length);
    }

    private ImmutableDoubleArray(double[] dArr, int i3, int i4) {
        this.f88091b = dArr;
        this.f88092c = i3;
        this.f88093d = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static boolean m81678d(double d3, double d4) {
        return Double.doubleToLongBits(d3) == Double.doubleToLongBits(d4);
    }

    /* JADX INFO: renamed from: e */
    public List m81679e() {
        return new AsList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableDoubleArray)) {
            return false;
        }
        ImmutableDoubleArray immutableDoubleArray = (ImmutableDoubleArray) obj;
        if (m81684k() != immutableDoubleArray.m81684k()) {
            return false;
        }
        for (int i3 = 0; i3 < m81684k(); i3++) {
            if (!m81678d(m81680f(i3), immutableDoubleArray.m81680f(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public double m81680f(int i3) {
        Preconditions.m79301o(i3, m81684k());
        return this.f88091b[this.f88092c + i3];
    }

    /* JADX INFO: renamed from: g */
    public int m81681g(double d3) {
        for (int i3 = this.f88092c; i3 < this.f88093d; i3++) {
            if (m81678d(this.f88091b[i3], d3)) {
                return i3 - this.f88092c;
            }
        }
        return -1;
    }

    public int hashCode() {
        int iM81655d = 1;
        for (int i3 = this.f88092c; i3 < this.f88093d; i3++) {
            iM81655d = (iM81655d * 31) + Doubles.m81655d(this.f88091b[i3]);
        }
        return iM81655d;
    }

    /* JADX INFO: renamed from: i */
    public boolean m81682i() {
        return this.f88093d == this.f88092c;
    }

    /* JADX INFO: renamed from: j */
    public int m81683j(double d3) {
        int i3 = this.f88093d;
        do {
            i3--;
            if (i3 < this.f88092c) {
                return -1;
            }
        } while (!m81678d(this.f88091b[i3], d3));
        return i3 - this.f88092c;
    }

    /* JADX INFO: renamed from: k */
    public int m81684k() {
        return this.f88093d - this.f88092c;
    }

    /* JADX INFO: renamed from: m */
    public ImmutableDoubleArray m81685m(int i3, int i4) {
        Preconditions.m79308v(i3, i4, m81684k());
        if (i3 == i4) {
            return f88090f;
        }
        double[] dArr = this.f88091b;
        int i5 = this.f88092c;
        return new ImmutableDoubleArray(dArr, i3 + i5, i5 + i4);
    }

    public String toString() {
        if (m81682i()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(m81684k() * 5);
        sb.append('[');
        sb.append(this.f88091b[this.f88092c]);
        int i3 = this.f88092c;
        while (true) {
            i3++;
            if (i3 >= this.f88093d) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.f88091b[i3]);
        }
    }
}
