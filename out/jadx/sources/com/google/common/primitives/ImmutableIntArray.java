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

/* JADX INFO: loaded from: classes14.dex */
@Immutable
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ImmutableIntArray implements Serializable {

    /* JADX INFO: renamed from: f */
    private static final ImmutableIntArray f88095f = new ImmutableIntArray(new int[0]);

    /* JADX INFO: renamed from: b */
    private final int[] f88096b;

    /* JADX INFO: renamed from: c */
    private final transient int f88097c;

    /* JADX INFO: renamed from: d */
    private final int f88098d;

    /* JADX INFO: loaded from: classes13.dex */
    static class AsList extends AbstractList<Integer> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        private final ImmutableIntArray f88099b;

        private AsList(ImmutableIntArray immutableIntArray) {
            this.f88099b = immutableIntArray;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(int i3) {
            return Integer.valueOf(this.f88099b.m81690d(i3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.f88099b.equals(((AsList) obj).f88099b);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i3 = this.f88099b.f88097c;
            for (Object obj2 : list) {
                if (obj2 instanceof Integer) {
                    int i4 = i3 + 1;
                    if (this.f88099b.f88096b[i3] == ((Integer) obj2).intValue()) {
                        i3 = i4;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f88099b.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.f88099b.m81691e(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return this.f88099b.m81693g(((Integer) obj).intValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88099b.m81694i();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            return this.f88099b.m81695j(i3, i4).m81689c();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f88099b.toString();
        }
    }

    @CanIgnoreReturnValue
    public static final class Builder {
    }

    private ImmutableIntArray(int[] iArr) {
        this(iArr, 0, iArr.length);
    }

    private ImmutableIntArray(int[] iArr, int i3, int i4) {
        this.f88096b = iArr;
        this.f88097c = i3;
        this.f88098d = i4;
    }

    /* JADX INFO: renamed from: c */
    public List m81689c() {
        return new AsList();
    }

    /* JADX INFO: renamed from: d */
    public int m81690d(int i3) {
        Preconditions.m79301o(i3, m81694i());
        return this.f88096b[this.f88097c + i3];
    }

    /* JADX INFO: renamed from: e */
    public int m81691e(int i3) {
        for (int i4 = this.f88097c; i4 < this.f88098d; i4++) {
            if (this.f88096b[i4] == i3) {
                return i4 - this.f88097c;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableIntArray)) {
            return false;
        }
        ImmutableIntArray immutableIntArray = (ImmutableIntArray) obj;
        if (m81694i() != immutableIntArray.m81694i()) {
            return false;
        }
        for (int i3 = 0; i3 < m81694i(); i3++) {
            if (m81690d(i3) != immutableIntArray.m81690d(i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m81692f() {
        return this.f88098d == this.f88097c;
    }

    /* JADX INFO: renamed from: g */
    public int m81693g(int i3) {
        int i4;
        int i5 = this.f88098d;
        do {
            i5--;
            i4 = this.f88097c;
            if (i5 < i4) {
                return -1;
            }
        } while (this.f88096b[i5] != i3);
        return i5 - i4;
    }

    public int hashCode() {
        int iM81714h = 1;
        for (int i3 = this.f88097c; i3 < this.f88098d; i3++) {
            iM81714h = (iM81714h * 31) + Ints.m81714h(this.f88096b[i3]);
        }
        return iM81714h;
    }

    /* JADX INFO: renamed from: i */
    public int m81694i() {
        return this.f88098d - this.f88097c;
    }

    /* JADX INFO: renamed from: j */
    public ImmutableIntArray m81695j(int i3, int i4) {
        Preconditions.m79308v(i3, i4, m81694i());
        if (i3 == i4) {
            return f88095f;
        }
        int[] iArr = this.f88096b;
        int i5 = this.f88097c;
        return new ImmutableIntArray(iArr, i3 + i5, i5 + i4);
    }

    public String toString() {
        if (m81692f()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(m81694i() * 5);
        sb.append('[');
        sb.append(this.f88096b[this.f88097c]);
        int i3 = this.f88097c;
        while (true) {
            i3++;
            if (i3 >= this.f88098d) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.f88096b[i3]);
        }
    }
}
