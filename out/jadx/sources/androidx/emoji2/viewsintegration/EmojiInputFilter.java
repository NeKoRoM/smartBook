package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes13.dex */
@RequiresApi
@RestrictTo
final class EmojiInputFilter implements InputFilter {

    /* JADX INFO: renamed from: a */
    private final TextView f37479a;

    /* JADX INFO: renamed from: b */
    private EmojiCompat.InitCallback f37480b;

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    private static class InitCallbackImpl extends EmojiCompat.InitCallback {

        /* JADX INFO: renamed from: a */
        private final Reference f37481a;

        /* JADX INFO: renamed from: b */
        private final Reference f37482b;

        InitCallbackImpl(TextView textView, EmojiInputFilter emojiInputFilter) {
            this.f37481a = new WeakReference(textView);
            this.f37482b = new WeakReference(emojiInputFilter);
        }

        /* JADX INFO: renamed from: c */
        private boolean m30654c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.EmojiCompat.InitCallback
        /* JADX INFO: renamed from: b */
        public void mo1818b() {
            CharSequence text;
            CharSequence charSequenceM30431r;
            super.mo1818b();
            TextView textView = (TextView) this.f37481a.get();
            if (m30654c(textView, (InputFilter) this.f37482b.get()) && textView.isAttachedToWindow() && text != (charSequenceM30431r = EmojiCompat.m30416c().m30431r((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceM30431r);
                int selectionEnd = Selection.getSelectionEnd(charSequenceM30431r);
                textView.setText(charSequenceM30431r);
                if (charSequenceM30431r instanceof Spannable) {
                    EmojiInputFilter.m30653b((Spannable) charSequenceM30431r, selectionStart, selectionEnd);
                }
            }
        }
    }

    EmojiInputFilter(TextView textView) {
        this.f37479a = textView;
    }

    /* JADX INFO: renamed from: a */
    private EmojiCompat.InitCallback m30652a() {
        if (this.f37480b == null) {
            this.f37480b = new InitCallbackImpl(this.f37479a, this);
        }
        return this.f37480b;
    }

    /* JADX INFO: renamed from: b */
    static void m30653b(Spannable spannable, int i3, int i4) {
        if (i3 >= 0 && i4 >= 0) {
            Selection.setSelection(spannable, i3, i4);
        } else if (i3 >= 0) {
            Selection.setSelection(spannable, i3);
        } else if (i4 >= 0) {
            Selection.setSelection(spannable, i4);
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i3, int i4, Spanned spanned, int i5, int i6) {
        if (this.f37479a.isInEditMode()) {
            return charSequence;
        }
        int iM30426g = EmojiCompat.m30416c().m30426g();
        if (iM30426g != 0) {
            if (iM30426g == 1) {
                if ((i6 == 0 && i5 == 0 && spanned.length() == 0 && charSequence == this.f37479a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i3 != 0 || i4 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i3, i4);
                }
                return EmojiCompat.m30416c().m30432s(charSequence, 0, charSequence.length());
            }
            if (iM30426g != 3) {
                return charSequence;
            }
        }
        EmojiCompat.m30416c().m30435v(m30652a());
        return charSequence;
    }
}
