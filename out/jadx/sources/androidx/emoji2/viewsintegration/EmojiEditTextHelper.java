package androidx.emoji2.viewsintegration;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class EmojiEditTextHelper {

    /* JADX INFO: renamed from: a */
    private final HelperInternal f37469a;

    /* JADX INFO: renamed from: b */
    private int f37470b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    private int f37471c = 0;

    /* JADX INFO: loaded from: classes9.dex */
    static class HelperInternal {
        HelperInternal() {
        }

        /* JADX INFO: renamed from: a */
        KeyListener mo30646a(KeyListener keyListener) {
            return keyListener;
        }

        /* JADX INFO: renamed from: b */
        InputConnection mo30647b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection;
        }

        /* JADX INFO: renamed from: c */
        void mo30648c(boolean z2) {
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    private static class HelperInternal19 extends HelperInternal {

        /* JADX INFO: renamed from: a */
        private final EditText f37472a;

        /* JADX INFO: renamed from: b */
        private final EmojiTextWatcher f37473b;

        HelperInternal19(EditText editText, boolean z2) {
            this.f37472a = editText;
            EmojiTextWatcher emojiTextWatcher = new EmojiTextWatcher(editText, z2);
            this.f37473b = emojiTextWatcher;
            editText.addTextChangedListener(emojiTextWatcher);
            editText.setEditableFactory(EmojiEditableFactory.getInstance());
        }

        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        /* JADX INFO: renamed from: a */
        KeyListener mo30646a(KeyListener keyListener) {
            if (keyListener instanceof EmojiKeyListener) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new EmojiKeyListener(keyListener);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        /* JADX INFO: renamed from: b */
        InputConnection mo30647b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof EmojiInputConnection ? inputConnection : new EmojiInputConnection(this.f37472a, inputConnection, editorInfo);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiEditTextHelper.HelperInternal
        /* JADX INFO: renamed from: c */
        void mo30648c(boolean z2) {
            this.f37473b.m30678e(z2);
        }
    }

    public EmojiEditTextHelper(EditText editText, boolean z2) {
        Preconditions.m27671i(editText, "editText cannot be null");
        this.f37469a = new HelperInternal19(editText, z2);
    }

    /* JADX INFO: renamed from: a */
    public KeyListener m30643a(KeyListener keyListener) {
        return this.f37469a.mo30646a(keyListener);
    }

    /* JADX INFO: renamed from: b */
    public InputConnection m30644b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f37469a.mo30647b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: c */
    public void m30645c(boolean z2) {
        this.f37469a.mo30648c(z2);
    }
}
