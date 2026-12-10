package com.mbridge.msdk.click.p232a;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.click.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C16188c {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap<String, C16187b> f121969a;

    /* JADX INFO: renamed from: b */
    private final int f121970b;

    /* JADX INFO: renamed from: c */
    private int f121971c;

    public C16188c(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f121970b = i3;
        this.f121969a = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX INFO: renamed from: a */
    private void m111593a(int i3) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.f121971c < 0 || (this.f121969a.isEmpty() && this.f121971c != 0)) {
                        break;
                    }
                    if (this.f121971c > i3 && !this.f121969a.isEmpty()) {
                        Map.Entry<String, C16187b> next = this.f121969a.entrySet().iterator().next();
                        if (next == null) {
                            return;
                        }
                        String key = next.getKey();
                        next.getValue();
                        try {
                            this.f121969a.remove(key);
                            this.f121971c--;
                        } catch (Throwable unused) {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(C16188c.class.getName() + ".sizeOf() is reporting inconsistent results!");
    }

    /* JADX INFO: renamed from: a */
    public final C16187b m111594a(String str) {
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                C16187b c16187b = this.f121969a.get(str);
                if (c16187b != null) {
                    return c16187b;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final Collection<String> m111595a() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f121969a.keySet());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m111596a(String str, C16187b c16187b) {
        if (str == null || c16187b == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f121971c++;
                if (this.f121969a.put(str, c16187b) != null) {
                    this.f121971c--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m111593a(this.f121970b);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m111597b(String str) {
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                if (this.f121969a.remove(str) != null) {
                    this.f121971c--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxSize=%d]", Integer.valueOf(this.f121970b));
    }
}
