package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class sx1 extends w82<TextView, String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx1(@NotNull TextView view) {
        super(view);
        Intrinsics.m151744j(view, "view");
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133954a(View view) {
        TextView view2 = (TextView) view;
        Intrinsics.m151744j(view2, "view");
        view2.setText("");
        super.mo133954a(view2);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, String str) {
        TextView view2 = (TextView) view;
        String value = str;
        Intrinsics.m151744j(view2, "view");
        Intrinsics.m151744j(value, "value");
        CharSequence text = view2.getText();
        if (text != null) {
            return StringsKt.m157954A(String.valueOf(text), value, true);
        }
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: b */
    public final void mo133956b(View view, String str) {
        TextView view2 = (TextView) view;
        String value = str;
        Intrinsics.m151744j(view2, "view");
        Intrinsics.m151744j(value, "value");
        view2.setText(value);
    }
}
