package androidx.compose.foundation.text.input.internal;

import android.graphics.PointF;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.platform.ViewConfiguration;
import androidx.compose.p005ui.text.MultiParagraph;
import androidx.compose.p005ui.text.TextGranularity;
import androidx.compose.p005ui.text.TextInclusionStrategy;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.TextRangeKt;
import androidx.compose.p005ui.text.input.EditCommand;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001e\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a.\u0010\u0017\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a6\u0010\u001b\u001a\u00020\u0000*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a.\u0010\u001e\u001a\u00020\u0000*\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a6\u0010 \u001a\u00020\u0000*\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001b\u0010#\u001a\u00020\u0000*\u00020\u00012\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$\u001a(\u0010(\u001a\u00020\u0005*\u00020\u00102\u0006\u0010%\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a&\u0010*\u001a\u00020\u0005*\u00020\u001d2\u0006\u0010%\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010-\u001a\u00020\u0006*\u00020,2\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b-\u0010.\u001a:\u00102\u001a\u00020\u0000*\u0004\u0018\u00010/2\u0006\u0010\u0012\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a2\u00104\u001a\u00020\u0005*\u00020/2\u0006\u0010%\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010'\u001a\u0004\u0018\u00010&H\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a<\u00108\u001a\u00020\u0000*\u0004\u0018\u00010,2\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u0001002\b\u0010'\u001a\u0004\u0018\u00010&H\u0002ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a(\u0010;\u001a\u00020\u0005*\u00020/2\u0006\u0010:\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001a#\u0010@\u001a\u00020>2\u0012\u0010?\u001a\n\u0012\u0006\b\u0001\u0012\u00020>0=\"\u00020>H\u0002¢\u0006\u0004\b@\u0010A\u001a\"\u0010D\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\bD\u0010E\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006F"}, m150671d2 = {"Landroidx/compose/ui/text/TextRange;", "", "text", "m", "(JLjava/lang/CharSequence;)J", "", "", "A", "(I)Z", "C", "D", "B", "Landroid/graphics/PointF;", "Landroidx/compose/ui/geometry/Offset;", "F", "(Landroid/graphics/PointF;)J", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "Landroidx/compose/ui/geometry/Rect;", "rectInScreen", "Landroidx/compose/ui/text/TextGranularity;", "granularity", "Landroidx/compose/ui/text/TextInclusionStrategy;", "inclusionStrategy", "w", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "startRectInScreen", "endRectInScreen", "y", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "v", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "x", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "offset", "E", "(Ljava/lang/CharSequence;I)J", "pointInScreen", "Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "r", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;JLandroidx/compose/ui/platform/ViewConfiguration;)I", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/foundation/text/LegacyTextFieldState;JLandroidx/compose/ui/platform/ViewConfiguration;)I", "Landroidx/compose/ui/text/TextLayoutResult;", "z", "(Landroidx/compose/ui/text/TextLayoutResult;I)Z", "Landroidx/compose/ui/text/MultiParagraph;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layoutCoordinates", "u", "(Landroidx/compose/ui/text/MultiParagraph;Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/layout/LayoutCoordinates;ILandroidx/compose/ui/text/TextInclusionStrategy;)J", "s", "(Landroidx/compose/ui/text/MultiParagraph;JLandroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/platform/ViewConfiguration;)I", "startPointInScreen", "endPointerInScreen", "t", "(Landroidx/compose/ui/text/TextLayoutResult;JJLandroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/platform/ViewConfiguration;)J", "localPoint", TtmlNode.TAG_P, "(Landroidx/compose/ui/text/MultiParagraph;JLandroidx/compose/ui/platform/ViewConfiguration;)I", "", "Landroidx/compose/ui/text/input/EditCommand;", "editCommands", C13832nb.f102296q, "([Landroidx/compose/ui/text/input/EditCommand;)Landroidx/compose/ui/text/input/EditCommand;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "o", "(JJ)J", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class HandwritingGesture_androidKt {
    /* JADX INFO: renamed from: A */
    private static final boolean m7726A(int i3) {
        int type = Character.getType(i3);
        return type == 14 || type == 13 || i3 == 10;
    }

    /* JADX INFO: renamed from: B */
    private static final boolean m7727B(int i3) {
        int type = Character.getType(i3);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    /* JADX INFO: renamed from: C */
    private static final boolean m7728C(int i3) {
        return Character.isWhitespace(i3) || i3 == 160;
    }

    /* JADX INFO: renamed from: D */
    private static final boolean m7729D(int i3) {
        return m7728C(i3) && !m7726A(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final long m7730E(CharSequence charSequence, int i3) {
        int iCharCount = i3;
        while (iCharCount > 0) {
            int iM7611c = CodepointHelpers_jvmKt.m7611c(charSequence, iCharCount);
            if (!m7728C(iM7611c)) {
                break;
            }
            iCharCount -= Character.charCount(iM7611c);
        }
        while (i3 < charSequence.length()) {
            int iM7610b = CodepointHelpers_jvmKt.m7610b(charSequence, i3);
            if (!m7728C(iM7610b)) {
                break;
            }
            i3 += CodepointHelpers_jvmKt.m7609a(iM7610b);
        }
        return TextRangeKt.m22402b(iCharCount, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final long m7731F(PointF pointF) {
        return OffsetKt.m17475a(pointF.x, pointF.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final long m7744m(long j3, CharSequence charSequence) {
        int iM22395n = TextRange.m22395n(j3);
        int iM22390i = TextRange.m22390i(j3);
        int iCodePointBefore = iM22395n > 0 ? Character.codePointBefore(charSequence, iM22395n) : 10;
        int iCodePointAt = iM22390i < charSequence.length() ? Character.codePointAt(charSequence, iM22390i) : 10;
        if (m7729D(iCodePointBefore) && (m7728C(iCodePointAt) || m7727B(iCodePointAt))) {
            do {
                iM22395n -= Character.charCount(iCodePointBefore);
                if (iM22395n == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iM22395n);
            } while (m7729D(iCodePointBefore));
            return TextRangeKt.m22402b(iM22395n, iM22390i);
        }
        if (!m7729D(iCodePointAt)) {
            return j3;
        }
        if (!m7728C(iCodePointBefore) && !m7727B(iCodePointBefore)) {
            return j3;
        }
        do {
            iM22390i += Character.charCount(iCodePointAt);
            if (iM22390i == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iM22390i);
        } while (m7729D(iCodePointAt));
        return TextRangeKt.m22402b(iM22395n, iM22390i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final EditCommand m7745n(final EditCommand... editCommandArr) {
        return new EditCommand() { // from class: androidx.compose.foundation.text.input.internal.HandwritingGesture_androidKt$compoundEditCommand$1
            @Override // androidx.compose.p005ui.text.input.EditCommand
            /* JADX INFO: renamed from: a */
            public void mo7758a(androidx.compose.p005ui.text.input.EditingBuffer buffer) {
                for (EditCommand editCommand : editCommandArr) {
                    editCommand.mo7758a(buffer);
                }
            }
        };
    }

    /* JADX INFO: renamed from: o */
    private static final long m7746o(long j3, long j4) {
        return TextRangeKt.m22402b(Math.min(TextRange.m22395n(j3), TextRange.m22395n(j3)), Math.max(TextRange.m22390i(j4), TextRange.m22390i(j4)));
    }

    /* JADX INFO: renamed from: p */
    private static final int m7747p(MultiParagraph multiParagraph, long j3, ViewConfiguration viewConfiguration) {
        float fMo20248d = viewConfiguration != null ? viewConfiguration.mo20248d() : 0.0f;
        int iM22090p = multiParagraph.m22090p(Offset.m17463n(j3));
        if (Offset.m17463n(j3) < multiParagraph.m22094t(iM22090p) - fMo20248d || Offset.m17463n(j3) > multiParagraph.m22086l(iM22090p) + fMo20248d || Offset.m17462m(j3) < (-fMo20248d) || Offset.m17462m(j3) > multiParagraph.getWidth() + fMo20248d) {
            return -1;
        }
        return iM22090p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final int m7748q(LegacyTextFieldState legacyTextFieldState, long j3, ViewConfiguration viewConfiguration) {
        TextLayoutResult value;
        MultiParagraph multiParagraph;
        TextLayoutResultProxy textLayoutResultProxyM7146j = legacyTextFieldState.m7146j();
        if (textLayoutResultProxyM7146j == null || (value = textLayoutResultProxyM7146j.getValue()) == null || (multiParagraph = value.getMultiParagraph()) == null) {
            return -1;
        }
        return m7750s(multiParagraph, j3, legacyTextFieldState.m7145i(), viewConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final int m7749r(TextLayoutState textLayoutState, long j3, ViewConfiguration viewConfiguration) {
        MultiParagraph multiParagraph;
        TextLayoutResult textLayoutResultM8027f = textLayoutState.m8027f();
        if (textLayoutResultM8027f == null || (multiParagraph = textLayoutResultM8027f.getMultiParagraph()) == null) {
            return -1;
        }
        return m7750s(multiParagraph, j3, textLayoutState.m8030j(), viewConfiguration);
    }

    /* JADX INFO: renamed from: s */
    private static final int m7750s(MultiParagraph multiParagraph, long j3, LayoutCoordinates layoutCoordinates, ViewConfiguration viewConfiguration) {
        long jMo19652m;
        int iM7747p;
        if (layoutCoordinates == null || (iM7747p = m7747p(multiParagraph, (jMo19652m = layoutCoordinates.mo19652m(j3)), viewConfiguration)) == -1) {
            return -1;
        }
        return multiParagraph.m22095u(Offset.m17456g(jMo19652m, 0.0f, (multiParagraph.m22094t(iM7747p) + multiParagraph.m22086l(iM7747p)) / 2.0f, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final long m7751t(TextLayoutResult textLayoutResult, long j3, long j4, LayoutCoordinates layoutCoordinates, ViewConfiguration viewConfiguration) {
        if (textLayoutResult == null || layoutCoordinates == null) {
            return TextRange.INSTANCE.m22400a();
        }
        long jMo19652m = layoutCoordinates.mo19652m(j3);
        long jMo19652m2 = layoutCoordinates.mo19652m(j4);
        int iM7747p = m7747p(textLayoutResult.getMultiParagraph(), jMo19652m, viewConfiguration);
        int iM7747p2 = m7747p(textLayoutResult.getMultiParagraph(), jMo19652m2, viewConfiguration);
        if (iM7747p != -1) {
            if (iM7747p2 != -1) {
                iM7747p = Math.min(iM7747p, iM7747p2);
            }
            iM7747p2 = iM7747p;
        } else if (iM7747p2 == -1) {
            return TextRange.INSTANCE.m22400a();
        }
        float fM22368v = (textLayoutResult.m22368v(iM7747p2) + textLayoutResult.m22360m(iM7747p2)) / 2;
        return textLayoutResult.getMultiParagraph().m22100z(new Rect(Math.min(Offset.m17462m(jMo19652m), Offset.m17462m(jMo19652m2)), fM22368v - 0.1f, Math.max(Offset.m17462m(jMo19652m), Offset.m17462m(jMo19652m2)), fM22368v + 0.1f), TextGranularity.INSTANCE.m22321a(), TextInclusionStrategy.INSTANCE.m22330g());
    }

    /* JADX INFO: renamed from: u */
    private static final long m7752u(MultiParagraph multiParagraph, Rect rect, LayoutCoordinates layoutCoordinates, int i3, TextInclusionStrategy textInclusionStrategy) {
        return (multiParagraph == null || layoutCoordinates == null) ? TextRange.INSTANCE.m22400a() : multiParagraph.m22100z(rect.m17483B(layoutCoordinates.mo19652m(Offset.INSTANCE.m17474c())), i3, textInclusionStrategy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final long m7753v(LegacyTextFieldState legacyTextFieldState, Rect rect, int i3, TextInclusionStrategy textInclusionStrategy) {
        TextLayoutResult value;
        TextLayoutResultProxy textLayoutResultProxyM7146j = legacyTextFieldState.m7146j();
        return m7752u((textLayoutResultProxyM7146j == null || (value = textLayoutResultProxyM7146j.getValue()) == null) ? null : value.getMultiParagraph(), rect, legacyTextFieldState.m7145i(), i3, textInclusionStrategy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final long m7754w(TextLayoutState textLayoutState, Rect rect, int i3, TextInclusionStrategy textInclusionStrategy) {
        TextLayoutResult textLayoutResultM8027f = textLayoutState.m8027f();
        return m7752u(textLayoutResultM8027f != null ? textLayoutResultM8027f.getMultiParagraph() : null, rect, textLayoutState.m8030j(), i3, textInclusionStrategy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final long m7755x(LegacyTextFieldState legacyTextFieldState, Rect rect, Rect rect2, int i3, TextInclusionStrategy textInclusionStrategy) {
        long jM7753v = m7753v(legacyTextFieldState, rect, i3, textInclusionStrategy);
        if (TextRange.m22389h(jM7753v)) {
            return TextRange.INSTANCE.m22400a();
        }
        long jM7753v2 = m7753v(legacyTextFieldState, rect2, i3, textInclusionStrategy);
        return TextRange.m22389h(jM7753v2) ? TextRange.INSTANCE.m22400a() : m7746o(jM7753v, jM7753v2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final long m7756y(TextLayoutState textLayoutState, Rect rect, Rect rect2, int i3, TextInclusionStrategy textInclusionStrategy) {
        long jM7754w = m7754w(textLayoutState, rect, i3, textInclusionStrategy);
        if (TextRange.m22389h(jM7754w)) {
            return TextRange.INSTANCE.m22400a();
        }
        long jM7754w2 = m7754w(textLayoutState, rect2, i3, textInclusionStrategy);
        return TextRange.m22389h(jM7754w2) ? TextRange.INSTANCE.m22400a() : m7746o(jM7754w, jM7754w2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final boolean m7757z(TextLayoutResult textLayoutResult, int i3) {
        int iM22363q = textLayoutResult.m22363q(i3);
        if (i3 == textLayoutResult.m22367u(iM22363q) || i3 == TextLayoutResult.m22345p(textLayoutResult, iM22363q, false, 2, null)) {
            return textLayoutResult.m22371y(i3) != textLayoutResult.m22350c(i3);
        }
        return textLayoutResult.m22350c(i3) != textLayoutResult.m22350c(i3 - 1);
    }
}
