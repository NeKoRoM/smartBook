package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.method.KeyListener;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes9.dex */
@RequiresApi
@RestrictTo
final class EmojiKeyListener implements KeyListener {

    /* JADX INFO: renamed from: a */
    private final KeyListener f37483a;

    /* JADX INFO: renamed from: b */
    private final EmojiCompatHandleKeyDownHelper f37484b;

    public static class EmojiCompatHandleKeyDownHelper {
        /* JADX INFO: renamed from: a */
        public boolean m30655a(Editable editable, int i3, KeyEvent keyEvent) {
            return EmojiCompat.m30418i(editable, i3, keyEvent);
        }
    }

    EmojiKeyListener(KeyListener keyListener) {
        this(keyListener, new EmojiCompatHandleKeyDownHelper());
    }

    EmojiKeyListener(KeyListener keyListener, EmojiCompatHandleKeyDownHelper emojiCompatHandleKeyDownHelper) {
        this.f37483a = keyListener;
        this.f37484b = emojiCompatHandleKeyDownHelper;
    }

    @Override // android.text.method.KeyListener
    public void clearMetaKeyState(View view, Editable editable, int i3) {
        this.f37483a.clearMetaKeyState(view, editable, i3);
    }

    @Override // android.text.method.KeyListener
    public int getInputType() {
        return this.f37483a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyDown(View view, Editable editable, int i3, KeyEvent keyEvent) {
        return this.f37484b.m30655a(editable, i3, keyEvent) || this.f37483a.onKeyDown(view, editable, i3, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f37483a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public boolean onKeyUp(View view, Editable editable, int i3, KeyEvent keyEvent) {
        return this.f37483a.onKeyUp(view, editable, i3, keyEvent);
    }
}
