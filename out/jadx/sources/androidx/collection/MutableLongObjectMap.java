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
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0019\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J \u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001f\u001a\u00020\u0003H\u0001¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\fR\u0016\u0010%\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m150671d2 = {"Landroidx/collection/MutableLongObjectMap;", "V", "Landroidx/collection/LongObjectMap;", "", "initialCapacity", "<init>", "(I)V", "", C13832nb.f102296q, "capacity", "m", "l", "()V", "", C14170v8.h.f104159W, "j", "(J)I", "hash1", CampaignEx.JSON_KEY_AD_K, "(I)I", "g", "i", "newCapacity", "r", "value", "s", "(JLjava/lang/Object;)V", "o", "(JLjava/lang/Object;)Ljava/lang/Object;", TtmlNode.TAG_P, "(J)Ljava/lang/Object;", "index", CampaignEx.JSON_KEY_AD_Q, "(I)Ljava/lang/Object;", "h", "f", "I", "growthLimit", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableLongObjectMap<V> extends LongObjectMap<V> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int growthLimit;

    public MutableLongObjectMap(int i3) {
        super(null);
        if (!(i3 >= 0)) {
            RuntimeHelpersKt.m2670a("Capacity must be a positive value.");
        }
        m2438n(ScatterMapKt.m2611g(i3));
    }

    public /* synthetic */ MutableLongObjectMap(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 6 : i3);
    }

    /* JADX INFO: renamed from: g */
    private final void m2432g() {
        if (this._capacity <= 8 || Long.compare(ULong.m150752b(ULong.m150752b(this._size) * 32) ^ Long.MIN_VALUE, ULong.m150752b(ULong.m150752b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            m2439r(ScatterMapKt.m2609e(this._capacity));
        } else {
            m2433i();
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m2433i() {
        long[] jArr;
        int i3;
        int i4;
        long[] jArr2 = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int i5 = this._capacity;
        long[] jArr3 = this.keys;
        Object[] objArr = this.values;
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
                    int iM2435k = m2435k(i10);
                    int i11 = i10 & i5;
                    if (((iM2435k - i11) & i5) / 8 == ((i6 - i11) & i5) / 8) {
                        jArr2[i7] = (((long) (i9 & 127)) << i8) | ((~(255 << i8)) & jArr2[i7]);
                        jArr2[ArraysKt.m151006v0(jArr2)] = (jArr2[c3] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i12 = iM2435k >> 3;
                        long j4 = jArr2[i12];
                        int i13 = (iM2435k & 7) << 3;
                        if (((j4 >> i13) & 255) == 128) {
                            int i14 = i6;
                            jArr = jArr3;
                            jArr2[i12] = (j4 & (~(255 << i13))) | (((long) (i9 & 127)) << i13);
                            jArr2[i7] = (jArr2[i7] & (~(255 << i8))) | (128 << i8);
                            jArr[iM2435k] = jArr[i14];
                            jArr[i14] = 0;
                            objArr[iM2435k] = objArr[i14];
                            objArr[i14] = null;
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
                            jArr[iM2606b] = jArr[iM2435k];
                            jArr[iM2435k] = jArr[i16];
                            jArr[i16] = jArr[iM2606b];
                            objArr[iM2606b] = objArr[iM2435k];
                            objArr[iM2435k] = objArr[i16];
                            objArr[i16] = objArr[iM2606b];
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
        m2436l();
    }

    /* JADX INFO: renamed from: j */
    private final int m2434j(long key) {
        int iM42684a = AbstractC3742q.m42684a(key) * (-862048943);
        int i3 = iM42684a ^ (iM42684a << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this._capacity;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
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
                int iM2435k = m2435k(i4);
                if (this.growthLimit == 0 && ((this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String[iM2435k >> 3] >> ((iM2435k & 7) << 3)) & 255) != 254) {
                    m2432g();
                    iM2435k = m2435k(i4);
                }
                this._size++;
                int i12 = this.growthLimit;
                long[] jArr2 = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int i13 = iM2435k >> 3;
                long j7 = jArr2[i13];
                int i14 = (iM2435k & 7) << 3;
                this.growthLimit = i12 - (((j7 >> i14) & 255) == 128 ? 1 : 0);
                int i15 = this._capacity;
                long j8 = ((~(255 << i14)) & j7) | (j4 << i14);
                jArr2[i13] = j8;
                jArr2[(((iM2435k - 7) & i15) + (i15 & 7)) >> 3] = j8;
                return iM2435k;
            }
            i8 = i11 + 8;
            i7 = (i7 + i8) & i6;
        }
    }

    /* JADX INFO: renamed from: k */
    private final int m2435k(int hash1) {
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

    /* JADX INFO: renamed from: l */
    private final void m2436l() {
        this.growthLimit = ScatterMapKt.m2607c(get_capacity()) - this._size;
    }

    /* JADX INFO: renamed from: m */
    private final void m2437m(int capacity) {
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
        m2436l();
    }

    /* JADX INFO: renamed from: n */
    private final void m2438n(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, ScatterMapKt.m2610f(initialCapacity)) : 0;
        this._capacity = iMax;
        m2437m(iMax);
        this.keys = new long[iMax];
        this.values = new Object[iMax];
    }

    /* JADX INFO: renamed from: r */
    private final void m2439r(int newCapacity) {
        MutableLongObjectMap<V> mutableLongObjectMap = this;
        long[] jArr = mutableLongObjectMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        long[] jArr2 = mutableLongObjectMap.keys;
        Object[] objArr = mutableLongObjectMap.values;
        int i3 = mutableLongObjectMap._capacity;
        m2438n(newCapacity);
        long[] jArr3 = mutableLongObjectMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        long[] jArr4 = mutableLongObjectMap.keys;
        Object[] objArr2 = mutableLongObjectMap.values;
        int i4 = mutableLongObjectMap._capacity;
        int i5 = 0;
        while (i5 < i3) {
            if (((jArr[i5 >> 3] >> ((i5 & 7) << 3)) & 255) < 128) {
                long j3 = jArr2[i5];
                int iM42684a = AbstractC3742q.m42684a(j3) * (-862048943);
                int i6 = iM42684a ^ (iM42684a << 16);
                int iM2435k = mutableLongObjectMap.m2435k(i6 >>> 7);
                long j4 = i6 & 127;
                int i7 = iM2435k >> 3;
                int i8 = (iM2435k & 7) << 3;
                long j5 = (jArr3[i7] & (~(255 << i8))) | (j4 << i8);
                jArr3[i7] = j5;
                jArr3[(((iM2435k - 7) & i4) + (i4 & 7)) >> 3] = j5;
                jArr4[iM2435k] = j3;
                objArr2[iM2435k] = objArr[i5];
            }
            i5++;
            mutableLongObjectMap = this;
            jArr = jArr;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m2440h() {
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
        m2436l();
    }

    /* JADX INFO: renamed from: o */
    public final Object m2441o(long key, Object value) {
        int iM2434j = m2434j(key);
        Object[] objArr = this.values;
        Object obj = objArr[iM2434j];
        this.keys[iM2434j] = key;
        objArr[iM2434j] = value;
        return obj;
    }

    /* JADX INFO: renamed from: p */
    public final Object m2442p(long key) {
        int iNumberOfTrailingZeros;
        int iM42684a = AbstractC3742q.m42684a(key) * (-862048943);
        int i3 = iM42684a ^ (iM42684a << 16);
        int i4 = i3 & 127;
        int i5 = this._capacity;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j3 = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j4 = (((long) i4) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i6) & i5;
                if (this.keys[iNumberOfTrailingZeros] == key) {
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
        if (iNumberOfTrailingZeros >= 0) {
            return m2443q(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final Object m2443q(int index) {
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

    /* JADX INFO: renamed from: s */
    public final void m2444s(long key, Object value) {
        int iM2434j = m2434j(key);
        this.keys[iM2434j] = key;
        this.values[iM2434j] = value;
    }
}
