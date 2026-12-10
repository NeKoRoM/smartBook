package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class eg1 implements bq0 {

    /* JADX INFO: renamed from: a */
    private final float f151940a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final bq0.C21359a f151941b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21925ke f151942c;

    public eg1(float f3) {
        this(f3, new bq0.C21359a());
    }

    public /* synthetic */ eg1(float f3, bq0.C21359a c21359a) {
        this(f3, c21359a, new C21925ke(f3));
    }

    public eg1(float f3, @NotNull bq0.C21359a measureSpecHolder, @NotNull C21925ke aspectRatioResolver) {
        Intrinsics.m151744j(measureSpecHolder, "measureSpecHolder");
        Intrinsics.m151744j(aspectRatioResolver, "aspectRatioResolver");
        this.f151940a = f3;
        this.f151941b = measureSpecHolder;
        this.f151942c = aspectRatioResolver;
    }

    @Override // com.yandex.mobile.ads.impl.bq0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final bq0.C21359a mo134078a(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        if (mode == 1073741824 && (mode2 == Integer.MIN_VALUE || mode2 == 0)) {
            int iM138174a = this.f151942c.m138174a(size);
            if (mode2 == Integer.MIN_VALUE) {
                iM138174a = (int) Math.min(size2, iM138174a);
            }
            i4 = View.MeasureSpec.makeMeasureSpec(iM138174a, 1073741824);
        } else if (mode2 == 1073741824 && (mode == Integer.MIN_VALUE || mode == 0)) {
            int iM138175b = this.f151942c.m138175b(size2);
            if (mode == Integer.MIN_VALUE) {
                iM138175b = (int) Math.min(size, iM138175b);
            }
            i3 = View.MeasureSpec.makeMeasureSpec(iM138175b, 1073741824);
        } else if (mode2 == Integer.MIN_VALUE && mode == Integer.MIN_VALUE && size2 != 0 && size != 0) {
            if (size / size2 > this.f151940a) {
                i3 = View.MeasureSpec.makeMeasureSpec(this.f151942c.m138175b(size2), 1073741824);
                i4 = View.MeasureSpec.makeMeasureSpec(size2, 1073741824);
            } else {
                int iM138174a2 = this.f151942c.m138174a(size);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                i4 = View.MeasureSpec.makeMeasureSpec(iM138174a2, 1073741824);
                i3 = iMakeMeasureSpec;
            }
        }
        bq0.C21359a c21359a = this.f151941b;
        c21359a.f150584a = i3;
        c21359a.f150585b = i4;
        return c21359a;
    }
}
