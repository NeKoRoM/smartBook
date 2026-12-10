package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ce1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21826j0 f150946a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final zd1 f150947b;

    public /* synthetic */ ce1() {
        this(new C21826j0(), new zd1());
    }

    public ce1(@NotNull C21826j0 activityContextProvider, @NotNull zd1 preferredPackageIntentCreator) {
        Intrinsics.m151744j(activityContextProvider, "activityContextProvider");
        Intrinsics.m151744j(preferredPackageIntentCreator, "preferredPackageIntentCreator");
        this.f150946a = activityContextProvider;
        this.f150947b = preferredPackageIntentCreator;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134882a(@NotNull Context context, @NotNull List<yd1> preferredPackages) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(preferredPackages, "preferredPackages");
        this.f150946a.getClass();
        Intrinsics.m151744j(context, "context");
        int i3 = 0;
        while (true) {
            if (context instanceof ContextWrapper) {
                int i4 = i3 + 1;
                if (i3 < 10) {
                    if (context instanceof Activity) {
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                    i3 = i4;
                }
            }
            context = null;
            break;
        }
        if (context != null) {
            for (yd1 yd1Var : preferredPackages) {
                try {
                    this.f150947b.getClass();
                    context.startActivity(zd1.m143538a(yd1Var));
                    return true;
                } catch (Exception unused) {
                    dl0.m135497b(yd1Var.m143181b());
                }
            }
        }
        return false;
    }
}
