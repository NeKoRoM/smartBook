package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.geometry.MutableRect;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00042\u00020\u0001:\u0001.B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ+\u0010 \u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b \u0010!J+\u0010\"\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\u00172\b\b\u0002\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010!J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/"}, m150671d2 = {"Landroidx/compose/ui/graphics/Matrix;", "", "", "values", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([F)[F", "Landroidx/compose/ui/geometry/Offset;", "point", "f", "([FJ)J", "Landroidx/compose/ui/geometry/MutableRect;", "rect", "", "g", "([FLandroidx/compose/ui/geometry/MutableRect;)V", "m", C13832nb.f102296q, "([F[F)V", "", "o", "([F)Ljava/lang/String;", "h", "([F)V", "", "degrees", "i", "([FF)V", "j", CampaignEx.JSON_KEY_AD_K, "x", "y", "z", "l", "([FFFF)V", TtmlNode.TAG_P, "", "e", "([F)I", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([FLjava/lang/Object;)Z", "a", "[F", "getValues", "()[F", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
@SourceDebugExtension
public final class Matrix {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float[] values;

    private /* synthetic */ Matrix(float[] fArr) {
        this.values = fArr;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ Matrix m17993a(float[] fArr) {
        return new Matrix(fArr);
    }

    /* JADX INFO: renamed from: b */
    public static float[] m17994b(float[] fArr) {
        return fArr;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ float[] m17995c(float[] fArr, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        }
        return m17994b(fArr);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m17996d(float[] fArr, Object obj) {
        return (obj instanceof Matrix) && Intrinsics.m151739e(fArr, ((Matrix) obj).getValues());
    }

    /* JADX INFO: renamed from: e */
    public static int m17997e(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    /* JADX INFO: renamed from: f */
    public static final long m17998f(float[] fArr, long j3) {
        float fM17462m = Offset.m17462m(j3);
        float fM17463n = Offset.m17463n(j3);
        float f3 = 1 / (((fArr[3] * fM17462m) + (fArr[7] * fM17463n)) + fArr[15]);
        if (Float.isInfinite(f3) || Float.isNaN(f3)) {
            f3 = 0.0f;
        }
        return OffsetKt.m17475a(((fArr[0] * fM17462m) + (fArr[4] * fM17463n) + fArr[12]) * f3, f3 * ((fArr[1] * fM17462m) + (fArr[5] * fM17463n) + fArr[13]));
    }

    /* JADX INFO: renamed from: g */
    public static final void m17999g(float[] fArr, MutableRect mutableRect) {
        long jM17998f = m17998f(fArr, OffsetKt.m17475a(mutableRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), mutableRect.getTop()));
        long jM17998f2 = m17998f(fArr, OffsetKt.m17475a(mutableRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), mutableRect.getBottom()));
        long jM17998f3 = m17998f(fArr, OffsetKt.m17475a(mutableRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String(), mutableRect.getTop()));
        long jM17998f4 = m17998f(fArr, OffsetKt.m17475a(mutableRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String(), mutableRect.getBottom()));
        mutableRect.m17446i(Math.min(Math.min(Offset.m17462m(jM17998f), Offset.m17462m(jM17998f2)), Math.min(Offset.m17462m(jM17998f3), Offset.m17462m(jM17998f4))));
        mutableRect.m17448k(Math.min(Math.min(Offset.m17463n(jM17998f), Offset.m17463n(jM17998f2)), Math.min(Offset.m17463n(jM17998f3), Offset.m17463n(jM17998f4))));
        mutableRect.m17447j(Math.max(Math.max(Offset.m17462m(jM17998f), Offset.m17462m(jM17998f2)), Math.max(Offset.m17462m(jM17998f3), Offset.m17462m(jM17998f4))));
        mutableRect.m17445h(Math.max(Math.max(Offset.m17463n(jM17998f), Offset.m17463n(jM17998f2)), Math.max(Offset.m17463n(jM17998f3), Offset.m17463n(jM17998f4))));
    }

    /* JADX INFO: renamed from: h */
    public static final void m18000h(float[] fArr) {
        int i3 = 0;
        while (i3 < 4) {
            int i4 = 0;
            while (i4 < 4) {
                fArr[(i4 * 4) + i3] = i3 == i4 ? 1.0f : 0.0f;
                i4++;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m18001i(float[] fArr, float f3) {
        double d3 = (((double) f3) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d3);
        float fSin = (float) Math.sin(d3);
        float f4 = fArr[1];
        float f5 = fArr[2];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[9];
        float f9 = fArr[10];
        float f10 = fArr[13];
        float f11 = fArr[14];
        fArr[1] = (f4 * fCos) - (f5 * fSin);
        fArr[2] = (f4 * fSin) + (f5 * fCos);
        fArr[5] = (f6 * fCos) - (f7 * fSin);
        fArr[6] = (f6 * fSin) + (f7 * fCos);
        fArr[9] = (f8 * fCos) - (f9 * fSin);
        fArr[10] = (f8 * fSin) + (f9 * fCos);
        fArr[13] = (f10 * fCos) - (f11 * fSin);
        fArr[14] = (f10 * fSin) + (f11 * fCos);
    }

    /* JADX INFO: renamed from: j */
    public static final void m18002j(float[] fArr, float f3) {
        double d3 = (((double) f3) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d3);
        float fSin = (float) Math.sin(d3);
        float f4 = fArr[0];
        float f5 = fArr[2];
        float f6 = fArr[4];
        float f7 = fArr[6];
        float f8 = fArr[8];
        float f9 = fArr[10];
        float f10 = fArr[12];
        float f11 = fArr[14];
        fArr[0] = (f4 * fCos) + (f5 * fSin);
        fArr[2] = ((-f4) * fSin) + (f5 * fCos);
        fArr[4] = (f6 * fCos) + (f7 * fSin);
        fArr[6] = ((-f6) * fSin) + (f7 * fCos);
        fArr[8] = (f8 * fCos) + (f9 * fSin);
        fArr[10] = ((-f8) * fSin) + (f9 * fCos);
        fArr[12] = (f10 * fCos) + (f11 * fSin);
        fArr[14] = ((-f10) * fSin) + (f11 * fCos);
    }

    /* JADX INFO: renamed from: k */
    public static final void m18003k(float[] fArr, float f3) {
        double d3 = (((double) f3) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d3);
        float fSin = (float) Math.sin(d3);
        float f4 = fArr[0];
        float f5 = fArr[4];
        float f6 = (fCos * f4) + (fSin * f5);
        float f7 = -fSin;
        float f8 = fArr[1];
        float f9 = fArr[5];
        float f10 = (fCos * f8) + (fSin * f9);
        float f11 = fArr[2];
        float f12 = fArr[6];
        float f13 = (fCos * f11) + (fSin * f12);
        float f14 = fArr[3];
        float f15 = fArr[7];
        fArr[0] = f6;
        fArr[1] = f10;
        fArr[2] = f13;
        fArr[3] = (fCos * f14) + (fSin * f15);
        fArr[4] = (f4 * f7) + (f5 * fCos);
        fArr[5] = (f8 * f7) + (f9 * fCos);
        fArr[6] = (f11 * f7) + (f12 * fCos);
        fArr[7] = (f7 * f14) + (fCos * f15);
    }

    /* JADX INFO: renamed from: l */
    public static final void m18004l(float[] fArr, float f3, float f4, float f5) {
        fArr[0] = fArr[0] * f3;
        fArr[1] = fArr[1] * f3;
        fArr[2] = fArr[2] * f3;
        fArr[3] = fArr[3] * f3;
        fArr[4] = fArr[4] * f4;
        fArr[5] = fArr[5] * f4;
        fArr[6] = fArr[6] * f4;
        fArr[7] = fArr[7] * f4;
        fArr[8] = fArr[8] * f5;
        fArr[9] = fArr[9] * f5;
        fArr[10] = fArr[10] * f5;
        fArr[11] = fArr[11] * f5;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m18005m(float[] fArr, float f3, float f4, float f5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = 1.0f;
        }
        if ((i3 & 2) != 0) {
            f4 = 1.0f;
        }
        if ((i3 & 4) != 0) {
            f5 = 1.0f;
        }
        m18004l(fArr, f3, f4, f5);
    }

    /* JADX INFO: renamed from: n */
    public static final void m18006n(float[] fArr, float[] fArr2) {
        float fM18012b = MatrixKt.m18012b(fArr, 0, fArr2, 0);
        float fM18012b2 = MatrixKt.m18012b(fArr, 0, fArr2, 1);
        float fM18012b3 = MatrixKt.m18012b(fArr, 0, fArr2, 2);
        float fM18012b4 = MatrixKt.m18012b(fArr, 0, fArr2, 3);
        float fM18012b5 = MatrixKt.m18012b(fArr, 1, fArr2, 0);
        float fM18012b6 = MatrixKt.m18012b(fArr, 1, fArr2, 1);
        float fM18012b7 = MatrixKt.m18012b(fArr, 1, fArr2, 2);
        float fM18012b8 = MatrixKt.m18012b(fArr, 1, fArr2, 3);
        float fM18012b9 = MatrixKt.m18012b(fArr, 2, fArr2, 0);
        float fM18012b10 = MatrixKt.m18012b(fArr, 2, fArr2, 1);
        float fM18012b11 = MatrixKt.m18012b(fArr, 2, fArr2, 2);
        float fM18012b12 = MatrixKt.m18012b(fArr, 2, fArr2, 3);
        float fM18012b13 = MatrixKt.m18012b(fArr, 3, fArr2, 0);
        float fM18012b14 = MatrixKt.m18012b(fArr, 3, fArr2, 1);
        float fM18012b15 = MatrixKt.m18012b(fArr, 3, fArr2, 2);
        float fM18012b16 = MatrixKt.m18012b(fArr, 3, fArr2, 3);
        fArr[0] = fM18012b;
        fArr[1] = fM18012b2;
        fArr[2] = fM18012b3;
        fArr[3] = fM18012b4;
        fArr[4] = fM18012b5;
        fArr[5] = fM18012b6;
        fArr[6] = fM18012b7;
        fArr[7] = fM18012b8;
        fArr[8] = fM18012b9;
        fArr[9] = fM18012b10;
        fArr[10] = fM18012b11;
        fArr[11] = fM18012b12;
        fArr[12] = fM18012b13;
        fArr[13] = fM18012b14;
        fArr[14] = fM18012b15;
        fArr[15] = fM18012b16;
    }

    /* JADX INFO: renamed from: o */
    public static String m18007o(float[] fArr) {
        return StringsKt.m157939f("\n            |" + fArr[0] + ' ' + fArr[1] + ' ' + fArr[2] + ' ' + fArr[3] + "|\n            |" + fArr[4] + ' ' + fArr[5] + ' ' + fArr[6] + ' ' + fArr[7] + "|\n            |" + fArr[8] + ' ' + fArr[9] + ' ' + fArr[10] + ' ' + fArr[11] + "|\n            |" + fArr[12] + ' ' + fArr[13] + ' ' + fArr[14] + ' ' + fArr[15] + "|\n        ");
    }

    /* JADX INFO: renamed from: p */
    public static final void m18008p(float[] fArr, float f3, float f4, float f5) {
        float f6 = (fArr[0] * f3) + (fArr[4] * f4) + (fArr[8] * f5) + fArr[12];
        float f7 = (fArr[1] * f3) + (fArr[5] * f4) + (fArr[9] * f5) + fArr[13];
        float f8 = (fArr[2] * f3) + (fArr[6] * f4) + (fArr[10] * f5) + fArr[14];
        float f9 = (fArr[3] * f3) + (fArr[7] * f4) + (fArr[11] * f5) + fArr[15];
        fArr[12] = f6;
        fArr[13] = f7;
        fArr[14] = f8;
        fArr[15] = f9;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m18009q(float[] fArr, float f3, float f4, float f5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = 0.0f;
        }
        if ((i3 & 2) != 0) {
            f4 = 0.0f;
        }
        if ((i3 & 4) != 0) {
            f5 = 0.0f;
        }
        m18008p(fArr, f3, f4, f5);
    }

    public boolean equals(Object obj) {
        return m17996d(this.values, obj);
    }

    public int hashCode() {
        return m17997e(this.values);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final /* synthetic */ float[] getValues() {
        return this.values;
    }

    public String toString() {
        return m18007o(this.values);
    }
}
