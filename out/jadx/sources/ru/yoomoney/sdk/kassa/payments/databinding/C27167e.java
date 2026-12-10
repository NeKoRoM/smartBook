package ru.yoomoney.sdk.kassa.payments.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import ru.yoomoney.sdk.kassa.payments.p472ui.DialogTopBar;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.databinding.e */
/* JADX INFO: loaded from: classes10.dex */
public final class C27167e implements ViewBinding {

    /* JADX INFO: renamed from: a */
    public final LinearLayout f192307a;

    /* JADX INFO: renamed from: b */
    public final FrameLayout f192308b;

    /* JADX INFO: renamed from: c */
    public final DialogTopBar f192309c;

    public C27167e(LinearLayout linearLayout, FrameLayout frameLayout, DialogTopBar dialogTopBar) {
        this.f192307a = linearLayout;
        this.f192308b = frameLayout;
        this.f192309c = dialogTopBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        return this.f192307a;
    }
}
