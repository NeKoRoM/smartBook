package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u000bJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u000bJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001e¨\u0006 "}, m150671d2 = {"Landroidx/collection/MutableLongSet;", "Landroidx/collection/LongSet;", "", "initialCapacity", "<init>", "(I)V", "", CampaignEx.JSON_KEY_AD_K, "capacity", "j", "i", "()V", "index", C13832nb.f102296q, "", "element", "g", "(J)I", "hash1", "h", "(I)I", "e", "f", "newCapacity", "o", "l", "(J)V", "", "m", "(J)Z", "I", "growthLimit", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableLongSet extends LongSet {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int growthLimit;

    public MutableLongSet(int i3) {
        super(null);
        if (!(i3 >= 0)) {
            RuntimeHelpersKt.m2670a("Capacity must be a positive value.");
        }
        m2451k(ScatterMapKt.m2611g(i3));
    }

    /* JADX INFO: renamed from: e */
    private final void m2445e() {
        if (this._capacity <= 8 || Long.compare(ULong.m150752b(ULong.m150752b(this._size) * 32) ^ Long.MIN_VALUE, ULong.m150752b(ULong.m150752b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            m2453o(ScatterMapKt.m2609e(this._capacity));
        } else {
            m2446f();
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m2446f() {
        int i3;
        long[] jArr = this.metadata;
        int i4 = this._capacity;
        long[] jArr2 = this.elements;
        ScatterMapKt.m2605a(jArr, i4);
        char c3 = 0;
        int i5 = 0;
        int iM2606b = -1;
        while (i5 != i4) {
            int i6 = i5 >> 3;
            int i7 = (i5 & 7) << 3;
            long j3 = (jArr[i6] >> i7) & 255;
            if (j3 == 128) {
                iM2606b = i5;
                i5++;
            } else {
                if (j3 == 254) {
                    int iM42684a = AbstractC3742q.m42684a(jArr2[i5]) * (-862048943);
                    int i8 = iM42684a ^ (iM42684a << 16);
                    int i9 = i8 >>> 7;
                    int iM2448h = m2448h(i9);
                    int i10 = i9 & i4;
                    if (((iM2448h - i10) & i4) / 8 == ((i5 - i10) & i4) / 8) {
                        jArr[i6] = (((long) (i8 & 127)) << i7) | ((~(255 << i7)) & jArr[i6]);
                        jArr[ArraysKt.m151006v0(jArr)] = (jArr[c3] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i11 = iM2448h >> 3;
                        long j4 = jArr[i11];
                        int i12 = (iM2448h & 7) << 3;
                        if (((j4 >> i12) & 255) == 128) {
                            int i13 = i5;
                            jArr[i11] = (((long) (i8 & 127)) << i12) | (j4 & (~(255 << i12)));
                            jArr[i6] = (jArr[i6] & (~(255 << i7))) | (128 << i7);
                            jArr2[iM2448h] = jArr2[i13];
                            jArr2[i13] = 0;
                            i3 = i13;
                            iM2606b = i3;
                        } else {
                            int i14 = i5;
                            jArr[i11] = (((long) (i8 & 127)) << i12) | (j4 & (~(255 << i12)));
                            if (iM2606b == -1) {
                                iM2606b = ScatterMapKt.m2606b(jArr, i14 + 1, i4);
                            }
                            jArr2[iM2606b] = jArr2[iM2448h];
                            jArr2[iM2448h] = jArr2[i14];
                            jArr2[i14] = jArr2[iM2606b];
                            i3 = i14 - 1;
                        }
                        jArr[ArraysKt.m151006v0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                        i5 = i3 + 1;
                        c3 = 0;
                    }
                }
                i5++;
            }
        }
        m2449i();
    }

    /* JADX INFO: renamed from: g */
    private final int m2447g(long element) {
        int iM42684a = AbstractC3742q.m42684a(element) * (-862048943);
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
                if (this.elements[iNumberOfTrailingZeros] == element) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iM2448h = m2448h(i4);
                if (this.growthLimit == 0 && ((this.metadata[iM2448h >> 3] >> ((iM2448h & 7) << 3)) & 255) != 254) {
                    m2445e();
                    iM2448h = m2448h(i4);
                }
                this._size++;
                int i12 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i13 = iM2448h >> 3;
                long j7 = jArr2[i13];
                int i14 = (iM2448h & 7) << 3;
                this.growthLimit = i12 - (((j7 >> i14) & 255) == 128 ? 1 : 0);
                int i15 = this._capacity;
                long j8 = ((~(255 << i14)) & j7) | (j4 << i14);
                jArr2[i13] = j8;
                jArr2[(((iM2448h - 7) & i15) + (i15 & 7)) >> 3] = j8;
                return iM2448h;
            }
            i8 = i11 + 8;
            i7 = (i7 + i8) & i6;
        }
    }

    /* JADX INFO: renamed from: h */
    private final int m2448h(int hash1) {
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
    private final void m2449i() {
        this.growthLimit = ScatterMapKt.m2607c(get_capacity()) - this._size;
    }

    /* JADX INFO: renamed from: j */
    private final void m2450j(int capacity) {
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
        m2449i();
    }

    /* JADX INFO: renamed from: k */
    private final void m2451k(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, ScatterMapKt.m2610f(initialCapacity)) : 0;
        this._capacity = iMax;
        m2450j(iMax);
        this.elements = new long[iMax];
    }

    /* JADX INFO: renamed from: n */
    private final void m2452n(int index) {
        this._size--;
        long[] jArr = this.metadata;
        int i3 = this._capacity;
        int i4 = index >> 3;
        int i5 = (index & 7) << 3;
        long j3 = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        jArr[i4] = j3;
        jArr[(((index - 7) & i3) + (i3 & 7)) >> 3] = j3;
    }

    /* JADX INFO: renamed from: o */
    private final void m2453o(int newCapacity) {
        long[] jArr = this.metadata;
        long[] jArr2 = this.elements;
        int i3 = this._capacity;
        m2451k(newCapacity);
        long[] jArr3 = this.metadata;
        long[] jArr4 = this.elements;
        int i4 = this._capacity;
        for (int i5 = 0; i5 < i3; i5++) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                long j3 = jArr2[i5];
                int iM42684a = AbstractC3742q.m42684a(j3) * (-862048943);
                int i6 = iM42684a ^ (iM42684a << 16);
                int iM2448h = m2448h(i6 >>> 7);
                long j4 = i6 & 127;
                int i7 = iM2448h >> 3;
                int i8 = (iM2448h & 7) << 3;
                long j5 = (jArr3[i7] & (~(255 << i8))) | (j4 << i8);
                jArr3[i7] = j5;
                jArr3[(((iM2448h - 7) & i4) + (i4 & 7)) >> 3] = j5;
                jArr4[iM2448h] = j3;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m2454l(long element) {
        this.elements[m2447g(element)] = element;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m2455m(long element) {
        int iNumberOfTrailingZeros;
        int iM42684a = AbstractC3742q.m42684a(element) * (-862048943);
        int i3 = iM42684a ^ (iM42684a << 16);
        int i4 = i3 & 127;
        int i5 = this._capacity;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.metadata;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j3 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j4 = (((long) i4) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i6) & i5;
                if (this.elements[iNumberOfTrailingZeros] == element) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        boolean z2 = iNumberOfTrailingZeros >= 0;
        if (z2) {
            m2452n(iNumberOfTrailingZeros);
        }
        return z2;
    }
}
