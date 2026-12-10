package com.kursx.smartbook.reader.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.reader.R;
import com.kursx.smartbook.shared.view.DropDown;

/* JADX INFO: loaded from: classes14.dex */
public final class DialogSameLanguagesBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f113322a;

    /* JADX INFO: renamed from: b */
    public final DropDown f113323b;

    /* JADX INFO: renamed from: c */
    public final TextView f113324c;

    /* JADX INFO: renamed from: d */
    public final DropDown f113325d;

    private DialogSameLanguagesBinding(ConstraintLayout constraintLayout, DropDown dropDown, TextView textView, DropDown dropDown2) {
        this.f113322a = constraintLayout;
        this.f113323b = dropDown;
        this.f113324c = textView;
        this.f113325d = dropDown2;
    }

    /* JADX INFO: renamed from: a */
    public static DialogSameLanguagesBinding m105418a(View view) {
        int i3 = R.id.f112833i;
        DropDown dropDown = (DropDown) ViewBindings.m41259a(view, i3);
        if (dropDown != null) {
            i3 = R.id.f112836j0;
            TextView textView = (TextView) ViewBindings.m41259a(view, i3);
            if (textView != null) {
                i3 = R.id.f112838k0;
                DropDown dropDown2 = (DropDown) ViewBindings.m41259a(view, i3);
                if (dropDown2 != null) {
                    return new DialogSameLanguagesBinding((ConstraintLayout) view, dropDown, textView, dropDown2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    /* JADX INFO: renamed from: c */
    public static DialogSameLanguagesBinding m105419c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.f112857c, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return m105418a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f113322a;
    }
}
