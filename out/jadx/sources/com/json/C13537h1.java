package com.json;

import android.content.Context;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.ISContainerParams;
import com.json.mediationsdk.IronSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.h1 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0007H\u0002J\u001e\u0010\u0006\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bJ\u0006\u0010\f\u001a\u00020\u000bJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rJ\u000e\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u001b"}, m150671d2 = {"Lcom/ironsource/h1;", "Lcom/ironsource/ok;", "Lcom/unity3d/mediation/LevelPlayAdSize;", "size", "Lcom/ironsource/mediationsdk/ISBannerSize;", "c", "a", "", "", PglCryptUtils.KEY_MESSAGE, "suffix", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "width", "Landroid/content/Context;", "context", "Lcom/ironsource/ks$b;", "Lcom/ironsource/ks$b;", "logFactory", "Lcom/ironsource/ig;", "Lcom/ironsource/ig;", "sdkConfigService", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13537h1 extends C13878ok {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13674ks.b logFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13589ig sdkConfigService;

    public C13537h1() {
        C13674ks.b bVarM95741a = C13674ks.m95741a(IronSource.AD_UNIT.BANNER);
        Intrinsics.m151743i(bVarM95741a, "createLogFactory(IronSource.AD_UNIT.BANNER)");
        this.logFactory = bVarM95741a;
        this.sdkConfigService = C13439el.INSTANCE.m94448d().mo94434r();
    }

    /* JADX INFO: renamed from: a */
    private final ISBannerSize m94957a(LevelPlayAdSize size) {
        LevelPlayAdSize fallbackAdSize = size.getFallbackAdSize();
        if (fallbackAdSize == null) {
            fallbackAdSize = LevelPlayAdSize.BANNER;
        }
        ISBannerSize iSBannerSizeM94964b = m94964b(fallbackAdSize);
        iSBannerSizeM94964b.setAdaptive(true);
        iSBannerSizeM94964b.containerParams = new ISContainerParams(size.getWidth(), size.getHeight());
        return iSBannerSizeM94964b;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m94958a(C13537h1 c13537h1, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        return c13537h1.m94962a(str, str2);
    }

    /* JADX INFO: renamed from: c */
    private final float m94959c() {
        C13291ak c13291akMo94069a = this.sdkConfigService.mo94069a();
        if (c13291akMo94069a != null) {
            return c13291akMo94069a.m93561j();
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    /* JADX INFO: renamed from: c */
    private final ISBannerSize m94960c(LevelPlayAdSize size) {
        if (Intrinsics.m151739e(size, LevelPlayAdSize.LARGE)) {
            return new ISBannerSize(C13775l.f101743b, size.getWidth(), size.getHeight());
        }
        if (Intrinsics.m151739e(size, LevelPlayAdSize.MEDIUM_RECTANGLE)) {
            return new ISBannerSize(C13775l.f101744c, size.getWidth(), size.getHeight());
        }
        if (Intrinsics.m151739e(size, LevelPlayAdSize.LEADERBOARD)) {
            return new ISBannerSize(C13775l.f101746e, 0, 0);
        }
        return Intrinsics.m151739e(size, LevelPlayAdSize.INSTANCE.createCustomSize(size.getWidth(), size.getHeight())) ? new ISBannerSize(size.getWidth(), size.getHeight()) : new ISBannerSize(C13775l.f101742a, size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: a */
    public final int m94961a(int width) {
        return C13775l.m96462a(width);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m94962a(@Nullable String message, @Nullable String suffix) {
        String strM95752a = this.logFactory.m95752a(message, suffix);
        Intrinsics.m151743i(strM95752a, "logFactory.createLogMessage(message, suffix)");
        return strM95752a;
    }

    /* JADX INFO: renamed from: b */
    public final int m94963b(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return MathKt.m151831d(m94959c() * C13831na.f102258a.m97095a(context));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final ISBannerSize m94964b(@NotNull LevelPlayAdSize size) {
        Intrinsics.m151744j(size, "size");
        boolean isAdaptive = size.getIsAdaptive();
        if (isAdaptive) {
            return m94957a(size);
        }
        if (isAdaptive) {
            throw new NoWhenBranchMatchedException();
        }
        return m94960c(size);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<LevelPlayAdSize> m94965b() {
        C13291ak c13291akMo94069a = this.sdkConfigService.mo94069a();
        if (c13291akMo94069a != null) {
            return c13291akMo94069a.m93559h();
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    /* JADX INFO: renamed from: d */
    public final boolean m94966d() {
        return C13439el.INSTANCE.m94448d().mo94434r().mo94072c();
    }
}
