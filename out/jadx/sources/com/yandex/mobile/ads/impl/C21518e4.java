package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C21518e4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f151817a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22577uq f151818b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final EnumC22158o2 f151819c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hf0 f151820d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final zh0 f151821e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final si0 f151822f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final u42<tj0> f151823g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C22221p2 f151824h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final p82 f151825i;

    public /* synthetic */ C21518e4(Context context, C22577uq c22577uq, EnumC22158o2 enumC22158o2, hf0 hf0Var, zh0 zh0Var, si0 si0Var, u42 u42Var) {
        this(context, c22577uq, enumC22158o2, hf0Var, zh0Var, si0Var, u42Var, new C22221p2(), new p82(c22577uq.m141651d().mo138626c()));
    }

    @JvmOverloads
    public C21518e4(@NotNull Context context, @NotNull C22577uq adBreak, @NotNull EnumC22158o2 adBreakPosition, @NotNull hf0 imageProvider, @NotNull zh0 adPlayerController, @NotNull si0 adViewsHolderManager, @NotNull u42<tj0> playbackEventsListener, @NotNull C22221p2 adBreakPositionConverter, @NotNull p82 videoTrackerCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(adBreakPosition, "adBreakPosition");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(adPlayerController, "adPlayerController");
        Intrinsics.m151744j(adViewsHolderManager, "adViewsHolderManager");
        Intrinsics.m151744j(playbackEventsListener, "playbackEventsListener");
        Intrinsics.m151744j(adBreakPositionConverter, "adBreakPositionConverter");
        Intrinsics.m151744j(videoTrackerCreator, "videoTrackerCreator");
        this.f151817a = context;
        this.f151818b = adBreak;
        this.f151819c = adBreakPosition;
        this.f151820d = imageProvider;
        this.f151821e = adPlayerController;
        this.f151822f = adViewsHolderManager;
        this.f151823g = playbackEventsListener;
        this.f151824h = adBreakPositionConverter;
        this.f151825i = videoTrackerCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21450d4 m135684a(@NotNull i42<tj0> videoAdInfo) {
        f52 f52Var;
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        C22221p2 c22221p2 = this.f151824h;
        EnumC22158o2 adBreakPosition = this.f151819c;
        c22221p2.getClass();
        Intrinsics.m151744j(adBreakPosition, "adBreakPosition");
        int iOrdinal = adBreakPosition.ordinal();
        if (iOrdinal == 0) {
            f52Var = f52.f152294b;
        } else if (iOrdinal == 1) {
            f52Var = f52.f152295c;
        } else if (iOrdinal == 2) {
            f52Var = f52.f152296d;
        } else {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f52Var = f52.f152297e;
        }
        o82 o82VarM139754a = this.f151825i.m139754a(this.f151817a, videoAdInfo, f52Var);
        v52 v52Var = new v52();
        Context context = this.f151817a;
        lo1 lo1VarM141651d = this.f151818b.m141651d();
        zh0 zh0Var = this.f151821e;
        si0 si0Var = this.f151822f;
        C22577uq c22577uq = this.f151818b;
        hf0 hf0Var = this.f151820d;
        u42<tj0> u42Var = this.f151823g;
        C21645g3 c21645g3 = new C21645g3(EnumC21747hq.f153296i, lo1VarM141651d);
        tj0 tj0VarM137222d = videoAdInfo.m137222d();
        qj0 qj0Var = new qj0(tj0VarM137222d, zh0Var);
        ik0 ik0Var = new ik0(si0Var);
        hk0 hk0Var = new hk0(c22577uq, videoAdInfo, v52Var, ik0Var, new u82(ik0Var), new jk0(v52Var, c22577uq, videoAdInfo));
        i52 i52Var = new i52();
        sj0 sj0Var = new sj0(u42Var);
        i22 i22Var = new i22(context, c21645g3, qj0Var, ik0Var, videoAdInfo, hk0Var, v52Var, o82VarM139754a, i52Var, sj0Var, null);
        bf0 bf0Var = new bf0(context);
        C22874z4 c22874z4 = new C22874z4();
        return new C21450d4(videoAdInfo, new rj0(context, lo1VarM141651d, zh0Var, si0Var, c22577uq, videoAdInfo, v52Var, o82VarM139754a, hf0Var, u42Var, c21645g3, tj0VarM137222d, qj0Var, ik0Var, hk0Var, i52Var, sj0Var, i22Var, bf0Var, c22874z4, new hj0(bf0Var, c22874z4), new hi0(tj0VarM137222d, ik0Var, qj0Var, si0Var, v52Var), new th0(tj0VarM137222d, new l42(tj0VarM137222d)), new lh0(c22577uq)), this.f151820d, v52Var, o82VarM139754a);
    }
}
