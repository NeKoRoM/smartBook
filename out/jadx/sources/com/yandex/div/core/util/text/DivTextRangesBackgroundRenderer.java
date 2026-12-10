package com.yandex.div.core.util.text;

import android.graphics.Canvas;
import android.text.Layout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div2.DivTextRangeBackground;
import com.yandex.div2.DivTextRangeBorder;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\bJS\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0018\u0010\bJ\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0019\u0010\b¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div/core/util/text/DivTextRangesBackgroundRenderer;", "", "<init>", "()V", "Landroid/text/Layout;", "", "line", "c", "(Landroid/text/Layout;I)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/graphics/Canvas;", "canvas", TtmlNode.TAG_LAYOUT, "startLine", "endLine", "startOffset", "endOffset", "Lcom/yandex/div2/DivTextRangeBorder;", "border", "Lcom/yandex/div2/DivTextRangeBackground;", C23480G2.f163257g, "", "a", "(Landroid/graphics/Canvas;Landroid/text/Layout;IIIILcom/yandex/div2/DivTextRangeBorder;Lcom/yandex/div2/DivTextRangeBackground;)V", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class DivTextRangesBackgroundRenderer {
    /* JADX INFO: renamed from: c */
    private final int m120901c(Layout layout, int i3) {
        int lineBottom = layout.getLineBottom(i3);
        boolean z2 = i3 == layout.getLineCount() - 1;
        float spacingAdd = layout.getSpacingAdd();
        float spacingMultiplier = layout.getSpacingMultiplier();
        if ((spacingAdd == 0.0f && spacingMultiplier == 1.0f) || z2) {
            return lineBottom;
        }
        if (Float.compare(spacingMultiplier, 1.0f) != 0) {
            float fM120902d = m120902d(layout, i3);
            spacingAdd = fM120902d - ((fM120902d - spacingAdd) / spacingMultiplier);
        }
        return (int) (lineBottom - spacingAdd);
    }

    /* JADX INFO: renamed from: d */
    private final int m120902d(Layout layout, int i3) {
        return layout.getLineTop(i3 + 1) - layout.getLineTop(i3);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo120903a(Canvas canvas, Layout layout, int startLine, int endLine, int startOffset, int endOffset, DivTextRangeBorder border, DivTextRangeBackground background);

    /* JADX INFO: renamed from: b */
    protected final int m120904b(Layout layout, int line) {
        Intrinsics.m151744j(layout, "layout");
        int iM120901c = m120901c(layout, line);
        return line == layout.getLineCount() + (-1) ? iM120901c - layout.getBottomPadding() : iM120901c;
    }

    /* JADX INFO: renamed from: e */
    protected final int m120905e(Layout layout, int line) {
        Intrinsics.m151744j(layout, "layout");
        int lineTop = layout.getLineTop(line);
        return line == 0 ? lineTop - layout.getTopPadding() : lineTop;
    }
}
