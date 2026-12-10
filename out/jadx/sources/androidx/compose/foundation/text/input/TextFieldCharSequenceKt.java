package androidx.compose.foundation.text.input;

import androidx.compose.p005ui.text.TextRange;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "", "maxChars", "", "c", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;I)Ljava/lang/CharSequence;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;)Ljava/lang/CharSequence;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldCharSequenceKt {
    /* JADX INFO: renamed from: a */
    public static final CharSequence m7479a(TextFieldCharSequence textFieldCharSequence) {
        return textFieldCharSequence.subSequence(TextRange.m22393l(textFieldCharSequence.getSelection()), TextRange.m22392k(textFieldCharSequence.getSelection()));
    }

    /* JADX INFO: renamed from: b */
    public static final CharSequence m7480b(TextFieldCharSequence textFieldCharSequence, int i3) {
        return textFieldCharSequence.subSequence(TextRange.m22392k(textFieldCharSequence.getSelection()), Math.min(TextRange.m22392k(textFieldCharSequence.getSelection()) + i3, textFieldCharSequence.length()));
    }

    /* JADX INFO: renamed from: c */
    public static final CharSequence m7481c(TextFieldCharSequence textFieldCharSequence, int i3) {
        return textFieldCharSequence.subSequence(Math.max(0, TextRange.m22393l(textFieldCharSequence.getSelection()) - i3), TextRange.m22393l(textFieldCharSequence.getSelection()));
    }
}
