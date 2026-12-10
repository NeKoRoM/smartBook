package androidx.compose.p005ui.text.android.style;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b#\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b$\u0010%R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u0016\u0010,\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u001fR\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001fR$\u00102\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u0010\u001f\u001a\u0004\b\u001e\u00101R$\u00104\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u0010\u001f\u001a\u0004\b \u00101¨\u00065"}, m150671d2 = {"Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "Landroid/text/style/LineHeightSpan;", "", "lineHeight", "", "startIndex", "endIndex", "", "trimFirstLineTop", "trimLastLineBottom", "topRatio", "<init>", "(FIIZZF)V", "Landroid/graphics/Paint$FontMetricsInt;", "fontMetricsInt", "", "a", "(Landroid/graphics/Paint$FontMetricsInt;)V", "", "text", "start", TtmlNode.END, "spanStartVertical", "chooseHeight", "(Ljava/lang/CharSequence;IIIILandroid/graphics/Paint$FontMetricsInt;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IIZ)Landroidx/compose/ui/text/android/style/LineHeightStyleSpan;", "F", "getLineHeight", "()F", "c", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "Z", "g", "e", "()Z", "h", "i", "firstAscent", "j", "ascent", CampaignEx.JSON_KEY_AD_K, "descent", "l", "lastDescent", "<set-?>", "m", "()I", "firstAscentDiff", C13832nb.f102296q, "lastDescentDiff", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LineHeightStyleSpan implements LineHeightSpan {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float lineHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int startIndex;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int endIndex;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean trimFirstLineTop;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean trimLastLineBottom;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final float topRatio;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int firstAscent = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int ascent = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int descent = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int lastDescent = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int firstAscentDiff;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int lastDescentDiff;

    public LineHeightStyleSpan(float f3, int i3, int i4, boolean z2, boolean z3, float f4) {
        this.lineHeight = f3;
        this.startIndex = i3;
        this.endIndex = i4;
        this.trimFirstLineTop = z2;
        this.trimLastLineBottom = z3;
        this.topRatio = f4;
        if ((0.0f > f4 || f4 > 1.0f) && f4 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m22697a(Paint.FontMetricsInt fontMetricsInt) {
        int iM22702a = LineHeightStyleSpan_androidKt.m22702a(fontMetricsInt);
        int iCeil = (int) Math.ceil(this.lineHeight);
        int i3 = iCeil - iM22702a;
        float fAbs = this.topRatio;
        if (fAbs == -1.0f) {
            fAbs = Math.abs(fontMetricsInt.ascent) / LineHeightStyleSpan_androidKt.m22702a(fontMetricsInt);
        }
        int iCeil2 = (int) (i3 <= 0 ? Math.ceil(i3 * fAbs) : Math.ceil(i3 * (1.0f - fAbs)));
        int i4 = fontMetricsInt.descent;
        int i5 = iCeil2 + i4;
        this.descent = i5;
        int i6 = i5 - iCeil;
        this.ascent = i6;
        if (this.trimFirstLineTop) {
            i6 = fontMetricsInt.ascent;
        }
        this.firstAscent = i6;
        if (this.trimLastLineBottom) {
            i5 = i4;
        }
        this.lastDescent = i5;
        this.firstAscentDiff = fontMetricsInt.ascent - i6;
        this.lastDescentDiff = i5 - i4;
    }

    /* JADX INFO: renamed from: b */
    public final LineHeightStyleSpan m22698b(int startIndex, int endIndex, boolean trimFirstLineTop) {
        return new LineHeightStyleSpan(this.lineHeight, startIndex, endIndex, trimFirstLineTop, this.trimLastLineBottom, this.topRatio);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getFirstAscentDiff() {
        return this.firstAscentDiff;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int start, int end, int spanStartVertical, int lineHeight, Paint.FontMetricsInt fontMetricsInt) {
        if (LineHeightStyleSpan_androidKt.m22702a(fontMetricsInt) <= 0) {
            return;
        }
        boolean z2 = start == this.startIndex;
        boolean z3 = end == this.endIndex;
        if (z2 && z3 && this.trimFirstLineTop && this.trimLastLineBottom) {
            return;
        }
        if (this.firstAscent == Integer.MIN_VALUE) {
            m22697a(fontMetricsInt);
        }
        fontMetricsInt.ascent = z2 ? this.firstAscent : this.ascent;
        fontMetricsInt.descent = z3 ? this.lastDescent : this.descent;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getLastDescentDiff() {
        return this.lastDescentDiff;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getTrimLastLineBottom() {
        return this.trimLastLineBottom;
    }
}
