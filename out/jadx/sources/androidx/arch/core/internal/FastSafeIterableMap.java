package androidx.arch.core.internal;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {

    /* JADX INFO: renamed from: g */
    private final HashMap f3622g = new HashMap();

    public boolean contains(Object obj) {
        return this.f3622g.containsKey(obj);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    /* JADX INFO: renamed from: d */
    protected SafeIterableMap.Entry mo1962d(Object obj) {
        return (SafeIterableMap.Entry) this.f3622g.get(obj);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    /* JADX INFO: renamed from: h */
    public Object mo1963h(Object obj, Object obj2) {
        SafeIterableMap.Entry entryMo1962d = mo1962d(obj);
        if (entryMo1962d != null) {
            return entryMo1962d.f3628c;
        }
        this.f3622g.put(obj, m1969g(obj, obj2));
        return null;
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    /* JADX INFO: renamed from: j */
    public Object mo1964j(Object obj) {
        Object objMo1964j = super.mo1964j(obj);
        this.f3622g.remove(obj);
        return objMo1964j;
    }

    /* JADX INFO: renamed from: k */
    public Map.Entry m1965k(Object obj) {
        if (contains(obj)) {
            return ((SafeIterableMap.Entry) this.f3622g.get(obj)).f3630f;
        }
        return null;
    }
}
