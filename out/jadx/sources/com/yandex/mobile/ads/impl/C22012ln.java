package com.yandex.mobile.ads.impl;

import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ln */
/* JADX INFO: loaded from: classes12.dex */
public final class C22012ln extends w82<TextView, C21878jn> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22012ln(@NotNull TextView view) {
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
    public final boolean mo133955a(View view, C21878jn c21878jn) {
        TextView view2 = (TextView) view;
        C21878jn value = c21878jn;
        Intrinsics.m151744j(view2, "view");
        Intrinsics.m151744j(value, "value");
        if (C21878jn.a.f154253b == value.m137807b()) {
            return Intrinsics.m151739e(view2.getText().toString(), value.m137806a());
        }
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: b */
    public final void mo133956b(View view, C21878jn c21878jn) {
        TextView view2 = (TextView) view;
        C21878jn value = c21878jn;
        Intrinsics.m151744j(view2, "view");
        Intrinsics.m151744j(value, "value");
        if (C21878jn.a.f154253b == value.m137807b()) {
            view2.setText(value.m137806a());
        }
    }
}
