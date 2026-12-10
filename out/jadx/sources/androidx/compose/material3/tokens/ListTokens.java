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

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\bX\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001d\u0010\u0017\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\n\u0010\u001bR\u0017\u0010\u001e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\u001a\u0010!\u001a\u00020\u001f8\u0006X\u0086D¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u0017\u0010#\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\"\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R\u001a\u0010%\u001a\u00020\u001f8\u0006X\u0086D¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u0017\u0010'\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b&\u0010\u000f\u001a\u0004\b\u001d\u0010\u0011R\u001a\u0010)\u001a\u00020\u001f8\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b \u0010\bR\u001d\u0010,\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010/\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b-\u0010\u000f\u001a\u0004\b.\u0010\u0011R\u0017\u00102\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b0\u0010\u000f\u001a\u0004\b1\u0010\u0011R\u0017\u00105\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b3\u0010\u000f\u001a\u0004\b4\u0010\u0011R\u0017\u00108\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u0010\u000f\u001a\u0004\b7\u0010\u0011R\u0017\u0010;\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b9\u0010\u000f\u001a\u0004\b:\u0010\u0011R\u0017\u0010>\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b<\u0010\u000f\u001a\u0004\b=\u0010\u0011R\u0017\u0010A\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b?\u0010\u000f\u001a\u0004\b@\u0010\u0011R\u0017\u0010D\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bB\u0010\u000f\u001a\u0004\bC\u0010\u0011R\u0017\u0010G\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bE\u0010\u000f\u001a\u0004\bF\u0010\u0011R\u0017\u0010I\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bH\u0010\u000f\u001a\u0004\b\"\u0010\u0011R\u0017\u0010N\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b$\u0010MR\u001d\u0010Q\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\bR\u0017\u0010T\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bR\u0010\u000f\u001a\u0004\bS\u0010\u0011R\u0017\u0010W\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bU\u0010\u000f\u001a\u0004\bV\u0010\u0011R\u0017\u0010Z\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bX\u0010L\u001a\u0004\bY\u0010MR\u0017\u0010]\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b[\u0010\u001a\u001a\u0004\b\\\u0010\u001bR\u001d\u0010`\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\b_\u0010\bR\u0017\u0010a\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b&\u0010\u0011R\u001d\u0010c\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\b(\u0010\bR\u001d\u0010f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\be\u0010\bR\u0017\u0010i\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bg\u0010\u001a\u001a\u0004\bh\u0010\u001bR\u001d\u0010l\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\bk\u0010\bR\u001d\u0010o\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\bn\u0010\bR\u0017\u0010r\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bp\u0010\u001a\u001a\u0004\bq\u0010\u001bR\u001d\u0010u\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bs\u0010\u0006\u001a\u0004\bt\u0010\bR\u001d\u0010w\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bv\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010y\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bx\u0010\u000f\u001a\u0004\b-\u0010\u0011R\u0017\u0010{\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bz\u0010L\u001a\u0004\b0\u0010MR\u0017\u0010~\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b|\u0010\u000f\u001a\u0004\b}\u0010\u0011R\u0019\u0010\u0081\u0001\u001a\u00020\r8\u0006¢\u0006\r\n\u0004\b\u007f\u0010\u000f\u001a\u0005\b\u0080\u0001\u0010\u0011R\u001a\u0010\u0084\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010\u000f\u001a\u0005\b\u0083\u0001\u0010\u0011R\u001a\u0010\u0087\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010\u000f\u001a\u0005\b\u0086\u0001\u0010\u0011R \u0010\u008a\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010\u0006\u001a\u0005\b\u0089\u0001\u0010\bR\u0019\u0010\u008c\u0001\u001a\u00020\r8\u0006¢\u0006\r\n\u0005\b\u008b\u0001\u0010\u000f\u001a\u0004\b3\u0010\u0011R\u0019\u0010\u008e\u0001\u001a\u00020J8\u0006¢\u0006\r\n\u0005\b\u008d\u0001\u0010L\u001a\u0004\b6\u0010MR\u001f\u0010\u0090\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u008f\u0001\u0010\u0006\u001a\u0004\b9\u0010\bR\u0019\u0010\u0092\u0001\u001a\u00020\r8\u0006¢\u0006\r\n\u0005\b\u0091\u0001\u0010\u000f\u001a\u0004\b<\u0010\u0011R\u001f\u0010\u0094\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u0093\u0001\u0010\u0006\u001a\u0004\b?\u0010\bR \u0010\u0097\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010\u0006\u001a\u0005\b\u0096\u0001\u0010\bR\u001a\u0010\u009a\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010\u000f\u001a\u0005\b\u0099\u0001\u0010\u0011R\u0019\u0010\u009c\u0001\u001a\u00020J8\u0006¢\u0006\r\n\u0005\b\u009b\u0001\u0010L\u001a\u0004\bB\u0010MR\u001f\u0010\u009e\u0001\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u009d\u0001\u0010\u0006\u001a\u0004\bE\u0010\bR\u001a\u0010¡\u0001\u001a\u00020\r8\u0006¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\u000f\u001a\u0005\b \u0001\u0010\u0011\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¢\u0001"}, m150671d2 = {"Landroidx/compose/material3/tokens/ListTokens;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getDividerLeadingSpace-D9Ej5fM", "()F", "DividerLeadingSpace", "c", "getDividerTrailingSpace-D9Ej5fM", "DividerTrailingSpace", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "getFocusIndicatorColor", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "FocusIndicatorColor", "e", "a", "ListItemContainerColor", "f", "ListItemContainerElevation", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "g", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ListItemContainerShape", "h", "ListItemDisabledLabelTextColor", "", "i", "ListItemDisabledLabelTextOpacity", "j", "ListItemDisabledLeadingIconColor", CampaignEx.JSON_KEY_AD_K, "ListItemDisabledLeadingIconOpacity", "l", "ListItemDisabledTrailingIconColor", "m", "ListItemDisabledTrailingIconOpacity", C13832nb.f102296q, "getListItemDraggedContainerElevation-D9Ej5fM", "ListItemDraggedContainerElevation", "o", "getListItemDraggedLabelTextColor", "ListItemDraggedLabelTextColor", TtmlNode.TAG_P, "getListItemDraggedLeadingIconColor", "ListItemDraggedLeadingIconColor", CampaignEx.JSON_KEY_AD_Q, "getListItemDraggedTrailingIconColor", "ListItemDraggedTrailingIconColor", "r", "getListItemFocusLabelTextColor", "ListItemFocusLabelTextColor", "s", "getListItemFocusLeadingIconColor", "ListItemFocusLeadingIconColor", "t", "getListItemFocusTrailingIconColor", "ListItemFocusTrailingIconColor", "u", "getListItemHoverLabelTextColor", "ListItemHoverLabelTextColor", "v", "getListItemHoverLeadingIconColor", "ListItemHoverLeadingIconColor", "w", "getListItemHoverTrailingIconColor", "ListItemHoverTrailingIconColor", "x", "ListItemLabelTextColor", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "y", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;", "ListItemLabelTextFont", "z", "getListItemLargeLeadingVideoHeight-D9Ej5fM", "ListItemLargeLeadingVideoHeight", "A", "getListItemLeadingAvatarColor", "ListItemLeadingAvatarColor", "B", "getListItemLeadingAvatarLabelColor", "ListItemLeadingAvatarLabelColor", "C", "getListItemLeadingAvatarLabelFont", "ListItemLeadingAvatarLabelFont", "D", "getListItemLeadingAvatarShape", "ListItemLeadingAvatarShape", "E", "getListItemLeadingAvatarSize-D9Ej5fM", "ListItemLeadingAvatarSize", "ListItemLeadingIconColor", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "ListItemLeadingIconSize", "H", "getListItemLeadingImageHeight-D9Ej5fM", "ListItemLeadingImageHeight", "I", "getListItemLeadingImageShape", "ListItemLeadingImageShape", "J", "getListItemLeadingImageWidth-D9Ej5fM", "ListItemLeadingImageWidth", "K", "getListItemLeadingSpace-D9Ej5fM", "ListItemLeadingSpace", "L", "getListItemLeadingVideoShape", "ListItemLeadingVideoShape", "M", "getListItemLeadingVideoWidth-D9Ej5fM", "ListItemLeadingVideoWidth", "N", "ListItemOneLineContainerHeight", "O", "ListItemOverlineColor", "P", "ListItemOverlineFont", "Q", "getListItemPressedLabelTextColor", "ListItemPressedLabelTextColor", "R", "getListItemPressedLeadingIconColor", "ListItemPressedLeadingIconColor", "S", "getListItemPressedTrailingIconColor", "ListItemPressedTrailingIconColor", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "getListItemSelectedTrailingIconColor", "ListItemSelectedTrailingIconColor", "U", "getListItemSmallLeadingVideoHeight-D9Ej5fM", "ListItemSmallLeadingVideoHeight", "V", "ListItemSupportingTextColor", "W", "ListItemSupportingTextFont", "X", "ListItemThreeLineContainerHeight", "Y", "ListItemTrailingIconColor", "Z", "ListItemTrailingIconSize", "a0", "getListItemTrailingSpace-D9Ej5fM", "ListItemTrailingSpace", "b0", "getListItemTrailingSupportingTextColor", "ListItemTrailingSupportingTextColor", "c0", "ListItemTrailingSupportingTextFont", "d0", "ListItemTwoLineContainerHeight", "e0", "getListItemUnselectedTrailingIconColor", "ListItemUnselectedTrailingIconColor", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ListTokens {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemLeadingAvatarColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemLeadingAvatarLabelColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final TypographyKeyTokens ListItemLeadingAvatarLabelFont;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final ShapeKeyTokens ListItemLeadingAvatarShape;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final float ListItemLeadingAvatarSize;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemLeadingIconColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final float ListItemLeadingIconSize;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final float ListItemLeadingImageHeight;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final ShapeKeyTokens ListItemLeadingImageShape;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final float ListItemLeadingImageWidth;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final float ListItemLeadingSpace;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final ShapeKeyTokens ListItemLeadingVideoShape;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final float ListItemLeadingVideoWidth;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final float ListItemOneLineContainerHeight;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemOverlineColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final TypographyKeyTokens ListItemOverlineFont;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemPressedLabelTextColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemPressedLeadingIconColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemPressedTrailingIconColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemSelectedTrailingIconColor;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final float ListItemSmallLeadingVideoHeight;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemSupportingTextColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final TypographyKeyTokens ListItemSupportingTextFont;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final float ListItemThreeLineContainerHeight;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemTrailingIconColor;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private static final float ListItemTrailingIconSize;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private static final float ListItemTrailingSpace;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float DividerLeadingSpace;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemTrailingSupportingTextColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float DividerTrailingSpace;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private static final TypographyKeyTokens ListItemTrailingSupportingTextFont;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private static final float ListItemTwoLineContainerHeight;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemUnselectedTrailingIconColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float ListItemContainerElevation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final ShapeKeyTokens ListItemContainerShape;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemDisabledLabelTextColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float ListItemDisabledLabelTextOpacity;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemDisabledLeadingIconColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final float ListItemDisabledLeadingIconOpacity;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemDisabledTrailingIconColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final float ListItemDisabledTrailingIconOpacity;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final float ListItemDraggedContainerElevation;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemDraggedLabelTextColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemDraggedLeadingIconColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemDraggedTrailingIconColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemFocusLabelTextColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemFocusLeadingIconColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemFocusTrailingIconColor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemHoverLabelTextColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemHoverLeadingIconColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemHoverTrailingIconColor;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemLabelTextColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final TypographyKeyTokens ListItemLabelTextFont;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final float ListItemLargeLeadingVideoHeight;

    /* JADX INFO: renamed from: a */
    public static final ListTokens f23524a = new ListTokens();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusIndicatorColor = ColorSchemeKeyTokens.Secondary;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ListItemContainerColor = ColorSchemeKeyTokens.Surface;

    static {
        float f3 = (float) 16.0d;
        DividerLeadingSpace = C1840Dp.m23553h(f3);
        DividerTrailingSpace = C1840Dp.m23553h(f3);
        ElevationTokens elevationTokens = ElevationTokens.f23024a;
        ListItemContainerElevation = elevationTokens.m14164a();
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerNone;
        ListItemContainerShape = shapeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        ListItemDisabledLabelTextColor = colorSchemeKeyTokens;
        ListItemDisabledLabelTextOpacity = 0.38f;
        ListItemDisabledLeadingIconColor = colorSchemeKeyTokens;
        ListItemDisabledLeadingIconOpacity = 0.38f;
        ListItemDisabledTrailingIconColor = colorSchemeKeyTokens;
        ListItemDisabledTrailingIconOpacity = 0.38f;
        ListItemDraggedContainerElevation = elevationTokens.m14168e();
        ListItemDraggedLabelTextColor = colorSchemeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurfaceVariant;
        ListItemDraggedLeadingIconColor = colorSchemeKeyTokens2;
        ListItemDraggedTrailingIconColor = colorSchemeKeyTokens2;
        ListItemFocusLabelTextColor = colorSchemeKeyTokens;
        ListItemFocusLeadingIconColor = colorSchemeKeyTokens2;
        ListItemFocusTrailingIconColor = colorSchemeKeyTokens2;
        ListItemHoverLabelTextColor = colorSchemeKeyTokens;
        ListItemHoverLeadingIconColor = colorSchemeKeyTokens2;
        ListItemHoverTrailingIconColor = colorSchemeKeyTokens2;
        ListItemLabelTextColor = colorSchemeKeyTokens;
        ListItemLabelTextFont = TypographyKeyTokens.BodyLarge;
        ListItemLargeLeadingVideoHeight = C1840Dp.m23553h((float) 69.0d);
        ListItemLeadingAvatarColor = ColorSchemeKeyTokens.PrimaryContainer;
        ListItemLeadingAvatarLabelColor = ColorSchemeKeyTokens.OnPrimaryContainer;
        ListItemLeadingAvatarLabelFont = TypographyKeyTokens.TitleMedium;
        ListItemLeadingAvatarShape = ShapeKeyTokens.CornerFull;
        ListItemLeadingAvatarSize = C1840Dp.m23553h((float) 40.0d);
        ListItemLeadingIconColor = colorSchemeKeyTokens2;
        float f4 = (float) 24.0d;
        ListItemLeadingIconSize = C1840Dp.m23553h(f4);
        float f5 = (float) 56.0d;
        ListItemLeadingImageHeight = C1840Dp.m23553h(f5);
        ListItemLeadingImageShape = shapeKeyTokens;
        ListItemLeadingImageWidth = C1840Dp.m23553h(f5);
        ListItemLeadingSpace = C1840Dp.m23553h(f3);
        ListItemLeadingVideoShape = shapeKeyTokens;
        ListItemLeadingVideoWidth = C1840Dp.m23553h((float) 100.0d);
        ListItemOneLineContainerHeight = C1840Dp.m23553h(f5);
        ListItemOverlineColor = colorSchemeKeyTokens2;
        TypographyKeyTokens typographyKeyTokens = TypographyKeyTokens.LabelSmall;
        ListItemOverlineFont = typographyKeyTokens;
        ListItemPressedLabelTextColor = colorSchemeKeyTokens;
        ListItemPressedLeadingIconColor = colorSchemeKeyTokens2;
        ListItemPressedTrailingIconColor = colorSchemeKeyTokens2;
        ListItemSelectedTrailingIconColor = ColorSchemeKeyTokens.Primary;
        ListItemSmallLeadingVideoHeight = C1840Dp.m23553h(f5);
        ListItemSupportingTextColor = colorSchemeKeyTokens2;
        ListItemSupportingTextFont = TypographyKeyTokens.BodyMedium;
        ListItemThreeLineContainerHeight = C1840Dp.m23553h((float) 88.0d);
        ListItemTrailingIconColor = colorSchemeKeyTokens2;
        ListItemTrailingIconSize = C1840Dp.m23553h(f4);
        ListItemTrailingSpace = C1840Dp.m23553h(f3);
        ListItemTrailingSupportingTextColor = colorSchemeKeyTokens2;
        ListItemTrailingSupportingTextFont = typographyKeyTokens;
        ListItemTwoLineContainerHeight = C1840Dp.m23553h((float) 72.0d);
        ListItemUnselectedTrailingIconColor = colorSchemeKeyTokens;
    }

    private ListTokens() {
    }

    /* JADX INFO: renamed from: a */
    public final ColorSchemeKeyTokens m14335a() {
        return ListItemContainerColor;
    }

    /* JADX INFO: renamed from: b */
    public final float m14336b() {
        return ListItemContainerElevation;
    }

    /* JADX INFO: renamed from: c */
    public final ShapeKeyTokens m14337c() {
        return ListItemContainerShape;
    }

    /* JADX INFO: renamed from: d */
    public final ColorSchemeKeyTokens m14338d() {
        return ListItemDisabledLabelTextColor;
    }

    /* JADX INFO: renamed from: e */
    public final float m14339e() {
        return ListItemDisabledLabelTextOpacity;
    }

    /* JADX INFO: renamed from: f */
    public final ColorSchemeKeyTokens m14340f() {
        return ListItemDisabledLeadingIconColor;
    }

    /* JADX INFO: renamed from: g */
    public final float m14341g() {
        return ListItemDisabledLeadingIconOpacity;
    }

    /* JADX INFO: renamed from: h */
    public final ColorSchemeKeyTokens m14342h() {
        return ListItemDisabledTrailingIconColor;
    }

    /* JADX INFO: renamed from: i */
    public final float m14343i() {
        return ListItemDisabledTrailingIconOpacity;
    }

    /* JADX INFO: renamed from: j */
    public final ColorSchemeKeyTokens m14344j() {
        return ListItemLabelTextColor;
    }

    /* JADX INFO: renamed from: k */
    public final TypographyKeyTokens m14345k() {
        return ListItemLabelTextFont;
    }

    /* JADX INFO: renamed from: l */
    public final ColorSchemeKeyTokens m14346l() {
        return ListItemLeadingIconColor;
    }

    /* JADX INFO: renamed from: m */
    public final float m14347m() {
        return ListItemLeadingIconSize;
    }

    /* JADX INFO: renamed from: n */
    public final float m14348n() {
        return ListItemOneLineContainerHeight;
    }

    /* JADX INFO: renamed from: o */
    public final ColorSchemeKeyTokens m14349o() {
        return ListItemOverlineColor;
    }

    /* JADX INFO: renamed from: p */
    public final TypographyKeyTokens m14350p() {
        return ListItemOverlineFont;
    }

    /* JADX INFO: renamed from: q */
    public final ColorSchemeKeyTokens m14351q() {
        return ListItemSupportingTextColor;
    }

    /* JADX INFO: renamed from: r */
    public final TypographyKeyTokens m14352r() {
        return ListItemSupportingTextFont;
    }

    /* JADX INFO: renamed from: s */
    public final float m14353s() {
        return ListItemThreeLineContainerHeight;
    }

    /* JADX INFO: renamed from: t */
    public final ColorSchemeKeyTokens m14354t() {
        return ListItemTrailingIconColor;
    }

    /* JADX INFO: renamed from: u */
    public final float m14355u() {
        return ListItemTrailingIconSize;
    }

    /* JADX INFO: renamed from: v */
    public final TypographyKeyTokens m14356v() {
        return ListItemTrailingSupportingTextFont;
    }

    /* JADX INFO: renamed from: w */
    public final float m14357w() {
        return ListItemTwoLineContainerHeight;
    }
}
