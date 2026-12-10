package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import com.json.C14170v8;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.ni */
/* JADX INFO: loaded from: classes12.dex */
final class C4760ni extends AbstractC4357fb {

    /* JADX INFO: renamed from: i */
    static final AbstractC4357fb f56942i = new C4760ni(null, new Object[0], 0);

    /* JADX INFO: renamed from: f */
    private final transient int[] f56943f;

    /* JADX INFO: renamed from: g */
    final transient Object[] f56944g;

    /* JADX INFO: renamed from: h */
    private final transient int f56945h;

    /* JADX INFO: renamed from: com.applovin.impl.ni$a */
    /* JADX INFO: loaded from: classes14.dex */
    static class a extends AbstractC4431hb {

        /* JADX INFO: renamed from: c */
        private final transient AbstractC4357fb f56946c;

        /* JADX INFO: renamed from: d */
        private final transient Object[] f56947d;

        /* JADX INFO: renamed from: f */
        private final transient int f56948f;

        /* JADX INFO: renamed from: g */
        private final transient int f56949g;

        /* JADX INFO: renamed from: com.applovin.impl.ni$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes4.dex */
        class C28237a extends AbstractC4283db {
            C28237a() {
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry get(int i3) {
                Preconditions.checkElementIndex(i3, a.this.f56949g);
                int i4 = i3 * 2;
                return new AbstractMap.SimpleImmutableEntry(a.this.f56947d[a.this.f56948f + i4], a.this.f56947d[i4 + (a.this.f56948f ^ 1)]);
            }

            @Override // com.applovin.impl.AbstractC4208bb
            /* JADX INFO: renamed from: e */
            public boolean mo46529e() {
                return true;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f56949g;
            }
        }

        a(AbstractC4357fb abstractC4357fb, Object[] objArr, int i3, int i4) {
            this.f56946c = abstractC4357fb;
            this.f56947d = objArr;
            this.f56948f = i3;
            this.f56949g = i4;
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: a */
        int mo46524a(Object[] objArr, int i3) {
            return mo46525a().mo46524a(objArr, i3);
        }

        @Override // com.applovin.impl.AbstractC4208bb, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.f56946c.get(key));
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: e */
        boolean mo46529e() {
            return true;
        }

        @Override // com.applovin.impl.AbstractC4431hb
        /* JADX INFO: renamed from: f */
        AbstractC4283db mo48474f() {
            return new C28237a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public AbstractC4841pp iterator() {
            return mo46525a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f56949g;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ni$b */
    /* JADX INFO: loaded from: classes9.dex */
    static final class b extends AbstractC4431hb {

        /* JADX INFO: renamed from: c */
        private final transient AbstractC4357fb f56951c;

        /* JADX INFO: renamed from: d */
        private final transient AbstractC4283db f56952d;

        b(AbstractC4357fb abstractC4357fb, AbstractC4283db abstractC4283db) {
            this.f56951c = abstractC4357fb;
            this.f56952d = abstractC4283db;
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: a */
        int mo46524a(Object[] objArr, int i3) {
            return mo46525a().mo46524a(objArr, i3);
        }

        @Override // com.applovin.impl.AbstractC4431hb, com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: a */
        public AbstractC4283db mo46525a() {
            return this.f56952d;
        }

        @Override // com.applovin.impl.AbstractC4208bb, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f56951c.get(obj) != null;
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: e */
        boolean mo46529e() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public AbstractC4841pp iterator() {
            return mo46525a().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f56951c.size();
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ni$c */
    static final class c extends AbstractC4283db {

        /* JADX INFO: renamed from: c */
        private final transient Object[] f56953c;

        /* JADX INFO: renamed from: d */
        private final transient int f56954d;

        /* JADX INFO: renamed from: f */
        private final transient int f56955f;

        c(Object[] objArr, int i3, int i4) {
            this.f56953c = objArr;
            this.f56954d = i3;
            this.f56955f = i4;
        }

        @Override // com.applovin.impl.AbstractC4208bb
        /* JADX INFO: renamed from: e */
        boolean mo46529e() {
            return true;
        }

        @Override // java.util.List
        public Object get(int i3) {
            Preconditions.checkElementIndex(i3, this.f56955f);
            return this.f56953c[(i3 * 2) + this.f56954d];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f56955f;
        }
    }

    private C4760ni(int[] iArr, Object[] objArr, int i3) {
        this.f56943f = iArr;
        this.f56944g = objArr;
        this.f56945h = i3;
    }

    /* JADX INFO: renamed from: a */
    static C4760ni m50277a(int i3, Object[] objArr) {
        if (i3 == 0) {
            return (C4760ni) f56942i;
        }
        if (i3 == 1) {
            AbstractC4819p3.m50633a(objArr[0], objArr[1]);
            return new C4760ni(null, objArr, 1);
        }
        Preconditions.checkPositionIndex(i3, objArr.length >> 1);
        return new C4760ni(m50279a(objArr, i3, AbstractC4431hb.m48465a(i3), 0), objArr, i3);
    }

    /* JADX INFO: renamed from: a */
    static Object m50278a(int[] iArr, Object[] objArr, int i3, int i4, Object obj) {
        if (obj == null) {
            return null;
        }
        if (i3 == 1) {
            if (objArr[i4].equals(obj)) {
                return objArr[i4 ^ 1];
            }
            return null;
        }
        if (iArr == null) {
            return null;
        }
        int length = iArr.length - 1;
        int iM48962a = AbstractC4503ja.m48962a(obj.hashCode());
        while (true) {
            int i5 = iM48962a & length;
            int i6 = iArr[i5];
            if (i6 == -1) {
                return null;
            }
            if (objArr[i6].equals(obj)) {
                return objArr[i6 ^ 1];
            }
            iM48962a = i5 + 1;
        }
    }

    /* JADX INFO: renamed from: a */
    static int[] m50279a(Object[] objArr, int i3, int i4, int i5) {
        int i6;
        if (i3 == 1) {
            AbstractC4819p3.m50633a(objArr[i5], objArr[i5 ^ 1]);
            return null;
        }
        int i7 = i4 - 1;
        int[] iArr = new int[i4];
        Arrays.fill(iArr, -1);
        for (int i8 = 0; i8 < i3; i8++) {
            int i9 = i8 * 2;
            int i10 = i9 + i5;
            Object obj = objArr[i10];
            Object obj2 = objArr[i9 + (i5 ^ 1)];
            AbstractC4819p3.m50633a(obj, obj2);
            int iM48962a = AbstractC4503ja.m48962a(obj.hashCode());
            while (true) {
                i6 = iM48962a & i7;
                int i11 = iArr[i6];
                if (i11 == -1) {
                    break;
                }
                if (objArr[i11].equals(obj)) {
                    throw new IllegalArgumentException("Multiple entries with same key: " + obj + C14170v8.i.f104242b + obj2 + " and " + objArr[i11] + C14170v8.i.f104242b + objArr[i11 ^ 1]);
                }
                iM48962a = i6 + 1;
            }
            iArr[i6] = i10;
        }
        return iArr;
    }

    @Override // com.applovin.impl.AbstractC4357fb
    /* JADX INFO: renamed from: b */
    AbstractC4431hb mo47806b() {
        return new a(this, this.f56944g, 0, this.f56945h);
    }

    @Override // com.applovin.impl.AbstractC4357fb
    /* JADX INFO: renamed from: c */
    AbstractC4431hb mo47807c() {
        return new b(this, new c(this.f56944g, 0, this.f56945h));
    }

    @Override // com.applovin.impl.AbstractC4357fb
    /* JADX INFO: renamed from: d */
    AbstractC4208bb mo47808d() {
        return new c(this.f56944g, 1, this.f56945h);
    }

    @Override // com.applovin.impl.AbstractC4357fb
    /* JADX INFO: renamed from: f */
    boolean mo47810f() {
        return false;
    }

    @Override // com.applovin.impl.AbstractC4357fb, java.util.Map
    public Object get(Object obj) {
        return m50278a(this.f56943f, this.f56944g, this.f56945h, 0, obj);
    }

    @Override // java.util.Map
    public int size() {
        return this.f56945h;
    }
}
