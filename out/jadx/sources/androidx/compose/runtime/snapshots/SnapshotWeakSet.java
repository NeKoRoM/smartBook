package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.ActualJvm_jvmKt;
import androidx.compose.runtime.WeakReference;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0016\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR0\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001f0\u001e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/SnapshotWeakSet;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "<init>", "()V", "value", "", "hash", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;I)I", "midIndex", "valueHash", "c", "(ILjava/lang/Object;I)I", "", "a", "(Ljava/lang/Object;)Z", "I", "e", "()I", "g", "(I)V", "size", "", "[I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()[I", "setHashes$runtime_release", "([I)V", "hashes", "", "Landroidx/compose/runtime/WeakReference;", "[Landroidx/compose/runtime/WeakReference;", "f", "()[Landroidx/compose/runtime/WeakReference;", "setValues$runtime_release", "([Landroidx/compose/runtime/WeakReference;)V", "values", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SnapshotWeakSet<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int size;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] hashes = new int[16];

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private WeakReference[] values = new WeakReference[16];

    /* JADX INFO: renamed from: b */
    private final int m16854b(Object value, int hash) {
        int i3 = this.size - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = this.hashes[i5];
            if (i6 < hash) {
                i4 = i5 + 1;
            } else {
                if (i6 <= hash) {
                    WeakReference weakReference = this.values[i5];
                    return value == (weakReference != null ? weakReference.get() : null) ? i5 : m16855c(i5, value, hash);
                }
                i3 = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    /* JADX INFO: renamed from: c */
    private final int m16855c(int midIndex, Object value, int valueHash) {
        int i3 = midIndex - 1;
        while (true) {
            if (-1 >= i3 || this.hashes[i3] != valueHash) {
                break;
            }
            WeakReference weakReference = this.values[i3];
            if ((weakReference != null ? weakReference.get() : null) == value) {
                return i3;
            }
            i3--;
        }
        int i4 = midIndex + 1;
        int i5 = this.size;
        while (i4 < i5) {
            if (this.hashes[i4] != valueHash) {
                return -(i4 + 1);
            }
            WeakReference weakReference2 = this.values[i4];
            if ((weakReference2 != null ? weakReference2.get() : null) == value) {
                return i4;
            }
            i4++;
        }
        i4 = this.size;
        return -(i4 + 1);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m16856a(Object value) {
        int iM16854b;
        int i3 = this.size;
        int iM14853c = ActualJvm_jvmKt.m14853c(value);
        if (i3 > 0) {
            iM16854b = m16854b(value, iM14853c);
            if (iM16854b >= 0) {
                return false;
            }
        } else {
            iM16854b = -1;
        }
        int i4 = -(iM16854b + 1);
        WeakReference[] weakReferenceArr = this.values;
        int length = weakReferenceArr.length;
        if (i3 == length) {
            int i5 = length * 2;
            WeakReference[] weakReferenceArr2 = new WeakReference[i5];
            int[] iArr = new int[i5];
            int i6 = i4 + 1;
            ArraysKt.m150878o(weakReferenceArr, weakReferenceArr2, i6, i4, i3);
            ArraysKt.m150882s(this.values, weakReferenceArr2, 0, 0, i4, 6, null);
            ArraysKt.m150876m(this.hashes, iArr, i6, i4, i3);
            ArraysKt.m150881r(this.hashes, iArr, 0, 0, i4, 6, null);
            this.values = weakReferenceArr2;
            this.hashes = iArr;
        } else {
            int i7 = i4 + 1;
            ArraysKt.m150878o(weakReferenceArr, weakReferenceArr, i7, i4, i3);
            int[] iArr2 = this.hashes;
            ArraysKt.m150876m(iArr2, iArr2, i7, i4, i3);
        }
        this.values[i4] = new WeakReference(value);
        this.hashes[i4] = iM14853c;
        this.size++;
        return true;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int[] getHashes() {
        return this.hashes;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final WeakReference[] getValues() {
        return this.values;
    }

    /* JADX INFO: renamed from: g */
    public final void m16860g(int i3) {
        this.size = i3;
    }
}
