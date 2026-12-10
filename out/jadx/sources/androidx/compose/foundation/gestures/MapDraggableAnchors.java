package androidx.compose.foundation.gestures;

import androidx.collection.ObjectFloatMap;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 ¨\u0006!"}, m150671d2 = {"Landroidx/compose/foundation/gestures/MapDraggableAnchors;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/foundation/gestures/DraggableAnchors;", "Landroidx/collection/ObjectFloatMap;", "anchors", "<init>", "(Landroidx/collection/ObjectFloatMap;)V", "value", "", "e", "(Ljava/lang/Object;)F", "", "c", "(Ljava/lang/Object;)Z", C14170v8.h.f104147L, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)Ljava/lang/Object;", "searchUpwards", "a", "(FZ)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()F", "f", "", "other", "equals", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/collection/ObjectFloatMap;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class MapDraggableAnchors<T> implements DraggableAnchors<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ObjectFloatMap anchors;

    public MapDraggableAnchors(ObjectFloatMap objectFloatMap) {
        this.anchors = objectFloatMap;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005e A[DONT_INVERT, PHI: r5 r9
      0x005e: PHI (r5v3 java.lang.Object) = (r5v2 java.lang.Object), (r5v4 java.lang.Object) binds: [B:6:0x0024, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r9v2 float) = (r9v1 float), (r9v3 float) binds: [B:6:0x0024, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0060 A[LOOP:0: B:5:0x0016->B:24:0x0060, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x0063 A[EDGE_INSN: B:27:0x0063->B:25:0x0063 BREAK  A[LOOP:0: B:5:0x0016->B:24:0x0060], SYNTHETIC] */
    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    /* JADX INFO: renamed from: a */
    public Object mo4663a(float position, boolean searchUpwards) {
        ObjectFloatMap objectFloatMap = this.anchors;
        Object[] objArr = objectFloatMap.keys;
        float[] fArr = objectFloatMap.values;
        long[] jArr = objectFloatMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        Object obj = null;
        if (length >= 0) {
            int i3 = 0;
            float f3 = Float.POSITIVE_INFINITY;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj2 = objArr[i6];
                            float f4 = fArr[i6];
                            float f5 = searchUpwards ? f4 - position : position - f4;
                            if (f5 < 0.0f) {
                                f5 = Float.POSITIVE_INFINITY;
                            }
                            if (f5 <= f3) {
                                f3 = f5;
                                obj = obj2;
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052 A[DONT_INVERT, PHI: r5 r6
      0x0052: PHI (r5v3 java.lang.Object) = (r5v2 java.lang.Object), (r5v4 java.lang.Object) binds: [B:6:0x0022, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r6v2 float) = (r6v1 float), (r6v3 float) binds: [B:6:0x0022, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[LOOP:0: B:5:0x0014->B:17:0x0054, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[EDGE_INSN: B:20:0x0057->B:18:0x0057 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x0054], SYNTHETIC] */
    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    /* JADX INFO: renamed from: b */
    public Object mo4664b(float position) {
        ObjectFloatMap objectFloatMap = this.anchors;
        Object[] objArr = objectFloatMap.keys;
        float[] fArr = objectFloatMap.values;
        long[] jArr = objectFloatMap.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        Object obj = null;
        if (length >= 0) {
            float f3 = Float.POSITIVE_INFINITY;
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j3) < 128) {
                            int i6 = (i3 << 3) + i5;
                            Object obj2 = objArr[i6];
                            float fAbs = Math.abs(position - fArr[i6]);
                            if (fAbs <= f3) {
                                f3 = fAbs;
                                obj = obj2;
                            }
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                    if (i3 != length) {
                        break;
                    }
                    i3++;
                }
            }
        }
        return obj;
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    /* JADX INFO: renamed from: c */
    public boolean mo4665c(Object value) {
        return this.anchors.m2550b(value);
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    /* JADX INFO: renamed from: d */
    public float mo4666d() {
        return AnchoredDraggableKt.m4427m(this.anchors);
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    /* JADX INFO: renamed from: e */
    public float mo4667e(Object value) {
        return this.anchors.m2554f(value, Float.NaN);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof MapDraggableAnchors) {
            return Intrinsics.m151739e(this.anchors, ((MapDraggableAnchors) other).anchors);
        }
        return false;
    }

    @Override // androidx.compose.foundation.gestures.DraggableAnchors
    /* JADX INFO: renamed from: f */
    public float mo4668f() {
        return AnchoredDraggableKt.m4426l(this.anchors);
    }

    public int hashCode() {
        return this.anchors.hashCode() * 31;
    }

    public String toString() {
        return "MapDraggableAnchors(" + this.anchors + ')';
    }
}
