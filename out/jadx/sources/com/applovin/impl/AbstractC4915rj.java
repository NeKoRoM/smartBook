package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.rj */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4915rj {

    /* JADX INFO: renamed from: com.applovin.impl.rj$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a extends c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Set f57818a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Set f57819b;

        /* JADX INFO: renamed from: com.applovin.impl.rj$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes5.dex */
        class C28241a extends AbstractC4271d {

            /* JADX INFO: renamed from: c */
            final Iterator f57820c;

            C28241a() {
                this.f57820c = a.this.f57818a.iterator();
            }

            @Override // com.applovin.impl.AbstractC4271d
            /* JADX INFO: renamed from: a */
            protected Object mo47030a() {
                while (this.f57820c.hasNext()) {
                    Object next = this.f57820c.next();
                    if (a.this.f57819b.contains(next)) {
                        return next;
                    }
                }
                return m47031b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Set set, Set set2) {
            super(null);
            this.f57818a = set;
            this.f57819b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f57818a.contains(obj) && this.f57819b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return this.f57818a.containsAll(collection) && this.f57819b.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f57819b, this.f57818a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public AbstractC4841pp iterator() {
            return new C28241a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator it = this.f57818a.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (this.f57819b.contains(it.next())) {
                    i3++;
                }
            }
            return i3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.rj$b */
    /* JADX INFO: loaded from: classes11.dex */
    static abstract class b extends AbstractSet {
        b() {
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return AbstractC4915rj.m51282a((Set) this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return super.retainAll((Collection) Preconditions.checkNotNull(collection));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.rj$c */
    /* JADX INFO: loaded from: classes11.dex */
    public static abstract class c extends AbstractSet {
        private c() {
        }

        /* synthetic */ c(AbstractC4878qj abstractC4878qj) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean addAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: a */
    static int m51277a(Set set) {
        Iterator it = set.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i3 = ~(~(i3 + (next != null ? next.hashCode() : 0)));
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static c m51278a(Set set, Set set2) {
        Preconditions.checkNotNull(set, "set1");
        Preconditions.checkNotNull(set2, "set2");
        return new a(set, set2);
    }

    /* JADX INFO: renamed from: a */
    public static HashSet m51279a() {
        return new HashSet();
    }

    /* JADX INFO: renamed from: a */
    public static HashSet m51280a(int i3) {
        return new HashSet(AbstractC5164uc.m52909a(i3));
    }

    /* JADX INFO: renamed from: a */
    static boolean m51281a(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                return set.size() == set2.size() && set.containsAll(set2);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    static boolean m51282a(Set set, Collection collection) {
        Preconditions.checkNotNull(collection);
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m51283a(set, collection.iterator()) : AbstractC5237wb.m53441a(set.iterator(), collection);
    }

    /* JADX INFO: renamed from: a */
    static boolean m51283a(Set set, Iterator it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: b */
    public static Set m51284b() {
        return Collections.newSetFromMap(AbstractC5164uc.m52915b());
    }
}
