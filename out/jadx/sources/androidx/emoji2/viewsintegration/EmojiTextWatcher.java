package androidx.emoji2.viewsintegration;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
@RequiresApi
@RestrictTo
final class EmojiTextWatcher implements TextWatcher {

    /* JADX INFO: renamed from: b */
    private final EditText f37490b;

    /* JADX INFO: renamed from: c */
    private final boolean f37491c;

    /* JADX INFO: renamed from: d */
    private EmojiCompat.InitCallback f37492d;

    /* JADX INFO: renamed from: f */
    private int f37493f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g */
    private int f37494g = 0;

    /* JADX INFO: renamed from: h */
    private boolean f37495h = true;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static class InitCallbackImpl extends EmojiCompat.InitCallback {

        /* JADX INFO: renamed from: a */
        private final Reference f37496a;

        InitCallbackImpl(EditText editText) {
            this.f37496a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        /* JADX INFO: renamed from: b */
        public void mo1818b() {
            super.mo1818b();
            EmojiTextWatcher.m30676d((EditText) this.f37496a.get(), 1);
        }
    }

    EmojiTextWatcher(EditText editText, boolean z2) {
        this.f37490b = editText;
        this.f37491c = z2;
    }

    /* JADX INFO: renamed from: b */
    private EmojiCompat.InitCallback m30675b() {
        if (this.f37492d == null) {
            this.f37492d = new InitCallbackImpl(this.f37490b);
        }
        return this.f37492d;
    }

    /* JADX INFO: renamed from: d */
    static void m30676d(EditText editText, int i3) {
        if (i3 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat.m30416c().m30431r(editableText);
            EmojiInputFilter.m30653b(editableText, selectionStart, selectionEnd);
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m30677f() {
        return (this.f37495h && (this.f37491c || EmojiCompat.m30420k())) ? false : true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
    }

    /* JADX INFO: renamed from: e */
    public void m30678e(boolean z2) {
        if (this.f37495h != z2) {
            if (this.f37492d != null) {
                EmojiCompat.m30416c().m30436w(this.f37492d);
            }
            this.f37495h = z2;
            if (z2) {
                m30676d(this.f37490b, EmojiCompat.m30416c().m30426g());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        if (this.f37490b.isInEditMode() || m30677f() || i4 > i5 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM30426g = EmojiCompat.m30416c().m30426g();
        if (iM30426g != 0) {
            if (iM30426g == 1) {
                EmojiCompat.m30416c().m30434u((Spannable) charSequence, i3, i3 + i5, this.f37493f, this.f37494g);
                return;
            } else if (iM30426g != 3) {
                return;
            }
        }
        EmojiCompat.m30416c().m30435v(m30675b());
    }
}
