package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements ListMultimap<K, V> {

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Builder<K, V> extends ImmutableMultimap.Builder<K, V> {
        /* JADX INFO: renamed from: d */
        public ImmutableListMultimap m80229d() {
            return (ImmutableListMultimap) super.m80263a();
        }

        /* JADX INFO: renamed from: e */
        public Builder m80230e(Object obj, Object obj2) {
            super.m80265c(obj, obj2);
            return this;
        }
    }

    ImmutableListMultimap(ImmutableMap immutableMap, int i3) {
        super(immutableMap, i3);
    }

    /* JADX INFO: renamed from: A */
    public static Builder m80221A() {
        return new Builder();
    }

    /* JADX INFO: renamed from: B */
    static ImmutableListMultimap m80222B(Collection collection, Comparator comparator) {
        if (collection.isEmpty()) {
            return m80223D();
        }
        ImmutableMap.Builder builder = new ImmutableMap.Builder(collection.size());
        Iterator it = collection.iterator();
        int size = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Collection collection2 = (Collection) entry.getValue();
            ImmutableList immutableListM80205u = comparator == null ? ImmutableList.m80205u(collection2) : ImmutableList.m80199G(comparator, collection2);
            if (!immutableListM80205u.isEmpty()) {
                builder.mo80170g(key, immutableListM80205u);
                size += immutableListM80205u.size();
            }
        }
        return new ImmutableListMultimap(builder.mo80169d(), size);
    }

    /* JADX INFO: renamed from: D */
    public static ImmutableListMultimap m80223D() {
        return EmptyImmutableListMultimap.f86582i;
    }

    /* JADX INFO: renamed from: E */
    public static ImmutableListMultimap m80224E(Object obj, Object obj2) {
        Builder builderM80221A = m80221A();
        builderM80221A.m80230e(obj, obj2);
        return builderM80221A.m80229d();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public ImmutableList mo80227s(Object obj) {
        ImmutableList immutableList = (ImmutableList) this.f86712g.get(obj);
        return immutableList == null ? ImmutableList.m80208z() : immutableList;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final ImmutableList mo80228v(Object obj) {
        throw new UnsupportedOperationException();
    }
}
