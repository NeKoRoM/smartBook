package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import com.json.C13832nb;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.uc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5164uc {

    /* JADX INFO: renamed from: com.applovin.impl.uc$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends AbstractC5324yo {
        a(Iterator it) {
            super(it);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.applovin.impl.AbstractC5324yo
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object mo52920a(Map.Entry entry) {
            return entry.getValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.applovin.impl.uc$b */
    /* JADX INFO: loaded from: classes11.dex */
    private static abstract class b implements Function {

        /* JADX INFO: renamed from: a */
        public static final b f59494a = new a("KEY", 0);

        /* JADX INFO: renamed from: b */
        public static final b f59495b = new C28242b("VALUE", 1);

        /* JADX INFO: renamed from: c */
        private static final /* synthetic */ b[] f59496c = m52922a();

        /* JADX INFO: renamed from: com.applovin.impl.uc$b$a */
        /* JADX INFO: loaded from: classes5.dex */
        final enum a extends b {
            a(String str, int i3) {
                super(str, i3, null);
            }

            @Override // com.applovin.exoplayer2.common.base.Function
            public Object apply(Map.Entry entry) {
                return entry.getKey();
            }
        }

        /* JADX INFO: renamed from: com.applovin.impl.uc$b$b, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes12.dex */
        final enum C28242b extends b {
            C28242b(String str, int i3) {
                super(str, i3, null);
            }

            @Override // com.applovin.exoplayer2.common.base.Function
            public Object apply(Map.Entry entry) {
                return entry.getValue();
            }
        }

        private b(String str, int i3) {
            super(str, i3);
        }

        /* synthetic */ b(String str, int i3, AbstractC5127tc abstractC5127tc) {
            this(str, i3);
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ b[] m52922a() {
            return new b[]{f59494a, f59495b};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f59496c.clone();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.uc$c */
    /* JADX INFO: loaded from: classes2.dex */
    static abstract class c extends AbstractC4915rj.b {
        c() {
        }

        /* JADX INFO: renamed from: a */
        abstract Map mo47729a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            mo47729a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public abstract boolean contains(Object obj);

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return mo47729a().isEmpty();
        }

        @Override // com.applovin.impl.AbstractC4915rj.b, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                return AbstractC4915rj.m51283a((Set) this, collection.iterator());
            }
        }

        @Override // com.applovin.impl.AbstractC4915rj.b, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM51280a = AbstractC4915rj.m51280a(collection.size());
                for (Object obj : collection) {
                    if (contains(obj)) {
                        hashSetM51280a.add(((Map.Entry) obj).getKey());
                    }
                }
                return mo47729a().keySet().retainAll(hashSetM51280a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return mo47729a().size();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.uc$d */
    /* JADX INFO: loaded from: classes11.dex */
    static class d extends AbstractC4915rj.b {

        /* JADX INFO: renamed from: a */
        final Map f59497a;

        d(Map map) {
            this.f59497a = (Map) Preconditions.checkNotNull(map);
        }

        /* JADX INFO: renamed from: a */
        Map m52923a() {
            return this.f59497a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return m52923a().containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return m52923a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m52923a().size();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.uc$e */
    /* JADX INFO: loaded from: classes13.dex */
    static class e extends AbstractCollection {

        /* JADX INFO: renamed from: a */
        final Map f59498a;

        e(Map map) {
            this.f59498a = (Map) Preconditions.checkNotNull(map);
        }

        /* JADX INFO: renamed from: a */
        final Map m52924a() {
            return this.f59498a;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            m52924a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return m52924a().containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return m52924a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC5164uc.m52912a(m52924a().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            try {
                return super.remove(obj);
            } catch (UnsupportedOperationException unused) {
                for (Map.Entry entry : m52924a().entrySet()) {
                    if (Objects.equal(obj, entry.getValue())) {
                        m52924a().remove(entry.getKey());
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            try {
                return super.removeAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM51279a = AbstractC4915rj.m51279a();
                for (Map.Entry entry : m52924a().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM51279a.add(entry.getKey());
                    }
                }
                return m52924a().keySet().removeAll(hashSetM51279a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            try {
                return super.retainAll((Collection) Preconditions.checkNotNull(collection));
            } catch (UnsupportedOperationException unused) {
                HashSet hashSetM51279a = AbstractC4915rj.m51279a();
                for (Map.Entry entry : m52924a().entrySet()) {
                    if (collection.contains(entry.getValue())) {
                        hashSetM51279a.add(entry.getKey());
                    }
                }
                return m52924a().keySet().retainAll(hashSetM51279a);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return m52924a().size();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.uc$f */
    static abstract class f extends AbstractMap {

        /* JADX INFO: renamed from: a */
        private transient Set f59499a;

        /* JADX INFO: renamed from: b */
        private transient Collection f59500b;

        f() {
        }

        /* JADX INFO: renamed from: a */
        abstract Set mo47728a();

        /* JADX INFO: renamed from: b */
        Collection m52925b() {
            return new e(this);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            Set set = this.f59499a;
            if (set != null) {
                return set;
            }
            Set setMo47728a = mo47728a();
            this.f59499a = setMo47728a;
            return setMo47728a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection values() {
            Collection collection = this.f59500b;
            if (collection != null) {
                return collection;
            }
            Collection collectionM52925b = m52925b();
            this.f59500b = collectionM52925b;
            return collectionM52925b;
        }
    }

    /* JADX INFO: renamed from: a */
    static int m52909a(int i3) {
        if (i3 < 3) {
            AbstractC4819p3.m50632a(i3, "expectedSize");
            return i3 + 1;
        }
        if (i3 < 1073741824) {
            return (int) ((i3 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: a */
    static Function m52910a() {
        return b.f59494a;
    }

    /* JADX INFO: renamed from: a */
    static String m52911a(Map map) {
        StringBuilder sbM50807a = AbstractC4862q3.m50807a(map.size());
        sbM50807a.append('{');
        boolean z2 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!z2) {
                sbM50807a.append(", ");
            }
            sbM50807a.append(entry.getKey());
            sbM50807a.append(C13832nb.f102278T);
            sbM50807a.append(entry.getValue());
            z2 = false;
        }
        sbM50807a.append('}');
        return sbM50807a.toString();
    }

    /* JADX INFO: renamed from: a */
    static Iterator m52912a(Iterator it) {
        return new a(it);
    }

    /* JADX INFO: renamed from: a */
    public static Map.Entry m52913a(Object obj, Object obj2) {
        return new C4244cb(obj, obj2);
    }

    /* JADX INFO: renamed from: a */
    static boolean m52914a(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static IdentityHashMap m52915b() {
        return new IdentityHashMap();
    }

    /* JADX INFO: renamed from: b */
    static boolean m52916b(Map map, Object obj) {
        Preconditions.checkNotNull(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    static Function m52917c() {
        return b.f59495b;
    }

    /* JADX INFO: renamed from: c */
    static Object m52918c(Map map, Object obj) {
        Preconditions.checkNotNull(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    static Object m52919d(Map map, Object obj) {
        Preconditions.checkNotNull(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }
}
