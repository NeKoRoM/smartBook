package androidx.compose.material3;

import androidx.compose.material3.internal.MenuPosition;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.p005ui.unit.IntRectKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.window.PopupPositionProvider;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Stable
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u00128\b\u0002\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!RG\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00070\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00103\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.R\u0014\u00105\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010;\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010=\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00108R\u0014\u0010?\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006@"}, m150671d2 = {"Landroidx/compose/material3/ExposedDropdownMenuPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "Landroidx/compose/ui/unit/Density;", "density", "", "topWindowInsets", "Landroidx/compose/runtime/State;", "", "keyboardSignalState", "verticalMargin", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntRect;", "Lkotlin/ParameterName;", "name", "anchorBounds", "menuBounds", "onPositionCalculated", "<init>", "(Landroidx/compose/ui/unit/Density;ILandroidx/compose/runtime/State;ILkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/unit/IntSize;", "windowSize", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/IntOffset;", "a", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getTopWindowInsets", "()I", "c", "Landroidx/compose/runtime/State;", "getKeyboardSignalState", "()Landroidx/compose/runtime/State;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getVerticalMargin", "e", "Lkotlin/jvm/functions/Function2;", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "f", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "startToAnchorStart", "g", "endToAnchorEnd", "h", "leftToWindowLeft", "i", "rightToWindowRight", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "j", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "topToAnchorBottom", CampaignEx.JSON_KEY_AD_K, "bottomToAnchorTop", "l", "topToWindowTop", "m", "bottomToWindowBottom", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ExposedDropdownMenuPositionProvider implements PopupPositionProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Density density;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int topWindowInsets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final State keyboardSignalState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int verticalMargin;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function2 onPositionCalculated;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MenuPosition.Horizontal startToAnchorStart;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MenuPosition.Horizontal endToAnchorEnd;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MenuPosition.Horizontal leftToWindowLeft;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MenuPosition.Horizontal rightToWindowRight;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MenuPosition.Vertical topToAnchorBottom;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MenuPosition.Vertical bottomToAnchorTop;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MenuPosition.Vertical topToWindowTop;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MenuPosition.Vertical bottomToWindowBottom;

    public ExposedDropdownMenuPositionProvider(Density density, int i3, State state, int i4, Function2 function2) {
        this.density = density;
        this.topWindowInsets = i3;
        this.keyboardSignalState = state;
        this.verticalMargin = i4;
        this.onPositionCalculated = function2;
        MenuPosition menuPosition = MenuPosition.f22461a;
        this.startToAnchorStart = MenuPosition.m13833l(menuPosition, 0, 1, null);
        this.endToAnchorEnd = MenuPosition.m13830f(menuPosition, 0, 1, null);
        this.leftToWindowLeft = MenuPosition.m13831h(menuPosition, 0, 1, null);
        this.rightToWindowRight = MenuPosition.m13832j(menuPosition, 0, 1, null);
        this.topToAnchorBottom = MenuPosition.m13834n(menuPosition, 0, 1, null);
        this.bottomToAnchorTop = MenuPosition.m13829b(menuPosition, 0, 1, null);
        this.topToWindowTop = menuPosition.m13843o(i4);
        this.bottomToWindowBottom = menuPosition.m13836c(i4);
    }

    public /* synthetic */ ExposedDropdownMenuPositionProvider(Density density, int i3, State state, int i4, Function2 function2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(density, i3, (i5 & 4) != 0 ? null : state, (i5 & 8) != 0 ? density.mo4391b1(MenuKt.m12051j()) : i4, (i5 & 16) != 0 ? new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuPositionProvider.2
            /* JADX INFO: renamed from: b */
            public final void m11707b(IntRect intRect, IntRect intRect2) {
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m11707b((IntRect) obj, (IntRect) obj2);
                return Unit.f175455a;
            }
        } : function2);
    }

    @Override // androidx.compose.p005ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: a */
    public long mo4326a(IntRect anchorBounds, long windowSize, LayoutDirection layoutDirection, long popupContentSize) {
        int iMo13642a;
        int i3;
        State state = this.keyboardSignalState;
        if (state != null) {
            state.getValue();
        }
        long jM23642a = IntSizeKt.m23642a(IntSize.m23637g(windowSize), IntSize.m23636f(windowSize) + this.topWindowInsets);
        List listQ = CollectionsKt.m151045q(this.startToAnchorStart, this.endToAnchorEnd, IntOffset.m23601h(anchorBounds.m23618e()) < IntSize.m23637g(jM23642a) / 2 ? this.leftToWindowLeft : this.rightToWindowRight);
        int size = listQ.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                iMo13642a = 0;
                break;
            }
            int i5 = i4;
            iMo13642a = ((MenuPosition.Horizontal) listQ.get(i4)).mo13642a(anchorBounds, jM23642a, IntSize.m23637g(popupContentSize), layoutDirection);
            if (i5 == CollectionsKt.m151044p(listQ) || (iMo13642a >= 0 && IntSize.m23637g(popupContentSize) + iMo13642a <= IntSize.m23637g(jM23642a))) {
                break;
            }
            i4 = i5 + 1;
        }
        List listQ2 = CollectionsKt.m151045q(this.topToAnchorBottom, this.bottomToAnchorTop, IntOffset.m23602i(anchorBounds.m23618e()) < IntSize.m23636f(jM23642a) / 2 ? this.topToWindowTop : this.bottomToWindowBottom);
        int size2 = listQ2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            int iMo13643a = ((MenuPosition.Vertical) listQ2.get(i6)).mo13643a(anchorBounds, jM23642a, IntSize.m23636f(popupContentSize));
            if (i6 == CollectionsKt.m151044p(listQ2) || (iMo13643a >= 0 && IntSize.m23636f(popupContentSize) + iMo13643a <= IntSize.m23636f(jM23642a))) {
                i3 = iMo13643a;
                long jM23610a = IntOffsetKt.m23610a(iMo13642a, i3);
                this.onPositionCalculated.invoke(anchorBounds, IntRectKt.m23629a(jM23610a, popupContentSize));
                return jM23610a;
            }
        }
        i3 = 0;
        long jM23610a2 = IntOffsetKt.m23610a(iMo13642a, i3);
        this.onPositionCalculated.invoke(anchorBounds, IntRectKt.m23629a(jM23610a2, popupContentSize));
        return jM23610a2;
    }
}
