package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
@RestrictTo
final class EmojiInputConnection extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    private final TextView f37477a;

    /* JADX INFO: renamed from: b */
    private final EmojiCompatDeleteHelper f37478b;

    /* JADX INFO: loaded from: classes13.dex */
    public static class EmojiCompatDeleteHelper {
        /* JADX INFO: renamed from: a */
        public boolean m30650a(InputConnection inputConnection, Editable editable, int i3, int i4, boolean z2) {
            return EmojiCompat.m30417h(inputConnection, editable, i3, i4, z2);
        }

        /* JADX INFO: renamed from: b */
        public void m30651b(EditorInfo editorInfo) {
            if (EmojiCompat.m30420k()) {
                EmojiCompat.m30416c().m30437x(editorInfo);
            }
        }
    }

    EmojiInputConnection(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        this(textView, inputConnection, editorInfo, new EmojiCompatDeleteHelper());
    }

    EmojiInputConnection(TextView textView, InputConnection inputConnection, EditorInfo editorInfo, EmojiCompatDeleteHelper emojiCompatDeleteHelper) {
        super(inputConnection, false);
        this.f37477a = textView;
        this.f37478b = emojiCompatDeleteHelper;
        emojiCompatDeleteHelper.m30651b(editorInfo);
    }

    /* JADX INFO: renamed from: b */
    private Editable m30649b() {
        return this.f37477a.getEditableText();
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i3, int i4) {
        return this.f37478b.m30650a(this, m30649b(), i3, i4, false) || super.deleteSurroundingText(i3, i4);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i3, int i4) {
        return this.f37478b.m30650a(this, m30649b(), i3, i4, true) || super.deleteSurroundingTextInCodePoints(i3, i4);
    }
}
