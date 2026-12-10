package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a>\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001e\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0015\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0017\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u001a\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a&\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a:\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "start", "top", TtmlNode.END, "bottom", "l", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "horizontal", "vertical", "j", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "all", "i", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/layout/PaddingValues;", "paddingValues", "h", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "g", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/unit/LayoutDirection;)F", "f", "a", "(F)Landroidx/compose/foundation/layout/PaddingValues;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FF)Landroidx/compose/foundation/layout/PaddingValues;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PaddingKt {
    /* JADX INFO: renamed from: a */
    public static final PaddingValues m5383a(float f3) {
        return new PaddingValues(f3, f3, f3, f3, null);
    }

    /* JADX INFO: renamed from: b */
    public static final PaddingValues m5384b(float f3, float f4) {
        return new PaddingValues(f3, f4, f3, f4, null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ PaddingValues m5385c(float f3, float f4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.m23553h(0);
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.m23553h(0);
        }
        return m5384b(f3, f4);
    }

    /* JADX INFO: renamed from: d */
    public static final PaddingValues m5386d(float f3, float f4, float f5, float f6) {
        return new PaddingValues(f3, f4, f5, f6, null);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ PaddingValues m5387e(float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.m23553h(0);
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.m23553h(0);
        }
        if ((i3 & 4) != 0) {
            f5 = C1840Dp.m23553h(0);
        }
        if ((i3 & 8) != 0) {
            f6 = C1840Dp.m23553h(0);
        }
        return m5386d(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: f */
    public static final float m5388f(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo5309c(layoutDirection) : paddingValues.mo5308b(layoutDirection);
    }

    /* JADX INFO: renamed from: g */
    public static final float m5389g(PaddingValues paddingValues, LayoutDirection layoutDirection) {
        return layoutDirection == LayoutDirection.Ltr ? paddingValues.mo5308b(layoutDirection) : paddingValues.mo5309c(layoutDirection);
    }

    /* JADX INFO: renamed from: h */
    public static final Modifier m5390h(Modifier modifier, final PaddingValues paddingValues) {
        return modifier.mo2732j0(new PaddingValuesElement(paddingValues, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$4
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5400b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("padding");
                inspectorInfo.getProperties().m21411c("paddingValues", paddingValues);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5400b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: i */
    public static final Modifier m5391i(Modifier modifier, final float f3) {
        return modifier.mo2732j0(new PaddingElement(f3, f3, f3, f3, true, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5399b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("padding");
                inspectorInfo.m21306c(C1840Dp.m23551d(f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5399b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        }, null));
    }

    /* JADX INFO: renamed from: j */
    public static final Modifier m5392j(Modifier modifier, final float f3, final float f4) {
        return modifier.mo2732j0(new PaddingElement(f3, f4, f3, f4, true, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5398b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("padding");
                inspectorInfo.getProperties().m21411c("horizontal", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c("vertical", C1840Dp.m23551d(f4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5398b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        }, null));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Modifier m5393k(Modifier modifier, float f3, float f4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.m23553h(0);
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.m23553h(0);
        }
        return m5392j(modifier, f3, f4);
    }

    /* JADX INFO: renamed from: l */
    public static final Modifier m5394l(Modifier modifier, final float f3, final float f4, final float f5, final float f6) {
        return modifier.mo2732j0(new PaddingElement(f3, f4, f5, f6, true, new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.PaddingKt$padding$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5397b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("padding");
                inspectorInfo.getProperties().m21411c("start", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c("top", C1840Dp.m23551d(f4));
                inspectorInfo.getProperties().m21411c(TtmlNode.END, C1840Dp.m23551d(f5));
                inspectorInfo.getProperties().m21411c("bottom", C1840Dp.m23551d(f6));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5397b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        }, null));
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Modifier m5395m(Modifier modifier, float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.m23553h(0);
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.m23553h(0);
        }
        if ((i3 & 4) != 0) {
            f5 = C1840Dp.m23553h(0);
        }
        if ((i3 & 8) != 0) {
            f6 = C1840Dp.m23553h(0);
        }
        return m5394l(modifier, f3, f4, f5, f6);
    }
}
