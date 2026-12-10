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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J \u0010\u0018\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u001e\u0010\u0006R\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Landroidx/collection/MutableObjectIntMap;", "K", "Landroidx/collection/ObjectIntMap;", "", "initialCapacity", "<init>", "(I)V", "", "o", "capacity", C13832nb.f102296q, "m", "()V", C14170v8.h.f104159W, "l", "(Ljava/lang/Object;)I", "hash1", CampaignEx.JSON_KEY_AD_K, "(I)I", "i", "j", "newCapacity", "r", "value", "s", "(Ljava/lang/Object;I)V", "default", TtmlNode.TAG_P, "(Ljava/lang/Object;II)I", "index", CampaignEx.JSON_KEY_AD_Q, "f", "I", "growthLimit", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableObjectIntMap<K> extends ObjectIntMap<K> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int growthLimit;

    public MutableObjectIntMap(int i3) {
        super(null);
        if (!(i3 >= 0)) {
            RuntimeHelpersKt.m2670a("Capacity must be a positive value.");
        }
        m2473o(ScatterMapKt.m2611g(i3));
    }

    public /* synthetic */ MutableObjectIntMap(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 6 : i3);
    }

    /* JADX INFO: renamed from: i */
    private final void m2467i() {
        if (this._capacity <= 8 || Long.compare(ULong.m150752b(ULong.m150752b(this._size) * 32) ^ Long.MIN_VALUE, ULong.m150752b(ULong.m150752b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            m2474r(ScatterMapKt.m2609e(this._capacity));
        } else {
            m2468j();
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m2468j() {
        Object[] objArr;
        int i3;
        int i4;
        long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int i5 = this._capacity;
        Object[] objArr2 = this.keys;
        int[] iArr = this.values;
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
                    int iM2469k = m2469k(i10);
                    int i11 = i10 & i5;
                    if (((iM2469k - i11) & i5) / 8 == ((i6 - i11) & i5) / 8) {
                        jArr[i7] = (((long) (i9 & 127)) << i8) | ((~(255 << i8)) & jArr[i7]);
                        jArr[ArraysKt.m151006v0(jArr)] = (jArr[c3] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i12 = iM2469k >> 3;
                        long j4 = jArr[i12];
                        int i13 = (iM2469k & 7) << 3;
                        if (((j4 >> i13) & 255) == 128) {
                            int i14 = i6;
                            objArr = objArr2;
                            jArr[i12] = (j4 & (~(255 << i13))) | (((long) (i9 & 127)) << i13);
                            jArr[i7] = (jArr[i7] & (~(255 << i8))) | (128 << i8);
                            objArr[iM2469k] = objArr[i14];
                            objArr[i14] = null;
                            iArr[iM2469k] = iArr[i14];
                            iArr[i14] = 0;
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
                            objArr[iM2606b] = objArr[iM2469k];
                            objArr[iM2469k] = objArr[i16];
                            objArr[i16] = objArr[iM2606b];
                            iArr[iM2606b] = iArr[iM2469k];
                            iArr[iM2469k] = iArr[i16];
                            iArr[i16] = iArr[iM2606b];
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
        m2471m();
    }

    /* JADX INFO: renamed from: k */
    private final int m2469k(int hash1) {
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
    private final int m2470l(Object key) {
        int iHashCode = (key != null ? key.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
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
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                if (Intrinsics.m151739e(this.keys[iNumberOfTrailingZeros], key)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iM2469k = m2469k(i4);
                if (this.growthLimit == 0 && ((this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String[iM2469k >> 3] >> ((iM2469k & 7) << 3)) & 255) != 254) {
                    m2467i();
                    iM2469k = m2469k(i4);
                }
                this._size++;
                int i12 = this.growthLimit;
                long[] jArr2 = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int i13 = iM2469k >> 3;
                long j7 = jArr2[i13];
                int i14 = (iM2469k & 7) << 3;
                this.growthLimit = i12 - (((j7 >> i14) & 255) == 128 ? 1 : 0);
                int i15 = this._capacity;
                long j8 = ((~(255 << i14)) & j7) | (j4 << i14);
                jArr2[i13] = j8;
                jArr2[(((iM2469k - 7) & i15) + (i15 & 7)) >> 3] = j8;
                return ~iM2469k;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m2471m() {
        this.growthLimit = ScatterMapKt.m2607c(get_capacity()) - this._size;
    }

    /* JADX INFO: renamed from: n */
    private final void m2472n(int capacity) {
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
        m2471m();
    }

    /* JADX INFO: renamed from: o */
    private final void m2473o(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, ScatterMapKt.m2610f(initialCapacity)) : 0;
        this._capacity = iMax;
        m2472n(iMax);
        this.keys = new Object[iMax];
        this.values = new int[iMax];
    }

    /* JADX INFO: renamed from: r */
    private final void m2474r(int newCapacity) {
        int i3;
        long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        Object[] objArr = this.keys;
        int[] iArr = this.values;
        int i4 = this._capacity;
        m2473o(newCapacity);
        long[] jArr2 = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        Object[] objArr2 = this.keys;
        int[] iArr2 = this.values;
        int i5 = this._capacity;
        int i6 = 0;
        while (i6 < i4) {
            if (((jArr[i6 >> 3] >> ((i6 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i6];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int iM2469k = m2469k(i7 >>> 7);
                i3 = i6;
                long j3 = i7 & 127;
                int i8 = iM2469k >> 3;
                int i9 = (iM2469k & 7) << 3;
                long j4 = (j3 << i9) | (jArr2[i8] & (~(255 << i9)));
                jArr2[i8] = j4;
                jArr2[(((iM2469k - 7) & i5) + (i5 & 7)) >> 3] = j4;
                objArr2[iM2469k] = obj;
                iArr2[iM2469k] = iArr[i3];
            } else {
                i3 = i6;
            }
            i6 = i3 + 1;
        }
    }

    /* JADX INFO: renamed from: p */
    public final int m2475p(Object key, int value, int i3) {
        int iM2470l = m2470l(key);
        if (iM2470l < 0) {
            iM2470l = ~iM2470l;
        } else {
            i3 = this.values[iM2470l];
        }
        this.keys[iM2470l] = key;
        this.values[iM2470l] = value;
        return i3;
    }

    /* JADX INFO: renamed from: q */
    public final void m2476q(int index) {
        this._size--;
        long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int i3 = this._capacity;
        int i4 = index >> 3;
        int i5 = (index & 7) << 3;
        long j3 = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        jArr[i4] = j3;
        jArr[(((index - 7) & i3) + (i3 & 7)) >> 3] = j3;
        this.keys[index] = null;
    }

    /* JADX INFO: renamed from: s */
    public final void m2477s(Object key, int value) {
        int iM2470l = m2470l(key);
        if (iM2470l < 0) {
            iM2470l = ~iM2470l;
        }
        this.keys[iM2470l] = key;
        this.values[iM2470l] = value;
    }
}
