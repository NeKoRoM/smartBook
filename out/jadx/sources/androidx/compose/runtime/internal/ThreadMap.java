package androidx.compose.runtime.internal;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Landroidx/compose/runtime/internal/ThreadMap;", "", "", "size", "", "keys", "", "values", "<init>", "(I[J[Ljava/lang/Object;)V", "", C14170v8.h.f104159W, "a", "(J)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)Ljava/lang/Object;", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JLjava/lang/Object;)Z", "c", "(JLjava/lang/Object;)Landroidx/compose/runtime/internal/ThreadMap;", "I", "[J", "[Ljava/lang/Object;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ThreadMap {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long[] keys;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Object[] values;

    public ThreadMap(int i3, long[] jArr, Object[] objArr) {
        this.size = i3;
        this.keys = jArr;
        this.values = objArr;
    }

    /* JADX INFO: renamed from: a */
    private final int m16541a(long key) {
        int i3 = this.size - 1;
        if (i3 == -1) {
            return -1;
        }
        int i4 = 0;
        if (i3 == 0) {
            long j3 = this.keys[0];
            if (j3 == key) {
                return 0;
            }
            return j3 > key ? -2 : -1;
        }
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            long j4 = this.keys[i5] - key;
            if (j4 < 0) {
                i4 = i5 + 1;
            } else {
                if (j4 <= 0) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    /* JADX INFO: renamed from: b */
    public final Object m16542b(long key) {
        int iM16541a = m16541a(key);
        if (iM16541a >= 0) {
            return this.values[iM16541a];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final ThreadMap m16543c(long key, Object value) {
        int i3 = this.size;
        int i4 = 0;
        int i5 = 0;
        for (Object obj : this.values) {
            if (obj != null) {
                i5++;
            }
        }
        int i6 = i5 + 1;
        long[] jArr = new long[i6];
        Object[] objArr = new Object[i6];
        if (i6 > 1) {
            int i7 = 0;
            while (i4 < i6 && i7 < i3) {
                long j3 = this.keys[i7];
                Object obj2 = this.values[i7];
                if (j3 > key) {
                    jArr[i4] = key;
                    objArr[i4] = value;
                    i4++;
                    break;
                }
                if (obj2 != null) {
                    jArr[i4] = j3;
                    objArr[i4] = obj2;
                    i4++;
                }
                i7++;
            }
            if (i7 == i3) {
                jArr[i5] = key;
                objArr[i5] = value;
            } else {
                while (i4 < i6) {
                    long j4 = this.keys[i7];
                    Object obj3 = this.values[i7];
                    if (obj3 != null) {
                        jArr[i4] = j4;
                        objArr[i4] = obj3;
                        i4++;
                    }
                    i7++;
                }
            }
        } else {
            jArr[0] = key;
            objArr[0] = value;
        }
        return new ThreadMap(i6, jArr, objArr);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m16544d(long key, Object value) {
        int iM16541a = m16541a(key);
        if (iM16541a < 0) {
            return false;
        }
        this.values[iM16541a] = value;
        return true;
    }
}
