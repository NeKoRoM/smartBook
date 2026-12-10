package androidx.compose.material3.internal;

import androidx.compose.material3.MenuKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.DpOffset;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.p005ui.unit.IntRectKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.p005ui.window.PopupPositionProvider;
import androidx.compose.runtime.Immutable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u00128\b\u0002\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u0011J2\u0010\u0018\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001eRG\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00107\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00109\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00104R\u0014\u0010;\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u0014\u0010C\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010>R\u0014\u0010E\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010>R\u0014\u0010G\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010>\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006H"}, m150671d2 = {"Landroidx/compose/material3/internal/DropdownMenuPositionProvider;", "Landroidx/compose/ui/window/PopupPositionProvider;", "Landroidx/compose/ui/unit/DpOffset;", "contentOffset", "Landroidx/compose/ui/unit/Density;", "density", "", "verticalMargin", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntRect;", "Lkotlin/ParameterName;", "name", "anchorBounds", "menuBounds", "", "onPositionCalculated", "<init>", "(JLandroidx/compose/ui/unit/Density;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/IntSize;", "windowSize", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/IntOffset;", "a", "(Landroidx/compose/ui/unit/IntRect;JLandroidx/compose/ui/unit/LayoutDirection;J)J", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getContentOffset-RKDOV3M", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "c", "I", "getVerticalMargin", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function2;", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "e", "Landroidx/compose/material3/internal/MenuPosition$Horizontal;", "startToAnchorStart", "f", "endToAnchorEnd", "g", "leftToWindowLeft", "h", "rightToWindowRight", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "i", "Landroidx/compose/material3/internal/MenuPosition$Vertical;", "topToAnchorBottom", "j", "bottomToAnchorTop", CampaignEx.JSON_KEY_AD_K, "centerToAnchorTop", "l", "topToWindowTop", "m", "bottomToWindowBottom", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final /* data */ class DropdownMenuPositionProvider implements PopupPositionProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long contentOffset;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Density density;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int verticalMargin;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final Function2 onPositionCalculated;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final MenuPosition.Horizontal startToAnchorStart;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final MenuPosition.Horizontal endToAnchorEnd;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final MenuPosition.Horizontal leftToWindowLeft;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MenuPosition.Horizontal rightToWindowRight;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MenuPosition.Vertical topToAnchorBottom;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MenuPosition.Vertical bottomToAnchorTop;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MenuPosition.Vertical centerToAnchorTop;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MenuPosition.Vertical topToWindowTop;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MenuPosition.Vertical bottomToWindowBottom;

    private DropdownMenuPositionProvider(long j3, Density density, int i3, Function2 function2) {
        this.contentOffset = j3;
        this.density = density;
        this.verticalMargin = i3;
        this.onPositionCalculated = function2;
        int iMo4391b1 = density.mo4391b1(DpOffset.m23571f(j3));
        MenuPosition menuPosition = MenuPosition.f22461a;
        this.startToAnchorStart = menuPosition.m13841k(iMo4391b1);
        this.endToAnchorEnd = menuPosition.m13838e(iMo4391b1);
        this.leftToWindowLeft = menuPosition.m13839g(0);
        this.rightToWindowRight = menuPosition.m13840i(0);
        int iMo4391b2 = density.mo4391b1(DpOffset.m23572g(j3));
        this.topToAnchorBottom = menuPosition.m13842m(iMo4391b2);
        this.bottomToAnchorTop = menuPosition.m13835a(iMo4391b2);
        this.centerToAnchorTop = menuPosition.m13837d(iMo4391b2);
        this.topToWindowTop = menuPosition.m13843o(i3);
        this.bottomToWindowBottom = menuPosition.m13836c(i3);
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j3, Density density, int i3, Function2 function2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, density, (i4 & 4) != 0 ? density.mo4391b1(MenuKt.m12051j()) : i3, (i4 & 8) != 0 ? new Function2<IntRect, IntRect, Unit>() { // from class: androidx.compose.material3.internal.DropdownMenuPositionProvider.2
            /* JADX INFO: renamed from: b */
            public final void m13790b(IntRect intRect, IntRect intRect2) {
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m13790b((IntRect) obj, (IntRect) obj2);
                return Unit.f175455a;
            }
        } : function2, null);
    }

    public /* synthetic */ DropdownMenuPositionProvider(long j3, Density density, int i3, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j3, density, i3, function2);
    }

    @Override // androidx.compose.p005ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: a */
    public long mo4326a(IntRect anchorBounds, long windowSize, LayoutDirection layoutDirection, long popupContentSize) {
        int iMo13642a;
        int i3 = 0;
        List listQ = CollectionsKt.m151045q(this.startToAnchorStart, this.endToAnchorEnd, IntOffset.m23601h(anchorBounds.m23618e()) < IntSize.m23637g(windowSize) / 2 ? this.leftToWindowLeft : this.rightToWindowRight);
        int size = listQ.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                iMo13642a = 0;
                break;
            }
            iMo13642a = ((MenuPosition.Horizontal) listQ.get(i4)).mo13642a(anchorBounds, windowSize, IntSize.m23637g(popupContentSize), layoutDirection);
            if (i4 == CollectionsKt.m151044p(listQ) || (iMo13642a >= 0 && IntSize.m23637g(popupContentSize) + iMo13642a <= IntSize.m23637g(windowSize))) {
                break;
            }
            i4++;
        }
        List listQ2 = CollectionsKt.m151045q(this.topToAnchorBottom, this.bottomToAnchorTop, this.centerToAnchorTop, IntOffset.m23602i(anchorBounds.m23618e()) < IntSize.m23636f(windowSize) / 2 ? this.topToWindowTop : this.bottomToWindowBottom);
        int size2 = listQ2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            int iMo13643a = ((MenuPosition.Vertical) listQ2.get(i5)).mo13643a(anchorBounds, windowSize, IntSize.m23636f(popupContentSize));
            if (i5 == CollectionsKt.m151044p(listQ2) || (iMo13643a >= this.verticalMargin && IntSize.m23636f(popupContentSize) + iMo13643a <= IntSize.m23636f(windowSize) - this.verticalMargin)) {
                i3 = iMo13643a;
                break;
            }
        }
        long jM23610a = IntOffsetKt.m23610a(iMo13642a, i3);
        this.onPositionCalculated.invoke(anchorBounds, IntRectKt.m23629a(jM23610a, popupContentSize));
        return jM23610a;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropdownMenuPositionProvider)) {
            return false;
        }
        DropdownMenuPositionProvider dropdownMenuPositionProvider = (DropdownMenuPositionProvider) other;
        return DpOffset.m23570e(this.contentOffset, dropdownMenuPositionProvider.contentOffset) && Intrinsics.m151739e(this.density, dropdownMenuPositionProvider.density) && this.verticalMargin == dropdownMenuPositionProvider.verticalMargin && Intrinsics.m151739e(this.onPositionCalculated, dropdownMenuPositionProvider.onPositionCalculated);
    }

    public int hashCode() {
        return (((((DpOffset.m23573h(this.contentOffset) * 31) + this.density.hashCode()) * 31) + this.verticalMargin) * 31) + this.onPositionCalculated.hashCode();
    }

    public String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ((Object) DpOffset.m23574i(this.contentOffset)) + ", density=" + this.density + ", verticalMargin=" + this.verticalMargin + ", onPositionCalculated=" + this.onPositionCalculated + ')';
    }
}
