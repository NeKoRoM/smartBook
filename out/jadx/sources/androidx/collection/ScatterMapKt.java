package androidx.collection;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a%\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0014\u0010\u0011\u001a\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0015\u0010\u0011\"\u0014\u0010\u0017\u001a\u00020\u00058\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016\"\"\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00190\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001a*\f\b\u0000\u0010\u001d\"\u00020\u001c2\u00020\u001c*\f\b\u0000\u0010\u001e\"\u00020\u001c2\u00020\u001c*\f\b\u0000\u0010\u001f\"\u00020\u001c2\u00020\u001c¨\u0006 "}, m150671d2 = {"K", "V", "Landroidx/collection/MutableScatterMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/collection/MutableScatterMap;", "", TtmlNode.TAG_METADATA, "", "capacity", "", "a", "([JI)V", "start", TtmlNode.END, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([JII)I", "e", "(I)I", C13832nb.f102296q, "f", "c", "g", "[J", "EmptyGroup", "", "", "Landroidx/collection/MutableScatterMap;", "EmptyScatterMap", "", "Bitmask", "Group", "StaticBitmask", "collection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ScatterMapKt {

    /* JADX INFO: renamed from: a */
    public static final long[] f4180a = {-9187201950435737345L, -1};

    /* JADX INFO: renamed from: b */
    private static final MutableScatterMap f4181b = new MutableScatterMap(0);

    /* JADX INFO: renamed from: a */
    public static final void m2605a(long[] metadata, int i3) {
        Intrinsics.m151744j(metadata, "metadata");
        int i4 = (i3 + 7) >> 3;
        for (int i5 = 0; i5 < i4; i5++) {
            long j3 = metadata[i5] & (-9187201950435737472L);
            metadata[i5] = (-72340172838076674L) & ((~j3) + (j3 >>> 7));
        }
        int iV0 = ArraysKt.m151006v0(metadata);
        int i6 = iV0 - 1;
        metadata[i6] = (metadata[i6] & 72057594037927935L) | (-72057594037927936L);
        metadata[iV0] = metadata[0];
    }

    /* JADX INFO: renamed from: b */
    public static final int m2606b(long[] metadata, int i3, int i4) {
        Intrinsics.m151744j(metadata, "metadata");
        while (i3 < i4) {
            if (((metadata[i3 >> 3] >> ((i3 & 7) << 3)) & 255) == 128) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static final int m2607c(int i3) {
        if (i3 == 7) {
            return 6;
        }
        return i3 - (i3 / 8);
    }

    /* JADX INFO: renamed from: d */
    public static final MutableScatterMap m2608d() {
        return new MutableScatterMap(0, 1, null);
    }

    /* JADX INFO: renamed from: e */
    public static final int m2609e(int i3) {
        if (i3 == 0) {
            return 6;
        }
        return (i3 * 2) + 1;
    }

    /* JADX INFO: renamed from: f */
    public static final int m2610f(int i3) {
        if (i3 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public static final int m2611g(int i3) {
        if (i3 == 7) {
            return 8;
        }
        return i3 + ((i3 - 1) / 7);
    }
}
