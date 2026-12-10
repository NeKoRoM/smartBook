package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J \u0010\u0019\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Landroidx/collection/MutableObjectLongMap;", "K", "Landroidx/collection/ObjectLongMap;", "", "initialCapacity", "<init>", "(I)V", "", C13832nb.f102296q, "capacity", "m", "l", "()V", C14170v8.h.f104159W, CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/Object;)I", "hash1", "j", "(I)I", "h", "i", "newCapacity", "o", "", "value", TtmlNode.TAG_P, "(Ljava/lang/Object;J)V", "f", "I", "growthLimit", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableObjectLongMap<K> extends ObjectLongMap<K> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int growthLimit;

    public MutableObjectLongMap(int i3) {
        super(null);
        if (!(i3 >= 0)) {
            RuntimeHelpersKt.m2670a("Capacity must be a positive value.");
        }
        m2501n(ScatterMapKt.m2611g(i3));
    }

    public /* synthetic */ MutableObjectLongMap(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 6 : i3);
    }

    /* JADX INFO: renamed from: h */
    private final void m2495h() {
        if (this._capacity <= 8 || Long.compare(ULong.m150752b(ULong.m150752b(this._size) * 32) ^ Long.MIN_VALUE, ULong.m150752b(ULong.m150752b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            m2502o(ScatterMapKt.m2609e(this._capacity));
        } else {
            m2496i();
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m2496i() {
        Object[] objArr;
        int i3;
        int i4;
        long[] jArr = this.metadata;
        int i5 = this._capacity;
        Object[] objArr2 = this.keys;
        long[] jArr2 = this.values;
        ScatterMapKt.m2605a(jArr, i5);
        char c3 = 0;
        int i6 = 0;
        int iM2606b = -1;
        while (i6 != i5) {
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j3 = (jArr[i7] >> i8) & 255;
            if (j3 == 128) {
                iM2606b = i6;
                i6++;
            } else {
                if (j3 == 254) {
                    Object obj = objArr2[i6];
                    int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                    int i9 = iHashCode ^ (iHashCode << 16);
                    int i10 = i9 >>> 7;
                    int iM2497j = m2497j(i10);
                    int i11 = i10 & i5;
                    if (((iM2497j - i11) & i5) / 8 == ((i6 - i11) & i5) / 8) {
                        jArr[i7] = (((long) (i9 & 127)) << i8) | ((~(255 << i8)) & jArr[i7]);
                        jArr[ArraysKt.m151006v0(jArr)] = (jArr[c3] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i12 = iM2497j >> 3;
                        long j4 = jArr[i12];
                        int i13 = (iM2497j & 7) << 3;
                        if (((j4 >> i13) & 255) == 128) {
                            int i14 = i6;
                            objArr = objArr2;
                            jArr[i12] = (j4 & (~(255 << i13))) | (((long) (i9 & 127)) << i13);
                            jArr[i7] = (jArr[i7] & (~(255 << i8))) | (128 << i8);
                            objArr[iM2497j] = objArr[i14];
                            objArr[i14] = null;
                            jArr2[iM2497j] = jArr2[i14];
                            jArr2[i14] = 0;
                            i4 = i14;
                            iM2606b = i4;
                            i3 = i5;
                        } else {
                            int i15 = i5;
                            objArr = objArr2;
                            int i16 = i6;
                            jArr[i12] = (((long) (i9 & 127)) << i13) | (j4 & (~(255 << i13)));
                            if (iM2606b == -1) {
                                i3 = i15;
                                iM2606b = ScatterMapKt.m2606b(jArr, i16 + 1, i3);
                            } else {
                                i3 = i15;
                            }
                            objArr[iM2606b] = objArr[iM2497j];
                            objArr[iM2497j] = objArr[i16];
                            objArr[i16] = objArr[iM2606b];
                            jArr2[iM2606b] = jArr2[iM2497j];
                            jArr2[iM2497j] = jArr2[i16];
                            jArr2[i16] = jArr2[iM2606b];
                            i4 = i16 - 1;
                        }
                        c3 = 0;
                        jArr[ArraysKt.m151006v0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                        i6 = i4 + 1;
                        i5 = i3;
                        objArr2 = objArr;
                    }
                }
                i6++;
            }
        }
        m2499l();
    }

    /* JADX INFO: renamed from: j */
    private final int m2497j(int hash1) {
        int i3 = this._capacity;
        int i4 = hash1 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j3 = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j4 = j3 & ((~j3) << 7) & (-9187201950435737472L);
            if (j4 != 0) {
                return (i4 + (Long.numberOfTrailingZeros(j4) >> 3)) & i3;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    /* JADX INFO: renamed from: k */
    private final int m2498k(Object key) {
        int iHashCode = (key != null ? key.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this._capacity;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = i5;
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                if (Intrinsics.m151739e(this.keys[iNumberOfTrailingZeros], key)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iM2497j = m2497j(i4);
                if (this.growthLimit == 0 && ((this.metadata[iM2497j >> 3] >> ((iM2497j & 7) << 3)) & 255) != 254) {
                    m2495h();
                    iM2497j = m2497j(i4);
                }
                this._size++;
                int i12 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i13 = iM2497j >> 3;
                long j7 = jArr2[i13];
                int i14 = (iM2497j & 7) << 3;
                this.growthLimit = i12 - (((j7 >> i14) & 255) == 128 ? 1 : 0);
                int i15 = this._capacity;
                long j8 = ((~(255 << i14)) & j7) | (j4 << i14);
                jArr2[i13] = j8;
                jArr2[(((iM2497j - 7) & i15) + (i15 & 7)) >> 3] = j8;
                return ~iM2497j;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m2499l() {
        this.growthLimit = ScatterMapKt.m2607c(get_capacity()) - this._size;
    }

    /* JADX INFO: renamed from: m */
    private final void m2500m(int capacity) {
        long[] jArr;
        if (capacity == 0) {
            jArr = ScatterMapKt.f4180a;
        } else {
            jArr = new long[((capacity + 15) & (-8)) >> 3];
            ArraysKt.m150847B(jArr, -9187201950435737472L, 0, 0, 6, null);
        }
        this.metadata = jArr;
        int i3 = capacity >> 3;
        long j3 = 255 << ((capacity & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j3)) | j3;
        m2499l();
    }

    /* JADX INFO: renamed from: n */
    private final void m2501n(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, ScatterMapKt.m2610f(initialCapacity)) : 0;
        this._capacity = iMax;
        m2500m(iMax);
        this.keys = new Object[iMax];
        this.values = new long[iMax];
    }

    /* JADX INFO: renamed from: o */
    private final void m2502o(int newCapacity) {
        int i3;
        long[] jArr = this.metadata;
        Object[] objArr = this.keys;
        long[] jArr2 = this.values;
        int i4 = this._capacity;
        m2501n(newCapacity);
        long[] jArr3 = this.metadata;
        Object[] objArr2 = this.keys;
        long[] jArr4 = this.values;
        int i5 = this._capacity;
        int i6 = 0;
        while (i6 < i4) {
            if (((jArr[i6 >> 3] >> ((i6 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i6];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int iM2497j = m2497j(i7 >>> 7);
                i3 = i6;
                long j3 = i7 & 127;
                int i8 = iM2497j >> 3;
                int i9 = (iM2497j & 7) << 3;
                long j4 = (j3 << i9) | (jArr3[i8] & (~(255 << i9)));
                jArr3[i8] = j4;
                jArr3[(((iM2497j - 7) & i5) + (i5 & 7)) >> 3] = j4;
                objArr2[iM2497j] = obj;
                jArr4[iM2497j] = jArr2[i3];
            } else {
                i3 = i6;
            }
            i6 = i3 + 1;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m2503p(Object key, long value) {
        int iM2498k = m2498k(key);
        if (iM2498k < 0) {
            iM2498k = ~iM2498k;
        }
        this.keys[iM2498k] = key;
        this.values[iM2498k] = value;
    }
}
