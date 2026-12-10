package com.yandex.mobile.ads.impl;

import com.monetization.ads.video.parser.offset.C17690a;
import com.monetization.ads.video.parser.offset.VastTimeOffset;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class kh0 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Set<xx1> f154660b = SetsKt.m151244g(xx1.f161091d, xx1.f161092e, xx1.f161090c, xx1.f161089b, xx1.f161093f);

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Map<VastTimeOffset.EnumC17689b, C22645vq.a> f154661c = MapsKt.m151210o(TuplesKt.m150704a(VastTimeOffset.EnumC17689b.f127823b, C22645vq.a.f160151c), TuplesKt.m150704a(VastTimeOffset.EnumC17689b.f127824c, C22645vq.a.f160150b), TuplesKt.m150704a(VastTimeOffset.EnumC17689b.f127825d, C22645vq.a.f160152d));

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C17690a f154662a;

    public /* synthetic */ kh0() {
        this(new C17690a(f154660b));
    }

    public kh0(@NotNull C17690a timeOffsetParser) {
        Intrinsics.m151744j(timeOffsetParser, "timeOffsetParser");
        this.f154662a = timeOffsetParser;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22645vq m138218a(@NotNull wx1 timeOffset) {
        C22645vq.a aVar;
        Intrinsics.m151744j(timeOffset, "timeOffset");
        VastTimeOffset vastTimeOffsetM116389a = this.f154662a.m116389a(timeOffset.m142576a());
        if (vastTimeOffsetM116389a == null || (aVar = f154661c.get(vastTimeOffsetM116389a.getF127821b())) == null) {
            return null;
        }
        return new C22645vq(aVar, (long) vastTimeOffsetM116389a.getF127822c());
    }
}
