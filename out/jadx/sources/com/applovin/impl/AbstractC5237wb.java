package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.applovin.impl.wb */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC5237wb {

    /* JADX INFO: renamed from: com.applovin.impl.wb$a */
    class a extends AbstractC4841pp {

        /* JADX INFO: renamed from: a */
        boolean f60040a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object f60041b;

        a(Object obj) {
            this.f60041b = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f60040a;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f60040a) {
                throw new NoSuchElementException();
            }
            this.f60040a = true;
            return this.f60041b;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.wb$b */
    /* JADX INFO: loaded from: classes.dex */
    private static final class b extends AbstractC4232c {

        /* JADX INFO: renamed from: f */
        static final AbstractC4884qp f60042f = new b(new Object[0], 0, 0, 0);

        /* JADX INFO: renamed from: c */
        private final Object[] f60043c;

        /* JADX INFO: renamed from: d */
        private final int f60044d;

        b(Object[] objArr, int i3, int i4, int i5) {
            super(i4, i5);
            this.f60043c = objArr;
            this.f60044d = i3;
        }

        @Override // com.applovin.impl.AbstractC4232c
        /* JADX INFO: renamed from: a */
        protected Object mo46740a(int i3) {
            return this.f60043c[this.f60044d + i3];
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.wb$c */
    /* JADX INFO: loaded from: classes10.dex */
    private enum c implements Iterator {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC4819p3.m50634a(false);
        }
    }

    /* JADX INFO: renamed from: a */
    static AbstractC4841pp m53436a() {
        return m53443b();
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4841pp m53437a(Object obj) {
        return new a(obj);
    }

    /* JADX INFO: renamed from: a */
    public static Object m53438a(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    /* JADX INFO: renamed from: a */
    static void m53439a(Iterator it) {
        Preconditions.checkNotNull(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53440a(Collection collection, Iterator it) {
        Preconditions.checkNotNull(collection);
        Preconditions.checkNotNull(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53441a(Iterator it, Collection collection) {
        Preconditions.checkNotNull(collection);
        boolean z2 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m53442a(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !Objects.equal(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    /* JADX INFO: renamed from: b */
    static AbstractC4884qp m53443b() {
        return b.f60042f;
    }

    /* JADX INFO: renamed from: b */
    public static Object m53444b(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* JADX INFO: renamed from: c */
    static Object m53445c(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    /* JADX INFO: renamed from: c */
    static Iterator m53446c() {
        return c.INSTANCE;
    }

    /* JADX INFO: renamed from: d */
    public static String m53447d(Iterator it) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        boolean z2 = true;
        while (it.hasNext()) {
            if (!z2) {
                sb.append(", ");
            }
            sb.append(it.next());
            z2 = false;
        }
        sb.append(']');
        return sb.toString();
    }
}
