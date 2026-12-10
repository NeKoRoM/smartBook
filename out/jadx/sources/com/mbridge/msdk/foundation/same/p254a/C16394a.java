package com.mbridge.msdk.foundation.same.p254a;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.a.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C16394a {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap<String, JSONObject> f123103a;

    /* JADX INFO: renamed from: b */
    private final int f123104b;

    /* JADX INFO: renamed from: c */
    private int f123105c;

    public C16394a(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f123104b = i3;
        this.f123103a = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX INFO: renamed from: a */
    private void m112471a(int i3) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.f123105c < 0 || (this.f123103a.isEmpty() && this.f123105c != 0)) {
                        break;
                    }
                    if (this.f123105c > i3 && !this.f123103a.isEmpty()) {
                        Map.Entry<String, JSONObject> next = this.f123103a.entrySet().iterator().next();
                        if (next == null) {
                            return;
                        }
                        String key = next.getKey();
                        next.getValue();
                        try {
                            this.f123103a.remove(key);
                            this.f123105c--;
                        } catch (Throwable unused) {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(C16394a.class.getName() + ".sizeOf() is reporting inconsistent results!");
    }

    /* JADX INFO: renamed from: a */
    public final Collection<String> m112472a() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f123103a.keySet());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m112473a(String str) {
        JSONObject jSONObject;
        if (str == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            jSONObject = this.f123103a.get(str);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m112474a(String str, JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f123105c++;
                if (this.f123103a.put(str, jSONObject) != null) {
                    this.f123105c--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m112471a(this.f123104b);
        return true;
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxSize=%d]", Integer.valueOf(this.f123104b));
    }
}
