package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.appcompat.R;
import androidx.emoji2.viewsintegration.EmojiEditTextHelper;

/* JADX INFO: loaded from: classes3.dex */
class AppCompatEmojiEditTextHelper {

    /* JADX INFO: renamed from: a */
    private final EditText f3111a;

    /* JADX INFO: renamed from: b */
    private final EmojiEditTextHelper f3112b;

    AppCompatEmojiEditTextHelper(EditText editText) {
        this.f3111a = editText;
        this.f3112b = new EmojiEditTextHelper(editText, false);
    }

    /* JADX INFO: renamed from: a */
    KeyListener m1384a(KeyListener keyListener) {
        return m1385b(keyListener) ? this.f3112b.m30643a(keyListener) : keyListener;
    }

    /* JADX INFO: renamed from: b */
    boolean m1385b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* JADX INFO: renamed from: c */
    void m1386c(AttributeSet attributeSet, int i3) {
        TypedArray typedArrayObtainStyledAttributes = this.f3111a.getContext().obtainStyledAttributes(attributeSet, R.styleable.f2037i0, i3, 0);
        try {
            boolean z2 = typedArrayObtainStyledAttributes.hasValue(R.styleable.f2107w0) ? typedArrayObtainStyledAttributes.getBoolean(R.styleable.f2107w0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m1388e(z2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    InputConnection m1387d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f3112b.m30644b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: e */
    void m1388e(boolean z2) {
        this.f3112b.m30645c(z2);
    }
}
