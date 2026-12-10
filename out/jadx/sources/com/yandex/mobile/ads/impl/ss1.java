package com.yandex.mobile.ads.impl;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ss1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ss1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class C22461a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f158485a;

        static {
            int[] iArr = new int[ct1.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int i3 = ct1.f151139d;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f158485a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static rs1 m140866a(@Nullable C21586f6 c21586f6) {
        C21653g6 c21653g6M136101b;
        ct1 ct1VarM136609c = (c21586f6 == null || (c21653g6M136101b = c21586f6.m136101b()) == null) ? null : c21653g6M136101b.m136609c();
        int i3 = ct1VarM136609c == null ? -1 : C22461a.f158485a[ct1VarM136609c.ordinal()];
        if (i3 != -1) {
            if (i3 == 1) {
                return new ja2();
            }
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return new C22591ux();
    }
}
