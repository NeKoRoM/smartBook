package com.bytedance.adsdk.p085Sg;

import com.json.C14170v8;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class pDU<K, V> {
    private int AlY;
    private int DSW;

    /* JADX INFO: renamed from: Sg */
    private int f63153Sg;
    private final LinkedHashMap<K, V> YFl;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private int f63154tN;

    /* JADX INFO: renamed from: vc */
    private int f63155vc;

    /* JADX INFO: renamed from: wN */
    private int f63156wN;

    public pDU(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f63154tN = i3;
        this.YFl = new LinkedHashMap<>(0, 0.75f, true);
    }

    /* JADX INFO: renamed from: tN */
    private int m56263tN(K k3, V v2) {
        int iM56264Sg = m56264Sg(k3, v2);
        if (iM56264Sg >= 0) {
            return iM56264Sg;
        }
        throw new IllegalStateException("Negative size: " + k3 + C14170v8.i.f104242b + v2);
    }

    /* JADX INFO: renamed from: Sg */
    protected int m56264Sg(K k3, V v2) {
        return 1;
    }

    /* JADX INFO: renamed from: Sg */
    protected V m56265Sg(K k3) {
        return null;
    }

    public final V YFl(K k3) {
        V vPut;
        if (k3 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                V v2 = this.YFl.get(k3);
                if (v2 != null) {
                    this.DSW++;
                    return v2;
                }
                this.qsH++;
                V vM56265Sg = m56265Sg(k3);
                if (vM56265Sg == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f63156wN++;
                        vPut = this.YFl.put(k3, vM56265Sg);
                        if (vPut != null) {
                            this.YFl.put(k3, vPut);
                        } else {
                            this.f63153Sg += m56263tN(k3, vM56265Sg);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (vPut != null) {
                    return vPut;
                }
                YFl(this.f63154tN);
                return vM56265Sg;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final V YFl(K k3, V v2) {
        V vPut;
        if (k3 == null || v2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.AlY++;
                this.f63153Sg += m56263tN(k3, v2);
                vPut = this.YFl.put(k3, v2);
                if (vPut != null) {
                    this.f63153Sg -= m56263tN(k3, vPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        YFl(this.f63154tN);
        return vPut;
    }

    public void YFl(int i3) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.f63153Sg < 0 || (this.YFl.isEmpty() && this.f63153Sg != 0)) {
                        break;
                    }
                    if (this.f63153Sg > i3 && !this.YFl.isEmpty()) {
                        Map.Entry<K, V> next = this.YFl.entrySet().iterator().next();
                        K key = next.getKey();
                        V value = next.getValue();
                        this.YFl.remove(key);
                        this.f63153Sg -= m56263tN(key, value);
                        this.f63155vc++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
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
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f63154tN), Integer.valueOf(this.DSW), Integer.valueOf(this.qsH), Integer.valueOf(i4 != 0 ? (i3 * 100) / i4 : 0));
    }
}
