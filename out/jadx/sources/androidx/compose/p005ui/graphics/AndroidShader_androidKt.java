package androidx.compose.p005ui.graphics;

import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import androidx.compose.p005ui.geometry.Offset;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aL\u0010\f\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001aL\u0010\u0010\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a<\u0010\u0012\u001a\u00060\nj\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0019\u001a\u00020\u00182\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a7\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a-\u0010 \u001a\u00020\u001f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0002¢\u0006\u0004\b \u0010!*\n\u0010\"\"\u00020\n2\u00020\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m150671d2 = {"Landroidx/compose/ui/geometry/Offset;", "from", "to", "", "Landroidx/compose/ui/graphics/Color;", "colors", "", "colorStops", "Landroidx/compose/ui/graphics/TileMode;", "tileMode", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "a", "(JJLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", TtmlNode.CENTER, "radius", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JFLjava/util/List;Ljava/util/List;I)Landroid/graphics/Shader;", "c", "(JLjava/util/List;Ljava/util/List;)Landroid/graphics/Shader;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/List;)I", "numTransparentColors", "", "e", "(Ljava/util/List;I)[I", "stops", "", "f", "(Ljava/util/List;Ljava/util/List;I)[F", "", "g", "(Ljava/util/List;Ljava/util/List;)V", "Shader", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidShader_androidKt {
    /* JADX INFO: renamed from: a */
    public static final Shader m17692a(long j3, long j4, List list, List list2, int i3) {
        m17698g(list, list2);
        int iM17695d = m17695d(list);
        return new LinearGradient(Offset.m17462m(j3), Offset.m17463n(j3), Offset.m17462m(j4), Offset.m17463n(j4), m17696e(list, iM17695d), m17697f(list2, list, iM17695d), AndroidTileMode_androidKt.m17699a(i3));
    }

    /* JADX INFO: renamed from: b */
    public static final Shader m17693b(long j3, float f3, List list, List list2, int i3) {
        m17698g(list, list2);
        int iM17695d = m17695d(list);
        return new RadialGradient(Offset.m17462m(j3), Offset.m17463n(j3), f3, m17696e(list, iM17695d), m17697f(list2, list, iM17695d), AndroidTileMode_androidKt.m17699a(i3));
    }

    /* JADX INFO: renamed from: c */
    public static final Shader m17694c(long j3, List list, List list2) {
        m17698g(list, list2);
        int iM17695d = m17695d(list);
        return new SweepGradient(Offset.m17462m(j3), Offset.m17463n(j3), m17696e(list, iM17695d), m17697f(list2, list, iM17695d));
    }

    /* JADX INFO: renamed from: d */
    public static final int m17695d(List list) {
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int iP = CollectionsKt.m151044p(list);
        for (int i4 = 1; i4 < iP; i4++) {
            if (Color.m17829o(((Color) list.get(i4)).getValue()) == 0.0f) {
                i3++;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: e */
    public static final int[] m17696e(List list, int i3) {
        int i4;
        int i5 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i5 < size) {
                iArr[i5] = ColorKt.m17856j(((Color) list.get(i5)).getValue());
                i5++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i3];
        int iP = CollectionsKt.m151044p(list);
        int size2 = list.size();
        int i6 = 0;
        while (i5 < size2) {
            long value = ((Color) list.get(i5)).getValue();
            if (Color.m17829o(value) == 0.0f) {
                if (i5 == 0) {
                    i4 = i6 + 1;
                    iArr2[i6] = ColorKt.m17856j(Color.m17826l(((Color) list.get(1)).getValue(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else if (i5 == iP) {
                    i4 = i6 + 1;
                    iArr2[i6] = ColorKt.m17856j(Color.m17826l(((Color) list.get(i5 - 1)).getValue(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                } else {
                    int i7 = i6 + 1;
                    iArr2[i6] = ColorKt.m17856j(Color.m17826l(((Color) list.get(i5 - 1)).getValue(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                    i6 += 2;
                    iArr2[i7] = ColorKt.m17856j(Color.m17826l(((Color) list.get(i5 + 1)).getValue(), 0.0f, 0.0f, 0.0f, 0.0f, 14, null));
                }
                i6 = i4;
            } else {
                iArr2[i6] = ColorKt.m17856j(value);
                i6++;
            }
            i5++;
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: f */
    public static final float[] m17697f(List list, List list2, int i3) {
        if (i3 == 0) {
            if (list != null) {
                return CollectionsKt.m151131l1(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i3];
        fArr[0] = list != null ? ((Number) list.get(0)).floatValue() : 0.0f;
        int iP = CollectionsKt.m151044p(list2);
        int i4 = 1;
        for (int i5 = 1; i5 < iP; i5++) {
            long value = ((Color) list2.get(i5)).getValue();
            float fFloatValue = list != null ? ((Number) list.get(i5)).floatValue() : i5 / CollectionsKt.m151044p(list2);
            int i6 = i4 + 1;
            fArr[i4] = fFloatValue;
            if (Color.m17829o(value) == 0.0f) {
                i4 += 2;
                fArr[i6] = fFloatValue;
            } else {
                i4 = i6;
            }
        }
        fArr[i4] = list != null ? ((Number) list.get(CollectionsKt.m151044p(list2))).floatValue() : 1.0f;
        return fArr;
    }

    /* JADX INFO: renamed from: g */
    private static final void m17698g(List list, List list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != list2.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }
}
