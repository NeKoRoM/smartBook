package com.json;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.c8 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, m150671d2 = {"Lcom/ironsource/c8;", "", "Lcom/ironsource/h8;", "cappingType", "", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13352c8 {

    /* JADX INFO: renamed from: com.ironsource.c8$a */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f99539a;

        static {
            int[] iArr = new int[EnumC13544h8.values().length];
            try {
                iArr[EnumC13544h8.Pacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13544h8.ShowCount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13544h8.Delivery.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f99539a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m93877a(@NotNull EnumC13544h8 cappingType) {
        Intrinsics.m151744j(cappingType, "cappingType");
        int i3 = a.f99539a[cappingType.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return 3000;
        }
        if (i3 == 3) {
            return 3001;
        }
        throw new NoWhenBranchMatchedException();
    }
}
