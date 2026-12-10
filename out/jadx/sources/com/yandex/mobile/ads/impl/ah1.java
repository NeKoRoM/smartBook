package com.yandex.mobile.ads.impl;

import android.view.View;
import com.yandex.mobile.ads.impl.bh1;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class ah1<V extends View & bh1> extends w82<V, String> {

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hj1 f149946c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah1(@NotNull V ratingView, @NotNull hj1 reporter) {
        super(ratingView);
        Intrinsics.m151744j(ratingView, "ratingView");
        Intrinsics.m151744j(reporter, "reporter");
        this.f149946c = reporter;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133954a(@NotNull V view) {
        Intrinsics.m151744j(view, "view");
        view.setRating(0.0f);
        super.mo133954a(view);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, String str) {
        String value = str;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(value, "value");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: b */
    public final void mo133956b(View view, String str) {
        String value = str;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(value, "value");
        try {
            ((bh1) view).setRating(RangesKt.m151902c(Float.parseFloat(value), 0.0f));
        } catch (NumberFormatException e3) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            Intrinsics.m151743i(String.format("Could not parse rating value. Rating value is %s", Arrays.copyOf(new Object[]{value}, 1)), "format(...)");
            Object[] args = new Object[0];
            int i3 = dl0.f151601b;
            Intrinsics.m151744j(args, "args");
            this.f149946c.reportError("Could not parse rating value", e3);
        }
    }
}
