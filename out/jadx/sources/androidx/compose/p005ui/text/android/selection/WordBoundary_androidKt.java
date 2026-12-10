package androidx.compose.p005ui.text.android.selection;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/ui/text/android/selection/WordIterator;", "", "offset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/android/selection/WordIterator;I)I", "a", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class WordBoundary_androidKt {
    /* JADX INFO: renamed from: a */
    public static final int m22674a(WordIterator wordIterator, int i3) {
        int iM22686g = wordIterator.m22687i(wordIterator.m22689n(i3)) ? wordIterator.m22686g(i3) : wordIterator.m22683d(i3);
        return iM22686g == -1 ? i3 : iM22686g;
    }

    /* JADX INFO: renamed from: b */
    public static final int m22675b(WordIterator wordIterator, int i3) {
        int iM22685f = wordIterator.m22688k(wordIterator.m22690o(i3)) ? wordIterator.m22685f(i3) : wordIterator.m22684e(i3);
        return iM22685f == -1 ? i3 : iM22685f;
    }
}
