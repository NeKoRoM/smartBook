package androidx.compose.material3.tokens;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0017\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u001c\u001a\u00020\u00188\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\n\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\r\u0010 R\u001d\u0010#\u001a\u00020\u00188\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b\u0010\u0010\u001bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001d\u00100\u001a\u00020\u00188\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b.\u0010\u001a\u001a\u0004\b/\u0010\u001bR\u0017\u00103\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b2\u0010 R\u001d\u00105\u001a\u00020\u00188\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b4\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001d\u00107\u001a\u00020\u00188\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010\u001a\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\bR\u0017\u0010@\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b?\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010R\u001a\u00020N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\b&\u0010QR\u0017\u0010U\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\bT\u0010\bR\u0017\u0010X\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bV\u0010\u0006\u001a\u0004\bW\u0010\bR\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bZ\u0010\bR\u001d\u0010^\u001a\u00020\u00188\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\\\u0010\u001a\u001a\u0004\b]\u0010\u001bR\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b_\u0010\bR\u001d\u0010b\u001a\u00020\u00188\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\ba\u0010\u001a\u001a\u0004\b)\u0010\u001bR\u0017\u0010d\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\bc\u0010\u001f\u001a\u0004\b,\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006e"}, m150671d2 = {"Landroidx/compose/material3/tokens/NavigationRailTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "getActiveFocusIconColor", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ActiveFocusIconColor", "c", "getActiveFocusLabelTextColor", "ActiveFocusLabelTextColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getActiveHoverIconColor", "ActiveHoverIconColor", "e", "getActiveHoverLabelTextColor", "ActiveHoverLabelTextColor", "f", "a", "ActiveIconColor", "g", "ActiveIndicatorColor", "Landroidx/compose/ui/unit/Dp;", "h", "F", "()F", "ActiveIndicatorHeight", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "i", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ActiveIndicatorShape", "j", "ActiveIndicatorWidth", CampaignEx.JSON_KEY_AD_K, "ActiveLabelTextColor", "l", "getActivePressedIconColor", "ActivePressedIconColor", "m", "getActivePressedLabelTextColor", "ActivePressedLabelTextColor", C13832nb.f102296q, "ContainerColor", "o", "getContainerElevation-D9Ej5fM", "ContainerElevation", TtmlNode.TAG_P, "getContainerShape", "ContainerShape", CampaignEx.JSON_KEY_AD_Q, "ContainerWidth", "r", "IconSize", "s", "getInactiveFocusIconColor", "InactiveFocusIconColor", "t", "getInactiveFocusLabelTextColor", "InactiveFocusLabelTextColor", "u", "getInactiveHoverIconColor", "InactiveHoverIconColor", "v", "getInactiveHoverLabelTextColor", "InactiveHoverLabelTextColor", "w", "InactiveIconColor", "x", "InactiveLabelTextColor", "y", "getInactivePressedIconColor", "InactivePressedIconColor", "z", "getInactivePressedLabelTextColor", "InactivePressedLabelTextColor", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "A", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;", "LabelTextFont", "B", "getMenuFocusIconColor", "MenuFocusIconColor", "C", "getMenuHoverIconColor", "MenuHoverIconColor", "D", "getMenuIconColor", "MenuIconColor", "E", "getMenuIconSize-D9Ej5fM", "MenuIconSize", "getMenuPressedIconColor", "MenuPressedIconColor", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "NoLabelActiveIndicatorHeight", "H", "NoLabelActiveIndicatorShape", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavigationRailTokens {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final TypographyKeyTokens LabelTextFont;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens MenuFocusIconColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens MenuHoverIconColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens MenuIconColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final float MenuIconSize;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens MenuPressedIconColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final float NoLabelActiveIndicatorHeight;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final ShapeKeyTokens NoLabelActiveIndicatorShape;

    /* JADX INFO: renamed from: a */
    public static final NavigationRailTokens f23647a = new NavigationRailTokens();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActiveFocusIconColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActiveFocusLabelTextColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActiveHoverIconColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActiveHoverLabelTextColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActiveIconColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActiveIndicatorColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final float ActiveIndicatorHeight;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final ShapeKeyTokens ActiveIndicatorShape;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final float ActiveIndicatorWidth;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActiveLabelTextColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActivePressedIconColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActivePressedLabelTextColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ContainerColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final float ContainerElevation;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final ShapeKeyTokens ContainerShape;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final float ContainerWidth;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InactiveFocusIconColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InactiveFocusLabelTextColor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InactiveHoverIconColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InactiveHoverLabelTextColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InactiveIconColor;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InactiveLabelTextColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InactivePressedIconColor;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InactivePressedLabelTextColor;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSecondaryContainer;
        ActiveFocusIconColor = colorSchemeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurface;
        ActiveFocusLabelTextColor = colorSchemeKeyTokens2;
        ActiveHoverIconColor = colorSchemeKeyTokens;
        ActiveHoverLabelTextColor = colorSchemeKeyTokens2;
        ActiveIconColor = colorSchemeKeyTokens;
        ActiveIndicatorColor = ColorSchemeKeyTokens.SecondaryContainer;
        ActiveIndicatorHeight = C1840Dp.m23553h((float) 32.0d);
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerFull;
        ActiveIndicatorShape = shapeKeyTokens;
        float f3 = (float) 56.0d;
        ActiveIndicatorWidth = C1840Dp.m23553h(f3);
        ActiveLabelTextColor = colorSchemeKeyTokens2;
        ActivePressedIconColor = colorSchemeKeyTokens;
        ActivePressedLabelTextColor = colorSchemeKeyTokens2;
        ContainerColor = ColorSchemeKeyTokens.Surface;
        ContainerElevation = ElevationTokens.f23024a.m14164a();
        ContainerShape = ShapeKeyTokens.CornerNone;
        ContainerWidth = C1840Dp.m23553h((float) 80.0d);
        float f4 = (float) 24.0d;
        IconSize = C1840Dp.m23553h(f4);
        InactiveFocusIconColor = colorSchemeKeyTokens2;
        InactiveFocusLabelTextColor = colorSchemeKeyTokens2;
        InactiveHoverIconColor = colorSchemeKeyTokens2;
        InactiveHoverLabelTextColor = colorSchemeKeyTokens2;
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.OnSurfaceVariant;
        InactiveIconColor = colorSchemeKeyTokens3;
        InactiveLabelTextColor = colorSchemeKeyTokens3;
        InactivePressedIconColor = colorSchemeKeyTokens2;
        InactivePressedLabelTextColor = colorSchemeKeyTokens2;
        LabelTextFont = TypographyKeyTokens.LabelMedium;
        MenuFocusIconColor = colorSchemeKeyTokens2;
        MenuHoverIconColor = colorSchemeKeyTokens2;
        MenuIconColor = colorSchemeKeyTokens3;
        MenuIconSize = C1840Dp.m23553h(f4);
        MenuPressedIconColor = colorSchemeKeyTokens2;
        NoLabelActiveIndicatorHeight = C1840Dp.m23553h(f3);
        NoLabelActiveIndicatorShape = shapeKeyTokens;
    }

    private NavigationRailTokens() {
    }

    /* JADX INFO: renamed from: a */
    public final ColorSchemeKeyTokens m14388a() {
        return ActiveIconColor;
    }

    /* JADX INFO: renamed from: b */
    public final ColorSchemeKeyTokens m14389b() {
        return ActiveIndicatorColor;
    }

    /* JADX INFO: renamed from: c */
    public final float m14390c() {
        return ActiveIndicatorHeight;
    }

    /* JADX INFO: renamed from: d */
    public final ShapeKeyTokens m14391d() {
        return ActiveIndicatorShape;
    }

    /* JADX INFO: renamed from: e */
    public final float m14392e() {
        return ActiveIndicatorWidth;
    }

    /* JADX INFO: renamed from: f */
    public final ColorSchemeKeyTokens m14393f() {
        return ActiveLabelTextColor;
    }

    /* JADX INFO: renamed from: g */
    public final ColorSchemeKeyTokens m14394g() {
        return ContainerColor;
    }

    /* JADX INFO: renamed from: h */
    public final float m14395h() {
        return ContainerWidth;
    }

    /* JADX INFO: renamed from: i */
    public final float m14396i() {
        return IconSize;
    }

    /* JADX INFO: renamed from: j */
    public final ColorSchemeKeyTokens m14397j() {
        return InactiveIconColor;
    }

    /* JADX INFO: renamed from: k */
    public final ColorSchemeKeyTokens m14398k() {
        return InactiveLabelTextColor;
    }

    /* JADX INFO: renamed from: l */
    public final TypographyKeyTokens m14399l() {
        return LabelTextFont;
    }

    /* JADX INFO: renamed from: m */
    public final float m14400m() {
        return NoLabelActiveIndicatorHeight;
    }

    /* JADX INFO: renamed from: n */
    public final ShapeKeyTokens m14401n() {
        return NoLabelActiveIndicatorShape;
    }
}
