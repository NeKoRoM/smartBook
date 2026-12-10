package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class CopyOnWriteMultiset<E> implements Iterable<E> {

    /* JADX INFO: renamed from: b */
    private final Object f80436b = new Object();

    /* JADX INFO: renamed from: c */
    private final Map f80437c = new HashMap();

    /* JADX INFO: renamed from: d */
    private Set f80438d = Collections.emptySet();

    /* JADX INFO: renamed from: f */
    private List f80439f = Collections.emptyList();

    /* JADX INFO: renamed from: R1 */
    public int m73632R1(Object obj) {
        int iIntValue;
        synchronized (this.f80436b) {
            try {
                iIntValue = this.f80437c.containsKey(obj) ? ((Integer) this.f80437c.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: a */
    public void m73633a(Object obj) {
        synchronized (this.f80436b) {
            try {
                ArrayList arrayList = new ArrayList(this.f80439f);
                arrayList.add(obj);
                this.f80439f = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f80437c.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f80438d);
                    hashSet.add(obj);
                    this.f80438d = Collections.unmodifiableSet(hashSet);
                }
                this.f80437c.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m73634b(Object obj) {
        synchronized (this.f80436b) {
            try {
                Integer num = (Integer) this.f80437c.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f80439f);
                arrayList.remove(obj);
                this.f80439f = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f80437c.remove(obj);
                    HashSet hashSet = new HashSet(this.f80438d);
                    hashSet.remove(obj);
                    this.f80438d = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f80437c.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public Set m73635i() {
        Set set;
        synchronized (this.f80436b) {
            set = this.f80438d;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator<E> it;
        synchronized (this.f80436b) {
            it = this.f80439f.iterator();
        }
        return it;
    }
}
