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

/* JADX INFO: loaded from: classes9.dex */
@Immutable
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class ImmutableLongArray implements Serializable {

    /* JADX INFO: renamed from: f */
    private static final ImmutableLongArray f88100f = new ImmutableLongArray(new long[0]);

    /* JADX INFO: renamed from: b */
    private final long[] f88101b;

    /* JADX INFO: renamed from: c */
    private final transient int f88102c;

    /* JADX INFO: renamed from: d */
    private final int f88103d;

    /* JADX INFO: loaded from: classes6.dex */
    static class AsList extends AbstractList<Long> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: b */
        private final ImmutableLongArray f88104b;

        private AsList(ImmutableLongArray immutableLongArray) {
            this.f88104b = immutableLongArray;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long get(int i3) {
            return Long.valueOf(this.f88104b.m81700d(i3));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return indexOf(obj) >= 0;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj instanceof AsList) {
                return this.f88104b.equals(((AsList) obj).f88104b);
            }
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            if (size() != list.size()) {
                return false;
            }
            int i3 = this.f88104b.f88102c;
            for (Object obj2 : list) {
                if (obj2 instanceof Long) {
                    int i4 = i3 + 1;
                    if (this.f88104b.f88101b[i3] == ((Long) obj2).longValue()) {
                        i3 = i4;
                    }
                }
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.f88104b.hashCode();
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Long) {
                return this.f88104b.m81701e(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Long) {
                return this.f88104b.m81703g(((Long) obj).longValue());
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f88104b.m81704i();
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i3, int i4) {
            return this.f88104b.m81705j(i3, i4).m81699c();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.f88104b.toString();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @CanIgnoreReturnValue
    public static final class Builder {
    }

    private ImmutableLongArray(long[] jArr) {
        this(jArr, 0, jArr.length);
    }

    private ImmutableLongArray(long[] jArr, int i3, int i4) {
        this.f88101b = jArr;
        this.f88102c = i3;
        this.f88103d = i4;
    }

    /* JADX INFO: renamed from: c */
    public List m81699c() {
        return new AsList();
    }

    /* JADX INFO: renamed from: d */
    public long m81700d(int i3) {
        Preconditions.m79301o(i3, m81704i());
        return this.f88101b[this.f88102c + i3];
    }

    /* JADX INFO: renamed from: e */
    public int m81701e(long j3) {
        for (int i3 = this.f88102c; i3 < this.f88103d; i3++) {
            if (this.f88101b[i3] == j3) {
                return i3 - this.f88102c;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableLongArray)) {
            return false;
        }
        ImmutableLongArray immutableLongArray = (ImmutableLongArray) obj;
        if (m81704i() != immutableLongArray.m81704i()) {
            return false;
        }
        for (int i3 = 0; i3 < m81704i(); i3++) {
            if (m81700d(i3) != immutableLongArray.m81700d(i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m81702f() {
        return this.f88103d == this.f88102c;
    }

    /* JADX INFO: renamed from: g */
    public int m81703g(long j3) {
        int i3;
        int i4 = this.f88103d;
        do {
            i4--;
            i3 = this.f88102c;
            if (i4 < i3) {
                return -1;
            }
        } while (this.f88101b[i4] != j3);
        return i4 - i3;
    }

    public int hashCode() {
        int iM81732e = 1;
        for (int i3 = this.f88102c; i3 < this.f88103d; i3++) {
            iM81732e = (iM81732e * 31) + Longs.m81732e(this.f88101b[i3]);
        }
        return iM81732e;
    }

    /* JADX INFO: renamed from: i */
    public int m81704i() {
        return this.f88103d - this.f88102c;
    }

    /* JADX INFO: renamed from: j */
    public ImmutableLongArray m81705j(int i3, int i4) {
        Preconditions.m79308v(i3, i4, m81704i());
        if (i3 == i4) {
            return f88100f;
        }
        long[] jArr = this.f88101b;
        int i5 = this.f88102c;
        return new ImmutableLongArray(jArr, i3 + i5, i5 + i4);
    }

    public String toString() {
        if (m81702f()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(m81704i() * 5);
        sb.append('[');
        sb.append(this.f88101b[this.f88102c]);
        int i3 = this.f88102c;
        while (true) {
            i3++;
            if (i3 >= this.f88103d) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.f88101b[i3]);
        }
    }
}
