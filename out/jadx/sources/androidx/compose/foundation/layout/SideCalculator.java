package androidx.compose.foundation.layout;

import android.graphics.Insets;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.p005ui.unit.VelocityKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bc\u0018\u0000 \f2\u00020\u0001:\u0001\u001aJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H&ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H&ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/foundation/layout/SideCalculator;", "", "Landroid/graphics/Insets;", "insets", "", "f", "(Landroid/graphics/Insets;)I", "", "x", "y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FF)F", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "oldInsets", "newValue", "e", "(Landroid/graphics/Insets;I)Landroid/graphics/Insets;", "Landroidx/compose/ui/geometry/Offset;", "available", "c", "(J)J", "Landroidx/compose/ui/unit/Velocity;", "remaining", "g", "(JF)J", "Companion", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
interface SideCalculator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f7725a;

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005*\u0004\u000b\u000f\u0013\u0017\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/foundation/layout/SideCalculator$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "side", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Landroidx/compose/foundation/layout/SideCalculator;", "a", "(ILandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/foundation/layout/SideCalculator;", "androidx/compose/foundation/layout/SideCalculator$Companion$LeftSideCalculator$1", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/layout/SideCalculator$Companion$LeftSideCalculator$1;", "LeftSideCalculator", "androidx/compose/foundation/layout/SideCalculator$Companion$TopSideCalculator$1", "c", "Landroidx/compose/foundation/layout/SideCalculator$Companion$TopSideCalculator$1;", "TopSideCalculator", "androidx/compose/foundation/layout/SideCalculator$Companion$RightSideCalculator$1", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/layout/SideCalculator$Companion$RightSideCalculator$1;", "RightSideCalculator", "androidx/compose/foundation/layout/SideCalculator$Companion$BottomSideCalculator$1", "e", "Landroidx/compose/foundation/layout/SideCalculator$Companion$BottomSideCalculator$1;", "BottomSideCalculator", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f7725a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final SideCalculator$Companion$LeftSideCalculator$1 LeftSideCalculator = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$LeftSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float mo5438a(float f3, float f4) {
                return AbstractC0725f.m5685b(this, f3, f4);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: b */
            public /* synthetic */ float mo5439b(float f3, float f4) {
                return AbstractC0725f.m5684a(this, f3, f4);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: c */
            public long mo5440c(long available) {
                return androidx.compose.p005ui.geometry.OffsetKt.m17475a(Offset.m17462m(available), 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: d */
            public float mo5441d(float x2, float y2) {
                return x2;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: e */
            public Insets mo5442e(Insets oldInsets, int newValue) {
                return Insets.of(newValue, oldInsets.top, oldInsets.right, oldInsets.bottom);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: f */
            public int mo5443f(Insets insets) {
                return insets.left;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: g */
            public long mo5444g(long available, float remaining) {
                return VelocityKt.m23700a(Velocity.m23691h(available) - remaining, 0.0f);
            }
        };

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private static final SideCalculator$Companion$TopSideCalculator$1 TopSideCalculator = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$TopSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float mo5438a(float f3, float f4) {
                return AbstractC0725f.m5685b(this, f3, f4);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: b */
            public /* synthetic */ float mo5439b(float f3, float f4) {
                return AbstractC0725f.m5684a(this, f3, f4);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: c */
            public long mo5440c(long available) {
                return androidx.compose.p005ui.geometry.OffsetKt.m17475a(0.0f, Offset.m17463n(available));
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: d */
            public float mo5441d(float x2, float y2) {
                return y2;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: e */
            public Insets mo5442e(Insets oldInsets, int newValue) {
                return Insets.of(oldInsets.left, newValue, oldInsets.right, oldInsets.bottom);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: f */
            public int mo5443f(Insets insets) {
                return insets.top;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: g */
            public long mo5444g(long available, float remaining) {
                return VelocityKt.m23700a(0.0f, Velocity.m23692i(available) - remaining);
            }
        };

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private static final SideCalculator$Companion$RightSideCalculator$1 RightSideCalculator = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$RightSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float mo5438a(float f3, float f4) {
                return AbstractC0725f.m5685b(this, f3, f4);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: b */
            public /* synthetic */ float mo5439b(float f3, float f4) {
                return AbstractC0725f.m5684a(this, f3, f4);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: c */
            public long mo5440c(long available) {
                return androidx.compose.p005ui.geometry.OffsetKt.m17475a(Offset.m17462m(available), 0.0f);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: d */
            public float mo5441d(float x2, float y2) {
                return -x2;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: e */
            public Insets mo5442e(Insets oldInsets, int newValue) {
                return Insets.of(oldInsets.left, oldInsets.top, newValue, oldInsets.bottom);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: f */
            public int mo5443f(Insets insets) {
                return insets.right;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: g */
            public long mo5444g(long available, float remaining) {
                return VelocityKt.m23700a(Velocity.m23691h(available) + remaining, 0.0f);
            }
        };

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private static final SideCalculator$Companion$BottomSideCalculator$1 BottomSideCalculator = new SideCalculator() { // from class: androidx.compose.foundation.layout.SideCalculator$Companion$BottomSideCalculator$1
            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: a */
            public /* synthetic */ float mo5438a(float f3, float f4) {
                return AbstractC0725f.m5685b(this, f3, f4);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: b */
            public /* synthetic */ float mo5439b(float f3, float f4) {
                return AbstractC0725f.m5684a(this, f3, f4);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: c */
            public long mo5440c(long available) {
                return androidx.compose.p005ui.geometry.OffsetKt.m17475a(0.0f, Offset.m17463n(available));
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: d */
            public float mo5441d(float x2, float y2) {
                return -y2;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: e */
            public Insets mo5442e(Insets oldInsets, int newValue) {
                return Insets.of(oldInsets.left, oldInsets.top, oldInsets.right, newValue);
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: f */
            public int mo5443f(Insets insets) {
                return insets.bottom;
            }

            @Override // androidx.compose.foundation.layout.SideCalculator
            /* JADX INFO: renamed from: g */
            public long mo5444g(long available, float remaining) {
                return VelocityKt.m23700a(0.0f, Velocity.m23692i(available) + remaining);
            }
        };

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final SideCalculator m5445a(int side, LayoutDirection layoutDirection) {
            WindowInsetsSides.Companion companion = WindowInsetsSides.INSTANCE;
            if (WindowInsetsSides.m5629o(side, companion.m5644h())) {
                return LeftSideCalculator;
            }
            if (WindowInsetsSides.m5629o(side, companion.m5647k())) {
                return TopSideCalculator;
            }
            if (WindowInsetsSides.m5629o(side, companion.m5645i())) {
                return RightSideCalculator;
            }
            if (WindowInsetsSides.m5629o(side, companion.m5641e())) {
                return BottomSideCalculator;
            }
            if (WindowInsetsSides.m5629o(side, companion.m5646j())) {
                return layoutDirection == LayoutDirection.Ltr ? LeftSideCalculator : RightSideCalculator;
            }
            if (WindowInsetsSides.m5629o(side, companion.m5642f())) {
                return layoutDirection == LayoutDirection.Ltr ? RightSideCalculator : LeftSideCalculator;
            }
            throw new IllegalStateException("Only Left, Top, Right, Bottom, Start and End are allowed");
        }
    }

    /* JADX INFO: renamed from: a */
    float mo5438a(float x2, float y2);

    /* JADX INFO: renamed from: b */
    float mo5439b(float x2, float y2);

    /* JADX INFO: renamed from: c */
    long mo5440c(long available);

    /* JADX INFO: renamed from: d */
    float mo5441d(float x2, float y2);

    /* JADX INFO: renamed from: e */
    Insets mo5442e(Insets oldInsets, int newValue);

    /* JADX INFO: renamed from: f */
    int mo5443f(Insets insets);

    /* JADX INFO: renamed from: g */
    long mo5444g(long available, float remaining);
}
