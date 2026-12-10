package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class k92 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final View f154557a;

    public k92(@Nullable TextView textView) {
        this.f154557a = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@Nullable View view) {
        View view2 = this.f154557a;
        if (view2 != null) {
            view2.performClick();
        }
    }
}
