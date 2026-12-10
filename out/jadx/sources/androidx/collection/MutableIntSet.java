package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u0015\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u000bR\u0016\u0010$\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Landroidx/collection/MutableIntSet;", "Landroidx/collection/IntSet;", "", "initialCapacity", "<init>", "(I)V", "", C13832nb.f102296q, "capacity", "m", "l", "()V", "index", "s", "element", "j", "(I)I", "hash1", CampaignEx.JSON_KEY_AD_K, "g", "i", "newCapacity", "t", "", "f", "(I)Z", CampaignEx.JSON_KEY_AD_Q, "o", "elements", "r", "(Landroidx/collection/IntSet;)Z", TtmlNode.TAG_P, "(Landroidx/collection/IntSet;)V", "h", "e", "I", "growthLimit", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableIntSet extends IntSet {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int growthLimit;

    public MutableIntSet(int i3) {
        super(null);
        if (!(i3 >= 0)) {
            RuntimeHelpersKt.m2670a("Capacity must be a positive value.");
        }
        m2408n(ScatterMapKt.m2611g(i3));
    }

    public /* synthetic */ MutableIntSet(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 6 : i3);
    }

    /* JADX INFO: renamed from: g */
    private final void m2402g() {
        if (this._capacity <= 8 || Long.compare(ULong.m150752b(ULong.m150752b(this._size) * 32) ^ Long.MIN_VALUE, ULong.m150752b(ULong.m150752b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            m2410t(ScatterMapKt.m2609e(this._capacity));
        } else {
            m2403i();
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m2403i() {
        int i3;
        long[] jArr = this.metadata;
        int i4 = this._capacity;
        int[] iArr = this.elements;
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
                    int i8 = iArr[i5] * (-862048943);
                    int i9 = i8 ^ (i8 << 16);
                    int i10 = i9 >>> 7;
                    int iM2405k = m2405k(i10);
                    int i11 = i10 & i4;
                    if (((iM2405k - i11) & i4) / 8 == ((i5 - i11) & i4) / 8) {
                        jArr[i6] = (((long) (i9 & 127)) << i7) | ((~(255 << i7)) & jArr[i6]);
                        jArr[ArraysKt.m151006v0(jArr)] = (jArr[c3] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i12 = iM2405k >> 3;
                        long j4 = jArr[i12];
                        int i13 = (iM2405k & 7) << 3;
                        if (((j4 >> i13) & 255) == 128) {
                            int i14 = i5;
                            jArr[i12] = (((long) (i9 & 127)) << i13) | (j4 & (~(255 << i13)));
                            jArr[i6] = (jArr[i6] & (~(255 << i7))) | (128 << i7);
                            iArr[iM2405k] = iArr[i14];
                            iArr[i14] = 0;
                            i3 = i14;
                            iM2606b = i3;
                        } else {
                            int i15 = i5;
                            jArr[i12] = (((long) (i9 & 127)) << i13) | (j4 & (~(255 << i13)));
                            if (iM2606b == -1) {
                                iM2606b = ScatterMapKt.m2606b(jArr, i15 + 1, i4);
                            }
                            iArr[iM2606b] = iArr[iM2405k];
                            iArr[iM2405k] = iArr[i15];
                            iArr[i15] = iArr[iM2606b];
                            i3 = i15 - 1;
                        }
                        jArr[ArraysKt.m151006v0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                        i5 = i3 + 1;
                        c3 = 0;
                    }
                }
                i5++;
            }
        }
        m2406l();
    }

    /* JADX INFO: renamed from: j */
    private final int m2404j(int element) {
        int i3 = (-862048943) * element;
        int i4 = i3 ^ (i3 << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this._capacity;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j3 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j4 = i6;
            int i12 = i9;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j6) >> 3)) & i7;
                if (this.elements[iNumberOfTrailingZeros] == element) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iM2405k = m2405k(i5);
                if (this.growthLimit == 0 && ((this.metadata[iM2405k >> 3] >> ((iM2405k & 7) << 3)) & 255) != 254) {
                    m2402g();
                    iM2405k = m2405k(i5);
                }
                this._size++;
                int i13 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i14 = iM2405k >> 3;
                long j7 = jArr2[i14];
                int i15 = (iM2405k & 7) << 3;
                this.growthLimit = i13 - (((j7 >> i15) & 255) == 128 ? 1 : 0);
                int i16 = this._capacity;
                long j8 = ((~(255 << i15)) & j7) | (j4 << i15);
                jArr2[i14] = j8;
                jArr2[(((iM2405k - 7) & i16) + (i16 & 7)) >> 3] = j8;
                return iM2405k;
            }
            i9 = i12 + 8;
            i8 = (i8 + i9) & i7;
        }
    }

    /* JADX INFO: renamed from: k */
    private final int m2405k(int hash1) {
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

    /* JADX INFO: renamed from: l */
    private final void m2406l() {
        this.growthLimit = ScatterMapKt.m2607c(get_capacity()) - this._size;
    }

    /* JADX INFO: renamed from: m */
    private final void m2407m(int capacity) {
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
        m2406l();
    }

    /* JADX INFO: renamed from: n */
    private final void m2408n(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, ScatterMapKt.m2610f(initialCapacity)) : 0;
        this._capacity = iMax;
        m2407m(iMax);
        this.elements = new int[iMax];
    }

    /* JADX INFO: renamed from: s */
    private final void m2409s(int index) {
        this._size--;
        long[] jArr = this.metadata;
        int i3 = this._capacity;
        int i4 = index >> 3;
        int i5 = (index & 7) << 3;
        long j3 = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        jArr[i4] = j3;
        jArr[(((index - 7) & i3) + (i3 & 7)) >> 3] = j3;
    }

    /* JADX INFO: renamed from: t */
    private final void m2410t(int newCapacity) {
        long[] jArr = this.metadata;
        int[] iArr = this.elements;
        int i3 = this._capacity;
        m2408n(newCapacity);
        long[] jArr2 = this.metadata;
        int[] iArr2 = this.elements;
        int i4 = this._capacity;
        for (int i5 = 0; i5 < i3; i5++) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                int i6 = iArr[i5];
                int i7 = (-862048943) * i6;
                int i8 = i7 ^ (i7 << 16);
                int iM2405k = m2405k(i8 >>> 7);
                long j3 = i8 & 127;
                int i9 = iM2405k >> 3;
                int i10 = (iM2405k & 7) << 3;
                long j4 = (jArr2[i9] & (~(255 << i10))) | (j3 << i10);
                jArr2[i9] = j4;
                jArr2[(((iM2405k - 7) & i4) + (i4 & 7)) >> 3] = j4;
                iArr2[iM2405k] = i6;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m2411f(int element) {
        int i3 = this._size;
        this.elements[m2404j(element)] = element;
        return this._size != i3;
    }

    /* JADX INFO: renamed from: h */
    public final void m2412h() {
        this._size = 0;
        long[] jArr = this.metadata;
        if (jArr != ScatterMapKt.f4180a) {
            ArraysKt.m150847B(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.metadata;
            int i3 = this._capacity;
            int i4 = i3 >> 3;
            long j3 = 255 << ((i3 & 7) << 3);
            jArr2[i4] = (jArr2[i4] & (~j3)) | j3;
        }
        m2406l();
    }

    /* JADX INFO: renamed from: o */
    public final void m2413o(int element) {
        int iNumberOfTrailingZeros;
        int i3 = (-862048943) * element;
        int i4 = i3 ^ (i3 << 16);
        int i5 = i4 & 127;
        int i6 = this._capacity;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.metadata;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                if (this.elements[iNumberOfTrailingZeros] == element) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i8 += 8;
                i7 = (i7 + i8) & i6;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            m2409s(iNumberOfTrailingZeros);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m2414p(IntSet elements) {
        Intrinsics.m151744j(elements, "elements");
        int[] iArr = elements.elements;
        long[] jArr = elements.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j3 = jArr[i3];
            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j3) < 128) {
                        m2413o(iArr[(i3 << 3) + i5]);
                    }
                    j3 >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m2415q(int element) {
        int iNumberOfTrailingZeros;
        int i3 = (-862048943) * element;
        int i4 = i3 ^ (i3 << 16);
        int i5 = i4 & 127;
        int i6 = this._capacity;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.metadata;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                if (this.elements[iNumberOfTrailingZeros] == element) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
        boolean z2 = iNumberOfTrailingZeros >= 0;
        if (z2) {
            m2409s(iNumberOfTrailingZeros);
        }
        return z2;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m2416r(IntSet elements) {
        Intrinsics.m151744j(elements, "elements");
        int i3 = this._size;
        m2414p(elements);
        return i3 != this._size;
    }
}
