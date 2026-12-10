package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.Button;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class yi1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final aj1 f161443a;

    public /* synthetic */ yi1() {
        this(new aj1());
    }

    public yi1(@NotNull aj1 replayButtonCreator) {
        Intrinsics.m151744j(replayButtonCreator, "replayButtonCreator");
        this.f161443a = replayButtonCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final wi1 m143257a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Button buttonM134004a = this.f161443a.m134004a(context);
        buttonM134004a.setTag(u92.m141378a("replay_button"));
        buttonM134004a.setVisibility(8);
        wi1 wi1Var = new wi1(context, buttonM134004a);
        wi1Var.addView(buttonM134004a);
        return wi1Var;
    }
}
