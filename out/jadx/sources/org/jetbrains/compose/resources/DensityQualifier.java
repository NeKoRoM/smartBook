package org.jetbrains.compose.resources;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@InternalResourceApi
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m150671d2 = {"Lorg/jetbrains/compose/resources/DensityQualifier;", "", "Lorg/jetbrains/compose/resources/Qualifier;", "", "dpi", "<init>", "(Ljava/lang/String;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "c", "Companion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public enum DensityQualifier implements Qualifier {
    LDPI(120),
    MDPI(160),
    HDPI(PsExtractor.VIDEO_STREAM_MASK),
    XHDPI(320),
    XXHDPI(480),
    XXXHDPI(640);


    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int dpi;

    /* JADX INFO: renamed from: l */
    private static final /* synthetic */ EnumEntries f186065l = EnumEntriesKt.m151454a(m163619a());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lorg/jetbrains/compose/resources/DensityQualifier$Companion;", "", "<init>", "()V", "", "dpi", "Lorg/jetbrains/compose/resources/DensityQualifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Lorg/jetbrains/compose/resources/DensityQualifier;", "", "density", "a", "(F)Lorg/jetbrains/compose/resources/DensityQualifier;", "library_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DensityQualifier m163622a(float density) {
            double d3 = density;
            if (d3 <= 0.75d) {
                return DensityQualifier.LDPI;
            }
            if (d3 <= 1.0d) {
                return DensityQualifier.MDPI;
            }
            if (d3 <= 1.5d) {
                return DensityQualifier.HDPI;
            }
            if (d3 <= 2.0d) {
                return DensityQualifier.XHDPI;
            }
            return d3 <= 3.0d ? DensityQualifier.XXHDPI : DensityQualifier.XXXHDPI;
        }

        /* JADX INFO: renamed from: b */
        public final DensityQualifier m163623b(int dpi) {
            DensityQualifier densityQualifier = DensityQualifier.LDPI;
            if (dpi <= densityQualifier.getDpi()) {
                return densityQualifier;
            }
            DensityQualifier densityQualifier2 = DensityQualifier.MDPI;
            if (dpi <= densityQualifier2.getDpi()) {
                return densityQualifier2;
            }
            DensityQualifier densityQualifier3 = DensityQualifier.HDPI;
            if (dpi <= densityQualifier3.getDpi()) {
                return densityQualifier3;
            }
            DensityQualifier densityQualifier4 = DensityQualifier.XHDPI;
            if (dpi <= densityQualifier4.getDpi()) {
                return densityQualifier4;
            }
            DensityQualifier densityQualifier5 = DensityQualifier.XXHDPI;
            return dpi <= densityQualifier5.getDpi() ? densityQualifier5 : DensityQualifier.XXXHDPI;
        }
    }

    DensityQualifier(int i3) {
        this.dpi = i3;
    }

    /* JADX INFO: renamed from: c */
    public static EnumEntries m163620c() {
        return f186065l;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDpi() {
        return this.dpi;
    }
}
