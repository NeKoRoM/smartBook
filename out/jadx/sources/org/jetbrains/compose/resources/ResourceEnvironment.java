package org.jetbrains.compose.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@ExperimentalResourceApi
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0013\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Lorg/jetbrains/compose/resources/ResourceEnvironment;", "", "Lorg/jetbrains/compose/resources/LanguageQualifier;", "language", "Lorg/jetbrains/compose/resources/RegionQualifier;", TtmlNode.TAG_REGION, "Lorg/jetbrains/compose/resources/ThemeQualifier;", "theme", "Lorg/jetbrains/compose/resources/DensityQualifier;", "density", "<init>", "(Lorg/jetbrains/compose/resources/LanguageQualifier;Lorg/jetbrains/compose/resources/RegionQualifier;Lorg/jetbrains/compose/resources/ThemeQualifier;Lorg/jetbrains/compose/resources/DensityQualifier;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lorg/jetbrains/compose/resources/LanguageQualifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lorg/jetbrains/compose/resources/LanguageQualifier;", "Lorg/jetbrains/compose/resources/RegionQualifier;", "c", "()Lorg/jetbrains/compose/resources/RegionQualifier;", "Lorg/jetbrains/compose/resources/ThemeQualifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lorg/jetbrains/compose/resources/ThemeQualifier;", "Lorg/jetbrains/compose/resources/DensityQualifier;", "()Lorg/jetbrains/compose/resources/DensityQualifier;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ResourceEnvironment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LanguageQualifier language;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final RegionQualifier region;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ThemeQualifier theme;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DensityQualifier density;

    public ResourceEnvironment(LanguageQualifier language, RegionQualifier region, ThemeQualifier theme, DensityQualifier density) {
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(region, "region");
        Intrinsics.m151744j(theme, "theme");
        Intrinsics.m151744j(density, "density");
        this.language = language;
        this.region = region;
        this.theme = theme;
        this.density = density;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DensityQualifier getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LanguageQualifier getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final RegionQualifier getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ThemeQualifier getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || ResourceEnvironment.class != other.getClass()) {
            return false;
        }
        ResourceEnvironment resourceEnvironment = (ResourceEnvironment) other;
        return Intrinsics.m151739e(this.language, resourceEnvironment.language) && Intrinsics.m151739e(this.region, resourceEnvironment.region) && this.theme == resourceEnvironment.theme && this.density == resourceEnvironment.density;
    }

    public int hashCode() {
        return (((((this.language.hashCode() * 31) + this.region.hashCode()) * 31) + this.theme.hashCode()) * 31) + this.density.hashCode();
    }
}
