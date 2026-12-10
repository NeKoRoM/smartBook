package androidx.compose.p005ui.text.caches;

import androidx.compose.p005ui.text.platform.Synchronization_jvmKt;
import androidx.compose.p005ui.text.platform.SynchronizedObject;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0007J\u0017\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\rJ1\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u00012\b\u0010\u0016\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0019\u0010\rJ\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u001a\u0010\u000bJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R0\u0010%\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010$R$\u0010)\u001a\u0012\u0012\u0004\u0012\u00028\u00000&j\b\u0012\u0004\u0012\u00028\u0000`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010(R$\u0010.\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00048G@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010-R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010+R\u0016\u00100\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010+R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010+R\u0016\u00102\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010+R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010+¨\u00064"}, m150671d2 = {"Landroidx/compose/ui/text/caches/LruCache;", "K", "V", "", "", "maxSize", "<init>", "(I)V", C14170v8.h.f104159W, "value", "g", "(Ljava/lang/Object;Ljava/lang/Object;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Ljava/lang/Object;", "e", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "j", "f", "", "evicted", "oldValue", "newValue", "c", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "i", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "a", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "monitor", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "map", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "Ljava/util/LinkedHashSet;", "keySet", "<set-?>", "I", "h", "()I", "size", "putCount", "createCount", "evictionCount", "hitCount", "missCount", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class LruCache<K, V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SynchronizedObject monitor = Synchronization_jvmKt.m23240a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HashMap map;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LinkedHashSet keySet;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int maxSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int putCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int createCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int evictionCount;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int hitCount;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int missCount;

    public LruCache(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.maxSize = i3;
        this.map = new HashMap(0, 0.75f);
        this.keySet = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: g */
    private final int m22720g(Object key, Object value) {
        int iM22727i = m22727i(key, value);
        if (iM22727i >= 0) {
            return iM22727i;
        }
        throw new IllegalStateException(("Negative size: " + key + C13832nb.f102278T + value).toString());
    }

    /* JADX INFO: renamed from: b */
    protected Object m22721b(Object key) {
        return null;
    }

    /* JADX INFO: renamed from: c */
    protected void m22722c(boolean evicted, Object key, Object oldValue, Object newValue) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final Object m22723d(Object key) {
        synchronized (this.monitor) {
            Object obj = this.map.get(key);
            if (obj != null) {
                this.keySet.remove(key);
                this.keySet.add(key);
                this.hitCount++;
                return obj;
            }
            this.missCount++;
            Object objM22721b = m22721b(key);
            if (objM22721b == null) {
                return null;
            }
            synchronized (this.monitor) {
                try {
                    this.createCount++;
                    Object objPut = this.map.put(key, objM22721b);
                    this.keySet.remove(key);
                    this.keySet.add(key);
                    if (objPut != null) {
                        this.map.put(key, objPut);
                        obj = objPut;
                    } else {
                        this.size = m22726h() + m22720g(key, objM22721b);
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (obj != null) {
                m22722c(false, key, objM22721b, obj);
                return obj;
            }
            m22728j(this.maxSize);
            return objM22721b;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m22724e(Object key, Object value) {
        Object objPut;
        if (key == null || value == null) {
            throw null;
        }
        synchronized (this.monitor) {
            try {
                this.putCount++;
                this.size = m22726h() + m22720g(key, value);
                objPut = this.map.put(key, value);
                if (objPut != null) {
                    this.size = m22726h() - m22720g(key, objPut);
                }
                if (this.keySet.contains(key)) {
                    this.keySet.remove(key);
                }
                this.keySet.add(key);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objPut != null) {
            m22722c(false, key, objPut, value);
        }
        m22728j(this.maxSize);
        return objPut;
    }

    /* JADX INFO: renamed from: f */
    public final Object m22725f(Object key) {
        Object objRemove;
        key.getClass();
        synchronized (this.monitor) {
            try {
                objRemove = this.map.remove(key);
                this.keySet.remove(key);
                if (objRemove != null) {
                    this.size = m22726h() - m22720g(key, objRemove);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objRemove != null) {
            m22722c(false, key, objRemove, null);
        }
        return objRemove;
    }

    /* JADX INFO: renamed from: h */
    public final int m22726h() {
        int i3;
        synchronized (this.monitor) {
            i3 = this.size;
        }
        return i3;
    }

    /* JADX INFO: renamed from: i */
    protected int m22727i(Object key, Object value) {
        return 1;
    }

    /* JADX INFO: renamed from: j */
    public void m22728j(int maxSize) {
        Object objT0;
        Object obj;
        while (true) {
            synchronized (this.monitor) {
                try {
                    if (m22726h() >= 0 && (!this.map.isEmpty() || m22726h() == 0)) {
                        if (this.map.isEmpty() != this.keySet.isEmpty()) {
                            break;
                        }
                        if (m22726h() <= maxSize || this.map.isEmpty()) {
                            objT0 = null;
                            obj = null;
                        } else {
                            objT0 = CollectionsKt.m151146t0(this.keySet);
                            obj = this.map.get(objT0);
                            if (obj == null) {
                                throw new IllegalStateException("inconsistent state");
                            }
                            TypeIntrinsics.m151800d(this.map).remove(objT0);
                            TypeIntrinsics.m151797a(this.keySet).remove(objT0);
                            int iM22726h = m22726h();
                            Intrinsics.m151741g(objT0);
                            Intrinsics.m151741g(obj);
                            this.size = iM22726h - m22720g(objT0, obj);
                            this.evictionCount++;
                        }
                        Unit unit = Unit.f175455a;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objT0 == null && obj == null) {
                return;
            }
            Intrinsics.m151741g(objT0);
            Intrinsics.m151741g(obj);
            m22722c(true, objT0, obj, null);
        }
        throw new IllegalStateException("map/keySet size inconsistency");
    }

    public String toString() {
        String str;
        synchronized (this.monitor) {
            try {
                int i3 = this.hitCount;
                int i4 = this.missCount + i3;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i4 != 0 ? (i3 * 100) / i4 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
