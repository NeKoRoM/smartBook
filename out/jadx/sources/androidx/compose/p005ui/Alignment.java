package androidx.compose.p005ui;

import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Stable;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bç\u0080\u0001\u0018\u0000 \b2\u00020\u0001:\u0003\n\u000b\fJ*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/Alignment;", "", "Landroidx/compose/ui/unit/IntSize;", "size", "space", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/ui/unit/IntOffset;", "a", "(JJLandroidx/compose/ui/unit/LayoutDirection;)J", "Companion", "Horizontal", "Vertical", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface Alignment {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f25895a;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR \u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0010\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0013\u0010\bR \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u0017\u0010\bR \u0010\u001e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u000f\u0010\bR \u0010!\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u0005\u0010\bR \u0010$\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010+\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010\u0003\u001a\u0004\b(\u0010)R \u0010-\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010'\u0012\u0004\b,\u0010\u0003\u001a\u0004\b\u001f\u0010)R \u00100\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010'\u0012\u0004\b/\u0010\u0003\u001a\u0004\b.\u0010)R \u00105\u001a\u0002018\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u00102\u0012\u0004\b4\u0010\u0003\u001a\u0004\b&\u00103R \u00107\u001a\u0002018\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00102\u0012\u0004\b6\u0010\u0003\u001a\u0004\b\u001a\u00103R \u0010:\u001a\u0002018\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u00102\u0012\u0004\b9\u0010\u0003\u001a\u0004\b\"\u00103¨\u0006;"}, m150671d2 = {"Landroidx/compose/ui/Alignment$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/Alignment;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/Alignment;", "o", "()Landroidx/compose/ui/Alignment;", "getTopStart$annotations", "TopStart", "c", "m", "getTopCenter$annotations", "TopCenter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, C13832nb.f102296q, "getTopEnd$annotations", "TopEnd", "e", "h", "getCenterStart$annotations", "CenterStart", "f", "getCenter$annotations", "Center", "g", "getCenterEnd$annotations", "CenterEnd", "getBottomStart$annotations", "BottomStart", "i", "getBottomCenter$annotations", "BottomCenter", "j", "getBottomEnd$annotations", "BottomEnd", "Landroidx/compose/ui/Alignment$Vertical;", CampaignEx.JSON_KEY_AD_K, "Landroidx/compose/ui/Alignment$Vertical;", "l", "()Landroidx/compose/ui/Alignment$Vertical;", "getTop$annotations", "Top", "getCenterVertically$annotations", "CenterVertically", "a", "getBottom$annotations", "Bottom", "Landroidx/compose/ui/Alignment$Horizontal;", "Landroidx/compose/ui/Alignment$Horizontal;", "()Landroidx/compose/ui/Alignment$Horizontal;", "getStart$annotations", "Start", "getCenterHorizontally$annotations", "CenterHorizontally", TtmlNode.TAG_P, "getEnd$annotations", "End", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f25895a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Alignment TopStart = new BiasAlignment(-1.0f, -1.0f);

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final Alignment TopCenter = new BiasAlignment(0.0f, -1.0f);

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final Alignment TopEnd = new BiasAlignment(1.0f, -1.0f);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final Alignment CenterStart = new BiasAlignment(-1.0f, 0.0f);

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private static final Alignment Center = new BiasAlignment(0.0f, 0.0f);

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private static final Alignment CenterEnd = new BiasAlignment(1.0f, 0.0f);

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private static final Alignment BottomStart = new BiasAlignment(-1.0f, 1.0f);

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private static final Alignment BottomCenter = new BiasAlignment(0.0f, 1.0f);

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private static final Alignment BottomEnd = new BiasAlignment(1.0f, 1.0f);

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private static final Vertical Top = new BiasAlignment.Vertical(-1.0f);

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private static final Vertical CenterVertically = new BiasAlignment.Vertical(0.0f);

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private static final Vertical Bottom = new BiasAlignment.Vertical(1.0f);

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private static final Horizontal Start = new BiasAlignment.Horizontal(-1.0f);

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private static final Horizontal CenterHorizontally = new BiasAlignment.Horizontal(0.0f);

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private static final Horizontal End = new BiasAlignment.Horizontal(1.0f);

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Vertical m16909a() {
            return Bottom;
        }

        /* JADX INFO: renamed from: b */
        public final Alignment m16910b() {
            return BottomCenter;
        }

        /* JADX INFO: renamed from: c */
        public final Alignment m16911c() {
            return BottomEnd;
        }

        /* JADX INFO: renamed from: d */
        public final Alignment m16912d() {
            return BottomStart;
        }

        /* JADX INFO: renamed from: e */
        public final Alignment m16913e() {
            return Center;
        }

        /* JADX INFO: renamed from: f */
        public final Alignment m16914f() {
            return CenterEnd;
        }

        /* JADX INFO: renamed from: g */
        public final Horizontal m16915g() {
            return CenterHorizontally;
        }

        /* JADX INFO: renamed from: h */
        public final Alignment m16916h() {
            return CenterStart;
        }

        /* JADX INFO: renamed from: i */
        public final Vertical m16917i() {
            return CenterVertically;
        }

        /* JADX INFO: renamed from: j */
        public final Horizontal m16918j() {
            return End;
        }

        /* JADX INFO: renamed from: k */
        public final Horizontal m16919k() {
            return Start;
        }

        /* JADX INFO: renamed from: l */
        public final Vertical m16920l() {
            return Top;
        }

        /* JADX INFO: renamed from: m */
        public final Alignment m16921m() {
            return TopCenter;
        }

        /* JADX INFO: renamed from: n */
        public final Alignment m16922n() {
            return TopEnd;
        }

        /* JADX INFO: renamed from: o */
        public final Alignment m16923o() {
            return TopStart;
        }
    }

    @Stable
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/Alignment$Horizontal;", "", "", "size", "space", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "a", "(IILandroidx/compose/ui/unit/LayoutDirection;)I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Horizontal {
        /* JADX INFO: renamed from: a */
        int mo16924a(int size, int space, LayoutDirection layoutDirection);
    }

    @Stable
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/Alignment$Vertical;", "", "", "size", "space", "a", "(II)I", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface Vertical {
        /* JADX INFO: renamed from: a */
        int mo16925a(int size, int space);
    }

    /* JADX INFO: renamed from: a */
    long mo16908a(long size, long space, LayoutDirection layoutDirection);
}
