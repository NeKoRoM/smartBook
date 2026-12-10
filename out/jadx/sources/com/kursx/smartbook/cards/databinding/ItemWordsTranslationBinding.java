package com.kursx.smartbook.cards.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.cards.R;

/* JADX INFO: loaded from: classes8.dex */
public final class ItemWordsTranslationBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final RelativeLayout f106596a;

    /* JADX INFO: renamed from: b */
    public final TextView f106597b;

    /* JADX INFO: renamed from: c */
    public final CheckBox f106598c;

    /* JADX INFO: renamed from: d */
    public final TextView f106599d;

    private ItemWordsTranslationBinding(RelativeLayout relativeLayout, TextView textView, CheckBox checkBox, TextView textView2) {
        this.f106596a = relativeLayout;
        this.f106597b = textView;
        this.f106598c = checkBox;
        this.f106599d = textView2;
    }

    /* JADX INFO: renamed from: a */
    public static ItemWordsTranslationBinding m100746a(View view) {
        int i3 = R.id.f106393d;
        TextView textView = (TextView) ViewBindings.m41259a(view, i3);
        if (textView != null) {
            i3 = R.id.f106402m;
            CheckBox checkBox = (CheckBox) ViewBindings.m41259a(view, i3);
            if (checkBox != null) {
                i3 = R.id.f106403n;
                TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                if (textView2 != null) {
                    return new ItemWordsTranslationBinding((RelativeLayout) view, textView, checkBox, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.f106596a;
    }
}
