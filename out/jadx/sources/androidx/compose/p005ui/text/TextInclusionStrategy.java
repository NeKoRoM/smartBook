package androidx.compose.p005ui.text;

import androidx.compose.p005ui.geometry.Rect;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\bJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/text/TextInclusionStrategy;", "", "Landroidx/compose/ui/geometry/Rect;", "textBounds", "rect", "", "a", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/geometry/Rect;)Z", "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface TextInclusionStrategy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f29862a;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/ui/text/TextInclusionStrategy$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/TextInclusionStrategy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/TextInclusionStrategy;", "g", "()Landroidx/compose/ui/text/TextInclusionStrategy;", "AnyOverlap", "c", "getContainsAll", "ContainsAll", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "h", "ContainsCenter", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f29862a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final TextInclusionStrategy AnyOverlap = new TextInclusionStrategy() { // from class: androidx.compose.ui.text.b
            @Override // androidx.compose.p005ui.text.TextInclusionStrategy
            /* JADX INFO: renamed from: a */
            public final boolean mo22323a(Rect rect, Rect rect2) {
                return TextInclusionStrategy.Companion.m22327d(rect, rect2);
            }
        };

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final TextInclusionStrategy ContainsAll = new TextInclusionStrategy() { // from class: androidx.compose.ui.text.c
            @Override // androidx.compose.p005ui.text.TextInclusionStrategy
            /* JADX INFO: renamed from: a */
            public final boolean mo22323a(Rect rect, Rect rect2) {
                return TextInclusionStrategy.Companion.m22328e(rect, rect2);
            }
        };

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final TextInclusionStrategy ContainsCenter = new TextInclusionStrategy() { // from class: androidx.compose.ui.text.d
            @Override // androidx.compose.p005ui.text.TextInclusionStrategy
            /* JADX INFO: renamed from: a */
            public final boolean mo22323a(Rect rect, Rect rect2) {
                return TextInclusionStrategy.Companion.m22329f(rect, rect2);
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final boolean m22327d(Rect rect, Rect rect2) {
            return rect.m17507z(rect2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final boolean m22328e(Rect rect, Rect rect2) {
            return !rect2.m17506y() && rect.m17496o() >= rect2.m17496o() && rect.m17497p() <= rect2.m17497p() && rect.m17499r() >= rect2.m17499r() && rect.m17490i() <= rect2.m17490i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final boolean m22329f(Rect rect, Rect rect2) {
            return rect2.m17488f(rect.m17494m());
        }

        /* JADX INFO: renamed from: g */
        public final TextInclusionStrategy m22330g() {
            return AnyOverlap;
        }

        /* JADX INFO: renamed from: h */
        public final TextInclusionStrategy m22331h() {
            return ContainsCenter;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo22323a(Rect textBounds, Rect rect);
}
