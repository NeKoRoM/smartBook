package com.yandex.mobile.ads.impl;

import com.monetization.ads.video.parser.offset.C17690a;
import com.monetization.ads.video.parser.offset.VastTimeOffset;
import java.util.HashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class xs1 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final HashSet f161045b = new HashSet(CollectionsKt.m151045q(xx1.f161090c, xx1.f161089b));

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C17690a f161046a;

    public /* synthetic */ xs1() {
        this(new C17690a(f161045b));
    }

    public xs1(@NotNull C17690a timeOffsetParser) {
        Intrinsics.m151744j(timeOffsetParser, "timeOffsetParser");
        this.f161046a = timeOffsetParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final t52 m142821a(@NotNull C21625fs creative) {
        Intrinsics.m151744j(creative, "creative");
        int iM136444d = creative.m136444d();
        ys1 ys1VarM136448h = creative.m136448h();
        if (ys1VarM136448h != null) {
            VastTimeOffset vastTimeOffsetM116389a = this.f161046a.m116389a(ys1VarM136448h.m143336a());
            if (vastTimeOffsetM116389a != null) {
                float f127822c = vastTimeOffsetM116389a.getF127822c();
                if (VastTimeOffset.EnumC17689b.f127824c == vastTimeOffsetM116389a.getF127821b()) {
                    f127822c = (long) ((f127822c / 100) * iM136444d);
                }
                return new t52((long) Math.min(f127822c, iM136444d));
            }
        }
        return null;
    }
}
