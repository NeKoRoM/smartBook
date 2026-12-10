package androidx.compose.p005ui.text.platform.extensions;

import android.text.Spannable;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.Placeholder;
import androidx.compose.p005ui.text.PlaceholderVerticalAlign;
import androidx.compose.p005ui.text.android.style.PlaceholderSpan;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitType;
import androidx.emoji2.text.EmojiSpan;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0015\u001a\u00020\u000b*\u00020\u00108BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u001b\u001a\u00020\u000b*\u00020\u00168BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m150671d2 = {"Landroid/text/Spannable;", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "placeholders", "Landroidx/compose/ui/unit/Density;", "density", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/text/Spannable;Ljava/util/List;Landroidx/compose/ui/unit/Density;)V", "placeholder", "", "start", TtmlNode.END, "c", "(Landroid/text/Spannable;Landroidx/compose/ui/text/Placeholder;IILandroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/unit/TextUnit;", "a", "(J)I", "getSpanUnit--R2X_6o$annotations", "(J)V", "spanUnit", "Landroidx/compose/ui/text/PlaceholderVerticalAlign;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "getSpanVerticalAlign-do9X-Gg$annotations", "(I)V", "spanVerticalAlign", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PlaceholderExtensions_androidKt {
    /* JADX INFO: renamed from: a */
    private static final int m23248a(long j3) {
        long jM23656g = TextUnit.m23656g(j3);
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (TextUnitType.m23677g(jM23656g, companion.m23682b())) {
            return 0;
        }
        return TextUnitType.m23677g(jM23656g, companion.m23681a()) ? 1 : 2;
    }

    /* JADX INFO: renamed from: b */
    private static final int m23249b(int i3) {
        PlaceholderVerticalAlign.Companion companion = PlaceholderVerticalAlign.INSTANCE;
        if (PlaceholderVerticalAlign.m22177j(i3, companion.m22181a())) {
            return 0;
        }
        if (PlaceholderVerticalAlign.m22177j(i3, companion.m22187g())) {
            return 1;
        }
        if (PlaceholderVerticalAlign.m22177j(i3, companion.m22182b())) {
            return 2;
        }
        if (PlaceholderVerticalAlign.m22177j(i3, companion.m22183c())) {
            return 3;
        }
        if (PlaceholderVerticalAlign.m22177j(i3, companion.m22186f())) {
            return 4;
        }
        if (PlaceholderVerticalAlign.m22177j(i3, companion.m22184d())) {
            return 5;
        }
        if (PlaceholderVerticalAlign.m22177j(i3, companion.m22185e())) {
            return 6;
        }
        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
    }

    /* JADX INFO: renamed from: c */
    private static final void m23250c(Spannable spannable, Placeholder placeholder, int i3, int i4, Density density) {
        for (Object obj : spannable.getSpans(i3, i4, EmojiSpan.class)) {
            spannable.removeSpan((EmojiSpan) obj);
        }
        SpannableExtensions_androidKt.m23272u(spannable, new PlaceholderSpan(TextUnit.m23657h(placeholder.getWidth()), m23248a(placeholder.getWidth()), TextUnit.m23657h(placeholder.getHeight()), m23248a(placeholder.getHeight()), density.getFontScale() * density.getDensity(), m23249b(placeholder.getPlaceholderVerticalAlign())), i3, i4);
    }

    /* JADX INFO: renamed from: d */
    public static final void m23251d(Spannable spannable, List list, Density density) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range range = (AnnotatedString.Range) list.get(i3);
            m23250c(spannable, (Placeholder) range.getItem(), range.getStart(), range.getEnd(), density);
        }
    }
}
