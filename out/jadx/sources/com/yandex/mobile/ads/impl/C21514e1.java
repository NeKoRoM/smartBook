package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.view.Window;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C21514e1 implements InterfaceC21895k1 {
    @Override // com.yandex.mobile.ads.impl.InterfaceC21895k1
    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC21827j1 mo135626a(@NotNull Context context, @NotNull RelativeLayout rootLayout, @NotNull C22157o1 listener, @NotNull C21305b1 eventController, @NotNull Intent intent, @NotNull Window window, @Nullable C22868z0 c22868z0) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(rootLayout, "rootLayout");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(eventController, "eventController");
        Intrinsics.m151744j(intent, "intent");
        Intrinsics.m151744j(window, "window");
        if (c22868z0 == null) {
            return null;
        }
        C21976l7<?> c21976l7M143464b = c22868z0.m143464b();
        C21645g3 c21645g3M143463a = c22868z0.m143463a();
        k11 k11VarM143466d = c22868z0.m143466d();
        qo1 qo1VarM143468f = c22868z0.m143468f();
        C21976l7<?> c21976l7 = c21976l7M143464b instanceof C21976l7 ? c21976l7M143464b : null;
        String str = c21976l7 != null ? (String) c21976l7.m138399E() : null;
        if (qo1VarM143468f != null && str != null && str.length() != 0) {
            f90 f90Var = new f90(c21976l7M143464b, str, qo1VarM143468f);
            return new C21447d1(context, rootLayout, listener, window, f90Var, new o91(context, f90Var.m136121a(), listener), new w80(context));
        }
        if (k11VarM143466d != null) {
            return new C21710h1(context, rootLayout, window, k11VarM143466d, c21976l7M143464b, listener, eventController, c21645g3M143463a, c22868z0.m143467e(), new w80(context), new C21442cz());
        }
        return null;
    }
}
