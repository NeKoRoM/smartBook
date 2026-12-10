package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class LinkedHashMultimap<K, V> extends LinkedHashMultimapGwtSerializationDependencies<K, V> {

    /* JADX INFO: renamed from: i */
    transient int f86847i;

    /* JADX INFO: renamed from: j */
    private transient ValueEntry f86848j;

    /* JADX INFO: loaded from: classes.dex */
    @VisibleForTesting
    static final class ValueEntry<K, V> extends ImmutableEntry<K, V> implements ValueSetLink<K, V> {

        /* JADX INFO: renamed from: d */
        final int f86852d;

        /* JADX INFO: renamed from: f */
        ValueEntry f86853f;

        /* JADX INFO: renamed from: g */
        ValueSetLink f86854g;

        /* JADX INFO: renamed from: h */
        ValueSetLink f86855h;

        /* JADX INFO: renamed from: i */
        ValueEntry f86856i;

        /* JADX INFO: renamed from: j */
        ValueEntry f86857j;

        ValueEntry(Object obj, Object obj2, int i3, ValueEntry valueEntry) {
            super(obj, obj2);
            this.f86852d = i3;
            this.f86853f = valueEntry;
        }

        /* JADX INFO: renamed from: a */
        public ValueEntry m80466a() {
            ValueEntry valueEntry = this.f86856i;
            Objects.requireNonNull(valueEntry);
            return valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* JADX INFO: renamed from: b */
        public ValueSetLink mo80467b() {
            ValueSetLink valueSetLink = this.f86854g;
            Objects.requireNonNull(valueSetLink);
            return valueSetLink;
        }

        /* JADX INFO: renamed from: c */
        public ValueEntry m80468c() {
            ValueEntry valueEntry = this.f86857j;
            Objects.requireNonNull(valueEntry);
            return valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* JADX INFO: renamed from: d */
        public void mo80469d(ValueSetLink valueSetLink) {
            this.f86855h = valueSetLink;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* JADX INFO: renamed from: e */
        public void mo80470e(ValueSetLink valueSetLink) {
            this.f86854g = valueSetLink;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* JADX INFO: renamed from: f */
        public ValueSetLink mo80471f() {
            ValueSetLink valueSetLink = this.f86855h;
            Objects.requireNonNull(valueSetLink);
            return valueSetLink;
        }

        /* JADX INFO: renamed from: g */
        boolean m80472g(Object obj, int i3) {
            return this.f86852d == i3 && com.google.common.base.Objects.m79272a(getValue(), obj);
        }

        /* JADX INFO: renamed from: i */
        public void m80473i(ValueEntry valueEntry) {
            this.f86856i = valueEntry;
        }

        /* JADX INFO: renamed from: j */
        public void m80474j(ValueEntry valueEntry) {
            this.f86857j = valueEntry;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @VisibleForTesting
    final class ValueSet extends Sets.ImprovedAbstractSet<V> implements ValueSetLink<K, V> {

        /* JADX INFO: renamed from: b */
        private final Object f86858b;

        /* JADX INFO: renamed from: c */
        ValueEntry[] f86859c;

        /* JADX INFO: renamed from: d */
        private int f86860d = 0;

        /* JADX INFO: renamed from: f */
        private int f86861f = 0;

        /* JADX INFO: renamed from: g */
        private ValueSetLink f86862g = this;

        /* JADX INFO: renamed from: h */
        private ValueSetLink f86863h = this;

        ValueSet(Object obj, int i3) {
            this.f86858b = obj;
            this.f86859c = new ValueEntry[Hashing.m80156a(i3, 1.0d)];
        }

        /* JADX INFO: renamed from: h */
        private int m80477h() {
            return this.f86859c.length - 1;
        }

        /* JADX INFO: renamed from: j */
        private void m80478j() {
            if (Hashing.m80157b(this.f86860d, this.f86859c.length, 1.0d)) {
                int length = this.f86859c.length * 2;
                ValueEntry[] valueEntryArr = new ValueEntry[length];
                this.f86859c = valueEntryArr;
                int i3 = length - 1;
                for (ValueSetLink valueSetLinkMo80471f = this.f86862g; valueSetLinkMo80471f != this; valueSetLinkMo80471f = valueSetLinkMo80471f.mo80471f()) {
                    ValueEntry valueEntry = (ValueEntry) valueSetLinkMo80471f;
                    int i4 = valueEntry.f86852d & i3;
                    valueEntry.f86853f = valueEntryArr[i4];
                    valueEntryArr[i4] = valueEntry;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Object obj) {
            int iM80159d = Hashing.m80159d(obj);
            int iM80477h = m80477h() & iM80159d;
            ValueEntry valueEntry = this.f86859c[iM80477h];
            for (ValueEntry valueEntry2 = valueEntry; valueEntry2 != null; valueEntry2 = valueEntry2.f86853f) {
                if (valueEntry2.m80472g(obj, iM80159d)) {
                    return false;
                }
            }
            ValueEntry valueEntry3 = new ValueEntry(this.f86858b, obj, iM80159d, valueEntry);
            LinkedHashMultimap.m80464Q(this.f86863h, valueEntry3);
            LinkedHashMultimap.m80464Q(valueEntry3, this);
            LinkedHashMultimap.m80463P(LinkedHashMultimap.this.f86848j.m80466a(), valueEntry3);
            LinkedHashMultimap.m80463P(valueEntry3, LinkedHashMultimap.this.f86848j);
            this.f86859c[iM80477h] = valueEntry3;
            this.f86860d++;
            this.f86861f++;
            m80478j();
            return true;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* JADX INFO: renamed from: b */
        public ValueSetLink mo80467b() {
            return this.f86863h;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Arrays.fill(this.f86859c, (Object) null);
            this.f86860d = 0;
            for (ValueSetLink valueSetLinkMo80471f = this.f86862g; valueSetLinkMo80471f != this; valueSetLinkMo80471f = valueSetLinkMo80471f.mo80471f()) {
                LinkedHashMultimap.m80461N((ValueEntry) valueSetLinkMo80471f);
            }
            LinkedHashMultimap.m80464Q(this, this);
            this.f86861f++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            int iM80159d = Hashing.m80159d(obj);
            for (ValueEntry valueEntry = this.f86859c[m80477h() & iM80159d]; valueEntry != null; valueEntry = valueEntry.f86853f) {
                if (valueEntry.m80472g(obj, iM80159d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* JADX INFO: renamed from: d */
        public void mo80469d(ValueSetLink valueSetLink) {
            this.f86862g = valueSetLink;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* JADX INFO: renamed from: e */
        public void mo80470e(ValueSetLink valueSetLink) {
            this.f86863h = valueSetLink;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.ValueSetLink
        /* JADX INFO: renamed from: f */
        public ValueSetLink mo80471f() {
            return this.f86862g;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new Iterator<V>() { // from class: com.google.common.collect.LinkedHashMultimap.ValueSet.1

                /* JADX INFO: renamed from: b */
                ValueSetLink f86865b;

                /* JADX INFO: renamed from: c */
                ValueEntry f86866c;

                /* JADX INFO: renamed from: d */
                int f86867d;

                {
                    this.f86865b = ValueSet.this.f86862g;
                    this.f86867d = ValueSet.this.f86861f;
                }

                /* JADX INFO: renamed from: a */
                private void m80479a() {
                    if (ValueSet.this.f86861f != this.f86867d) {
                        throw new ConcurrentModificationException();
                    }
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    m80479a();
                    return this.f86865b != ValueSet.this;
                }

                @Override // java.util.Iterator
                public Object next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    ValueEntry valueEntry = (ValueEntry) this.f86865b;
                    Object value = valueEntry.getValue();
                    this.f86866c = valueEntry;
                    this.f86865b = valueEntry.mo80471f();
                    return value;
                }

                @Override // java.util.Iterator
                public void remove() {
                    m80479a();
                    Preconditions.m79310x(this.f86866c != null, "no calls to next() since the last call to remove()");
                    ValueSet.this.remove(this.f86866c.getValue());
                    this.f86867d = ValueSet.this.f86861f;
                    this.f86866c = null;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM80159d = Hashing.m80159d(obj);
            int iM80477h = m80477h() & iM80159d;
            ValueEntry valueEntry = null;
            for (ValueEntry valueEntry2 = this.f86859c[iM80477h]; valueEntry2 != null; valueEntry2 = valueEntry2.f86853f) {
                if (valueEntry2.m80472g(obj, iM80159d)) {
                    if (valueEntry == null) {
                        this.f86859c[iM80477h] = valueEntry2.f86853f;
                    } else {
                        valueEntry.f86853f = valueEntry2.f86853f;
                    }
                    LinkedHashMultimap.m80462O(valueEntry2);
                    LinkedHashMultimap.m80461N(valueEntry2);
                    this.f86860d--;
                    this.f86861f++;
                    return true;
                }
                valueEntry = valueEntry2;
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f86860d;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private interface ValueSetLink<K, V> {
        /* JADX INFO: renamed from: b */
        ValueSetLink mo80467b();

        /* JADX INFO: renamed from: d */
        void mo80469d(ValueSetLink valueSetLink);

        /* JADX INFO: renamed from: e */
        void mo80470e(ValueSetLink valueSetLink);

        /* JADX INFO: renamed from: f */
        ValueSetLink mo80471f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static void m80461N(ValueEntry valueEntry) {
        m80463P(valueEntry.m80466a(), valueEntry.m80468c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static void m80462O(ValueSetLink valueSetLink) {
        m80464Q(valueSetLink.mo80467b(), valueSetLink.mo80471f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static void m80463P(ValueEntry valueEntry, ValueEntry valueEntry2) {
        valueEntry.m80474j(valueEntry2);
        valueEntry2.m80473i(valueEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static void m80464Q(ValueSetLink valueSetLink, ValueSetLink valueSetLink2) {
        valueSetLink.mo80469d(valueSetLink2);
        valueSetLink2.mo80470e(valueSetLink);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    /* JADX INFO: renamed from: G */
    public Set mo79620u() {
        return Platform.m80916f(this.f86847i);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Set mo80228v(Object obj) {
        return super.mo80228v(obj);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: b */
    public Set mo79632b() {
        return super.mo79632b();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap
    public void clear() {
        super.clear();
        ValueEntry valueEntry = this.f86848j;
        m80463P(valueEntry, valueEntry);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean containsKey(Object obj) {
        return super.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean containsValue(Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: g */
    Iterator mo79637g() {
        return new Iterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.LinkedHashMultimap.1

            /* JADX INFO: renamed from: b */
            ValueEntry f86849b;

            /* JADX INFO: renamed from: c */
            ValueEntry f86850c;

            {
                this.f86849b = LinkedHashMultimap.this.f86848j.m80468c();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                ValueEntry valueEntry = this.f86849b;
                this.f86850c = valueEntry;
                this.f86849b = valueEntry.m80468c();
                return valueEntry;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f86849b != LinkedHashMultimap.this.f86848j;
            }

            @Override // java.util.Iterator
            public void remove() {
                Preconditions.m79310x(this.f86850c != null, "no calls to next() since the last call to remove()");
                LinkedHashMultimap.this.remove(this.f86850c.getKey(), this.f86850c.getValue());
                this.f86850c = null;
            }
        };
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: get */
    public /* bridge */ /* synthetic */ Set mo80227s(Object obj) {
        return super.mo80227s(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap
    /* JADX INFO: renamed from: m */
    Iterator mo79638m() {
        return Maps.m80684Z(mo79637g());
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean put(Object obj, Object obj2) {
        return super.put(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.Multimap
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.AbstractMultimap
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    /* JADX INFO: renamed from: v */
    Collection mo79639v(Object obj) {
        return new ValueSet(obj, this.f86847i);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public Collection values() {
        return super.values();
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: x */
    public /* bridge */ /* synthetic */ Map mo79621x() {
        return super.mo79621x();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* JADX INFO: renamed from: y */
    public /* bridge */ /* synthetic */ boolean mo79693y(Object obj, Object obj2) {
        return super.mo79693y(obj, obj2);
    }
}
