package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements BiMap<K, V> {

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Builder<K, V> extends ImmutableMap.Builder<K, V> {
        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public ImmutableBiMap mo80167a() {
            return mo80169d();
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public ImmutableBiMap mo80168c() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public ImmutableBiMap mo80169d() {
            int i3 = this.f86695c;
            if (i3 == 0) {
                return ImmutableBiMap.m80161y();
            }
            if (this.f86693a != null) {
                if (this.f86696d) {
                    this.f86694b = Arrays.copyOf(this.f86694b, i3 * 2);
                }
                ImmutableMap.Builder.m80245k(this.f86694b, this.f86695c, this.f86693a);
            }
            this.f86696d = true;
            return new RegularImmutableBiMap(this.f86694b, this.f86695c);
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Builder mo80170g(Object obj, Object obj2) {
            super.mo80170g(obj, obj2);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Builder mo80171h(Map.Entry entry) {
            super.mo80171h(entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public Builder mo80172i(Iterable iterable) {
            super.mo80172i(iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.Builder
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public Builder mo80173j(Map map) {
            super.mo80173j(map);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
    }

    ImmutableBiMap() {
    }

    /* JADX INFO: renamed from: y */
    public static ImmutableBiMap m80161y() {
        return RegularImmutableBiMap.f87187l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.ImmutableMap
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final ImmutableSet mo80162g() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.BiMap
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public abstract ImmutableBiMap mo79604n();

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public ImmutableSet values() {
        return mo79604n().keySet();
    }
}
