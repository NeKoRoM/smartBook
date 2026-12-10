package com.unity3d.ironsourceads;

import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B!\b\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, m150671d2 = {"Lcom/unity3d/ironsourceads/AdSize;", "", "", "a", "I", "getWidth", "()I", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getHeight", "height", "", "c", "Ljava/lang/String;", "getSizeDescription", "()Ljava/lang/String;", "sizeDescription", "<init>", "(IILjava/lang/String;)V", "Companion", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class AdSize {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int width;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int height;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String sizeDescription;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007¨\u0006\b"}, m150671d2 = {"Lcom/unity3d/ironsourceads/AdSize$Companion;", "", "()V", "banner", "Lcom/unity3d/ironsourceads/AdSize;", "large", "leaderboard", "mediumRectangle", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AdSize banner() {
            return new AdSize(320, 50, C13775l.f101742a, null);
        }

        @JvmStatic
        @NotNull
        public final AdSize large() {
            return new AdSize(320, 90, C13775l.f101743b, null);
        }

        @JvmStatic
        @NotNull
        public final AdSize leaderboard() {
            return new AdSize(728, 90, C13775l.f101745d, null);
        }

        @JvmStatic
        @NotNull
        public final AdSize mediumRectangle() {
            return new AdSize(300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, C13775l.f101748g, null);
        }
    }

    private AdSize(int i3, int i4, String str) {
        this.width = i3;
        this.height = i4;
        this.sizeDescription = str;
    }

    public /* synthetic */ AdSize(int i3, int i4, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, i4, str);
    }

    @JvmStatic
    @NotNull
    public static final AdSize banner() {
        return INSTANCE.banner();
    }

    @JvmStatic
    @NotNull
    public static final AdSize large() {
        return INSTANCE.large();
    }

    @JvmStatic
    @NotNull
    public static final AdSize leaderboard() {
        return INSTANCE.leaderboard();
    }

    @JvmStatic
    @NotNull
    public static final AdSize mediumRectangle() {
        return INSTANCE.mediumRectangle();
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getSizeDescription() {
        return this.sizeDescription;
    }

    public final int getWidth() {
        return this.width;
    }
}
