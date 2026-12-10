package androidx.compose.p005ui.text.caches;

import androidx.compose.runtime.internal.StabilityInferred;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0017\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\rJ\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u001e\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(R\"\u0010-\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\r\"\u0004\b,\u0010\u0007¨\u0006."}, m150671d2 = {"Landroidx/compose/ui/text/caches/SimpleArrayMap;", "K", "V", "", "", "capacity", "<init>", "(I)V", C14170v8.h.f104159W, "hash", "c", "(Ljava/lang/Object;I)I", "e", "()I", "", "a", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Object;", "index", "g", "(I)Ljava/lang/Object;", "i", "f", "()Z", "value", "h", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "other", "equals", "hashCode", "", "toString", "()Ljava/lang/String;", "", "[I", "hashes", "", "[Ljava/lang/Object;", "keyValues", "I", "get_size", "set_size", "_size", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SimpleArrayMap<K, V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int[] hashes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object[] keyValues;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int _size;

    public SimpleArrayMap(int i3) {
        if (i3 == 0) {
            this.hashes = ContainerHelpersKt.f30067a;
            this.keyValues = ContainerHelpersKt.f30068b;
        } else {
            this.hashes = new int[i3];
            this.keyValues = new Object[i3 << 1];
        }
        this._size = 0;
    }

    public /* synthetic */ SimpleArrayMap(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m22729a(Object key) {
        return m22732d(key) >= 0;
    }

    /* JADX INFO: renamed from: b */
    public final Object m22730b(Object key) {
        int iM22732d = m22732d(key);
        if (iM22732d >= 0) {
            return this.keyValues[(iM22732d << 1) + 1];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    protected final int m22731c(Object key, int hash) {
        int i3 = this._size;
        if (i3 == 0) {
            return -1;
        }
        int iM22718a = ContainerHelpersKt.m22718a(this.hashes, i3, hash);
        if (iM22718a < 0 || Intrinsics.m151739e(key, this.keyValues[iM22718a << 1])) {
            return iM22718a;
        }
        int i4 = iM22718a + 1;
        while (i4 < i3 && this.hashes[i4] == hash) {
            if (Intrinsics.m151739e(key, this.keyValues[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iM22718a - 1; i5 >= 0 && this.hashes[i5] == hash; i5--) {
            if (Intrinsics.m151739e(key, this.keyValues[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    /* JADX INFO: renamed from: d */
    public final int m22732d(Object key) {
        return key == null ? m22733e() : m22731c(key, key.hashCode());
    }

    /* JADX INFO: renamed from: e */
    protected final int m22733e() {
        int i3 = this._size;
        if (i3 == 0) {
            return -1;
        }
        int iM22718a = ContainerHelpersKt.m22718a(this.hashes, i3, 0);
        if (iM22718a < 0 || this.keyValues[iM22718a << 1] == null) {
            return iM22718a;
        }
        int i4 = iM22718a + 1;
        while (i4 < i3 && this.hashes[i4] == 0) {
            if (this.keyValues[i4 << 1] == null) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iM22718a - 1; i5 >= 0 && this.hashes[i5] == 0; i5--) {
            if (this.keyValues[i5 << 1] == null) {
                return i5;
            }
        }
        return ~i4;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        try {
            if (other instanceof SimpleArrayMap) {
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) other;
                int i3 = this._size;
                if (i3 != simpleArrayMap._size) {
                    return false;
                }
                for (int i4 = 0; i4 < i3; i4++) {
                    Object objM22735g = m22735g(i4);
                    Object objM22737i = m22737i(i4);
                    Object objM22730b = simpleArrayMap.m22730b(objM22735g);
                    if (objM22737i == null) {
                        if (objM22730b != null || !simpleArrayMap.m22729a(objM22735g)) {
                            return false;
                        }
                    } else if (!Intrinsics.m151739e(objM22737i, objM22730b)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(other instanceof Map) || this._size != ((Map) other).size()) {
                return false;
            }
            int i5 = this._size;
            for (int i6 = 0; i6 < i5; i6++) {
                Object objM22735g2 = m22735g(i6);
                Object objM22737i2 = m22737i(i6);
                Object obj = ((Map) other).get(objM22735g2);
                if (objM22737i2 == null) {
                    if (obj != null || !((Map) other).containsKey(objM22735g2)) {
                        return false;
                    }
                } else if (!Intrinsics.m151739e(objM22737i2, obj)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m22734f() {
        return this._size <= 0;
    }

    /* JADX INFO: renamed from: g */
    public final Object m22735g(int index) {
        return this.keyValues[index << 1];
    }

    /* JADX INFO: renamed from: h */
    public final Object m22736h(Object key, Object value) {
        int iHashCode;
        int iM22731c;
        int i3 = this._size;
        if (key == null) {
            iM22731c = m22733e();
            iHashCode = 0;
        } else {
            iHashCode = key.hashCode();
            iM22731c = m22731c(key, iHashCode);
        }
        if (iM22731c >= 0) {
            int i4 = (iM22731c << 1) + 1;
            Object[] objArr = this.keyValues;
            Object obj = objArr[i4];
            objArr[i4] = value;
            return obj;
        }
        int i5 = ~iM22731c;
        int[] iArr = this.hashes;
        if (i3 >= iArr.length) {
            int i6 = 8;
            if (i3 >= 8) {
                i6 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i6 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i6);
            Intrinsics.m151743i(iArrCopyOf, "copyOf(this, newSize)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.keyValues, i6 << 1);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
            this.keyValues = objArrCopyOf;
            if (i3 != this._size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i5 < i3) {
            int[] iArr2 = this.hashes;
            int i7 = i5 + 1;
            ArraysKt.m150876m(iArr2, iArr2, i7, i5, i3);
            Object[] objArr2 = this.keyValues;
            ArraysKt.m150878o(objArr2, objArr2, i7 << 1, i5 << 1, this._size << 1);
        }
        int i8 = this._size;
        if (i3 == i8) {
            int[] iArr3 = this.hashes;
            if (i5 < iArr3.length) {
                iArr3[i5] = iHashCode;
                Object[] objArr3 = this.keyValues;
                int i9 = i5 << 1;
                objArr3[i9] = key;
                objArr3[i9 + 1] = value;
                this._size = i8 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.keyValues;
        int i3 = this._size;
        int i4 = 1;
        int i5 = 0;
        int iHashCode = 0;
        while (i5 < i3) {
            Object obj = objArr[i4];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i5];
            i5++;
            i4 += 2;
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final Object m22737i(int index) {
        return this.keyValues[(index << 1) + 1];
    }

    public String toString() {
        if (m22734f()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this._size * 28);
        sb.append('{');
        int i3 = this._size;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object objM22735g = m22735g(i4);
            if (objM22735g != this) {
                sb.append(objM22735g);
            } else {
                sb.append("(this Map)");
            }
            sb.append(C13832nb.f102278T);
            Object objM22737i = m22737i(i4);
            if (objM22737i != this) {
                sb.append(objM22737i);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
