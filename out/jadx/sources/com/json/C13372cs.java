package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.ironsource.cs */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0017\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\n\u001a\u00020\f2\n\u0010\u0004\u001a\u00060\u0003j\u0002`\u000bH\u0016J:\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\n\u0010\u0004\u001a\u00060\u0003j\u0002`\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u0013J\u0014\u0010\u0014\u001a\u00020\u00122\n\u0010\u0004\u001a\u00060\u0003j\u0002`\u000bH\u0016R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R#\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u001b8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\n\u0010\u001d\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006!"}, m150671d2 = {"Lcom/ironsource/cs;", "Lcom/ironsource/wd;", "Lcom/ironsource/wd$a;", "", "identifier", "Lcom/ironsource/cs$a;", "c", "Lcom/ironsource/zr;", "config", "", "a", "Lcom/ironsource/services/capping/Identifier;", "Lcom/ironsource/f8;", "Lcom/ironsource/h8;", "cappingType", "Lcom/ironsource/ud;", "cappingConfig", "Lkotlin/Result;", "", "(Ljava/lang/String;Lcom/ironsource/h8;Lcom/ironsource/ud;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/k9;", "Lcom/ironsource/k9;", "currentTimeProvider", "Lcom/ironsource/og;", "Lcom/ironsource/og;", "serviceDataRepository", "", "Ljava/util/Map;", "()Ljava/util/Map;", C13588if.f100694p, "<init>", "(Lcom/ironsource/k9;Lcom/ironsource/og;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13372cs implements InterfaceC14212wd, InterfaceC14212wd.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13655k9 currentTimeProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13874og serviceDataRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Map<String, ShowCountCappingConfig> configs;

    /* JADX INFO: renamed from: com.ironsource.cs$a, reason: from toString */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0003\u0010\u000bJ\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0003\u0010\u0015R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0003\u0010\u0019R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u0007\"\u0004\b\u0003\u0010\u001c¨\u0006\u001f"}, m150671d2 = {"Lcom/ironsource/cs$a;", "", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "()Ljava/lang/Long;", "currentNumberOfShows", "currentTime", "currentTimeThreshold", "(IJLjava/lang/Long;)Lcom/ironsource/cs$a;", "", "toString", "hashCode", "other", "", "equals", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "(I)V", "J", "e", "()J", "(J)V", "Ljava/lang/Long;", "f", "(Ljava/lang/Long;)V", "<init>", "(IJLjava/lang/Long;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class ShowCountCappingInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private int currentNumberOfShows;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private long currentTime;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        private Long currentTimeThreshold;

        public ShowCountCappingInfo(int i3, long j3, @Nullable Long l2) {
            this.currentNumberOfShows = i3;
            this.currentTime = j3;
            this.currentTimeThreshold = l2;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ ShowCountCappingInfo m94117a(ShowCountCappingInfo showCountCappingInfo, int i3, long j3, Long l2, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = showCountCappingInfo.currentNumberOfShows;
            }
            if ((i4 & 2) != 0) {
                j3 = showCountCappingInfo.currentTime;
            }
            if ((i4 & 4) != 0) {
                l2 = showCountCappingInfo.currentTimeThreshold;
            }
            return showCountCappingInfo.m94119a(i3, j3, l2);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCurrentNumberOfShows() {
            return this.currentNumberOfShows;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final ShowCountCappingInfo m94119a(int currentNumberOfShows, long currentTime, @Nullable Long currentTimeThreshold) {
            return new ShowCountCappingInfo(currentNumberOfShows, currentTime, currentTimeThreshold);
        }

        /* JADX INFO: renamed from: a */
        public final void m94120a(int i3) {
            this.currentNumberOfShows = i3;
        }

        /* JADX INFO: renamed from: a */
        public final void m94121a(long j3) {
            this.currentTime = j3;
        }

        /* JADX INFO: renamed from: a */
        public final void m94122a(@Nullable Long l2) {
            this.currentTimeThreshold = l2;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getCurrentTime() {
            return this.currentTime;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Long getCurrentTimeThreshold() {
            return this.currentTimeThreshold;
        }

        /* JADX INFO: renamed from: d */
        public final int m94125d() {
            return this.currentNumberOfShows;
        }

        /* JADX INFO: renamed from: e */
        public final long m94126e() {
            return this.currentTime;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowCountCappingInfo)) {
                return false;
            }
            ShowCountCappingInfo showCountCappingInfo = (ShowCountCappingInfo) other;
            return this.currentNumberOfShows == showCountCappingInfo.currentNumberOfShows && this.currentTime == showCountCappingInfo.currentTime && Intrinsics.m151739e(this.currentTimeThreshold, showCountCappingInfo.currentTimeThreshold);
        }

        @Nullable
        /* JADX INFO: renamed from: f */
        public final Long m94127f() {
            return this.currentTimeThreshold;
        }

        public int hashCode() {
            int iM42684a = ((this.currentNumberOfShows * 31) + AbstractC3742q.m42684a(this.currentTime)) * 31;
            Long l2 = this.currentTimeThreshold;
            return iM42684a + (l2 == null ? 0 : l2.hashCode());
        }

        @NotNull
        public String toString() {
            return "ShowCountCappingInfo(currentNumberOfShows=" + this.currentNumberOfShows + ", currentTime=" + this.currentTime + ", currentTimeThreshold=" + this.currentTimeThreshold + ')';
        }
    }

    public C13372cs(@NotNull InterfaceC13655k9 currentTimeProvider, @NotNull InterfaceC13874og serviceDataRepository) {
        Intrinsics.m151744j(currentTimeProvider, "currentTimeProvider");
        Intrinsics.m151744j(serviceDataRepository, "serviceDataRepository");
        this.currentTimeProvider = currentTimeProvider;
        this.serviceDataRepository = serviceDataRepository;
        this.configs = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    private final boolean m94114a(ShowCountCappingConfig config, String identifier) {
        ShowCountCappingInfo showCountCappingInfoM94115c = m94115c(identifier);
        Long lM94127f = showCountCappingInfoM94115c.m94127f();
        if (lM94127f != null) {
            return showCountCappingInfoM94115c.m94125d() >= config.getMaxImpressions() && this.currentTimeProvider.mo95675a() < lM94127f.longValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private final ShowCountCappingInfo m94115c(String identifier) {
        return new ShowCountCappingInfo(this.serviceDataRepository.mo93593a(identifier), this.currentTimeProvider.mo95675a(), this.serviceDataRepository.mo93596b(identifier));
    }

    @Override // com.json.InterfaceC14212wd
    @NotNull
    /* JADX INFO: renamed from: a */
    public CappingStatus mo93663a(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        ShowCountCappingConfig showCountCappingConfig = this.configs.get(identifier);
        if (showCountCappingConfig != null && m94114a(showCountCappingConfig, identifier)) {
            return new CappingStatus(true, EnumC13544h8.ShowCount);
        }
        return new CappingStatus(false, null, 2, null);
    }

    @Override // com.json.InterfaceC14212wd.a
    @NotNull
    /* JADX INFO: renamed from: a */
    public Object mo93664a(@NotNull String identifier, @NotNull EnumC13544h8 cappingType, @NotNull InterfaceC14138ud cappingConfig) {
        Object objM150694a;
        Intrinsics.m151744j(identifier, "identifier");
        Intrinsics.m151744j(cappingType, "cappingType");
        Intrinsics.m151744j(cappingConfig, "cappingConfig");
        Object objMo98517c = cappingConfig.mo98517c();
        if (!Result.m150691i(objMo98517c)) {
            Throwable thM150688e = Result.m150688e(objMo98517c);
            if (thM150688e != null) {
                objM150694a = ResultKt.m150694a(thM150688e);
            }
            return Result.m150685b(objM150694a);
        }
        ShowCountCappingConfig showCountCappingConfig = (ShowCountCappingConfig) objMo98517c;
        if (showCountCappingConfig != null) {
            this.configs.put(identifier, showCountCappingConfig);
        }
        objM150694a = Unit.f175455a;
        return Result.m150685b(objM150694a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, ShowCountCappingConfig> m94116a() {
        return this.configs;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    @Override // com.json.InterfaceC14212wd.a
    /* JADX INFO: renamed from: b */
    public void mo93665b(@NotNull String identifier) {
        Intrinsics.m151744j(identifier, "identifier");
        ShowCountCappingConfig showCountCappingConfig = this.configs.get(identifier);
        if (showCountCappingConfig == null) {
            return;
        }
        ShowCountCappingInfo showCountCappingInfoM94115c = m94115c(identifier);
        if (showCountCappingInfoM94115c.m94125d() != 0) {
            long jM94126e = showCountCappingInfoM94115c.m94126e();
            Long lM94127f = showCountCappingInfoM94115c.m94127f();
            if (jM94126e >= (lM94127f != null ? lM94127f.longValue() : 0L)) {
                this.serviceDataRepository.mo93595a(showCountCappingInfoM94115c.m94126e() + EnumC13507g8.m94799a(showCountCappingConfig.getUnit(), null, 1, null), identifier);
                showCountCappingInfoM94115c.m94120a(0);
            }
        } else {
            this.serviceDataRepository.mo93595a(showCountCappingInfoM94115c.m94126e() + EnumC13507g8.m94799a(showCountCappingConfig.getUnit(), null, 1, null), identifier);
            showCountCappingInfoM94115c.m94120a(0);
        }
        showCountCappingInfoM94115c.m94120a(showCountCappingInfoM94115c.m94125d() + 1);
        this.serviceDataRepository.mo93594a(showCountCappingInfoM94115c.m94125d(), identifier);
    }
}
