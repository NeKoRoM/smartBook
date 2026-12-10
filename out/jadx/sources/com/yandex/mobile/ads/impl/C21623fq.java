package com.yandex.mobile.ads.impl;

import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fq */
/* JADX INFO: loaded from: classes7.dex */
public final class C21623fq<E> implements Iterable<E> {

    /* JADX INFO: renamed from: b */
    private final Object f152500b = new Object();

    /* JADX INFO: renamed from: c */
    @GuardedBy
    private final HashMap f152501c = new HashMap();

    /* JADX INFO: renamed from: d */
    @GuardedBy
    private Set<E> f152502d = Collections.emptySet();

    /* JADX INFO: renamed from: e */
    @GuardedBy
    private List<E> f152503e = Collections.emptyList();

    /* JADX INFO: renamed from: a */
    public final Set<E> m136268a() {
        Set<E> set;
        synchronized (this.f152500b) {
            set = this.f152502d;
        }
        return set;
    }

    /* JADX INFO: renamed from: a */
    public final void m136269a(E e3) {
        synchronized (this.f152500b) {
            try {
                ArrayList arrayList = new ArrayList(this.f152503e);
                arrayList.add(e3);
                this.f152503e = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f152501c.get(e3);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f152502d);
                    hashSet.add(e3);
                    this.f152502d = Collections.unmodifiableSet(hashSet);
                }
                this.f152501c.put(e3, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m136270b(E e3) {
        int iIntValue;
        synchronized (this.f152500b) {
            try {
                iIntValue = this.f152501c.containsKey(e3) ? ((Integer) this.f152501c.get(e3)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: c */
    public final void m136271c(E e3) {
        synchronized (this.f152500b) {
            try {
                Integer num = (Integer) this.f152501c.get(e3);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f152503e);
                arrayList.remove(e3);
                this.f152503e = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f152501c.remove(e3);
                    HashSet hashSet = new HashSet(this.f152502d);
                    hashSet.remove(e3);
                    this.f152502d = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f152501c.put(e3, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f152500b) {
            it = this.f152503e.iterator();
        }
        return it;
    }
}
