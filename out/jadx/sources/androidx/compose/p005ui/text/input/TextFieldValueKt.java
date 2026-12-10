package androidx.compose.p005ui.text.input;

import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextRange;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "", "maxChars", "Landroidx/compose/ui/text/AnnotatedString;", "c", "(Landroidx/compose/ui/text/input/TextFieldValue;I)Landroidx/compose/ui/text/AnnotatedString;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "(Landroidx/compose/ui/text/input/TextFieldValue;)Landroidx/compose/ui/text/AnnotatedString;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class TextFieldValueKt {
    /* JADX INFO: renamed from: a */
    public static final AnnotatedString m23118a(TextFieldValue textFieldValue) {
        return textFieldValue.getText().m22006r(textFieldValue.getSelection());
    }

    /* JADX INFO: renamed from: b */
    public static final AnnotatedString m23119b(TextFieldValue textFieldValue, int i3) {
        return textFieldValue.getText().subSequence(TextRange.m22392k(textFieldValue.getSelection()), Math.min(TextRange.m22392k(textFieldValue.getSelection()) + i3, textFieldValue.m23114i().length()));
    }

    /* JADX INFO: renamed from: c */
    public static final AnnotatedString m23120c(TextFieldValue textFieldValue, int i3) {
        return textFieldValue.getText().subSequence(Math.max(0, TextRange.m22393l(textFieldValue.getSelection()) - i3), TextRange.m22393l(textFieldValue.getSelection()));
    }
}
