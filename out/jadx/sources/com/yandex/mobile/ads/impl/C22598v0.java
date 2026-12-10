package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v0 */
/* JADX INFO: loaded from: classes9.dex */
public final class C22598v0 implements InterfaceC21895k1 {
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
        String stringExtra = intent.getStringExtra("extra_browser_url");
        if (stringExtra != null && stringExtra.length() > 0) {
            try {
                try {
                    C22871z2 c22871z2 = new C22871z2(context);
                    Intrinsics.m151744j(context, "context");
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setId(1);
                    linearLayout.setOrientation(0);
                    linearLayout.setBackgroundColor(C21392c7.m134731b());
                    return new C22533u0(context, rootLayout, listener, window, stringExtra, c22871z2, linearLayout, C21527e7.m135711c(context), C21527e7.m135712d(context), new n12(new m12()));
                } catch (Throwable unused) {
                    throw new rb2();
                }
            } catch (rb2 unused2) {
            }
        }
        return null;
    }
}
