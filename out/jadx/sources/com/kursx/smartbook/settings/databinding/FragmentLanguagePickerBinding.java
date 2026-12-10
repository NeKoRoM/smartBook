package com.kursx.smartbook.settings.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.card.MaterialCardView;
import com.kursx.smartbook.settings.R;

/* JADX INFO: loaded from: classes7.dex */
public final class FragmentLanguagePickerBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final MaterialCardView f116060a;

    /* JADX INFO: renamed from: b */
    public final TextView f116061b;

    /* JADX INFO: renamed from: c */
    public final EditText f116062c;

    /* JADX INFO: renamed from: d */
    public final RecyclerView f116063d;

    private FragmentLanguagePickerBinding(MaterialCardView materialCardView, TextView textView, EditText editText, RecyclerView recyclerView) {
        this.f116060a = materialCardView;
        this.f116061b = textView;
        this.f116062c = editText;
        this.f116063d = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public static FragmentLanguagePickerBinding m107212a(View view) {
        int i3 = R.id.f115390t;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f115400y;
            EditText editText = (EditText) ViewBindings.m41259a(view, i3);
            if (editText != null) {
                i3 = R.id.f115389s0;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                if (recyclerView != null) {
                    return new FragmentLanguagePickerBinding((MaterialCardView) view, textView, editText, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MaterialCardView getRoot() {
        return this.f116060a;
    }
}
