package com.json.mediationsdk.demandOnly;

import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.q */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\u0003\u0004J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/q;", "", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public interface InterfaceC13766q {

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.q$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/q$a;", "", "Lcom/ironsource/mediationsdk/demandOnly/h;", "loadParams", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "", "Ljava/lang/String;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String adFormat;

        public a(@NotNull String adFormat) {
            Intrinsics.m151744j(adFormat, "adFormat");
            this.adFormat = adFormat;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final IronSourceError m96379a(@NotNull InterfaceC13757h loadParams) {
            Intrinsics.m151744j(loadParams, "loadParams");
            InterfaceC13757h.b bVar = (InterfaceC13757h.b) loadParams;
            if (bVar.getActivity() == null) {
                return new IronSourceError(1060, this.adFormat + " was initialized and loaded without Activity");
            }
            if (bVar.getBanner() == null) {
                return new IronSourceError(510, "Missing banner layout");
            }
            if (bVar.getBanner().isDestroyed()) {
                return new IronSourceError(510, "Banner layout is destroyed");
            }
            ISBannerSize size = bVar.getBanner().getSize();
            if (size == null) {
                return new IronSourceError(510, "Missing banner size");
            }
            if (C13775l.f101747f == size.getDescription() && (size.getHeight() <= 0 || size.getWidth() <= 0)) {
                return new IronSourceError(510, "Unsupported banner size. Height and width must be bigger than 0");
            }
            if (bVar.getInstanceId() == null) {
                return new IronSourceError(510, "Missing instance Id");
            }
            String strMo96320b = bVar.getAdMarkup();
            if ((strMo96320b == null || strMo96320b.length() == 0) && loadParams.getBidding()) {
                return new IronSourceError(510, "Missing adm");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.demandOnly.q$b */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/mediationsdk/demandOnly/q$b;", "", "Lcom/ironsource/mediationsdk/demandOnly/h$d;", "loadParams", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "a", "", "Ljava/lang/String;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final String adFormat;

        public b(@NotNull String adFormat) {
            Intrinsics.m151744j(adFormat, "adFormat");
            this.adFormat = adFormat;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final IronSourceError m96380a(@NotNull InterfaceC13757h.d loadParams) {
            Intrinsics.m151744j(loadParams, "loadParams");
            if (loadParams.getActivity() == null) {
                return new IronSourceError(1060, this.adFormat + " was initialized and loaded without Activity");
            }
            if (loadParams.getInstanceId() == null) {
                return new IronSourceError(510, "Missing instance Id");
            }
            String strMo96320b = loadParams.getAdMarkup();
            if ((strMo96320b == null || strMo96320b.length() == 0) && loadParams.getBidding()) {
                return new IronSourceError(510, "Missing adm");
            }
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    IronSourceError mo96323a();
}
