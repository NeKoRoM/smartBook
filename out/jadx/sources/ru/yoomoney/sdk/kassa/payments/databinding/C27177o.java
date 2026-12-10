package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.p472ui.ItemSwitchView;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.o */
/* JADX INFO: loaded from: classes8.dex */
public final class C27177o implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final LinearLayout f192342a;

    /* JADX INFO: renamed from: b */
    public final TextView f192343b;

    /* JADX INFO: renamed from: c */
    public final ItemSwitchView f192344c;

    public C27177o(LinearLayout linearLayout, TextView textView, ItemSwitchView itemSwitchView) {
        this.f192342a = linearLayout;
        this.f192343b = textView;
        this.f192344c = itemSwitchView;
    }

    /* JADX INFO: renamed from: a */
    public static C27177o m166982a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.f191416K, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i3 = R.id.f191256I;
        TextView textView = (TextView) ViewBindings.m41259a(viewInflate, i3);
        if (textView != null) {
            i3 = R.id.f191306Y1;
            ItemSwitchView itemSwitchView = (ItemSwitchView) ViewBindings.m41259a(viewInflate, i3);
            if (itemSwitchView != null) {
                return new C27177o((LinearLayout) viewInflate, textView, itemSwitchView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192342a;
    }
}
