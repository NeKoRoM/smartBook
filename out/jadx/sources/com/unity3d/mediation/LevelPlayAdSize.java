package com.unity3d.mediation;

import android.content.Context;
import com.json.C13537h1;
import com.json.C14170v8;
import com.json.C14275y2;
import com.json.mediationsdk.C13775l;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB9\b\u0000\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\t\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\u0007\u001a\u00020\u0005H\u0016J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0016R\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0016\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, m150671d2 = {"Lcom/unity3d/mediation/LevelPlayAdSize;", "", "", "getWidth", "getHeight", "", "getDescription", "toString", "other", "", "equals", "hashCode", "a", "I", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "height", "c", "Ljava/lang/String;", "adLabel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isAdaptive", "()Z", "e", "Lcom/unity3d/mediation/LevelPlayAdSize;", "getFallbackAdSize$mediationsdk_release", "()Lcom/unity3d/mediation/LevelPlayAdSize;", "fallbackAdSize", "<init>", "(IILjava/lang/String;ZLcom/unity3d/mediation/LevelPlayAdSize;)V", "Companion", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class LevelPlayAdSize {

    /* JADX INFO: renamed from: f */
    private static final int f131270f = 320;

    /* JADX INFO: renamed from: g */
    private static final int f131271g = 50;

    /* JADX INFO: renamed from: h */
    private static final int f131272h = 320;

    /* JADX INFO: renamed from: i */
    private static final int f131273i = 90;

    /* JADX INFO: renamed from: k */
    private static final int f131275k = 250;

    /* JADX INFO: renamed from: m */
    private static final int f131277m = 90;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int width;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int height;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final String adLabel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean isAdaptive;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final LevelPlayAdSize fallbackAdSize;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final LevelPlayAdSize BANNER = new LevelPlayAdSize(320, 50, C13775l.f101742a, false, null, 16, null);

    /* JADX INFO: renamed from: j */
    private static final int f131274j = 300;

    @JvmField
    @NotNull
    public static final LevelPlayAdSize MEDIUM_RECTANGLE = new LevelPlayAdSize(f131274j, 250, C13775l.f101748g, false, null, 16, null);

    /* JADX INFO: renamed from: l */
    private static final int f131276l = 728;

    @JvmField
    @NotNull
    public static final LevelPlayAdSize LEADERBOARD = new LevelPlayAdSize(f131276l, 90, C13775l.f101745d, false, null, 16, null);

    @JvmField
    @NotNull
    public static final LevelPlayAdSize LARGE = new LevelPlayAdSize(320, 90, C13775l.f101743b, false, null, 16, null);

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0001¢\u0006\u0002\b\u0014J#\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0007J\u0018\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m150671d2 = {"Lcom/unity3d/mediation/LevelPlayAdSize$Companion;", "", "()V", C13775l.f101742a, "Lcom/unity3d/mediation/LevelPlayAdSize;", "BANNER_HEIGHT", "", "BANNER_WIDTH", C13775l.f101743b, "LARGE_HEIGHT", "LARGE_WIDTH", C13775l.f101745d, "LEADERBOARD_HEIGHT", "LEADERBOARD_WIDTH", C13775l.f101748g, "RECTANGLE_HEIGHT", "RECTANGLE_WIDTH", "createAdSize", C14170v8.h.f104151O, "", "createAdSize$mediationsdk_release", "createAdaptiveAdSize", "context", "Landroid/content/Context;", "width", "(Landroid/content/Context;Ljava/lang/Integer;)Lcom/unity3d/mediation/LevelPlayAdSize;", "createCustomBanner", "height", "createCustomSize", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ LevelPlayAdSize createAdaptiveAdSize$default(Companion companion, Context context, Integer num, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                num = null;
            }
            return companion.createAdaptiveAdSize(context, num);
        }

        @JvmStatic
        @NotNull
        public final LevelPlayAdSize createAdSize$mediationsdk_release(@NotNull String adSize) {
            Intrinsics.m151744j(adSize, "adSize");
            int iHashCode = adSize.hashCode();
            if (iHashCode != -96588539) {
                if (iHashCode != 72205083) {
                    if (iHashCode != 446888797) {
                        if (iHashCode == 1951953708 && adSize.equals(C13775l.f101742a)) {
                            return LevelPlayAdSize.BANNER;
                        }
                    } else if (adSize.equals(C13775l.f101745d)) {
                        return LevelPlayAdSize.LEADERBOARD;
                    }
                } else if (adSize.equals(C13775l.f101743b)) {
                    return LevelPlayAdSize.LARGE;
                }
            } else if (adSize.equals(C13775l.f101748g)) {
                return LevelPlayAdSize.MEDIUM_RECTANGLE;
            }
            throw new IllegalArgumentException("Wrong Ad Size");
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            return createAdaptiveAdSize$default(this, context, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context, @Nullable Integer width) {
            Intrinsics.m151744j(context, "context");
            return new C14275y2(new C13537h1()).m99007a(context, width);
        }

        @Deprecated
        @JvmStatic
        @NotNull
        public final LevelPlayAdSize createCustomBanner(int width, int height) {
            return createCustomSize(width, height);
        }

        @JvmStatic
        @NotNull
        public final LevelPlayAdSize createCustomSize(int width, int height) {
            return new LevelPlayAdSize(width, height, C13775l.f101747f, false, null, 16, null);
        }
    }

    public LevelPlayAdSize(int i3, int i4, @Nullable String str, boolean z2, @Nullable LevelPlayAdSize levelPlayAdSize) {
        this.width = i3;
        this.height = i4;
        this.adLabel = str;
        this.isAdaptive = z2;
        this.fallbackAdSize = levelPlayAdSize;
    }

    public /* synthetic */ LevelPlayAdSize(int i3, int i4, String str, boolean z2, LevelPlayAdSize levelPlayAdSize, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i3, i4, (i5 & 4) != 0 ? null : str, z2, (i5 & 16) != 0 ? null : levelPlayAdSize);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context) {
        return INSTANCE.createAdaptiveAdSize(context);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final LevelPlayAdSize createAdaptiveAdSize(@NotNull Context context, @Nullable Integer num) {
        return INSTANCE.createAdaptiveAdSize(context, num);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final LevelPlayAdSize createCustomBanner(int i3, int i4) {
        return INSTANCE.createCustomBanner(i3, i4);
    }

    @JvmStatic
    @NotNull
    public static final LevelPlayAdSize createCustomSize(int i3, int i4) {
        return INSTANCE.createCustomSize(i3, i4);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m151739e(LevelPlayAdSize.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m151742h(other, "null cannot be cast to non-null type com.unity3d.mediation.LevelPlayAdSize");
        LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) other;
        return this.width == levelPlayAdSize.width && this.height == levelPlayAdSize.height && Intrinsics.m151739e(this.adLabel, levelPlayAdSize.adLabel);
    }

    @NotNull
    public final String getDescription() {
        return String.valueOf(this.adLabel);
    }

    @Nullable
    /* JADX INFO: renamed from: getFallbackAdSize$mediationsdk_release, reason: from getter */
    public final LevelPlayAdSize getFallbackAdSize() {
        return this.fallbackAdSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i3 = ((this.width * 31) + this.height) * 31;
        String str = this.adLabel;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isAdaptive, reason: from getter */
    public final boolean getIsAdaptive() {
        return this.isAdaptive;
    }

    @NotNull
    public String toString() {
        return this.adLabel + ' ' + this.width + 'x' + this.height;
    }
}
