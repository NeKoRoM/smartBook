package androidx.compose.p005ui.input.pointer;

import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Stable
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerIcon;", "", "a", "Companion", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface PointerIcon {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f27833a;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\u0012"}, m150671d2 = {"Landroidx/compose/ui/input/pointer/PointerIcon$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/input/pointer/PointerIcon;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/input/pointer/PointerIcon;", "a", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "Default", "c", "getCrosshair", "Crosshair", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getText", "Text", "e", "Hand", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f27833a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final PointerIcon Default = PointerIcon_androidKt.m19385c();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final PointerIcon Crosshair = PointerIcon_androidKt.m19384b();

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final PointerIcon Text = PointerIcon_androidKt.m19387e();

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final PointerIcon Hand = PointerIcon_androidKt.m19386d();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final PointerIcon m19378a() {
            return Default;
        }

        /* JADX INFO: renamed from: b */
        public final PointerIcon m19379b() {
            return Hand;
        }
    }
}
