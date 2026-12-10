package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.C21220R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class wu0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f160654a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wu0$a */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C22715a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f160655a;

        static {
            int[] iArr = new int[vu0.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f160655a = iArr;
        }
    }

    public wu0(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f160654a = context;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m142565a(@Nullable vu0 vu0Var) {
        int i3 = vu0Var == null ? -1 : C22715a.f160655a[vu0Var.ordinal()];
        if (i3 == -1) {
            return null;
        }
        if (i3 == 1) {
            return this.f160654a.getString(C21220R.string.invalid_mediation_adapter_version);
        }
        throw new NoWhenBranchMatchedException();
    }
}
