package com.bytedance.sdk.component.p138wN.p140tN.YFl;

import android.util.Log;
import com.json.C14170v8;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.component.wN.tN.YFl.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C6213tN<K, V> {
    private int AlY;
    private int DSW;

    /* JADX INFO: renamed from: Sg */
    private int f64859Sg;
    private final LinkedHashMap<K, SoftReference<V>> YFl;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private int f64860tN;

    /* JADX INFO: renamed from: vc */
    private int f64861vc;

    /* JADX INFO: renamed from: wN */
    private int f64862wN;

    public C6213tN(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f64860tN = i3;
        this.YFl = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX INFO: renamed from: tN */
    private int m57765tN(K k3, V v2) {
        int iMo57743Sg = mo57743Sg(k3, v2);
        if (iMo57743Sg >= 0) {
            return iMo57743Sg;
        }
        throw new IllegalStateException("Negative size: " + k3 + C14170v8.i.f104242b + v2);
    }

    /* JADX INFO: renamed from: Sg */
    protected int mo57743Sg(K k3, V v2) {
        return 1;
    }

    /* JADX INFO: renamed from: Sg */
    protected V m57766Sg(K k3) {
        return null;
    }

    public final V YFl(K k3) {
        V v2;
        if (k3 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                SoftReference<V> softReference = this.YFl.get(k3);
                if (softReference != null) {
                    v2 = softReference.get();
                    if (v2 != null) {
                        this.DSW++;
                        return v2;
                    }
                    this.YFl.remove(k3);
                } else {
                    v2 = null;
                }
                this.qsH++;
                V vM57766Sg = m57766Sg(k3);
                if (vM57766Sg == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f64862wN++;
                        SoftReference<V> softReferencePut = this.YFl.put(k3, new SoftReference<>(vM57766Sg));
                        if (softReferencePut != null) {
                            v2 = softReferencePut.get();
                        }
                        if (v2 != null) {
                            this.YFl.put(k3, softReferencePut);
                        } else {
                            this.f64859Sg += m57765tN(k3, vM57766Sg);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (v2 != null) {
                    return v2;
                }
                YFl(this.f64860tN);
                return vM57766Sg;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final V YFl(K k3, V v2) {
        V v3;
        if (k3 == null || v2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.AlY++;
                this.f64859Sg += m57765tN(k3, v2);
                SoftReference<V> softReferencePut = this.YFl.put(k3, new SoftReference<>(v2));
                if (softReferencePut != null) {
                    v3 = softReferencePut.get();
                    if (v3 != null) {
                        this.f64859Sg -= m57765tN(k3, v3);
                    }
                } else {
                    v3 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        YFl(this.f64860tN);
        return v3;
    }

    public void YFl(int i3) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.f64859Sg < 0 || (this.YFl.isEmpty() && this.f64859Sg != 0)) {
                        break;
                        break;
                    }
                    if (this.f64859Sg <= i3) {
                        return;
                    }
                    Map.Entry<K, SoftReference<V>> next = this.YFl.entrySet().iterator().next();
                    if (next == null) {
                        return;
                    }
                    K key = next.getKey();
                    SoftReference<V> value = next.getValue();
                    this.YFl.remove(key);
                    if (value != null) {
                        this.f64859Sg -= m57765tN(key, value.get());
                    }
                    this.f64861vc++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Log.e("LruCache", "oom maybe occured, clear cache. size= " + this.f64859Sg + ", maxSize: " + i3);
        this.f64859Sg = 0;
        this.YFl.clear();
    }

    public final synchronized String toString() {
        int i3;
        int i4;
        try {
            i3 = this.DSW;
            i4 = this.qsH + i3;
        } catch (Throwable th) {
            throw th;
        }
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f64860tN), Integer.valueOf(this.DSW), Integer.valueOf(this.qsH), Integer.valueOf(i4 != 0 ? (i3 * 100) / i4 : 0));
    }
}
