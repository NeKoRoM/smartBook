package androidx.media3.common.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class CopyOnWriteMultiset<E> implements Iterable<E> {

    /* JADX INFO: renamed from: b */
    private final Object f39849b = new Object();

    /* JADX INFO: renamed from: c */
    private final Map f39850c = new HashMap();

    /* JADX INFO: renamed from: d */
    private Set f39851d = Collections.emptySet();

    /* JADX INFO: renamed from: f */
    private List f39852f = Collections.emptyList();

    /* JADX INFO: renamed from: R1 */
    public int m32686R1(Object obj) {
        int iIntValue;
        synchronized (this.f39849b) {
            try {
                iIntValue = this.f39850c.containsKey(obj) ? ((Integer) this.f39850c.get(obj)).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: a */
    public void m32687a(Object obj) {
        synchronized (this.f39849b) {
            try {
                ArrayList arrayList = new ArrayList(this.f39852f);
                arrayList.add(obj);
                this.f39852f = Collections.unmodifiableList(arrayList);
                Integer num = (Integer) this.f39850c.get(obj);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f39851d);
                    hashSet.add(obj);
                    this.f39851d = Collections.unmodifiableSet(hashSet);
                }
                this.f39850c.put(obj, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m32688b(Object obj) {
        synchronized (this.f39849b) {
            try {
                Integer num = (Integer) this.f39850c.get(obj);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f39852f);
                arrayList.remove(obj);
                this.f39852f = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f39850c.remove(obj);
                    HashSet hashSet = new HashSet(this.f39851d);
                    hashSet.remove(obj);
                    this.f39851d = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f39850c.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public Set m32689i() {
        Set set;
        synchronized (this.f39849b) {
            set = this.f39851d;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator<E> it;
        synchronized (this.f39849b) {
            it = this.f39852f.iterator();
        }
        return it;
    }
}
