package com.json;

import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.lifecycle.C13703b;
import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.k1 */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0005B\u0019\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101B\u0019\b\u0016\u0012\u0006\u00102\u001a\u00020\u0000\u0012\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00103J \u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007J\u0006\u0010\u0007\u001a\u00020\u0006J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\u0005\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0002J\u0006\u0010\n\u001a\u00020\u0011J\"\u0010\u0005\u001a\u00020\u00172\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u0015J\u000e\u0010\u0005\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\f\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u001bR\u001a\u0010 \u001a\u00020\u001d8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u000b\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0017\u0010(\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010*R\u0014\u0010-\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010,¨\u00064"}, m150671d2 = {"Lcom/ironsource/k1;", "Lcom/ironsource/ok;", "", PglCryptUtils.KEY_MESSAGE, "suffix", "a", "Lcom/ironsource/lifecycle/b;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C13633jo.f100855d, "Lcom/ironsource/mediationsdk/model/Placement;", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "adUnitId", "Lcom/ironsource/c7$b;", "Lcom/ironsource/uc$a;", "c", "", "", "", "data", "Lcom/ironsource/mediationsdk/ISBannerSize;", "size", "", "Lcom/unity3d/mediation/LevelPlayAdSize;", C14170v8.h.f104151O, "", "", "h", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "()Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Lcom/ironsource/ks$b;", "Lcom/ironsource/ks$b;", "logFactory", "Lcom/ironsource/lb;", "Lcom/ironsource/lb;", "e", "()Lcom/ironsource/lb;", "eventSender", "Lcom/ironsource/ig;", "Lcom/ironsource/ig;", "sdkConfigService", "J", "ONE_HOUR_IN_MILLIS", "Lcom/ironsource/x1$b;", AppLovinEventTypes.USER_COMPLETED_LEVEL, "<init>", "(Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;Lcom/ironsource/x1$b;)V", "adTools", "(Lcom/ironsource/k1;Lcom/ironsource/x1$b;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13647k1 extends C13878ok {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final IronSource.AD_UNIT adFormat;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C13674ks.b logFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13694lb eventSender;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13589ig sdkConfigService;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long ONE_HOUR_IN_MILLIS;

    /* JADX INFO: renamed from: com.ironsource.k1$a */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/k1$a;", "", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "Lcom/ironsource/x1$b;", AppLovinEventTypes.USER_COMPLETED_LEVEL, "Lcom/ironsource/k1;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final a f100900a = new a();

        private a() {
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static final C13647k1 m95611a(@NotNull IronSource.AD_UNIT adFormat, @NotNull C14237x1.b level) {
            Intrinsics.m151744j(adFormat, "adFormat");
            Intrinsics.m151744j(level, "level");
            return new C13647k1(adFormat, level);
        }
    }

    public C13647k1(@NotNull C13647k1 adTools, @NotNull C14237x1.b level) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(level, "level");
        this.sdkConfigService = C13439el.INSTANCE.m94448d().mo94434r();
        this.ONE_HOUR_IN_MILLIS = TimeUnit.HOURS.toMillis(1L);
        IronSource.AD_UNIT ad_unit = adTools.adFormat;
        this.adFormat = ad_unit;
        this.logFactory = adTools.logFactory;
        this.eventSender = new C13694lb(ad_unit, level, adTools.eventSender.m95863c(), null, 8, null);
    }

    public C13647k1(@NotNull IronSource.AD_UNIT adFormat, @NotNull C14237x1.b level) {
        Intrinsics.m151744j(adFormat, "adFormat");
        Intrinsics.m151744j(level, "level");
        this.sdkConfigService = C13439el.INSTANCE.m94448d().mo94434r();
        this.ONE_HOUR_IN_MILLIS = TimeUnit.HOURS.toMillis(1L);
        this.adFormat = adFormat;
        this.eventSender = new C13694lb(adFormat, level, null, null, 12, null);
        C13674ks.b bVarM95741a = C13674ks.m95741a(adFormat);
        Intrinsics.m151743i(bVarM95741a, "createLogFactory(adFormat)");
        this.logFactory = bVarM95741a;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m95593a(C13647k1 c13647k1, String str, String str2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
        }
        if ((i3 & 1) != 0) {
            str = null;
        }
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        return c13647k1.m95596a(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ISBannerSize m95594a(@NotNull LevelPlayAdSize adSize) {
        Intrinsics.m151744j(adSize, "adSize");
        return new C13537h1().m94964b(adSize);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Placement m95595a(@NotNull String placementName) {
        Intrinsics.m151744j(placementName, "placementName");
        C13291ak c13291akMo94069a = this.sdkConfigService.mo94069a();
        if (c13291akMo94069a == null) {
            throw new IllegalStateException("Error getting sdk configurations");
        }
        Placement placementM93551a = c13291akMo94069a.m93551a(LevelPlay.AdFormat.BANNER, placementName);
        if (placementM93551a != null) {
            return placementM93551a;
        }
        throw new IllegalStateException("Error getting placement");
    }

    @JvmOverloads
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m95596a(@Nullable String message, @Nullable String suffix) {
        String strM95752a = this.logFactory.m95752a(message, suffix);
        Intrinsics.m151743i(strM95752a, "logFactory.createLogMessage(message, suffix)");
        return strM95752a;
    }

    /* JADX INFO: renamed from: a */
    public final void m95597a(@NotNull Map<String, Object> data, @NotNull ISBannerSize size) {
        Intrinsics.m151744j(data, "data");
        Intrinsics.m151744j(size, "size");
        C13775l.m96475a(data, size);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final AbstractC13351c7.Config m95598b(@NotNull String adUnitId) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        C13291ak c13291akMo94069a = this.sdkConfigService.mo94069a();
        if (c13291akMo94069a != null) {
            return c13291akMo94069a.m93550a(adUnitId);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C13703b m95599b() {
        C13703b c13703bM95887d = C13703b.m95887d();
        Intrinsics.m151743i(c13703bM95887d, "getInstance()");
        return c13703bM95887d;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final AbstractC14137uc.Config m95600c(@NotNull String adUnitId) {
        Intrinsics.m151744j(adUnitId, "adUnitId");
        C13291ak c13291akMo94069a = this.sdkConfigService.mo94069a();
        if (c13291akMo94069a != null) {
            return c13291akMo94069a.m93556b(adUnitId);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    @JvmOverloads
    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m95601c() {
        return m95593a(this, (String) null, (String) null, 3, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    protected final IronSource.AD_UNIT getAdFormat() {
        return this.adFormat;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Placement m95603d(@Nullable String placementName) {
        C13291ak c13291akMo94069a;
        if (placementName == null || (c13291akMo94069a = this.sdkConfigService.mo94069a()) == null) {
            return null;
        }
        return c13291akMo94069a.m93551a(LevelPlay.AdFormat.INTERSTITIAL, placementName);
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C13694lb getEventSender() {
        return this.eventSender;
    }

    @JvmOverloads
    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m95605e(@Nullable String str) {
        return m95593a(this, str, (String) null, 2, (Object) null);
    }

    /* JADX INFO: renamed from: f */
    public final long m95606f() {
        C13291ak c13291akMo94069a = this.sdkConfigService.mo94069a();
        return c13291akMo94069a != null ? c13291akMo94069a.m93560i() : this.ONE_HOUR_IN_MILLIS;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final Placement m95607f(@NotNull String placementName) {
        Intrinsics.m151744j(placementName, "placementName");
        C13291ak c13291akMo94069a = this.sdkConfigService.mo94069a();
        if (c13291akMo94069a == null) {
            throw new IllegalStateException("Error getting sdk configurations");
        }
        Placement placementM93551a = c13291akMo94069a.m93551a(LevelPlay.AdFormat.NATIVE_AD, placementName);
        if (placementM93551a != null) {
            return placementM93551a;
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    /* JADX INFO: renamed from: g */
    public final int m95608g() {
        return C13439el.INSTANCE.m94448d().mo94427k().mo95405a(this.adFormat);
    }

    @Nullable
    /* JADX INFO: renamed from: g */
    public final Placement m95609g(@Nullable String placementName) {
        C13291ak c13291akMo94069a = this.sdkConfigService.mo94069a();
        if (c13291akMo94069a != null) {
            return c13291akMo94069a.m93551a(LevelPlay.AdFormat.REWARDED, placementName);
        }
        throw new IllegalStateException("Error getting sdk configurations");
    }

    /* JADX INFO: renamed from: h */
    public final boolean m95610h() {
        return C13439el.INSTANCE.m94448d().mo94434r().mo94072c();
    }
}
