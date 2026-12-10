package com.google.common.hash;

import com.google.common.annotations.Beta;
import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@ElementTypesAreNonnullByDefault
public final class BloomFilter<T> implements Predicate<T>, Serializable {

    /* JADX INFO: renamed from: b */
    private final BloomFilterStrategies.LockFreeBitArray f87644b;

    /* JADX INFO: renamed from: c */
    private final int f87645c;

    /* JADX INFO: renamed from: d */
    private final Funnel f87646d;

    /* JADX INFO: renamed from: f */
    private final Strategy f87647f;

    private static class SerialForm<T> implements Serializable {
    }

    interface Strategy extends Serializable {
        /* JADX INFO: renamed from: h */
        boolean mo81412h(Object obj, Funnel funnel, int i3, BloomFilterStrategies.LockFreeBitArray lockFreeBitArray);
    }

    /* JADX INFO: renamed from: a */
    public boolean m81411a(Object obj) {
        return this.f87647f.mo81412h(obj, this.f87646d, this.f87645c, this.f87644b);
    }

    @Override // com.google.common.base.Predicate
    public boolean apply(Object obj) {
        return m81411a(obj);
    }

    @Override // com.google.common.base.Predicate
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BloomFilter)) {
            return false;
        }
        BloomFilter bloomFilter = (BloomFilter) obj;
        return this.f87645c == bloomFilter.f87645c && this.f87646d.equals(bloomFilter.f87646d) && this.f87644b.equals(bloomFilter.f87644b) && this.f87647f.equals(bloomFilter.f87647f);
    }

    public int hashCode() {
        return Objects.m79273b(Integer.valueOf(this.f87645c), this.f87646d, this.f87647f, this.f87644b);
    }
}
