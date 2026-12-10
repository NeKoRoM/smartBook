package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.ironsource.c7 */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \n2\u00020\u0001:\u0003\u0006\b\nB\u0017\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0002H&J\b\u0010\b\u001a\u00020\u0007H\u0004J\b\u0010\n\u001a\u00020\tH\u0004R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/c7;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "Lcom/ironsource/c7$b;", "Lcom/ironsource/c7$b;", "config", "Lcom/ironsource/c6;", "Lcom/ironsource/c6;", "bannerAdProperties", "<init>", "(Lcom/ironsource/c7$b;Lcom/ironsource/c6;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC13351c7 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Config config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13350c6 bannerAdProperties;

    /* JADX INFO: renamed from: com.ironsource.c7$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J6\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/c7$a;", "", "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/p6;", "bannerContainer", "Lcom/ironsource/c7$b;", "config", "Lcom/ironsource/c6;", "bannerAdProperties", "Lcom/ironsource/d7;", "bannerStrategyListener", "Lcom/ironsource/g6;", "createBannerAdUnitFactory", "Lcom/ironsource/c7;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.ironsource.c7$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class C28346a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f99532a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.TIMED_LOAD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.TIMED_SHOW.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f99532a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC13351c7 m93867a(@NotNull C13647k1 adTools, @NotNull C13901p6 bannerContainer, @NotNull Config config, @NotNull C13350c6 bannerAdProperties, @NotNull InterfaceC13388d7 bannerStrategyListener, @NotNull InterfaceC13505g6 createBannerAdUnitFactory) {
            Intrinsics.m151744j(adTools, "adTools");
            Intrinsics.m151744j(bannerContainer, "bannerContainer");
            Intrinsics.m151744j(config, "config");
            Intrinsics.m151744j(bannerAdProperties, "bannerAdProperties");
            Intrinsics.m151744j(bannerStrategyListener, "bannerStrategyListener");
            Intrinsics.m151744j(createBannerAdUnitFactory, "createBannerAdUnitFactory");
            int i3 = C28346a.f99532a[config.m93874e().ordinal()];
            if (i3 == 1) {
                return new C13675kt(adTools, bannerContainer, config, bannerAdProperties, bannerStrategyListener, createBannerAdUnitFactory);
            }
            if (i3 == 2) {
                return new C13719lt(adTools, bannerContainer, config, bannerAdProperties, bannerStrategyListener, createBannerAdUnitFactory);
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.c7$b, reason: from toString */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J'\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m150671d2 = {"Lcom/ironsource/c7$b;", "", "Lcom/ironsource/c7$c;", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "c", "strategyType", "refreshInterval", "isAutoRefreshEnabled", "", "toString", "", "hashCode", "other", "equals", "Lcom/ironsource/c7$c;", "e", "()Lcom/ironsource/c7$c;", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()J", "Z", "f", "()Z", "<init>", "(Lcom/ironsource/c7$c;JZ)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Config {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final c strategyType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final long refreshInterval;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final boolean isAutoRefreshEnabled;

        public Config(@NotNull c strategyType, long j3, boolean z2) {
            Intrinsics.m151744j(strategyType, "strategyType");
            this.strategyType = strategyType;
            this.refreshInterval = j3;
            this.isAutoRefreshEnabled = z2;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Config m93868a(Config config, c cVar, long j3, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                cVar = config.strategyType;
            }
            if ((i3 & 2) != 0) {
                j3 = config.refreshInterval;
            }
            if ((i3 & 4) != 0) {
                z2 = config.isAutoRefreshEnabled;
            }
            return config.m93869a(cVar, j3, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Config m93869a(@NotNull c strategyType, long refreshInterval, boolean isAutoRefreshEnabled) {
            Intrinsics.m151744j(strategyType, "strategyType");
            return new Config(strategyType, refreshInterval, isAutoRefreshEnabled);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final c getStrategyType() {
            return this.strategyType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getRefreshInterval() {
            return this.refreshInterval;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsAutoRefreshEnabled() {
            return this.isAutoRefreshEnabled;
        }

        /* JADX INFO: renamed from: d */
        public final long m93873d() {
            return this.refreshInterval;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final c m93874e() {
            return this.strategyType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.strategyType == config.strategyType && this.refreshInterval == config.refreshInterval && this.isAutoRefreshEnabled == config.isAutoRefreshEnabled;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m93875f() {
            return this.isAutoRefreshEnabled;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int iHashCode = ((this.strategyType.hashCode() * 31) + AbstractC3742q.m42684a(this.refreshInterval)) * 31;
            boolean z2 = this.isAutoRefreshEnabled;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        @NotNull
        public String toString() {
            return "Config(strategyType=" + this.strategyType + ", refreshInterval=" + this.refreshInterval + ", isAutoRefreshEnabled=" + this.isAutoRefreshEnabled + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.c7$c */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/c7$c;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public enum c {
        TIMED_LOAD,
        TIMED_SHOW
    }

    public AbstractC13351c7(@NotNull Config config, @NotNull C13350c6 bannerAdProperties) {
        Intrinsics.m151744j(config, "config");
        Intrinsics.m151744j(bannerAdProperties, "bannerAdProperties");
        this.config = config;
        this.bannerAdProperties = bannerAdProperties;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo93861a();

    /* JADX INFO: renamed from: b */
    protected final long m93862b() {
        Long refreshInterval = this.bannerAdProperties.getRefreshInterval();
        return refreshInterval != null ? refreshInterval.longValue() : this.config.m93873d();
    }

    /* JADX INFO: renamed from: c */
    protected final boolean m93863c() {
        Boolean autoRefresh = this.bannerAdProperties.getAutoRefresh();
        return autoRefresh != null ? autoRefresh.booleanValue() : this.config.m93875f();
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo93864d();

    /* JADX INFO: renamed from: e */
    public abstract void mo93865e();

    /* JADX INFO: renamed from: f */
    public abstract void mo93866f();
}
