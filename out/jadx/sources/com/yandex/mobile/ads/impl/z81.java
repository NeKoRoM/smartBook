package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class z81 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final q81 f161849a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final r81 f161850b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final a91 f161851c;

    /* JADX INFO: renamed from: d */
    private final Context f161852d;

    public z81(@NotNull Context context, @NotNull h32 verificationNotExecutedListener, @NotNull q81 omSdkAdSessionProvider, @NotNull r81 omSdkInitializer, @NotNull a91 omSdkUsageValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(verificationNotExecutedListener, "verificationNotExecutedListener");
        Intrinsics.m151744j(omSdkAdSessionProvider, "omSdkAdSessionProvider");
        Intrinsics.m151744j(omSdkInitializer, "omSdkInitializer");
        Intrinsics.m151744j(omSdkUsageValidator, "omSdkUsageValidator");
        this.f161849a = omSdkAdSessionProvider;
        this.f161850b = omSdkInitializer;
        this.f161851c = omSdkUsageValidator;
        this.f161852d = context.getApplicationContext();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final y81 m143525a(@NotNull List<f32> verifications) {
        Intrinsics.m151744j(verifications, "verifications");
        a91 a91Var = this.f161851c;
        Context context = this.f161852d;
        Intrinsics.m151743i(context, "context");
        if (!a91Var.m133871a(context)) {
            return null;
        }
        r81 r81Var = this.f161850b;
        Context context2 = this.f161852d;
        Intrinsics.m151743i(context2, "context");
        r81Var.m140275a(context2);
        qf2 qf2VarM140003a = this.f161849a.m140003a(verifications);
        if (qf2VarM140003a == null) {
            return null;
        }
        lr0 lr0VarM138635a = lr0.m138635a(qf2VarM140003a);
        Intrinsics.m151743i(lr0VarM138635a, "createMediaEvents(...)");
        C21767i3 c21767i3M137206a = C21767i3.m137206a(qf2VarM140003a);
        Intrinsics.m151743i(c21767i3M137206a, "createAdEvents(...)");
        return new y81(qf2VarM140003a, lr0VarM138635a, c21767i3M137206a);
    }
}
