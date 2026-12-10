package com.kursx.smartbook.cards.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.cards.R;

/* JADX INFO: loaded from: classes.dex */
public final class DialogTranslationWithContextBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final CardView f106589a;

    /* JADX INFO: renamed from: b */
    public final EditText f106590b;

    /* JADX INFO: renamed from: c */
    public final TextView f106591c;

    /* JADX INFO: renamed from: d */
    public final TextView f106592d;

    /* JADX INFO: renamed from: e */
    public final EditText f106593e;

    /* JADX INFO: renamed from: f */
    public final Button f106594f;

    /* JADX INFO: renamed from: g */
    public final Button f106595g;

    private DialogTranslationWithContextBinding(CardView cardView, EditText editText, TextView textView, TextView textView2, EditText editText2, Button button, Button button2) {
        this.f106589a = cardView;
        this.f106590b = editText;
        this.f106591c = textView;
        this.f106592d = textView2;
        this.f106593e = editText2;
        this.f106594f = button;
        this.f106595g = button2;
    }

    /* JADX INFO: renamed from: a */
    public static DialogTranslationWithContextBinding m100744a(View view) {
        int i3 = R.id.f106394e;
        EditText editText = (EditText) ViewBindings.m41259a(view, i3);
        if (editText != null) {
            i3 = R.id.f106395f;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f106396g;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    i3 = R.id.f106397h;
                    EditText editText2 = (EditText) ViewBindings.m41259a(view, i3);
                    if (editText2 != null) {
                        i3 = R.id.f106398i;
                        Button button = (Button) ViewBindings.m41259a(view, i3);
                        if (button != null) {
                            i3 = R.id.f106399j;
                            Button button2 = (Button) ViewBindings.m41259a(view, i3);
                            if (button2 != null) {
                                return new DialogTranslationWithContextBinding((CardView) view, editText, textView, textView2, editText2, button, button2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.f106589a;
    }
}
