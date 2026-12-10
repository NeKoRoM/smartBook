package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001f\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001&B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0007J \u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u001d\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\rJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0000H\u0001¢\u0006\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, m150671d2 = {"Landroidx/collection/MutableScatterMap;", "K", "V", "Landroidx/collection/ScatterMap;", "", "initialCapacity", "<init>", "(I)V", "", TtmlNode.TAG_P, "capacity", "o", C13832nb.f102296q, "()V", "hash1", "l", "(I)I", "i", CampaignEx.JSON_KEY_AD_K, "newCapacity", "t", C14170v8.h.f104159W, "value", "u", "(Ljava/lang/Object;Ljava/lang/Object;)V", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "r", "(Ljava/lang/Object;)Ljava/lang/Object;", "index", "s", "(I)Ljava/lang/Object;", "j", "m", "(Ljava/lang/Object;)I", "f", "I", "growthLimit", "MutableMapWrapper", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MutableScatterMap<K, V> extends ScatterMap<K, V> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int growthLimit;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00120\u0001R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R&\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00120\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Landroidx/collection/MutableScatterMap$MutableMapWrapper;", "Landroidx/collection/ScatterMap$MapWrapper;", "Landroidx/collection/ScatterMap;", "", "", "clear", "()V", C14170v8.h.f104159W, "remove", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "from", "putAll", "(Ljava/util/Map;)V", "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "a", "()Ljava/util/Set;", "entries", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "keys", "", "f", "()Ljava/util/Collection;", "values", "collection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class MutableMapWrapper extends ScatterMap<K, V>.MapWrapper implements Map<K, V>, KMutableMap {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ MutableScatterMap f4058c;

        @Override // androidx.collection.ScatterMap.MapWrapper
        /* JADX INFO: renamed from: a */
        public Set mo2517a() {
            return new MutableScatterMap$MutableMapWrapper$entries$1(this.f4058c);
        }

        @Override // androidx.collection.ScatterMap.MapWrapper
        /* JADX INFO: renamed from: b */
        public Set mo2518b() {
            return new MutableScatterMap$MutableMapWrapper$keys$1(this.f4058c);
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public void clear() {
            this.f4058c.m2511j();
        }

        @Override // androidx.collection.ScatterMap.MapWrapper
        /* JADX INFO: renamed from: f */
        public Collection mo2519f() {
            return new MutableScatterMap$MutableMapWrapper$values$1(this.f4058c);
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public Object put(Object key, Object value) {
            return this.f4058c.m2513q(key, value);
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public void putAll(Map from) {
            Intrinsics.m151744j(from, "from");
            for (Map.Entry<K, V> entry : from.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public Object remove(Object key) {
            return this.f4058c.m2514r(key);
        }
    }

    public MutableScatterMap(int i3) {
        super(null);
        if (!(i3 >= 0)) {
            RuntimeHelpersKt.m2670a("Capacity must be a positive value.");
        }
        m2509p(ScatterMapKt.m2611g(i3));
    }

    public /* synthetic */ MutableScatterMap(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 6 : i3);
    }

    /* JADX INFO: renamed from: i */
    private final void m2504i() {
        if (this._capacity <= 8 || Long.compare(ULong.m150752b(ULong.m150752b(this._size) * 32) ^ Long.MIN_VALUE, ULong.m150752b(ULong.m150752b(this._capacity) * 25) ^ Long.MIN_VALUE) > 0) {
            m2510t(ScatterMapKt.m2609e(this._capacity));
        } else {
            m2505k();
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m2505k() {
        Object[] objArr;
        int i3;
        int i4;
        long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int i5 = this._capacity;
        Object[] objArr2 = this.keys;
        Object[] objArr3 = this.values;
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
                    int iM2506l = m2506l(i10);
                    int i11 = i10 & i5;
                    if (((iM2506l - i11) & i5) / 8 == ((i6 - i11) & i5) / 8) {
                        jArr[i7] = (((long) (i9 & 127)) << i8) | ((~(255 << i8)) & jArr[i7]);
                        jArr[ArraysKt.m151006v0(jArr)] = jArr[c3];
                    } else {
                        int i12 = iM2506l >> 3;
                        long j4 = jArr[i12];
                        int i13 = (iM2506l & 7) << 3;
                        if (((j4 >> i13) & 255) == 128) {
                            int i14 = i6;
                            objArr = objArr2;
                            jArr[i12] = (j4 & (~(255 << i13))) | (((long) (i9 & 127)) << i13);
                            jArr[i7] = (jArr[i7] & (~(255 << i8))) | (128 << i8);
                            objArr[iM2506l] = objArr[i14];
                            objArr[i14] = null;
                            objArr3[iM2506l] = objArr3[i14];
                            objArr3[i14] = null;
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
                            objArr[iM2606b] = objArr[iM2506l];
                            objArr[iM2506l] = objArr[i16];
                            objArr[i16] = objArr[iM2606b];
                            objArr3[iM2606b] = objArr3[iM2506l];
                            objArr3[iM2506l] = objArr3[i16];
                            objArr3[i16] = objArr3[iM2606b];
                            i4 = i16 - 1;
                        }
                        c3 = 0;
                        jArr[ArraysKt.m151006v0(jArr)] = jArr[0];
                        i6 = i4 + 1;
                        i5 = i3;
                        objArr2 = objArr;
                    }
                }
                i6++;
            }
        }
        m2507n();
    }

    /* JADX INFO: renamed from: l */
    private final int m2506l(int hash1) {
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

    /* JADX INFO: renamed from: n */
    private final void m2507n() {
        this.growthLimit = ScatterMapKt.m2607c(get_capacity()) - this._size;
    }

    /* JADX INFO: renamed from: o */
    private final void m2508o(int capacity) {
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
        m2507n();
    }

    /* JADX INFO: renamed from: p */
    private final void m2509p(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, ScatterMapKt.m2610f(initialCapacity)) : 0;
        this._capacity = iMax;
        m2508o(iMax);
        this.keys = new Object[iMax];
        this.values = new Object[iMax];
    }

    /* JADX INFO: renamed from: t */
    private final void m2510t(int newCapacity) {
        int i3;
        long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        Object[] objArr = this.keys;
        Object[] objArr2 = this.values;
        int i4 = this._capacity;
        m2509p(newCapacity);
        long[] jArr2 = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        Object[] objArr3 = this.keys;
        Object[] objArr4 = this.values;
        int i5 = this._capacity;
        int i6 = 0;
        while (i6 < i4) {
            if (((jArr[i6 >> 3] >> ((i6 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i6];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i7 = iHashCode ^ (iHashCode << 16);
                int iM2506l = m2506l(i7 >>> 7);
                i3 = i6;
                long j3 = i7 & 127;
                int i8 = iM2506l >> 3;
                int i9 = (iM2506l & 7) << 3;
                long j4 = (j3 << i9) | (jArr2[i8] & (~(255 << i9)));
                jArr2[i8] = j4;
                jArr2[(((iM2506l - 7) & i5) + (i5 & 7)) >> 3] = j4;
                objArr3[iM2506l] = obj;
                objArr4[iM2506l] = objArr2[i3];
            } else {
                i3 = i6;
            }
            i6 = i3 + 1;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2511j() {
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
        ArraysKt.m150888y(this.keys, null, 0, this._capacity);
        m2507n();
    }

    /* JADX INFO: renamed from: m */
    public final int m2512m(Object key) {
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
                int iM2506l = m2506l(i4);
                if (this.growthLimit == 0 && ((this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String[iM2506l >> 3] >> ((iM2506l & 7) << 3)) & 255) != 254) {
                    m2504i();
                    iM2506l = m2506l(i4);
                }
                this._size++;
                int i12 = this.growthLimit;
                long[] jArr2 = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
                int i13 = iM2506l >> 3;
                long j7 = jArr2[i13];
                int i14 = (iM2506l & 7) << 3;
                this.growthLimit = i12 - (((j7 >> i14) & 255) == 128 ? 1 : 0);
                int i15 = this._capacity;
                long j8 = ((~(255 << i14)) & j7) | (j4 << i14);
                jArr2[i13] = j8;
                jArr2[(((iM2506l - 7) & i15) + (i15 & 7)) >> 3] = j8;
                return ~iM2506l;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
        }
    }

    /* JADX INFO: renamed from: q */
    public final Object m2513q(Object key, Object value) {
        int iM2512m = m2512m(key);
        if (iM2512m < 0) {
            iM2512m = ~iM2512m;
        }
        Object[] objArr = this.values;
        Object obj = objArr[iM2512m];
        this.keys[iM2512m] = key;
        objArr[iM2512m] = value;
        return obj;
    }

    /* JADX INFO: renamed from: r */
    public final Object m2514r(Object key) {
        int iNumberOfTrailingZeros;
        int i3 = 0;
        int iHashCode = (key != null ? key.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 & 127;
        int i6 = this._capacity;
        int i7 = i4 >>> 7;
        loop0: while (true) {
            int i8 = i7 & i6;
            long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
            int i9 = i8 >> 3;
            int i10 = (i8 & 7) << 3;
            long j3 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j4 = (((long) i5) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i8) & i6;
                if (Intrinsics.m151739e(this.keys[iNumberOfTrailingZeros], key)) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i3 += 8;
            i7 = i8 + i3;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return m2515s(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final Object m2515s(int index) {
        this._size--;
        long[] jArr = this.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int i3 = this._capacity;
        int i4 = index >> 3;
        int i5 = (index & 7) << 3;
        long j3 = (jArr[i4] & (~(255 << i5))) | (254 << i5);
        jArr[i4] = j3;
        jArr[(((index - 7) & i3) + (i3 & 7)) >> 3] = j3;
        this.keys[index] = null;
        Object[] objArr = this.values;
        Object obj = objArr[index];
        objArr[index] = null;
        return obj;
    }

    /* JADX INFO: renamed from: u */
    public final void m2516u(Object key, Object value) {
        int iM2512m = m2512m(key);
        if (iM2512m < 0) {
            iM2512m = ~iM2512m;
        }
        this.keys[iM2512m] = key;
        this.values[iM2512m] = value;
    }
}
