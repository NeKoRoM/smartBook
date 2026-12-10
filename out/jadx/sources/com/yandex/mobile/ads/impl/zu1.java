package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class zu1 implements vi0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C22061me<?> f162029a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final C22488t8 f162030b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22313qe f162031c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final av1 f162032d;

    public zu1(@Nullable C22061me<?> c22061me, @Nullable C22488t8 c22488t8, @NotNull C22313qe clickConfigurator, @NotNull av1 sponsoredTextFormatter) {
        Intrinsics.m151744j(clickConfigurator, "clickConfigurator");
        Intrinsics.m151744j(sponsoredTextFormatter, "sponsoredTextFormatter");
        this.f162029a = c22061me;
        this.f162030b = c22488t8;
        this.f162031c = clickConfigurator;
        this.f162032d = sponsoredTextFormatter;
    }

    @Override // com.yandex.mobile.ads.impl.vi0
    /* JADX INFO: renamed from: a */
    public final void mo137234a(@NotNull x32 uiElements) {
        Intrinsics.m151744j(uiElements, "uiElements");
        TextView textViewM142622n = uiElements.m142622n();
        if (textViewM142622n != null) {
            C22061me<?> c22061me = this.f162029a;
            Object objM138847d = c22061me != null ? c22061me.m138847d() : null;
            if (objM138847d instanceof String) {
                textViewM142622n.setText((CharSequence) objM138847d);
                textViewM142622n.setVisibility(0);
            }
            C22488t8 c22488t8 = this.f162030b;
            if (c22488t8 != null && c22488t8.m141028b()) {
                C22488t8 c22488t9 = this.f162030b;
                String string = textViewM142622n.getText().toString();
                this.f162032d.getClass();
                textViewM142622n.setText(av1.m134102a(string, c22488t9));
                textViewM142622n.setVisibility(0);
                textViewM142622n.setSelected(true);
                textViewM142622n.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                textViewM142622n.setMarqueeRepeatLimit(-1);
            }
            this.f162031c.m140040a(textViewM142622n, this.f162029a);
        }
    }
}
