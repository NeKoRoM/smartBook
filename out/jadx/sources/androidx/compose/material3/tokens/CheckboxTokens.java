package androidx.compose.material3.tokens;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0018\u0002\n\u0002\b8\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0012\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0005\u0010\u001aR\u001d\u0010 \u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010#\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u0017\u0010&\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u001aR\u0017\u0010)\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u001aR\u0017\u0010,\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010\u001aR\u001d\u0010/\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u00102\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b1\u0010\u001aR\u0017\u00105\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b3\u0010\u0018\u001a\u0004\b4\u0010\u001aR\u001d\u00108\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010;\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b9\u0010\u0018\u001a\u0004\b:\u0010\u001aR\u0017\u0010>\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b<\u0010\u0018\u001a\u0004\b=\u0010\u001aR\u0017\u0010A\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b?\u0010\u0018\u001a\u0004\b@\u0010\u001aR\u001d\u0010D\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\bC\u0010\bR\u0017\u0010G\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bE\u0010\u0018\u001a\u0004\bF\u0010\u001aR\u0017\u0010J\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bH\u0010\u0018\u001a\u0004\bI\u0010\u001aR\u001d\u0010M\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010P\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bN\u0010\u0018\u001a\u0004\bO\u0010\u001aR\u0017\u0010S\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bQ\u0010\u0018\u001a\u0004\bR\u0010\u001aR\u001d\u0010V\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bU\u0010\bR\u0017\u0010X\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bW\u0010\u0018\u001a\u0004\b\u000b\u0010\u001aR\u001d\u0010[\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bZ\u0010\bR\u0017\u0010^\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\\\u0010\u0018\u001a\u0004\b]\u0010\u001aR\u0017\u0010a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b_\u0010\u0018\u001a\u0004\b`\u0010\u001aR\u001d\u0010d\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\bc\u0010\bR\u0017\u0010i\u001a\u00020e8\u0006¢\u0006\f\n\u0004\b\u0006\u0010f\u001a\u0004\bg\u0010hR\u001d\u0010k\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010m\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bl\u0010\u0018\u001a\u0004\b\u0013\u0010\u001aR\u001d\u0010p\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bn\u0010\u0006\u001a\u0004\bo\u0010\bR\u0017\u0010s\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bq\u0010\u0018\u001a\u0004\br\u0010\u001aR\u001d\u0010v\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bt\u0010\u0006\u001a\u0004\bu\u0010\bR\u0017\u0010y\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bw\u0010\u0018\u001a\u0004\bx\u0010\u001aR\u001d\u0010|\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bz\u0010\u0006\u001a\u0004\b{\u0010\bR\u0017\u0010\u007f\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b}\u0010\u0018\u001a\u0004\b~\u0010\u001aR\u001a\u0010\u0082\u0001\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010\u0018\u001a\u0005\b\u0081\u0001\u0010\u001aR \u0010\u0085\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0006\u001a\u0005\b\u0084\u0001\u0010\bR\u001a\u0010\u0088\u0001\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010\u0018\u001a\u0005\b\u0087\u0001\u0010\u001aR \u0010\u008b\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u0006\u001a\u0005\b\u008a\u0001\u0010\bR\u001a\u0010\u008e\u0001\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u0018\u001a\u0005\b\u008d\u0001\u0010\u001aR \u0010\u0091\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u0006\u001a\u0005\b\u0090\u0001\u0010\bR\u0019\u0010\u0093\u0001\u001a\u00020\u00168\u0006¢\u0006\r\n\u0005\b\u0092\u0001\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR \u0010\u0096\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010\u0006\u001a\u0005\b\u0095\u0001\u0010\bR\u001a\u0010\u0099\u0001\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010\u0018\u001a\u0005\b\u0098\u0001\u0010\u001aR \u0010\u009c\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\u0006\u001a\u0005\b\u009b\u0001\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u009d\u0001"}, m150671d2 = {"Landroidx/compose/material3/tokens/CheckboxTokens;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getContainerHeight-D9Ej5fM", "()F", "ContainerHeight", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "c", "Landroidx/compose/foundation/shape/RoundedCornerShape;", "getContainerShape", "()Landroidx/compose/foundation/shape/RoundedCornerShape;", "ContainerShape", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getContainerWidth-D9Ej5fM", "ContainerWidth", "e", "getIconSize-D9Ej5fM", "IconSize", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "f", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "a", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "SelectedContainerColor", "g", "SelectedDisabledContainerColor", "h", "getSelectedDisabledContainerOutlineWidth-D9Ej5fM", "SelectedDisabledContainerOutlineWidth", "i", "getSelectedDisabledIconColor", "SelectedDisabledIconColor", "j", "getSelectedErrorContainerColor", "SelectedErrorContainerColor", CampaignEx.JSON_KEY_AD_K, "getSelectedErrorFocusContainerColor", "SelectedErrorFocusContainerColor", "l", "getSelectedErrorFocusIconColor", "SelectedErrorFocusIconColor", "m", "getSelectedErrorFocusOutlineWidth-D9Ej5fM", "SelectedErrorFocusOutlineWidth", C13832nb.f102296q, "getSelectedErrorHoverContainerColor", "SelectedErrorHoverContainerColor", "o", "getSelectedErrorHoverIconColor", "SelectedErrorHoverIconColor", TtmlNode.TAG_P, "getSelectedErrorHoverOutlineWidth-D9Ej5fM", "SelectedErrorHoverOutlineWidth", CampaignEx.JSON_KEY_AD_Q, "getSelectedErrorIconColor", "SelectedErrorIconColor", "r", "getSelectedErrorPressedContainerColor", "SelectedErrorPressedContainerColor", "s", "getSelectedErrorPressedIconColor", "SelectedErrorPressedIconColor", "t", "getSelectedErrorPressedOutlineWidth-D9Ej5fM", "SelectedErrorPressedOutlineWidth", "u", "getSelectedFocusContainerColor", "SelectedFocusContainerColor", "v", "getSelectedFocusIconColor", "SelectedFocusIconColor", "w", "getSelectedFocusOutlineWidth-D9Ej5fM", "SelectedFocusOutlineWidth", "x", "getSelectedHoverContainerColor", "SelectedHoverContainerColor", "y", "getSelectedHoverIconColor", "SelectedHoverIconColor", "z", "getSelectedHoverOutlineWidth-D9Ej5fM", "SelectedHoverOutlineWidth", "A", "SelectedIconColor", "B", "getSelectedOutlineWidth-D9Ej5fM", "SelectedOutlineWidth", "C", "getSelectedPressedContainerColor", "SelectedPressedContainerColor", "D", "getSelectedPressedIconColor", "SelectedPressedIconColor", "E", "getSelectedPressedOutlineWidth-D9Ej5fM", "SelectedPressedOutlineWidth", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "getStateLayerShape", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "StateLayerShape", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "StateLayerSize", "H", "UnselectedDisabledOutlineColor", "I", "getUnselectedDisabledOutlineWidth-D9Ej5fM", "UnselectedDisabledOutlineWidth", "J", "getUnselectedErrorFocusOutlineColor", "UnselectedErrorFocusOutlineColor", "K", "getUnselectedErrorFocusOutlineWidth-D9Ej5fM", "UnselectedErrorFocusOutlineWidth", "L", "getUnselectedErrorHoverOutlineColor", "UnselectedErrorHoverOutlineColor", "M", "getUnselectedErrorHoverOutlineWidth-D9Ej5fM", "UnselectedErrorHoverOutlineWidth", "N", "getUnselectedErrorOutlineColor", "UnselectedErrorOutlineColor", "O", "getUnselectedErrorPressedOutlineColor", "UnselectedErrorPressedOutlineColor", "P", "getUnselectedErrorPressedOutlineWidth-D9Ej5fM", "UnselectedErrorPressedOutlineWidth", "Q", "getUnselectedFocusOutlineColor", "UnselectedFocusOutlineColor", "R", "getUnselectedFocusOutlineWidth-D9Ej5fM", "UnselectedFocusOutlineWidth", "S", "getUnselectedHoverOutlineColor", "UnselectedHoverOutlineColor", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "getUnselectedHoverOutlineWidth-D9Ej5fM", "UnselectedHoverOutlineWidth", "U", "UnselectedOutlineColor", "V", "getUnselectedOutlineWidth-D9Ej5fM", "UnselectedOutlineWidth", "W", "getUnselectedPressedOutlineColor", "UnselectedPressedOutlineColor", "X", "getUnselectedPressedOutlineWidth-D9Ej5fM", "UnselectedPressedOutlineWidth", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CheckboxTokens {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedIconColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final float SelectedOutlineWidth;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedPressedContainerColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedPressedIconColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final float SelectedPressedOutlineWidth;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final ShapeKeyTokens StateLayerShape;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final float StateLayerSize;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedDisabledOutlineColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final float UnselectedDisabledOutlineWidth;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedErrorFocusOutlineColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final float UnselectedErrorFocusOutlineWidth;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedErrorHoverOutlineColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final float UnselectedErrorHoverOutlineWidth;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedErrorOutlineColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedErrorPressedOutlineColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final float UnselectedErrorPressedOutlineWidth;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedFocusOutlineColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final float UnselectedFocusOutlineWidth;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedHoverOutlineColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final float UnselectedHoverOutlineWidth;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedOutlineColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final float UnselectedOutlineWidth;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedPressedOutlineColor;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final float UnselectedPressedOutlineWidth;

    /* JADX INFO: renamed from: a */
    public static final CheckboxTokens f22734a = new CheckboxTokens();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float ContainerHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final RoundedCornerShape ContainerShape;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float ContainerWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedContainerColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedDisabledContainerColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final float SelectedDisabledContainerOutlineWidth;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedDisabledIconColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedErrorContainerColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedErrorFocusContainerColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedErrorFocusIconColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final float SelectedErrorFocusOutlineWidth;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedErrorHoverContainerColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedErrorHoverIconColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final float SelectedErrorHoverOutlineWidth;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedErrorIconColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedErrorPressedContainerColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedErrorPressedIconColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final float SelectedErrorPressedOutlineWidth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedFocusContainerColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedFocusIconColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final float SelectedFocusOutlineWidth;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedHoverContainerColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedHoverIconColor;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final float SelectedHoverOutlineWidth;

    static {
        float f3 = (float) 18.0d;
        ContainerHeight = C1840Dp.m23553h(f3);
        float f4 = (float) 2.0d;
        ContainerShape = RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f4));
        ContainerWidth = C1840Dp.m23553h(f3);
        IconSize = C1840Dp.m23553h(f3);
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Primary;
        SelectedContainerColor = colorSchemeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurface;
        SelectedDisabledContainerColor = colorSchemeKeyTokens2;
        float f5 = (float) 0.0d;
        SelectedDisabledContainerOutlineWidth = C1840Dp.m23553h(f5);
        SelectedDisabledIconColor = ColorSchemeKeyTokens.Surface;
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.Error;
        SelectedErrorContainerColor = colorSchemeKeyTokens3;
        SelectedErrorFocusContainerColor = colorSchemeKeyTokens3;
        ColorSchemeKeyTokens colorSchemeKeyTokens4 = ColorSchemeKeyTokens.OnError;
        SelectedErrorFocusIconColor = colorSchemeKeyTokens4;
        SelectedErrorFocusOutlineWidth = C1840Dp.m23553h(f5);
        SelectedErrorHoverContainerColor = colorSchemeKeyTokens3;
        SelectedErrorHoverIconColor = colorSchemeKeyTokens4;
        SelectedErrorHoverOutlineWidth = C1840Dp.m23553h(f5);
        SelectedErrorIconColor = colorSchemeKeyTokens4;
        SelectedErrorPressedContainerColor = colorSchemeKeyTokens3;
        SelectedErrorPressedIconColor = colorSchemeKeyTokens4;
        SelectedErrorPressedOutlineWidth = C1840Dp.m23553h(f5);
        SelectedFocusContainerColor = colorSchemeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens5 = ColorSchemeKeyTokens.OnPrimary;
        SelectedFocusIconColor = colorSchemeKeyTokens5;
        SelectedFocusOutlineWidth = C1840Dp.m23553h(f5);
        SelectedHoverContainerColor = colorSchemeKeyTokens;
        SelectedHoverIconColor = colorSchemeKeyTokens5;
        SelectedHoverOutlineWidth = C1840Dp.m23553h(f5);
        SelectedIconColor = colorSchemeKeyTokens5;
        SelectedOutlineWidth = C1840Dp.m23553h(f5);
        SelectedPressedContainerColor = colorSchemeKeyTokens;
        SelectedPressedIconColor = colorSchemeKeyTokens5;
        SelectedPressedOutlineWidth = C1840Dp.m23553h(f5);
        StateLayerShape = ShapeKeyTokens.CornerFull;
        StateLayerSize = C1840Dp.m23553h((float) 40.0d);
        UnselectedDisabledOutlineColor = colorSchemeKeyTokens2;
        UnselectedDisabledOutlineWidth = C1840Dp.m23553h(f4);
        UnselectedErrorFocusOutlineColor = colorSchemeKeyTokens3;
        UnselectedErrorFocusOutlineWidth = C1840Dp.m23553h(f4);
        UnselectedErrorHoverOutlineColor = colorSchemeKeyTokens3;
        UnselectedErrorHoverOutlineWidth = C1840Dp.m23553h(f4);
        UnselectedErrorOutlineColor = colorSchemeKeyTokens3;
        UnselectedErrorPressedOutlineColor = colorSchemeKeyTokens3;
        UnselectedErrorPressedOutlineWidth = C1840Dp.m23553h(f4);
        UnselectedFocusOutlineColor = colorSchemeKeyTokens2;
        UnselectedFocusOutlineWidth = C1840Dp.m23553h(f4);
        UnselectedHoverOutlineColor = colorSchemeKeyTokens2;
        UnselectedHoverOutlineWidth = C1840Dp.m23553h(f4);
        UnselectedOutlineColor = ColorSchemeKeyTokens.OnSurfaceVariant;
        UnselectedOutlineWidth = C1840Dp.m23553h(f4);
        UnselectedPressedOutlineColor = colorSchemeKeyTokens2;
        UnselectedPressedOutlineWidth = C1840Dp.m23553h(f4);
    }

    private CheckboxTokens() {
    }

    /* JADX INFO: renamed from: a */
    public final ColorSchemeKeyTokens m14055a() {
        return SelectedContainerColor;
    }

    /* JADX INFO: renamed from: b */
    public final ColorSchemeKeyTokens m14056b() {
        return SelectedDisabledContainerColor;
    }

    /* JADX INFO: renamed from: c */
    public final ColorSchemeKeyTokens m14057c() {
        return SelectedIconColor;
    }

    /* JADX INFO: renamed from: d */
    public final float m14058d() {
        return StateLayerSize;
    }

    /* JADX INFO: renamed from: e */
    public final ColorSchemeKeyTokens m14059e() {
        return UnselectedDisabledOutlineColor;
    }

    /* JADX INFO: renamed from: f */
    public final ColorSchemeKeyTokens m14060f() {
        return UnselectedOutlineColor;
    }
}
