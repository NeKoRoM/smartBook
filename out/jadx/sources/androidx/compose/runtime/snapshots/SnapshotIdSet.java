package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.Immutable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001'B+\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0014J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, m150671d2 = {"Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "", "", "", "upperSet", "lowerSet", "lowerBound", "", "belowBound", "<init>", "(JJI[I)V", "bit", "", CampaignEx.JSON_KEY_AD_K, "(I)Z", C13832nb.f102296q, "(I)Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "j", "bits", "h", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "m", "", "iterator", "()Ljava/util/Iterator;", "default", "l", "(I)I", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "f", "[I", "g", "Companion", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@SourceDebugExtension
public final class SnapshotIdSet implements Iterable<Integer>, KMappedMarker {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    private static final SnapshotIdSet f25771h = new SnapshotIdSet(0, 0, 0, null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long upperSet;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long lowerSet;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int lowerBound;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int[] belowBound;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/SnapshotIdSet$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "EMPTY", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "a", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final SnapshotIdSet m16703a() {
            return SnapshotIdSet.f25771h;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1 */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", m151441f = "SnapshotIdSet.kt", m151442l = {295, 300, 307}, m151443m = "invokeSuspend")
    static final class C14261 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f25776l;

        /* JADX INFO: renamed from: m */
        int f25777m;

        /* JADX INFO: renamed from: n */
        int f25778n;

        /* JADX INFO: renamed from: o */
        int f25779o;

        /* JADX INFO: renamed from: p */
        private /* synthetic */ Object f25780p;

        C14261(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C14261 c14261 = SnapshotIdSet.this.new C14261(continuation);
            c14261.f25780p = obj;
            return c14261;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope sequenceScope, Continuation continuation) {
            return ((C14261) create(sequenceScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:40:0x00e7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0072 -> B:19:0x0075). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0092 -> B:30:0x00ae). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ab -> B:30:0x00ae). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ca -> B:43:0x00ea). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00e8 -> B:42:0x00e9). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 239
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotIdSet.C14261.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private SnapshotIdSet(long j3, long j4, int i3, int[] iArr) {
        this.upperSet = j3;
        this.lowerSet = j4;
        this.lowerBound = i3;
        this.belowBound = iArr;
    }

    /* JADX INFO: renamed from: h */
    public final SnapshotIdSet m16697h(SnapshotIdSet bits) {
        SnapshotIdSet snapshotIdSetM16698j;
        SnapshotIdSet snapshotIdSet = f25771h;
        if (bits == snapshotIdSet) {
            return this;
        }
        if (this == snapshotIdSet) {
            return snapshotIdSet;
        }
        int i3 = bits.lowerBound;
        int i4 = this.lowerBound;
        if (i3 == i4) {
            int[] iArr = bits.belowBound;
            int[] iArr2 = this.belowBound;
            if (iArr == iArr2) {
                return new SnapshotIdSet(this.upperSet & (~bits.upperSet), this.lowerSet & (~bits.lowerSet), i4, iArr2);
            }
        }
        int[] iArr3 = bits.belowBound;
        if (iArr3 != null) {
            snapshotIdSetM16698j = this;
            for (int i5 : iArr3) {
                snapshotIdSetM16698j = snapshotIdSetM16698j.m16698j(i5);
            }
        } else {
            snapshotIdSetM16698j = this;
        }
        if (bits.lowerSet != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if ((bits.lowerSet & (1 << i6)) != 0) {
                    snapshotIdSetM16698j = snapshotIdSetM16698j.m16698j(bits.lowerBound + i6);
                }
            }
        }
        if (bits.upperSet != 0) {
            for (int i7 = 0; i7 < 64; i7++) {
                if ((bits.upperSet & (1 << i7)) != 0) {
                    snapshotIdSetM16698j = snapshotIdSetM16698j.m16698j(i7 + 64 + bits.lowerBound);
                }
            }
        }
        return snapshotIdSetM16698j;
    }

    @Override // java.lang.Iterable
    public Iterator<Integer> iterator() {
        return SequencesKt.m157778b(new C14261(null)).getF180295a();
    }

    /* JADX INFO: renamed from: j */
    public final SnapshotIdSet m16698j(int bit) {
        int[] iArr;
        int iM16704a;
        int i3 = this.lowerBound;
        int i4 = bit - i3;
        if (i4 >= 0 && i4 < 64) {
            long j3 = 1 << i4;
            long j4 = this.lowerSet;
            if ((j4 & j3) != 0) {
                return new SnapshotIdSet(this.upperSet, j4 & (~j3), i3, this.belowBound);
            }
        } else if (i4 >= 64 && i4 < 128) {
            long j5 = 1 << (i4 - 64);
            long j6 = this.upperSet;
            if ((j6 & j5) != 0) {
                return new SnapshotIdSet(j6 & (~j5), this.lowerSet, i3, this.belowBound);
            }
        } else if (i4 < 0 && (iArr = this.belowBound) != null && (iM16704a = SnapshotIdSetKt.m16704a(iArr, bit)) >= 0) {
            int length = iArr.length;
            int i5 = length - 1;
            if (i5 == 0) {
                return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, null);
            }
            int[] iArr2 = new int[i5];
            if (iM16704a > 0) {
                ArraysKt.m150876m(iArr, iArr2, 0, 0, iM16704a);
            }
            if (iM16704a < i5) {
                ArraysKt.m150876m(iArr, iArr2, iM16704a, iM16704a + 1, length);
            }
            return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, iArr2);
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m16699k(int bit) {
        int[] iArr;
        int i3 = bit - this.lowerBound;
        if (i3 >= 0 && i3 < 64) {
            return ((1 << i3) & this.lowerSet) != 0;
        }
        if (i3 >= 64 && i3 < 128) {
            return ((1 << (i3 - 64)) & this.upperSet) != 0;
        }
        if (i3 <= 0 && (iArr = this.belowBound) != null) {
            return SnapshotIdSetKt.m16704a(iArr, bit) >= 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final int m16700l(int i3) {
        int[] iArr = this.belowBound;
        if (iArr != null) {
            return iArr[0];
        }
        long j3 = this.lowerSet;
        if (j3 != 0) {
            return this.lowerBound + Long.numberOfTrailingZeros(j3);
        }
        long j4 = this.upperSet;
        return j4 != 0 ? this.lowerBound + 64 + Long.numberOfTrailingZeros(j4) : i3;
    }

    /* JADX INFO: renamed from: m */
    public final SnapshotIdSet m16701m(SnapshotIdSet bits) {
        SnapshotIdSet snapshotIdSetM16702n;
        SnapshotIdSet snapshotIdSet = f25771h;
        if (bits == snapshotIdSet) {
            return this;
        }
        if (this == snapshotIdSet) {
            return bits;
        }
        int i3 = bits.lowerBound;
        int i4 = this.lowerBound;
        if (i3 == i4) {
            int[] iArr = bits.belowBound;
            int[] iArr2 = this.belowBound;
            if (iArr == iArr2) {
                return new SnapshotIdSet(this.upperSet | bits.upperSet, this.lowerSet | bits.lowerSet, i4, iArr2);
            }
        }
        int i5 = 0;
        if (this.belowBound == null) {
            int[] iArr3 = this.belowBound;
            if (iArr3 != null) {
                for (int i6 : iArr3) {
                    bits = bits.m16702n(i6);
                }
            }
            if (this.lowerSet != 0) {
                for (int i7 = 0; i7 < 64; i7++) {
                    if ((this.lowerSet & (1 << i7)) != 0) {
                        bits = bits.m16702n(this.lowerBound + i7);
                    }
                }
            }
            if (this.upperSet != 0) {
                while (i5 < 64) {
                    if ((this.upperSet & (1 << i5)) != 0) {
                        bits = bits.m16702n(i5 + 64 + this.lowerBound);
                    }
                    i5++;
                }
            }
            return bits;
        }
        int[] iArr4 = bits.belowBound;
        if (iArr4 != null) {
            snapshotIdSetM16702n = this;
            for (int i8 : iArr4) {
                snapshotIdSetM16702n = snapshotIdSetM16702n.m16702n(i8);
            }
        } else {
            snapshotIdSetM16702n = this;
        }
        if (bits.lowerSet != 0) {
            for (int i9 = 0; i9 < 64; i9++) {
                if ((bits.lowerSet & (1 << i9)) != 0) {
                    snapshotIdSetM16702n = snapshotIdSetM16702n.m16702n(bits.lowerBound + i9);
                }
            }
        }
        if (bits.upperSet != 0) {
            while (i5 < 64) {
                if ((bits.upperSet & (1 << i5)) != 0) {
                    snapshotIdSetM16702n = snapshotIdSetM16702n.m16702n(i5 + 64 + bits.lowerBound);
                }
                i5++;
            }
        }
        return snapshotIdSetM16702n;
    }

    /* JADX INFO: renamed from: n */
    public final SnapshotIdSet m16702n(int bit) {
        int i3;
        int[] iArrN1;
        int i4 = this.lowerBound;
        int i5 = bit - i4;
        long j3 = 0;
        if (i5 >= 0 && i5 < 64) {
            long j4 = 1 << i5;
            long j5 = this.lowerSet;
            if ((j5 & j4) == 0) {
                return new SnapshotIdSet(this.upperSet, j5 | j4, i4, this.belowBound);
            }
        } else if (i5 >= 64 && i5 < 128) {
            long j6 = 1 << (i5 - 64);
            long j7 = this.upperSet;
            if ((j7 & j6) == 0) {
                return new SnapshotIdSet(j7 | j6, this.lowerSet, i4, this.belowBound);
            }
        } else if (i5 < 128) {
            int[] iArr = this.belowBound;
            if (iArr == null) {
                return new SnapshotIdSet(this.upperSet, this.lowerSet, i4, new int[]{bit});
            }
            int iM16704a = SnapshotIdSetKt.m16704a(iArr, bit);
            if (iM16704a < 0) {
                int i6 = -(iM16704a + 1);
                int length = iArr.length;
                int[] iArr2 = new int[length + 1];
                ArraysKt.m150876m(iArr, iArr2, 0, 0, i6);
                ArraysKt.m150876m(iArr, iArr2, i6 + 1, i6, length);
                iArr2[i6] = bit;
                return new SnapshotIdSet(this.upperSet, this.lowerSet, this.lowerBound, iArr2);
            }
        } else if (!m16699k(bit)) {
            long j8 = this.upperSet;
            long j9 = this.lowerSet;
            int i7 = this.lowerBound;
            int i8 = ((bit + 1) / 64) * 64;
            ArrayList arrayList = null;
            long j10 = j9;
            long j11 = j8;
            while (true) {
                if (i7 >= i8) {
                    i3 = i7;
                    break;
                }
                if (j10 != j3) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        int[] iArr3 = this.belowBound;
                        if (iArr3 != null) {
                            for (int i9 : iArr3) {
                                arrayList.add(Integer.valueOf(i9));
                            }
                        }
                    }
                    for (int i10 = 0; i10 < 64; i10++) {
                        if (((1 << i10) & j10) != 0) {
                            arrayList.add(Integer.valueOf(i10 + i7));
                        }
                    }
                    j3 = 0;
                }
                if (j11 == j3) {
                    i3 = i8;
                    j10 = j3;
                    break;
                }
                i7 += 64;
                j10 = j11;
                j11 = j3;
            }
            if (arrayList == null || (iArrN1 = CollectionsKt.m151135n1(arrayList)) == null) {
                iArrN1 = this.belowBound;
            }
            return new SnapshotIdSet(j11, j10, i3, iArrN1).m16702n(bit);
        }
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(this, 10));
        Iterator<Integer> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().intValue()));
        }
        sb.append(ListUtilsKt.m16608d(arrayList, null, null, null, 0, null, null, 63, null));
        sb.append(']');
        return sb.toString();
    }
}
