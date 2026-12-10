package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J \u0010\u0018\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Landroidx/collection/MutableLongIntMap;", "Landroidx/collection/LongIntMap;", "", "initialCapacity", "<init>", "(I)V", "", "l", "capacity", CampaignEx.JSON_KEY_AD_K, "j", "()V", "", C14170v8.h.f104159W, "i", "(J)I", "hash1", "h", "(I)I", "f", "g", "newCapacity", "m", "value", C13832nb.f102296q, "(JI)V", "I", "growthLimit", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableLongIntMap extends LongIntMap {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int growthLimit;

    public MutableLongIntMap(int i3) {
        super(null);
        if (!(i3 >= 0)) {
            RuntimeHelpersKt.m2670a("Capacity must be a positive value.");
        }
        m2426l(ScatterMapKt.m2611g(i3));
    }

    public /* synthetic */ MutableLongIntMap(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 6 : i3);
    }

    /* JADX INFO: renamed from: f */
    private final void m2420f() {
        if (this._capacity <= 8 || Long.compare(ULong.m150752b(ULong.m150752b(this._size) * 32) ^ Long.MIN_VALUE, ULong.m150752b(ULong.m150752b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            m2427m(ScatterMapKt.m2609e(this._capacity));
        } else {
            m2421g();
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m2421g() {
        long[] jArr;
        int i3;
        int i4;
        long[] jArr2 = this.metadata;
        int i5 = this._capacity;
        long[] jArr3 = this.keys;
        int[] iArr = this.values;
        ScatterMapKt.m2605a(jArr2, i5);
        char c3 = 0;
        int i6 = 0;
        int iM2606b = -1;
        while (i6 != i5) {
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j3 = (jArr2[i7] >> i8) & 255;
            if (j3 == 128) {
                iM2606b = i6;
                i6++;
            } else {
                if (j3 == 254) {
                    int iM42684a = AbstractC3742q.m42684a(jArr3[i6]) * (-862048943);
                    int i9 = iM42684a ^ (iM42684a << 16);
                    int i10 = i9 >>> 7;
                    int iM2422h = m2422h(i10);
                    int i11 = i10 & i5;
                    if (((iM2422h - i11) & i5) / 8 == ((i6 - i11) & i5) / 8) {
                        jArr2[i7] = (((long) (i9 & 127)) << i8) | ((~(255 << i8)) & jArr2[i7]);
                        jArr2[ArraysKt.m151006v0(jArr2)] = (jArr2[c3] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i12 = iM2422h >> 3;
                        long j4 = jArr2[i12];
                        int i13 = (iM2422h & 7) << 3;
                        if (((j4 >> i13) & 255) == 128) {
                            int i14 = i6;
                            jArr = jArr3;
                            jArr2[i12] = (j4 & (~(255 << i13))) | (((long) (i9 & 127)) << i13);
                            jArr2[i7] = (jArr2[i7] & (~(255 << i8))) | (128 << i8);
                            jArr[iM2422h] = jArr[i14];
                            jArr[i14] = 0;
                            iArr[iM2422h] = iArr[i14];
                            iArr[i14] = 0;
                            i4 = i14;
                            iM2606b = i4;
                            i3 = i5;
                        } else {
                            int i15 = i5;
                            jArr = jArr3;
                            int i16 = i6;
                            jArr2[i12] = (((long) (i9 & 127)) << i13) | (j4 & (~(255 << i13)));
                            if (iM2606b == -1) {
                                i3 = i15;
                                iM2606b = ScatterMapKt.m2606b(jArr2, i16 + 1, i3);
                            } else {
                                i3 = i15;
                            }
                            jArr[iM2606b] = jArr[iM2422h];
                            jArr[iM2422h] = jArr[i16];
                            jArr[i16] = jArr[iM2606b];
                            iArr[iM2606b] = iArr[iM2422h];
                            iArr[iM2422h] = iArr[i16];
                            iArr[i16] = iArr[iM2606b];
                            i4 = i16 - 1;
                        }
                        c3 = 0;
                        jArr2[ArraysKt.m151006v0(jArr2)] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                        i6 = i4 + 1;
                        i5 = i3;
                        jArr3 = jArr;
                    }
                }
                i6++;
            }
        }
        m2424j();
    }

    /* JADX INFO: renamed from: h */
    private final int m2422h(int hash1) {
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

    /* JADX INFO: renamed from: i */
    private final int m2423i(long key) {
        int iM42684a = AbstractC3742q.m42684a(key) * (-862048943);
        int i3 = iM42684a ^ (iM42684a << 16);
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
            int i11 = i8;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                if (this.keys[iNumberOfTrailingZeros] == key) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iM2422h = m2422h(i4);
                if (this.growthLimit == 0 && ((this.metadata[iM2422h >> 3] >> ((iM2422h & 7) << 3)) & 255) != 254) {
                    m2420f();
                    iM2422h = m2422h(i4);
                }
                this._size++;
                int i12 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i13 = iM2422h >> 3;
                long j7 = jArr2[i13];
                int i14 = (iM2422h & 7) << 3;
                this.growthLimit = i12 - (((j7 >> i14) & 255) == 128 ? 1 : 0);
                int i15 = this._capacity;
                long j8 = ((~(255 << i14)) & j7) | (j4 << i14);
                jArr2[i13] = j8;
                jArr2[(((iM2422h - 7) & i15) + (i15 & 7)) >> 3] = j8;
                return ~iM2422h;
            }
            i8 = i11 + 8;
            i7 = (i7 + i8) & i6;
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m2424j() {
        this.growthLimit = ScatterMapKt.m2607c(get_capacity()) - this._size;
    }

    /* JADX INFO: renamed from: k */
    private final void m2425k(int capacity) {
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
        m2424j();
    }

    /* JADX INFO: renamed from: l */
    private final void m2426l(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, ScatterMapKt.m2610f(initialCapacity)) : 0;
        this._capacity = iMax;
        m2425k(iMax);
        this.keys = new long[iMax];
        this.values = new int[iMax];
    }

    /* JADX INFO: renamed from: m */
    private final void m2427m(int newCapacity) {
        MutableLongIntMap mutableLongIntMap = this;
        long[] jArr = mutableLongIntMap.metadata;
        long[] jArr2 = mutableLongIntMap.keys;
        int[] iArr = mutableLongIntMap.values;
        int i3 = mutableLongIntMap._capacity;
        m2426l(newCapacity);
        long[] jArr3 = mutableLongIntMap.metadata;
        long[] jArr4 = mutableLongIntMap.keys;
        int[] iArr2 = mutableLongIntMap.values;
        int i4 = mutableLongIntMap._capacity;
        int i5 = 0;
        while (i5 < i3) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                long j3 = jArr2[i5];
                int iM42684a = AbstractC3742q.m42684a(j3) * (-862048943);
                int i6 = iM42684a ^ (iM42684a << 16);
                int iM2422h = mutableLongIntMap.m2422h(i6 >>> 7);
                long j4 = i6 & 127;
                int i7 = iM2422h >> 3;
                int i8 = (iM2422h & 7) << 3;
                long j5 = (jArr3[i7] & (~(255 << i8))) | (j4 << i8);
                jArr3[i7] = j5;
                jArr3[(((iM2422h - 7) & i4) + (i4 & 7)) >> 3] = j5;
                jArr4[iM2422h] = j3;
                iArr2[iM2422h] = iArr[i5];
            }
            i5++;
            mutableLongIntMap = this;
            jArr = jArr;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m2428n(long key, int value) {
        int iM2423i = m2423i(key);
        if (iM2423i < 0) {
            iM2423i = ~iM2423i;
        }
        this.keys[iM2423i] = key;
        this.values[iM2423i] = value;
    }
}
