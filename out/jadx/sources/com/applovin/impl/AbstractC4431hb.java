package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.applovin.impl.hb */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4431hb extends AbstractC4208bb implements Set {

    /* JADX INFO: renamed from: b */
    private transient AbstractC4283db f54927b;

    AbstractC4431hb() {
    }

    /* JADX INFO: renamed from: a */
    static int m48465a(int i3) {
        int iMax = Math.max(i3, 2);
        if (iMax >= 751619276) {
            Preconditions.checkArgument(iMax < 1073741824, "collection too large");
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC4431hb m48466a(int i3, Object... objArr) {
        if (i3 == 0) {
            return m48473h();
        }
        if (i3 == 1) {
            return m48467a(objArr[0]);
        }
        int iM48465a = m48465a(i3);
        Object[] objArr2 = new Object[iM48465a];
        int i4 = iM48465a - 1;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < i3; i7++) {
            Object objM48016a = AbstractC4362fg.m48016a(objArr[i7], i7);
            int iHashCode = objM48016a.hashCode();
            int iM48962a = AbstractC4503ja.m48962a(iHashCode);
            while (true) {
                int i8 = iM48962a & i4;
                Object obj = objArr2[i8];
                if (obj == null) {
                    objArr[i6] = objM48016a;
                    objArr2[i8] = objM48016a;
                    i5 += iHashCode;
                    i6++;
                    break;
                }
                if (obj.equals(objM48016a)) {
                    break;
                }
                iM48962a++;
            }
        }
        Arrays.fill(objArr, i6, i3, (Object) null);
        if (i6 == 1) {
            return new C4440hk(objArr[0], i5);
        }
        if (m48465a(i6) < iM48465a / 2) {
            return m48466a(i6, objArr);
        }
        if (m48472a(i6, objArr.length)) {
            objArr = Arrays.copyOf(objArr, i6);
        }
        return new C4797oi(objArr, i5, objArr2, i4, i6);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4431hb m48467a(Object obj) {
        return new C4440hk(obj);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4431hb m48468a(Object obj, Object obj2) {
        return m48466a(2, obj, obj2);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4431hb m48469a(Object obj, Object obj2, Object obj3) {
        return m48466a(3, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4431hb m48470a(Collection collection) {
        if ((collection instanceof AbstractC4431hb) && !(collection instanceof SortedSet)) {
            AbstractC4431hb abstractC4431hb = (AbstractC4431hb) collection;
            if (!abstractC4431hb.mo46529e()) {
                return abstractC4431hb;
            }
        }
        Object[] array = collection.toArray();
        return m48466a(array.length, array);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4431hb m48471a(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m48466a(objArr.length, (Object[]) objArr.clone()) : m48467a(objArr[0]);
        }
        return m48473h();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m48472a(int i3, int i4) {
        return i3 < (i4 >> 1) + (i4 >> 2);
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC4431hb m48473h() {
        return C4797oi.f57248i;
    }

    @Override // com.applovin.impl.AbstractC4208bb
    /* JADX INFO: renamed from: a */
    public AbstractC4283db mo46525a() {
        AbstractC4283db abstractC4283db = this.f54927b;
        if (abstractC4283db != null) {
            return abstractC4283db;
        }
        AbstractC4283db abstractC4283dbMo48474f = mo48474f();
        this.f54927b = abstractC4283dbMo48474f;
        return abstractC4283dbMo48474f;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC4431hb) && mo48475g() && ((AbstractC4431hb) obj).mo48475g() && hashCode() != obj.hashCode()) {
            return false;
        }
        return AbstractC4915rj.m51281a(this, obj);
    }

    /* JADX INFO: renamed from: f */
    AbstractC4283db mo48474f() {
        return AbstractC4283db.m47266a(toArray());
    }

    /* JADX INFO: renamed from: g */
    boolean mo48475g() {
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC4915rj.m51277a(this);
    }

    @Override // com.applovin.impl.AbstractC4208bb, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public abstract AbstractC4841pp iterator();
}
