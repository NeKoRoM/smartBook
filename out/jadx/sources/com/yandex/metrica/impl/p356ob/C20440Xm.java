package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import com.json.C14170v8;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Xm */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"all"})
public class C20440Xm<K, V> {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap<K, V> f146786a;

    /* JADX INFO: renamed from: b */
    private int f146787b;

    /* JADX INFO: renamed from: c */
    private int f146788c;

    /* JADX INFO: renamed from: d */
    private int f146789d;

    /* JADX INFO: renamed from: e */
    private int f146790e;

    /* JADX INFO: renamed from: f */
    private int f146791f;

    /* JADX INFO: renamed from: g */
    private int f146792g;

    public C20440Xm(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f146788c = i3;
        this.f146786a = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX INFO: renamed from: a */
    private void m131610a(int i3) {
        Map.Entry<K, V> next;
        while (this.f146787b > i3 && !this.f146786a.isEmpty() && (next = this.f146786a.entrySet().iterator().next()) != null) {
            K key = next.getKey();
            V value = next.getValue();
            this.f146786a.remove(key);
            this.f146787b -= m131611b(key, value);
            this.f146790e++;
        }
        if (this.f146787b < 0 || (this.f146786a.isEmpty() && this.f146787b != 0)) {
            throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private int m131611b(K k3, V v2) {
        int length = C20196O2.m130864c(((C20438Xk) k3).f146784b).length + 12;
        if (length >= 0) {
            return length;
        }
        throw new IllegalStateException("Negative size: " + k3 + C14170v8.i.f104242b + v2);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized V m131612a(K k3) {
        V v2 = this.f146786a.get(k3);
        if (v2 != null) {
            this.f146791f++;
            return v2;
        }
        this.f146792g++;
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized V m131613a(K k3, V v2) {
        V vPut;
        try {
            this.f146789d++;
            this.f146787b += m131611b(k3, v2);
            vPut = this.f146786a.put(k3, v2);
            if (vPut != null) {
                this.f146787b -= m131611b(k3, vPut);
            }
            m131610a(this.f146788c);
        } catch (Throwable th) {
            throw th;
        }
        return vPut;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m131614a() {
        m131610a(-1);
    }

    public final synchronized String toString() {
        int i3;
        int i4;
        try {
            i3 = this.f146791f;
            i4 = this.f146792g + i3;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f146788c), Integer.valueOf(this.f146791f), Integer.valueOf(this.f146792g), Integer.valueOf(i4 != 0 ? (i3 * 100) / i4 : 0));
    }
}
