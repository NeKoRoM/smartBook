package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@Beta
@GwtIncompatible
@ElementTypesAreNonnullByDefault
public class ImmutableRangeMap<K extends Comparable<?>, V> implements RangeMap<K, V>, Serializable {

    /* JADX INFO: renamed from: d */
    private static final ImmutableRangeMap f86738d = new ImmutableRangeMap(ImmutableList.m80208z(), ImmutableList.m80208z());

    /* JADX INFO: renamed from: b */
    private final transient ImmutableList f86739b;

    /* JADX INFO: renamed from: c */
    private final transient ImmutableList f86740c;

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeMap$1 */
    /* JADX INFO: loaded from: classes13.dex */
    class C111161 extends ImmutableList<Range<Comparable<?>>> {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f86741d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ int f86742f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ Range f86743g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ ImmutableRangeMap f86744h;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Range get(int i3) {
            Preconditions.m79301o(i3, this.f86741d);
            return (i3 == 0 || i3 == this.f86741d + (-1)) ? ((Range) this.f86744h.f86739b.get(i3 + this.f86742f)).m80943p(this.f86743g) : (Range) this.f86744h.f86739b.get(i3 + this.f86742f);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* JADX INFO: renamed from: j */
        boolean mo79766j() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f86741d;
        }
    }

    /* JADX INFO: renamed from: com.google.common.collect.ImmutableRangeMap$2 */
    /* JADX INFO: loaded from: classes14.dex */
    class C111172 extends ImmutableRangeMap<Comparable<?>, Object> {
        @Override // com.google.common.collect.ImmutableRangeMap, com.google.common.collect.RangeMap
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Map mo80277a() {
            return super.mo80277a();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @DoNotMock
    public static final class Builder<K extends Comparable<?>, V> {
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class SerializedForm<K extends Comparable<?>, V> implements Serializable {
    }

    ImmutableRangeMap(ImmutableList immutableList, ImmutableList immutableList2) {
        this.f86739b = immutableList;
        this.f86740c = immutableList2;
    }

    @Override // com.google.common.collect.RangeMap
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ImmutableMap mo80277a() {
        return this.f86739b.isEmpty() ? ImmutableMap.m80234p() : new ImmutableSortedMap(new RegularImmutableSortedSet(this.f86739b, Range.m80932x()), this.f86740c);
    }

    public boolean equals(Object obj) {
        if (obj instanceof RangeMap) {
            return mo80277a().equals(((RangeMap) obj).mo80277a());
        }
        return false;
    }

    public int hashCode() {
        return mo80277a().hashCode();
    }

    public String toString() {
        return mo80277a().toString();
    }
}
