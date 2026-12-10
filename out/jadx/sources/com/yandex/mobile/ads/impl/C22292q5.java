package com.yandex.mobile.ads.impl;

import androidx.media3.common.AdPlaybackState;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C22292q5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22113n8 f157110a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21714h5 f157111b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final tc1 f157112c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final xc1 f157113d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q5$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo137847a();
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v2 com.yandex.mobile.ads.impl.q5$b[], still in use, count: 1, list:
      (r4v2 com.yandex.mobile.ads.impl.q5$b[]) from 0x001d: INVOKE (r4v2 com.yandex.mobile.ads.impl.q5$b[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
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
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q5$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class b {
        f157114b,
        f157115c;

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
            return (b[]) f157116d.clone();
        }
    }

    public /* synthetic */ C22292q5(C21980l8 c21980l8, rc1 rc1Var) {
        this(c21980l8, rc1Var, c21980l8.m138494b(), c21980l8.m138495c(), rc1Var.m140290d(), rc1Var.m140291e());
    }

    public C22292q5(@NotNull C21980l8 adStateDataController, @NotNull rc1 playerStateController, @NotNull C22113n8 adStateHolder, @NotNull C21714h5 adPlaybackStateController, @NotNull tc1 playerStateHolder, @NotNull xc1 playerVolumeController) {
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(playerVolumeController, "playerVolumeController");
        this.f157110a = adStateHolder;
        this.f157111b = adPlaybackStateController;
        this.f157112c = playerStateHolder;
        this.f157113d = playerVolumeController;
    }

    /* JADX INFO: renamed from: a */
    public final void m139958a(@NotNull C22107n4 adInfo, @NotNull b adDiscardType, @NotNull a adDiscardListener) {
        Intrinsics.m151744j(adInfo, "adInfo");
        Intrinsics.m151744j(adDiscardType, "adDiscardType");
        Intrinsics.m151744j(adDiscardListener, "adDiscardListener");
        int iM139023a = adInfo.m139023a();
        int iM139024b = adInfo.m139024b();
        AdPlaybackState adPlaybackStateM136899a = this.f157111b.m136899a();
        if (adPlaybackStateM136899a.m31738g(iM139023a, iM139024b)) {
            return;
        }
        if (b.f157115c == adDiscardType) {
            int i3 = adPlaybackStateM136899a.m31735d(iM139023a).f38806c;
            while (iM139024b < i3) {
                adPlaybackStateM136899a = adPlaybackStateM136899a.m31746p(iM139023a, iM139024b).m31743m(0L);
                Intrinsics.m151743i(adPlaybackStateM136899a, "withAdResumePositionUs(...)");
                iM139024b++;
            }
        } else {
            adPlaybackStateM136899a = adPlaybackStateM136899a.m31746p(iM139023a, iM139024b).m31743m(0L);
            Intrinsics.m151743i(adPlaybackStateM136899a, "withAdResumePositionUs(...)");
        }
        this.f157111b.m136900a(adPlaybackStateM136899a);
        this.f157113d.m142707b();
        adDiscardListener.mo137847a();
        if (this.f157112c.m141049c()) {
            return;
        }
        this.f157110a.m139074a((ad1) null);
    }
}
