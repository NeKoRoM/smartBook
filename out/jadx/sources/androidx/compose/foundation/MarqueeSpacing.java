package androidx.compose.foundation;

import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.Stable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Stable
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bç\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\bJ#\u0010\u0006\u001a\u00020\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/MarqueeSpacing;", "", "Landroidx/compose/ui/unit/Density;", "", "contentWidth", "containerWidth", "a", "(Landroidx/compose/ui/unit/Density;II)I", "Companion", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface MarqueeSpacing {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f5941a;

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/foundation/MarqueeSpacing$Companion;", "", "<init>", "()V", "", "fraction", "Landroidx/compose/foundation/MarqueeSpacing;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)Landroidx/compose/foundation/MarqueeSpacing;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f5941a = new Companion();

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final int m4169c(float f3, Density density, int i3, int i4) {
            return MathKt.m151831d(f3 * i4);
        }

        /* JADX INFO: renamed from: b */
        public final MarqueeSpacing m4170b(final float fraction) {
            return new MarqueeSpacing() { // from class: androidx.compose.foundation.j
                @Override // androidx.compose.foundation.MarqueeSpacing
                /* JADX INFO: renamed from: a */
                public final int mo4167a(Density density, int i3, int i4) {
                    return MarqueeSpacing.Companion.m4169c(fraction, density, i3, i4);
                }
            };
        }
    }

    /* JADX INFO: renamed from: a */
    int mo4167a(Density density, int i3, int i4);
}
