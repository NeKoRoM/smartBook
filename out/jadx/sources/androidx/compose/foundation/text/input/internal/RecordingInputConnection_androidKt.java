package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.ExtractedText;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.input.TextFieldValue;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "Landroid/view/inputmethod/ExtractedText;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/input/TextFieldValue;)Landroid/view/inputmethod/ExtractedText;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class RecordingInputConnection_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final ExtractedText m7849b(TextFieldValue textFieldValue) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = textFieldValue.m23114i();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = textFieldValue.m23114i().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = TextRange.m22393l(textFieldValue.getSelection());
        extractedText.selectionEnd = TextRange.m22392k(textFieldValue.getSelection());
        extractedText.flags = !StringsKt.m158005V(textFieldValue.m23114i(), '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }
}
