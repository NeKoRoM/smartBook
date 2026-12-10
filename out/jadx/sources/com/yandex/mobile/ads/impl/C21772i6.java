package com.yandex.mobile.ads.impl;

import android.widget.TextView;
import com.yandex.mobile.ads.C21220R;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C21772i6 implements vi0 {

    /* JADX INFO: renamed from: c */
    private static final int f153473c = C21220R.string.monetization_ads_internal_instream_ad_position;

    /* JADX INFO: renamed from: a */
    private final int f153474a;

    /* JADX INFO: renamed from: b */
    private final int f153475b;

    public C21772i6(int i3, int i4) {
        this.f153474a = i3;
        this.f153475b = i4;
    }

    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        TextView textViewM142610b = uiElements.m142610b();
        if (textViewM142610b != null) {
            String string = textViewM142610b.getContext().getResources().getString(f153473c);
            Intrinsics.m151743i(string, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(this.f153474a), Integer.valueOf(this.f153475b)}, 2));
            Intrinsics.m151743i(str, "format(...)");
            textViewM142610b.setText(str);
        }
    }
}
