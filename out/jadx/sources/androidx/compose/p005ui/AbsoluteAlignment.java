package androidx.compose.p005ui;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR \u0010\u0014\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0012\u0010\bR \u0010\u0018\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0016\u0010\bR \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR \u0010#\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b \u0010!R \u0010&\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001f\u0012\u0004\b%\u0010\u0003\u001a\u0004\b\u0005\u0010!¨\u0006'"}, m150671d2 = {"Landroidx/compose/ui/AbsoluteAlignment;", "", "<init>", "()V", "Landroidx/compose/ui/Alignment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/Alignment;", "c", "()Landroidx/compose/ui/Alignment;", "getTopLeft$annotations", "TopLeft", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTopRight$annotations", "TopRight", "getCenterLeft", "getCenterLeft$annotations", "CenterLeft", "e", "getCenterRight", "getCenterRight$annotations", "CenterRight", "f", "getBottomLeft", "getBottomLeft$annotations", "BottomLeft", "g", "getBottomRight", "getBottomRight$annotations", "BottomRight", "Landroidx/compose/ui/Alignment$Horizontal;", "h", "Landroidx/compose/ui/Alignment$Horizontal;", "a", "()Landroidx/compose/ui/Alignment$Horizontal;", "getLeft$annotations", "Left", "i", "getRight$annotations", "Right", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AbsoluteAlignment {

    /* JADX INFO: renamed from: a */
    public static final AbsoluteAlignment f25885a = new AbsoluteAlignment();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Alignment TopLeft = new BiasAbsoluteAlignment(-1.0f, -1.0f);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Alignment TopRight = new BiasAbsoluteAlignment(1.0f, -1.0f);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final Alignment CenterLeft = new BiasAbsoluteAlignment(-1.0f, 0.0f);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final Alignment CenterRight = new BiasAbsoluteAlignment(1.0f, 0.0f);

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final Alignment BottomLeft = new BiasAbsoluteAlignment(-1.0f, 1.0f);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final Alignment BottomRight = new BiasAbsoluteAlignment(1.0f, 1.0f);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final Alignment.Horizontal Left = new BiasAbsoluteAlignment.Horizontal(-1.0f);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final Alignment.Horizontal Right = new BiasAbsoluteAlignment.Horizontal(1.0f);

    private AbsoluteAlignment() {
    }

    /* JADX INFO: renamed from: a */
    public final Alignment.Horizontal m16902a() {
        return Left;
    }

    /* JADX INFO: renamed from: b */
    public final Alignment.Horizontal m16903b() {
        return Right;
    }

    /* JADX INFO: renamed from: c */
    public final Alignment m16904c() {
        return TopLeft;
    }

    /* JADX INFO: renamed from: d */
    public final Alignment m16905d() {
        return TopRight;
    }
}
