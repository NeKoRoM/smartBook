package ru.yoomoney.sdk.gui.gui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.widget.ContentScrollView;

/* JADX INFO: loaded from: classes11.dex */
public final class YmGuiBottomSheetDialogBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ContentScrollView f190249a;

    /* JADX INFO: renamed from: b */
    public final LinearLayout f190250b;

    /* JADX INFO: renamed from: c */
    public final ContentScrollView f190251c;

    private YmGuiBottomSheetDialogBinding(ContentScrollView contentScrollView, LinearLayout linearLayout, ContentScrollView contentScrollView2) {
        this.f190249a = contentScrollView;
        this.f190250b = linearLayout;
        this.f190251c = contentScrollView2;
    }

    /* JADX INFO: renamed from: a */
    public static YmGuiBottomSheetDialogBinding m166235a(View view) {
        int i3 = R.id.f189866H;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.m41259a(view, i3);
        if (linearLayout == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ContentScrollView contentScrollView = (ContentScrollView) view;
        return new YmGuiBottomSheetDialogBinding(contentScrollView, linearLayout, contentScrollView);
    }

    /* JADX INFO: renamed from: c */
    public static YmGuiBottomSheetDialogBinding m166236c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.f189939l, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return m166235a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContentScrollView getRoot() {
        return this.f190249a;
    }
}
