package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdBreak;
import com.yandex.mobile.ads.instream.InstreamAdBreakPosition;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class wd2 implements InstreamAdBreak {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22577uq f160490a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final yd2 f160491b;

    public /* synthetic */ wd2(C22577uq c22577uq) {
        this(c22577uq, new yd2());
    }

    @JvmOverloads
    public wd2(@NotNull C22577uq adBreak, @NotNull yd2 adBreakPositionAdapter) {
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(adBreakPositionAdapter, "adBreakPositionAdapter");
        this.f160490a = adBreak;
        this.f160491b = adBreakPositionAdapter;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof wd2) && Intrinsics.m151739e(((wd2) obj).f160490a, this.f160490a);
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreak
    @NotNull
    public final InstreamAdBreakPosition getAdBreakPosition() {
        InstreamAdBreakPosition.Type type;
        yd2 yd2Var = this.f160491b;
        C22645vq corePosition = this.f160490a.m141649b();
        yd2Var.getClass();
        Intrinsics.m151744j(corePosition, "corePosition");
        int iOrdinal = corePosition.m142182a().ordinal();
        if (iOrdinal == 0) {
            type = InstreamAdBreakPosition.Type.PERCENTS;
        } else if (iOrdinal == 1) {
            type = InstreamAdBreakPosition.Type.MILLISECONDS;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            type = InstreamAdBreakPosition.Type.POSITION;
        }
        return new InstreamAdBreakPosition(type, corePosition.m142183b());
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreak
    @NotNull
    public final String getType() {
        return this.f160490a.m141652e();
    }

    public final int hashCode() {
        return this.f160490a.hashCode();
    }
}
