package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C22227p5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22169o8 f156596a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21771i5 f156597b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final uc1 f156598c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final yc1 f156599d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p5$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo137854a();
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.p5$b[], still in use, count: 1, list:
      (r4v2 com.yandex.mobile.ads.impl.p5$b[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.p5$b[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p5$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class b {
        f156600b,
        f156601c;

        static {
            EnumEntriesKt.m151454a(bVarArr);
        }

        private b() {
            super(str, i);
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f156602d.clone();
        }
    }

    public /* synthetic */ C22227p5(C22046m8 c22046m8, sc1 sc1Var) {
        this(c22046m8, sc1Var, c22046m8.m138815b(), c22046m8.m138816c(), sc1Var.m140690d(), sc1Var.m140691e());
    }

    public C22227p5(@NotNull C22046m8 adStateDataController, @NotNull sc1 playerStateController, @NotNull C22169o8 adStateHolder, @NotNull C21771i5 adPlaybackStateController, @NotNull uc1 playerStateHolder, @NotNull yc1 playerVolumeController) {
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(playerVolumeController, "playerVolumeController");
        this.f156596a = adStateHolder;
        this.f156597b = adPlaybackStateController;
        this.f156598c = playerStateHolder;
        this.f156599d = playerVolumeController;
    }

    /* JADX INFO: renamed from: a */
    public final void m139743a(@NotNull C22162o4 adInfo, @NotNull b adDiscardType, @NotNull a adDiscardListener) {
        Intrinsics.m151744j(adInfo, "adInfo");
        Intrinsics.m151744j(adDiscardType, "adDiscardType");
        Intrinsics.m151744j(adDiscardListener, "adDiscardListener");
        int iM139349a = adInfo.m139349a();
        int iM139350b = adInfo.m139350b();
        AdPlaybackState adPlaybackStateM137226a = this.f156597b.m137226a();
        if (adPlaybackStateM137226a.m71053g(iM139349a, iM139350b)) {
            return;
        }
        if (b.f156601c == adDiscardType) {
            int i3 = adPlaybackStateM137226a.m71050d(iM139349a).f77335c;
            while (iM139350b < i3) {
                adPlaybackStateM137226a = adPlaybackStateM137226a.m71061p(iM139349a, iM139350b).m71058m(0L);
                Intrinsics.m151743i(adPlaybackStateM137226a, "withAdResumePositionUs(...)");
                iM139350b++;
            }
        } else {
            adPlaybackStateM137226a = adPlaybackStateM137226a.m71061p(iM139349a, iM139350b).m71058m(0L);
            Intrinsics.m151743i(adPlaybackStateM137226a, "withAdResumePositionUs(...)");
        }
        this.f156597b.m137227a(adPlaybackStateM137226a);
        this.f156599d.m143177b();
        adDiscardListener.mo137854a();
        if (this.f156598c.m141391c()) {
            return;
        }
        this.f156596a.m139380a((bd1) null);
    }
}
