package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.t4 */
/* JADX INFO: loaded from: classes9.dex */
public final class C5119t4 implements Iterable {

    /* JADX INFO: renamed from: a */
    private final Object f59168a = new Object();

    /* JADX INFO: renamed from: b */
    private final Map f59169b = new HashMap();

    /* JADX INFO: renamed from: c */
    private Set f59170c = Collections.emptySet();

    /* JADX INFO: renamed from: d */
    private List f59171d = Collections.emptyList();

    /* JADX INFO: renamed from: a */
    public Set m52563a() {
        Set set;
        synchronized (this.f59168a) {
            set = this.f59170c;
        }
        return set;
    }

    /* JADX INFO: renamed from: a */
    public void m52564a(Object obj) {
        synchronized (this.f59168a) {
            try {
                ArrayList arrayList = new ArrayList(this.f59171d);
                arrayList.add(obj);
                this.f59171d = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f59169b.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f59170c);
                    hashSet.add(obj);
                    this.f59170c = Collections.unmodifiableSet(hashSet);
                }
                this.f59169b.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m52565b(Object obj) {
        int iIntValue;
        synchronized (this.f59168a) {
            try {
                iIntValue = this.f59169b.containsKey(obj) ? ((Integer) this.f59169b.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: c */
    public void m52566c(Object obj) {
        synchronized (this.f59168a) {
            try {
                Integer num = (Integer) this.f59169b.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f59171d);
                arrayList.remove(obj);
                this.f59171d = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f59169b.remove(obj);
                    HashSet hashSet = new HashSet(this.f59170c);
                    hashSet.remove(obj);
                    this.f59170c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f59169b.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it;
        synchronized (this.f59168a) {
            it = this.f59171d.iterator();
        }
        return it;
    }
}
