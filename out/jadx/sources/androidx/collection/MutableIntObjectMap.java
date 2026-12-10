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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001c\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0006J \u0010\u0017\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001d\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u001e\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\fR\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m150671d2 = {"Landroidx/collection/MutableIntObjectMap;", "V", "Landroidx/collection/IntObjectMap;", "", "initialCapacity", "<init>", "(I)V", "", "o", "capacity", C13832nb.f102296q, "m", "()V", C14170v8.h.f104159W, CampaignEx.JSON_KEY_AD_K, "(I)I", "hash1", "l", "h", "j", "newCapacity", "s", "value", "t", "(ILjava/lang/Object;)V", TtmlNode.TAG_P, "(ILjava/lang/Object;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_Q, "(I)Ljava/lang/Object;", "index", "r", "i", "f", "I", "growthLimit", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableIntObjectMap<V> extends IntObjectMap<V> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int growthLimit;

    public MutableIntObjectMap(int i3) {
        super(null);
        if (!(i3 >= 0)) {
            RuntimeHelpersKt.m2670a("Capacity must be a positive value.");
        }
        m2395o(ScatterMapKt.m2611g(i3));
    }

    public /* synthetic */ MutableIntObjectMap(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 6 : i3);
    }

    /* JADX INFO: renamed from: h */
    private final void m2389h() {
        if (this._capacity <= 8 || Long.compare(ULong.m150752b(ULong.m150752b(this._size) * 32) ^ Long.MIN_VALUE, ULong.m150752b(ULong.m150752b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            m2396s(ScatterMapKt.m2609e(this._capacity));
        } else {
            m2390j();
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m2390j() {
        int[] iArr;
        int i3;
        int i4;
        long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int i5 = this._capacity;
        int[] iArr2 = this.keys;
        Object[] objArr = this.values;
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
                    int i9 = iArr2[i6] * (-862048943);
                    int i10 = i9 ^ (i9 << 16);
                    int i11 = i10 >>> 7;
                    int iM2392l = m2392l(i11);
                    int i12 = i11 & i5;
                    if (((iM2392l - i12) & i5) / 8 == ((i6 - i12) & i5) / 8) {
                        jArr[i7] = (((long) (i10 & 127)) << i8) | ((~(255 << i8)) & jArr[i7]);
                        jArr[ArraysKt.m151006v0(jArr)] = (jArr[c3] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i13 = iM2392l >> 3;
                        long j4 = jArr[i13];
                        int i14 = (iM2392l & 7) << 3;
                        if (((j4 >> i14) & 255) == 128) {
                            int i15 = i6;
                            iArr = iArr2;
                            jArr[i13] = (j4 & (~(255 << i14))) | (((long) (i10 & 127)) << i14);
                            jArr[i7] = (jArr[i7] & (~(255 << i8))) | (128 << i8);
                            iArr[iM2392l] = iArr[i15];
                            iArr[i15] = 0;
                            objArr[iM2392l] = objArr[i15];
                            objArr[i15] = null;
                            i4 = i15;
                            iM2606b = i4;
                            i3 = i5;
                        } else {
                            int i16 = i5;
                            iArr = iArr2;
                            int i17 = i6;
                            jArr[i13] = (((long) (i10 & 127)) << i14) | (j4 & (~(255 << i14)));
                            if (iM2606b == -1) {
                                i3 = i16;
                                iM2606b = ScatterMapKt.m2606b(jArr, i17 + 1, i3);
                            } else {
                                i3 = i16;
                            }
                            iArr[iM2606b] = iArr[iM2392l];
                            iArr[iM2392l] = iArr[i17];
                            iArr[i17] = iArr[iM2606b];
                            objArr[iM2606b] = objArr[iM2392l];
                            objArr[iM2392l] = objArr[i17];
                            objArr[i17] = objArr[iM2606b];
                            i4 = i17 - 1;
                        }
                        c3 = 0;
                        jArr[ArraysKt.m151006v0(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                        i6 = i4 + 1;
                        i5 = i3;
                        iArr2 = iArr;
                    }
                }
                i6++;
            }
        }
        m2393m();
    }

    /* JADX INFO: renamed from: k */
    private final int m2391k(int key) {
        int i3 = (-862048943) * key;
        int i4 = i3 ^ (i3 << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this._capacity;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j3 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j4 = i6;
            int i12 = i9;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j6) >> 3)) & i7;
                if (this.keys[iNumberOfTrailingZeros] == key) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iM2392l = m2392l(i5);
                if (this.growthLimit == 0 && ((this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String[iM2392l >> 3] >> ((iM2392l & 7) << 3)) & 255) != 254) {
                    m2389h();
                    iM2392l = m2392l(i5);
                }
                this._size++;
                int i13 = this.growthLimit;
                long[] jArr2 = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int i14 = iM2392l >> 3;
                long j7 = jArr2[i14];
                int i15 = (iM2392l & 7) << 3;
                this.growthLimit = i13 - (((j7 >> i15) & 255) == 128 ? 1 : 0);
                int i16 = this._capacity;
                long j8 = ((~(255 << i15)) & j7) | (j4 << i15);
                jArr2[i14] = j8;
                jArr2[(((iM2392l - 7) & i16) + (i16 & 7)) >> 3] = j8;
                return iM2392l;
            }
            i9 = i12 + 8;
            i8 = (i8 + i9) & i7;
        }
    }

    /* JADX INFO: renamed from: l */
    private final int m2392l(int hash1) {
        int i3 = this._capacity;
        int i4 = hash1 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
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

    /* JADX INFO: renamed from: m */
    private final void m2393m() {
        this.growthLimit = ScatterMapKt.m2607c(get_capacity()) - this._size;
    }

    /* JADX INFO: renamed from: n */
    private final void m2394n(int capacity) {
        long[] jArr;
        if (capacity == 0) {
            jArr = ScatterMapKt.f4180a;
        } else {
            jArr = new long[((capacity + 15) & (-8)) >> 3];
            ArraysKt.m150847B(jArr, -9187201950435737472L, 0, 0, 6, null);
        }
        this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String = jArr;
        int i3 = capacity >> 3;
        long j3 = 255 << ((capacity & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j3)) | j3;
        m2393m();
    }

    /* JADX INFO: renamed from: o */
    private final void m2395o(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, ScatterMapKt.m2610f(initialCapacity)) : 0;
        this._capacity = iMax;
        m2394n(iMax);
        this.keys = new int[iMax];
        this.values = new Object[iMax];
    }

    /* JADX INFO: renamed from: s */
    private final void m2396s(int newCapacity) {
        MutableIntObjectMap<V> mutableIntObjectMap = this;
        long[] jArr = mutableIntObjectMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int[] iArr = mutableIntObjectMap.keys;
        Object[] objArr = mutableIntObjectMap.values;
        int i3 = mutableIntObjectMap._capacity;
        m2395o(newCapacity);
        long[] jArr2 = mutableIntObjectMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int[] iArr2 = mutableIntObjectMap.keys;
        Object[] objArr2 = mutableIntObjectMap.values;
        int i4 = mutableIntObjectMap._capacity;
        int i5 = 0;
        while (i5 < i3) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                int i6 = iArr[i5];
                int i7 = (-862048943) * i6;
                int i8 = i7 ^ (i7 << 16);
                int iM2392l = mutableIntObjectMap.m2392l(i8 >>> 7);
                long j3 = i8 & 127;
                int i9 = iM2392l >> 3;
                int i10 = (iM2392l & 7) << 3;
                long j4 = (jArr2[i9] & (~(255 << i10))) | (j3 << i10);
                jArr2[i9] = j4;
                jArr2[(((iM2392l - 7) & i4) + (i4 & 7)) >> 3] = j4;
                iArr2[iM2392l] = i6;
                objArr2[iM2392l] = objArr[i5];
            }
            i5++;
            mutableIntObjectMap = this;
            jArr = jArr;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m2397i() {
        this._size = 0;
        long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        if (jArr != ScatterMapKt.f4180a) {
            ArraysKt.m150847B(jArr, -9187201950435737472L, 0, 0, 6, null);
            long[] jArr2 = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int i3 = this._capacity;
            int i4 = i3 >> 3;
            long j3 = 255 << ((i3 & 7) << 3);
            jArr2[i4] = (jArr2[i4] & (~j3)) | j3;
        }
        ArraysKt.m150888y(this.values, null, 0, this._capacity);
        m2393m();
    }

    /* JADX INFO: renamed from: p */
    public final Object m2398p(int key, Object value) {
        int iM2391k = m2391k(key);
        Object[] objArr = this.values;
        Object obj = objArr[iM2391k];
        this.keys[iM2391k] = key;
        objArr[iM2391k] = value;
        return obj;
    }

    /* JADX INFO: renamed from: q */
    public final Object m2399q(int key) {
        int iNumberOfTrailingZeros;
        int i3 = (-862048943) * key;
        int i4 = i3 ^ (i3 << 16);
        int i5 = i4 & 127;
        int i6 = this._capacity;
        int i7 = (i4 >>> 7) & i6;
        int i8 = 0;
        loop0: while (true) {
            long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i7) & i6;
                if (this.keys[iNumberOfTrailingZeros] == key) {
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
        if (iNumberOfTrailingZeros >= 0) {
            return m2400r(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final Object m2400r(int index) {
        this._size--;
        long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int i3 = this._capacity;
        int i4 = index >> 3;
        int i5 = (index & 7) << 3;
        long j3 = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        jArr[i4] = j3;
        jArr[(((index - 7) & i3) + (i3 & 7)) >> 3] = j3;
        Object[] objArr = this.values;
        Object obj = objArr[index];
        objArr[index] = null;
        return obj;
    }

    /* JADX INFO: renamed from: t */
    public final void m2401t(int key, Object value) {
        int iM2391k = m2391k(key);
        this.keys[iM2391k] = key;
        this.values[iM2391k] = value;
    }
}
