package androidx.compose.foundation.text.input.internal;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.content.PlatformTransferableContent;
import androidx.compose.foundation.content.TransferableContent;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.p005ui.platform.AndroidClipboardManager_androidKt;
import androidx.compose.p005ui.platform.ClipEntry;
import androidx.compose.p005ui.platform.ClipMetadata;
import androidx.compose.p005ui.text.TextRange;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\b\u001a\u00020\u0007*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "Landroid/view/inputmethod/ExtractedText;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;)Landroid/view/inputmethod/ExtractedText;", "Landroidx/core/view/inputmethod/InputContentInfoCompat;", "Landroid/os/Bundle;", "extras", "Landroidx/compose/foundation/content/TransferableContent;", "c", "(Landroidx/core/view/inputmethod/InputContentInfoCompat;Landroid/os/Bundle;)Landroidx/compose/foundation/content/TransferableContent;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class StatelessInputConnection_androidKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final ExtractedText m7872b(TextFieldCharSequence textFieldCharSequence) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = textFieldCharSequence;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = textFieldCharSequence.length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = TextRange.m22393l(textFieldCharSequence.getSelection());
        extractedText.selectionEnd = TextRange.m22392k(textFieldCharSequence.getSelection());
        extractedText.flags = !StringsKt.m158005V(textFieldCharSequence, '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }

    /* JADX INFO: renamed from: c */
    public static final TransferableContent m7873c(InputContentInfoCompat inputContentInfoCompat, Bundle bundle) {
        ClipEntry clipEntryM20817c = AndroidClipboardManager_androidKt.m20817c(new ClipData(inputContentInfoCompat.m28569b(), new ClipData.Item(inputContentInfoCompat.m28568a())));
        int iM4287c = TransferableContent.Source.INSTANCE.m4287c();
        ClipMetadata clipMetadataM20818d = AndroidClipboardManager_androidKt.m20818d(inputContentInfoCompat.m28569b());
        Uri uriM28570c = inputContentInfoCompat.m28570c();
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new TransferableContent(clipEntryM20817c, clipMetadataM20818d, iM4287c, new PlatformTransferableContent(uriM28570c, bundle), null);
    }
}
