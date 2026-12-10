package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ao, reason: from toString */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b(\u0010)J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0003JI\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\tHÆ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0005\u0010\u0019R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u0003\u0010\u001dR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u0003\u0010\u0019R\"\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\u0003\u0010\"R$\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%\"\u0004\b\u0005\u0010&R$\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010#\u001a\u0004\b'\u0010%\"\u0004\b\u0003\u0010&¨\u0006*"}, m150671d2 = {"Lcom/ironsource/ao;", "", "", "a", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "e", "f", "pixelEventsEnabled", "pixelEventsUrl", "pixelEventsCompression", "pixelEventsCompressionLevel", "pixelOptOut", "pixelOptIn", "toString", "hashCode", "other", "equals", "Z", "i", "()Z", "(Z)V", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "g", "I", "h", "()I", "(I)V", "[I", "l", "()[I", "([I)V", CampaignEx.JSON_KEY_AD_K, "<init>", "(ZLjava/lang/String;ZI[I[I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final /* data */ class PixelSettings {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private boolean pixelEventsEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private String pixelEventsUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private boolean pixelEventsCompression;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private int pixelEventsCompressionLevel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private int[] pixelOptOut;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    private int[] pixelOptIn;

    public PixelSettings() {
        this(false, null, false, 0, null, null, 63, null);
    }

    public PixelSettings(boolean z2, @NotNull String pixelEventsUrl, boolean z3, int i3, @Nullable int[] iArr, @Nullable int[] iArr2) {
        Intrinsics.m151744j(pixelEventsUrl, "pixelEventsUrl");
        this.pixelEventsEnabled = z2;
        this.pixelEventsUrl = pixelEventsUrl;
        this.pixelEventsCompression = z3;
        this.pixelEventsCompressionLevel = i3;
        this.pixelOptOut = iArr;
        this.pixelOptIn = iArr2;
    }

    public /* synthetic */ PixelSettings(boolean z2, String str, boolean z3, int i3, int[] iArr, int[] iArr2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? true : z2, (i4 & 2) != 0 ? C13332bo.f99435a : str, (i4 & 4) != 0 ? false : z3, (i4 & 8) != 0 ? -1 : i3, (i4 & 16) != 0 ? null : iArr, (i4 & 32) != 0 ? null : iArr2);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ PixelSettings m93565a(PixelSettings pixelSettings, boolean z2, String str, boolean z3, int i3, int[] iArr, int[] iArr2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z2 = pixelSettings.pixelEventsEnabled;
        }
        if ((i4 & 2) != 0) {
            str = pixelSettings.pixelEventsUrl;
        }
        String str2 = str;
        if ((i4 & 4) != 0) {
            z3 = pixelSettings.pixelEventsCompression;
        }
        boolean z4 = z3;
        if ((i4 & 8) != 0) {
            i3 = pixelSettings.pixelEventsCompressionLevel;
        }
        int i5 = i3;
        if ((i4 & 16) != 0) {
            iArr = pixelSettings.pixelOptOut;
        }
        int[] iArr3 = iArr;
        if ((i4 & 32) != 0) {
            iArr2 = pixelSettings.pixelOptIn;
        }
        return pixelSettings.m93566a(z2, str2, z4, i5, iArr3, iArr2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final PixelSettings m93566a(boolean pixelEventsEnabled, @NotNull String pixelEventsUrl, boolean pixelEventsCompression, int pixelEventsCompressionLevel, @Nullable int[] pixelOptOut, @Nullable int[] pixelOptIn) {
        Intrinsics.m151744j(pixelEventsUrl, "pixelEventsUrl");
        return new PixelSettings(pixelEventsEnabled, pixelEventsUrl, pixelEventsCompression, pixelEventsCompressionLevel, pixelOptOut, pixelOptIn);
    }

    /* JADX INFO: renamed from: a */
    public final void m93567a(int i3) {
        this.pixelEventsCompressionLevel = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m93568a(@NotNull String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.pixelEventsUrl = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m93569a(boolean z2) {
        this.pixelEventsCompression = z2;
    }

    /* JADX INFO: renamed from: a */
    public final void m93570a(@Nullable int[] iArr) {
        this.pixelOptIn = iArr;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getPixelEventsEnabled() {
        return this.pixelEventsEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPixelEventsUrl() {
        return this.pixelEventsUrl;
    }

    /* JADX INFO: renamed from: b */
    public final void m93573b(boolean z2) {
        this.pixelEventsEnabled = z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m93574b(@Nullable int[] iArr) {
        this.pixelOptOut = iArr;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getPixelEventsCompression() {
        return this.pixelEventsCompression;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getPixelEventsCompressionLevel() {
        return this.pixelEventsCompressionLevel;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final int[] getPixelOptOut() {
        return this.pixelOptOut;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixelSettings)) {
            return false;
        }
        PixelSettings pixelSettings = (PixelSettings) other;
        return this.pixelEventsEnabled == pixelSettings.pixelEventsEnabled && Intrinsics.m151739e(this.pixelEventsUrl, pixelSettings.pixelEventsUrl) && this.pixelEventsCompression == pixelSettings.pixelEventsCompression && this.pixelEventsCompressionLevel == pixelSettings.pixelEventsCompressionLevel && Intrinsics.m151739e(this.pixelOptOut, pixelSettings.pixelOptOut) && Intrinsics.m151739e(this.pixelOptIn, pixelSettings.pixelOptIn);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int[] getPixelOptIn() {
        return this.pixelOptIn;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m93579g() {
        return this.pixelEventsCompression;
    }

    /* JADX INFO: renamed from: h */
    public final int m93580h() {
        return this.pixelEventsCompressionLevel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        boolean z2 = this.pixelEventsEnabled;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int iHashCode = ((r2 * 31) + this.pixelEventsUrl.hashCode()) * 31;
        boolean z3 = this.pixelEventsCompression;
        int i3 = (((iHashCode + (z3 ? 1 : z3)) * 31) + this.pixelEventsCompressionLevel) * 31;
        int[] iArr = this.pixelOptOut;
        int iHashCode2 = (i3 + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        int[] iArr2 = this.pixelOptIn;
        return iHashCode2 + (iArr2 != null ? Arrays.hashCode(iArr2) : 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m93581i() {
        return this.pixelEventsEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final String m93582j() {
        return this.pixelEventsUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final int[] m93583k() {
        return this.pixelOptIn;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final int[] m93584l() {
        return this.pixelOptOut;
    }

    @NotNull
    public String toString() {
        return "PixelSettings(pixelEventsEnabled=" + this.pixelEventsEnabled + ", pixelEventsUrl=" + this.pixelEventsUrl + ", pixelEventsCompression=" + this.pixelEventsCompression + ", pixelEventsCompressionLevel=" + this.pixelEventsCompressionLevel + ", pixelOptOut=" + Arrays.toString(this.pixelOptOut) + ", pixelOptIn=" + Arrays.toString(this.pixelOptIn) + ')';
    }
}
