package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.DpSize;
import com.applovin.sdk.AppLovinMediationProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001e\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001e\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001e\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a&\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a*\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\n\u001a*\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\n\u001a>\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001e\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0004\u001a\u001e\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0004\u001a\u001e\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0004\u001a&\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\n\u001a*\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\n\u001a>\u0010\u001d\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0017\u001a\u001d\u0010 \u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010\u0004\u001a\u001d\u0010!\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\u0004\u001a\u001d\u0010\"\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\"\u0010\u0004\u001a'\u0010'\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010$\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b'\u0010(\u001a'\u0010*\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010$\u001a\u00020)2\b\b\u0002\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b*\u0010+\u001a'\u0010-\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010$\u001a\u00020,2\b\b\u0002\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b-\u0010.\u001a*\u0010/\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b/\u0010\n\"\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00101\"\u0014\u00104\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101\"\u0014\u00105\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00101\"\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108\"\u0014\u0010:\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00108\"\u0014\u0010<\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00108\"\u0014\u0010=\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00108\"\u0014\u0010?\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00108\"\u0014\u0010@\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00108\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "width", "y", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "height", "i", "size", "t", "v", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/DpSize;", "u", "(Landroidx/compose/ui/Modifier;J)Landroidx/compose/ui/Modifier;", "min", AppLovinMediationProvider.MAX, "z", "j", "minWidth", "minHeight", "maxWidth", "maxHeight", "w", "(Landroidx/compose/ui/Modifier;FFFF)Landroidx/compose/ui/Modifier;", "s", "l", "o", TtmlNode.TAG_P, "m", CampaignEx.JSON_KEY_AD_Q, "", "fraction", "g", "c", "e", "Landroidx/compose/ui/Alignment$Horizontal;", "align", "", "unbounded", "F", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment$Horizontal;Z)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Alignment$Vertical;", "B", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment$Vertical;Z)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Alignment;", "D", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/Modifier;", "a", "Landroidx/compose/foundation/layout/FillElement;", "Landroidx/compose/foundation/layout/FillElement;", "FillWholeMaxWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "FillWholeMaxHeight", "FillWholeMaxSize", "Landroidx/compose/foundation/layout/WrapContentElement;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/layout/WrapContentElement;", "WrapContentWidthCenter", "WrapContentWidthStart", "f", "WrapContentHeightCenter", "WrapContentHeightTop", "h", "WrapContentSizeCenter", "WrapContentSizeTopStart", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SizeKt {

    /* JADX INFO: renamed from: a */
    private static final FillElement f7736a;

    /* JADX INFO: renamed from: b */
    private static final FillElement f7737b;

    /* JADX INFO: renamed from: c */
    private static final FillElement f7738c;

    /* JADX INFO: renamed from: d */
    private static final WrapContentElement f7739d;

    /* JADX INFO: renamed from: e */
    private static final WrapContentElement f7740e;

    /* JADX INFO: renamed from: f */
    private static final WrapContentElement f7741f;

    /* JADX INFO: renamed from: g */
    private static final WrapContentElement f7742g;

    /* JADX INFO: renamed from: h */
    private static final WrapContentElement f7743h;

    /* JADX INFO: renamed from: i */
    private static final WrapContentElement f7744i;

    static {
        FillElement.Companion companion = FillElement.INSTANCE;
        f7736a = companion.m5165c(1.0f);
        f7737b = companion.m5163a(1.0f);
        f7738c = companion.m5164b(1.0f);
        WrapContentElement.Companion companion2 = WrapContentElement.INSTANCE;
        Alignment.Companion companion3 = Alignment.INSTANCE;
        f7739d = companion2.m5670c(companion3.m16915g(), false);
        f7740e = companion2.m5670c(companion3.m16919k(), false);
        f7741f = companion2.m5668a(companion3.m16917i(), false);
        f7742g = companion2.m5668a(companion3.m16920l(), false);
        f7743h = companion2.m5669b(companion3.m16913e(), false);
        f7744i = companion2.m5669b(companion3.m16923o(), false);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ Modifier m5448A(Modifier modifier, float f3, float f4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.INSTANCE.m23562c();
        }
        return m5480z(modifier, f3, f4);
    }

    /* JADX INFO: renamed from: B */
    public static final Modifier m5449B(Modifier modifier, Alignment.Vertical vertical, boolean z2) {
        WrapContentElement wrapContentElementM5668a;
        Alignment.Companion companion = Alignment.INSTANCE;
        if (!Intrinsics.m151739e(vertical, companion.m16917i()) || z2) {
            wrapContentElementM5668a = (!Intrinsics.m151739e(vertical, companion.m16920l()) || z2) ? WrapContentElement.INSTANCE.m5668a(vertical, z2) : f7742g;
        } else {
            wrapContentElementM5668a = f7741f;
        }
        return modifier.mo2732j0(wrapContentElementM5668a);
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ Modifier m5450C(Modifier modifier, Alignment.Vertical vertical, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            vertical = Alignment.INSTANCE.m16917i();
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m5449B(modifier, vertical, z2);
    }

    /* JADX INFO: renamed from: D */
    public static final Modifier m5451D(Modifier modifier, Alignment alignment, boolean z2) {
        WrapContentElement wrapContentElementM5669b;
        Alignment.Companion companion = Alignment.INSTANCE;
        if (!Intrinsics.m151739e(alignment, companion.m16913e()) || z2) {
            wrapContentElementM5669b = (!Intrinsics.m151739e(alignment, companion.m16923o()) || z2) ? WrapContentElement.INSTANCE.m5669b(alignment, z2) : f7744i;
        } else {
            wrapContentElementM5669b = f7743h;
        }
        return modifier.mo2732j0(wrapContentElementM5669b);
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ Modifier m5452E(Modifier modifier, Alignment alignment, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            alignment = Alignment.INSTANCE.m16913e();
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m5451D(modifier, alignment, z2);
    }

    /* JADX INFO: renamed from: F */
    public static final Modifier m5453F(Modifier modifier, Alignment.Horizontal horizontal, boolean z2) {
        WrapContentElement wrapContentElementM5670c;
        Alignment.Companion companion = Alignment.INSTANCE;
        if (!Intrinsics.m151739e(horizontal, companion.m16915g()) || z2) {
            wrapContentElementM5670c = (!Intrinsics.m151739e(horizontal, companion.m16919k()) || z2) ? WrapContentElement.INSTANCE.m5670c(horizontal, z2) : f7740e;
        } else {
            wrapContentElementM5670c = f7739d;
        }
        return modifier.mo2732j0(wrapContentElementM5670c);
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ Modifier m5454G(Modifier modifier, Alignment.Horizontal horizontal, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            horizontal = Alignment.INSTANCE.m16915g();
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m5453F(modifier, horizontal, z2);
    }

    /* JADX INFO: renamed from: a */
    public static final Modifier m5455a(Modifier modifier, float f3, float f4) {
        return modifier.mo2732j0(new UnspecifiedConstraintsElement(f3, f4, null));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Modifier m5456b(Modifier modifier, float f3, float f4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.INSTANCE.m23562c();
        }
        return m5455a(modifier, f3, f4);
    }

    /* JADX INFO: renamed from: c */
    public static final Modifier m5457c(Modifier modifier, float f3) {
        return modifier.mo2732j0(f3 == 1.0f ? f7737b : FillElement.INSTANCE.m5163a(f3));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Modifier m5458d(Modifier modifier, float f3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = 1.0f;
        }
        return m5457c(modifier, f3);
    }

    /* JADX INFO: renamed from: e */
    public static final Modifier m5459e(Modifier modifier, float f3) {
        return modifier.mo2732j0(f3 == 1.0f ? f7738c : FillElement.INSTANCE.m5164b(f3));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Modifier m5460f(Modifier modifier, float f3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = 1.0f;
        }
        return m5459e(modifier, f3);
    }

    /* JADX INFO: renamed from: g */
    public static final Modifier m5461g(Modifier modifier, float f3) {
        return modifier.mo2732j0(f3 == 1.0f ? f7736a : FillElement.INSTANCE.m5165c(f3));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Modifier m5462h(Modifier modifier, float f3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = 1.0f;
        }
        return m5461g(modifier, f3);
    }

    /* JADX INFO: renamed from: i */
    public static final Modifier m5463i(Modifier modifier, final float f3) {
        return modifier.mo2732j0(new SizeElement(0.0f, f3, 0.0f, f3, true, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$height-3ABfNKs$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5481b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("height");
                inspectorInfo.m21306c(C1840Dp.m23551d(f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5481b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), 5, null));
    }

    /* JADX INFO: renamed from: j */
    public static final Modifier m5464j(Modifier modifier, final float f3, final float f4) {
        return modifier.mo2732j0(new SizeElement(0.0f, f3, 0.0f, f4, true, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$heightIn-VpY3zN4$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5482b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("heightIn");
                inspectorInfo.getProperties().m21411c("min", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c(AppLovinMediationProvider.MAX, C1840Dp.m23551d(f4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5482b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), 5, null));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Modifier m5465k(Modifier modifier, float f3, float f4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.INSTANCE.m23562c();
        }
        return m5464j(modifier, f3, f4);
    }

    /* JADX INFO: renamed from: l */
    public static final Modifier m5466l(Modifier modifier, final float f3) {
        return modifier.mo2732j0(new SizeElement(0.0f, f3, 0.0f, f3, false, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredHeight-3ABfNKs$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5483b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("requiredHeight");
                inspectorInfo.m21306c(C1840Dp.m23551d(f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5483b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), 5, null));
    }

    /* JADX INFO: renamed from: m */
    public static final Modifier m5467m(Modifier modifier, final float f3, final float f4) {
        return modifier.mo2732j0(new SizeElement(0.0f, f3, 0.0f, f4, false, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredHeightIn-VpY3zN4$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5484b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("requiredHeightIn");
                inspectorInfo.getProperties().m21411c("min", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c(AppLovinMediationProvider.MAX, C1840Dp.m23551d(f4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5484b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), 5, null));
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Modifier m5468n(Modifier modifier, float f3, float f4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.INSTANCE.m23562c();
        }
        return m5467m(modifier, f3, f4);
    }

    /* JADX INFO: renamed from: o */
    public static final Modifier m5469o(Modifier modifier, final float f3) {
        return modifier.mo2732j0(new SizeElement(f3, f3, f3, f3, false, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredSize-3ABfNKs$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5485b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("requiredSize");
                inspectorInfo.m21306c(C1840Dp.m23551d(f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5485b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), null));
    }

    /* JADX INFO: renamed from: p */
    public static final Modifier m5470p(Modifier modifier, final float f3, final float f4) {
        return modifier.mo2732j0(new SizeElement(f3, f4, f3, f4, false, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredSize-VpY3zN4$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5486b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("requiredSize");
                inspectorInfo.getProperties().m21411c("width", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c("height", C1840Dp.m23551d(f4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5486b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), null));
    }

    /* JADX INFO: renamed from: q */
    public static final Modifier m5471q(Modifier modifier, final float f3, final float f4, final float f5, final float f6) {
        return modifier.mo2732j0(new SizeElement(f3, f4, f5, f6, false, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredSizeIn-qDBjuR0$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5487b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("requiredSizeIn");
                inspectorInfo.getProperties().m21411c("minWidth", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c("minHeight", C1840Dp.m23551d(f4));
                inspectorInfo.getProperties().m21411c("maxWidth", C1840Dp.m23551d(f5));
                inspectorInfo.getProperties().m21411c("maxHeight", C1840Dp.m23551d(f6));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5487b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), null));
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ Modifier m5472r(Modifier modifier, float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 4) != 0) {
            f5 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 8) != 0) {
            f6 = C1840Dp.INSTANCE.m23562c();
        }
        return m5471q(modifier, f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: s */
    public static final Modifier m5473s(Modifier modifier, final float f3) {
        return modifier.mo2732j0(new SizeElement(f3, 0.0f, f3, 0.0f, false, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$requiredWidth-3ABfNKs$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5488b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("requiredWidth");
                inspectorInfo.m21306c(C1840Dp.m23551d(f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5488b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), 10, null));
    }

    /* JADX INFO: renamed from: t */
    public static final Modifier m5474t(Modifier modifier, final float f3) {
        return modifier.mo2732j0(new SizeElement(f3, f3, f3, f3, true, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$size-3ABfNKs$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5490b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("size");
                inspectorInfo.m21306c(C1840Dp.m23551d(f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5490b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), null));
    }

    /* JADX INFO: renamed from: u */
    public static final Modifier m5475u(Modifier modifier, long j3) {
        return m5476v(modifier, DpSize.m23586j(j3), DpSize.m23585i(j3));
    }

    /* JADX INFO: renamed from: v */
    public static final Modifier m5476v(Modifier modifier, final float f3, final float f4) {
        return modifier.mo2732j0(new SizeElement(f3, f4, f3, f4, true, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$size-VpY3zN4$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5491b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("size");
                inspectorInfo.getProperties().m21411c("width", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c("height", C1840Dp.m23551d(f4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5491b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), null));
    }

    /* JADX INFO: renamed from: w */
    public static final Modifier m5477w(Modifier modifier, final float f3, final float f4, final float f5, final float f6) {
        return modifier.mo2732j0(new SizeElement(f3, f4, f5, f6, true, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$sizeIn-qDBjuR0$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5492b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("sizeIn");
                inspectorInfo.getProperties().m21411c("minWidth", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c("minHeight", C1840Dp.m23551d(f4));
                inspectorInfo.getProperties().m21411c("maxWidth", C1840Dp.m23551d(f5));
                inspectorInfo.getProperties().m21411c("maxHeight", C1840Dp.m23551d(f6));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5492b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), null));
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ Modifier m5478x(Modifier modifier, float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 4) != 0) {
            f5 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 8) != 0) {
            f6 = C1840Dp.INSTANCE.m23562c();
        }
        return m5477w(modifier, f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: y */
    public static final Modifier m5479y(Modifier modifier, final float f3) {
        return modifier.mo2732j0(new SizeElement(f3, 0.0f, f3, 0.0f, true, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$width-3ABfNKs$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5493b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("width");
                inspectorInfo.m21306c(C1840Dp.m23551d(f3));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5493b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), 10, null));
    }

    /* JADX INFO: renamed from: z */
    public static final Modifier m5480z(Modifier modifier, final float f3, final float f4) {
        return modifier.mo2732j0(new SizeElement(f3, 0.0f, f4, 0.0f, true, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$widthIn-VpY3zN4$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m5494b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("widthIn");
                inspectorInfo.getProperties().m21411c("min", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c(AppLovinMediationProvider.MAX, C1840Dp.m23551d(f4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m5494b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), 10, null));
    }
}
