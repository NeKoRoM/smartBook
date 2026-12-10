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
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b<\n\u0002\u0018\u0002\n\u0002\bg\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0019\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001d\u0010\u001b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001d\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0011\u001a\u0004\b\u001c\u0010\u0012R\u001d\u0010\u001f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001a\u0010!\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b \u0010\bR\u001d\u0010#\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b\"\u0010\bR\u001d\u0010%\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b$\u0010\bR\u001d\u0010'\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010)\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b&\u0010\u0011\u001a\u0004\b(\u0010\u0012R\u0017\u0010+\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b(\u0010\u0011\u001a\u0004\b*\u0010\u0012R\u001d\u0010-\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u0010/\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b,\u0010\u0011\u001a\u0004\b.\u0010\u0012R\u001a\u00101\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00103\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b0\u0010\u0011\u001a\u0004\b2\u0010\u0012R\u001a\u00105\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u00107\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b4\u0010\u0011\u001a\u0004\b6\u0010\u0012R\u001d\u00109\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b8\u0010\bR\u001d\u0010;\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b:\u0010\bR\u001d\u0010=\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b<\u0010\bR\u001d\u0010?\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b>\u0010\bR\u001d\u0010A\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010D\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bB\u0010\u0011\u001a\u0004\bC\u0010\u0012R\u001d\u0010G\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010I\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bH\u0010\u0011\u001a\u0004\bB\u0010\u0012R\u001d\u0010K\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\bE\u0010\bR\u001d\u0010N\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bL\u0010\u0006\u001a\u0004\bM\u0010\bR\u0017\u0010P\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\bO\u0010\u0012R\u0017\u0010U\u001a\u00020Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bJ\u0010TR\u0017\u0010X\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bV\u0010\u0011\u001a\u0004\bW\u0010\u0012R\u0017\u0010[\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bY\u0010\u0011\u001a\u0004\bZ\u0010\u0012R\u0017\u0010^\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\\\u0010\u0011\u001a\u0004\b]\u0010\u0012R\u0017\u0010`\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b_\u0010\u0011\u001a\u0004\bL\u0010\u0012R\u0017\u0010c\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\ba\u0010\u0011\u001a\u0004\bb\u0010\u0012R\u0017\u0010f\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bd\u0010\u0011\u001a\u0004\be\u0010\u0012R\u0017\u0010i\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bg\u0010\u0011\u001a\u0004\bh\u0010\u0012R\u0017\u0010l\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bj\u0010\u0011\u001a\u0004\bk\u0010\u0012R\u0017\u0010n\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bm\u0010\u0011\u001a\u0004\bR\u0010\u0012R\u0017\u0010q\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bo\u0010\u0011\u001a\u0004\bp\u0010\u0012R\u001d\u0010s\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\br\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010u\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bt\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010w\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\bv\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010z\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bx\u0010\u0011\u001a\u0004\by\u0010\u0012R\u0017\u0010}\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b{\u0010\u0011\u001a\u0004\b|\u0010\u0012R\u0018\u0010\u0080\u0001\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b~\u0010\u0011\u001a\u0004\b\u007f\u0010\u0012R\u0019\u0010\u0082\u0001\u001a\u00020\u000f8\u0006¢\u0006\r\n\u0005\b\u0081\u0001\u0010\u0011\u001a\u0004\b\u0006\u0010\u0012R\u001a\u0010\u0085\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0011\u001a\u0005\b\u0084\u0001\u0010\u0012R\u001a\u0010\u0088\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010\u0011\u001a\u0005\b\u0087\u0001\u0010\u0012R\u001a\u0010\u008b\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u0011\u001a\u0005\b\u008a\u0001\u0010\u0012R\u001a\u0010\u008e\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u0011\u001a\u0005\b\u008d\u0001\u0010\u0012R\u0019\u0010\u0090\u0001\u001a\u00020\u000f8\u0006¢\u0006\r\n\u0005\b\u008f\u0001\u0010\u0011\u001a\u0004\bV\u0010\u0012R\u001a\u0010\u0093\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010\u0011\u001a\u0005\b\u0092\u0001\u0010\u0012R\u001a\u0010\u0096\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010\u0011\u001a\u0005\b\u0095\u0001\u0010\u0012R\u001d\u0010\u0099\u0001\u001a\u00020\u00148\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010\u0006\u001a\u0005\b\u0098\u0001\u0010\bR\u001a\u0010\u009c\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\u0011\u001a\u0005\b\u009b\u0001\u0010\u0012R\u001a\u0010\u009f\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010\u0011\u001a\u0005\b\u009e\u0001\u0010\u0012R\u001a\u0010¢\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b \u0001\u0010\u0011\u001a\u0005\b¡\u0001\u0010\u0012R\u001a\u0010¥\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010\u0011\u001a\u0005\b¤\u0001\u0010\u0012R\u001a\u0010¨\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b¦\u0001\u0010\u0011\u001a\u0005\b§\u0001\u0010\u0012R\u001a\u0010«\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b©\u0001\u0010\u0011\u001a\u0005\bª\u0001\u0010\u0012R\u001a\u0010®\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b¬\u0001\u0010\u0011\u001a\u0005\b\u00ad\u0001\u0010\u0012R\u001a\u0010±\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b¯\u0001\u0010\u0011\u001a\u0005\b°\u0001\u0010\u0012R\u001a\u0010´\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b²\u0001\u0010\u0011\u001a\u0005\b³\u0001\u0010\u0012R\u001a\u0010·\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\bµ\u0001\u0010\u0011\u001a\u0005\b¶\u0001\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¸\u0001"}, m150671d2 = {"Landroidx/compose/material3/tokens/FilterChipTokens;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "a", "()F", "ContainerHeight", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "c", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ContainerShape", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "DisabledLabelTextColor", "", "e", "DisabledLabelTextOpacity", "f", "g", "DraggedContainerElevation", "h", "ElevatedContainerElevation", "i", "ElevatedDisabledContainerColor", "j", "ElevatedDisabledContainerElevation", CampaignEx.JSON_KEY_AD_K, "ElevatedDisabledContainerOpacity", "l", "ElevatedFocusContainerElevation", "m", "ElevatedHoverContainerElevation", C13832nb.f102296q, "ElevatedPressedContainerElevation", "o", "ElevatedSelectedContainerColor", TtmlNode.TAG_P, "ElevatedUnselectedContainerColor", CampaignEx.JSON_KEY_AD_Q, "FlatContainerElevation", "r", "FlatDisabledSelectedContainerColor", "s", "FlatDisabledSelectedContainerOpacity", "t", "FlatDisabledUnselectedOutlineColor", "u", "FlatDisabledUnselectedOutlineOpacity", "v", "FlatSelectedContainerColor", "w", "FlatSelectedFocusContainerElevation", "x", "FlatSelectedHoverContainerElevation", "y", "FlatSelectedOutlineWidth", "z", "FlatSelectedPressedContainerElevation", "getFlatUnselectedFocusContainerElevation-D9Ej5fM", "FlatUnselectedFocusContainerElevation", "A", "getFlatUnselectedFocusOutlineColor", "FlatUnselectedFocusOutlineColor", "B", "getFlatUnselectedHoverContainerElevation-D9Ej5fM", "FlatUnselectedHoverContainerElevation", "C", "FlatUnselectedOutlineColor", "D", "FlatUnselectedOutlineWidth", "E", "getFlatUnselectedPressedContainerElevation-D9Ej5fM", "FlatUnselectedPressedContainerElevation", "getFocusIndicatorColor", "FocusIndicatorColor", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;", "LabelTextFont", "H", "getSelectedDraggedLabelTextColor", "SelectedDraggedLabelTextColor", "I", "getSelectedFocusLabelTextColor", "SelectedFocusLabelTextColor", "J", "getSelectedHoverLabelTextColor", "SelectedHoverLabelTextColor", "K", "SelectedLabelTextColor", "L", "getSelectedPressedLabelTextColor", "SelectedPressedLabelTextColor", "M", "getUnselectedDraggedLabelTextColor", "UnselectedDraggedLabelTextColor", "N", "getUnselectedFocusLabelTextColor", "UnselectedFocusLabelTextColor", "O", "getUnselectedHoverLabelTextColor", "UnselectedHoverLabelTextColor", "P", "UnselectedLabelTextColor", "Q", "getUnselectedPressedLabelTextColor", "UnselectedPressedLabelTextColor", "R", "IconSize", "S", "DisabledLeadingIconColor", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "DisabledLeadingIconOpacity", "U", "getSelectedDraggedLeadingIconColor", "SelectedDraggedLeadingIconColor", "V", "getSelectedFocusLeadingIconColor", "SelectedFocusLeadingIconColor", "W", "getSelectedHoverLeadingIconColor", "SelectedHoverLeadingIconColor", "X", "SelectedLeadingIconColor", "Y", "getSelectedPressedLeadingIconColor", "SelectedPressedLeadingIconColor", "Z", "getUnselectedDraggedLeadingIconColor", "UnselectedDraggedLeadingIconColor", "a0", "getUnselectedFocusLeadingIconColor", "UnselectedFocusLeadingIconColor", "b0", "getUnselectedHoverLeadingIconColor", "UnselectedHoverLeadingIconColor", "c0", "UnselectedLeadingIconColor", "d0", "getUnselectedPressedLeadingIconColor", "UnselectedPressedLeadingIconColor", "e0", "getDisabledTrailingIconColor", "DisabledTrailingIconColor", "f0", "getDisabledTrailingIconOpacity", "DisabledTrailingIconOpacity", "g0", "getSelectedDraggedTrailingIconColor", "SelectedDraggedTrailingIconColor", "h0", "getSelectedFocusTrailingIconColor", "SelectedFocusTrailingIconColor", "i0", "getSelectedHoverTrailingIconColor", "SelectedHoverTrailingIconColor", "j0", "getSelectedPressedTrailingIconColor", "SelectedPressedTrailingIconColor", "k0", "getSelectedTrailingIconColor", "SelectedTrailingIconColor", "l0", "getUnselectedDraggedTrailingIconColor", "UnselectedDraggedTrailingIconColor", "m0", "getUnselectedFocusTrailingIconColor", "UnselectedFocusTrailingIconColor", "n0", "getUnselectedHoverTrailingIconColor", "UnselectedHoverTrailingIconColor", "o0", "getUnselectedPressedTrailingIconColor", "UnselectedPressedTrailingIconColor", "p0", "getUnselectedTrailingIconColor", "UnselectedTrailingIconColor", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FilterChipTokens {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlatUnselectedFocusOutlineColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final float FlatUnselectedHoverContainerElevation;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlatUnselectedOutlineColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final float FlatUnselectedOutlineWidth;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final float FlatUnselectedPressedContainerElevation;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusIndicatorColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final TypographyKeyTokens LabelTextFont;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedDraggedLabelTextColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedFocusLabelTextColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedHoverLabelTextColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedLabelTextColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedPressedLabelTextColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedDraggedLabelTextColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedFocusLabelTextColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedHoverLabelTextColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedLabelTextColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedPressedLabelTextColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledLeadingIconColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final float DisabledLeadingIconOpacity;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedDraggedLeadingIconColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedFocusLeadingIconColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedHoverLeadingIconColor;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedLeadingIconColor;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedPressedLeadingIconColor;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedDraggedLeadingIconColor;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedFocusLeadingIconColor;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedHoverLeadingIconColor;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedLeadingIconColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledLabelTextColor;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedPressedLeadingIconColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float DisabledLabelTextOpacity;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledTrailingIconColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float DraggedContainerElevation;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private static final float DisabledTrailingIconOpacity;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final float ElevatedContainerElevation;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedDraggedTrailingIconColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ElevatedDisabledContainerColor;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedFocusTrailingIconColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float ElevatedDisabledContainerElevation;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedHoverTrailingIconColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final float ElevatedDisabledContainerOpacity;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedPressedTrailingIconColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final float ElevatedFocusContainerElevation;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SelectedTrailingIconColor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final float ElevatedHoverContainerElevation;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedDraggedTrailingIconColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final float ElevatedPressedContainerElevation;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedFocusTrailingIconColor;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ElevatedSelectedContainerColor;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedHoverTrailingIconColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ElevatedUnselectedContainerColor;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedPressedTrailingIconColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final float FlatContainerElevation;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens UnselectedTrailingIconColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlatDisabledSelectedContainerColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final float FlatDisabledSelectedContainerOpacity;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlatDisabledUnselectedOutlineColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final float FlatDisabledUnselectedOutlineOpacity;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlatSelectedContainerColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final float FlatSelectedFocusContainerElevation;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final float FlatSelectedHoverContainerElevation;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final float FlatSelectedOutlineWidth;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final float FlatSelectedPressedContainerElevation;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final float FlatUnselectedFocusContainerElevation;

    /* JADX INFO: renamed from: a */
    public static final FilterChipTokens f23393a = new FilterChipTokens();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float ContainerHeight = C1840Dp.m23553h((float) 32.0d);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final ShapeKeyTokens ContainerShape = ShapeKeyTokens.CornerSmall;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        DisabledLabelTextColor = colorSchemeKeyTokens;
        DisabledLabelTextOpacity = 0.38f;
        ElevationTokens elevationTokens = ElevationTokens.f23024a;
        DraggedContainerElevation = elevationTokens.m14168e();
        ElevatedContainerElevation = elevationTokens.m14165b();
        ElevatedDisabledContainerColor = colorSchemeKeyTokens;
        ElevatedDisabledContainerElevation = elevationTokens.m14164a();
        ElevatedDisabledContainerOpacity = 0.12f;
        ElevatedFocusContainerElevation = elevationTokens.m14165b();
        ElevatedHoverContainerElevation = elevationTokens.m14166c();
        ElevatedPressedContainerElevation = elevationTokens.m14165b();
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.SecondaryContainer;
        ElevatedSelectedContainerColor = colorSchemeKeyTokens2;
        ElevatedUnselectedContainerColor = ColorSchemeKeyTokens.SurfaceContainerLow;
        FlatContainerElevation = elevationTokens.m14164a();
        FlatDisabledSelectedContainerColor = colorSchemeKeyTokens;
        FlatDisabledSelectedContainerOpacity = 0.12f;
        FlatDisabledUnselectedOutlineColor = colorSchemeKeyTokens;
        FlatDisabledUnselectedOutlineOpacity = 0.12f;
        FlatSelectedContainerColor = colorSchemeKeyTokens2;
        FlatSelectedFocusContainerElevation = elevationTokens.m14164a();
        FlatSelectedHoverContainerElevation = elevationTokens.m14165b();
        FlatSelectedOutlineWidth = C1840Dp.m23553h((float) 0.0d);
        FlatSelectedPressedContainerElevation = elevationTokens.m14164a();
        FlatUnselectedFocusContainerElevation = elevationTokens.m14164a();
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.OnSurfaceVariant;
        FlatUnselectedFocusOutlineColor = colorSchemeKeyTokens3;
        FlatUnselectedHoverContainerElevation = elevationTokens.m14164a();
        FlatUnselectedOutlineColor = ColorSchemeKeyTokens.Outline;
        FlatUnselectedOutlineWidth = C1840Dp.m23553h((float) 1.0d);
        FlatUnselectedPressedContainerElevation = elevationTokens.m14164a();
        FocusIndicatorColor = ColorSchemeKeyTokens.Secondary;
        LabelTextFont = TypographyKeyTokens.LabelLarge;
        ColorSchemeKeyTokens colorSchemeKeyTokens4 = ColorSchemeKeyTokens.OnSecondaryContainer;
        SelectedDraggedLabelTextColor = colorSchemeKeyTokens4;
        SelectedFocusLabelTextColor = colorSchemeKeyTokens4;
        SelectedHoverLabelTextColor = colorSchemeKeyTokens4;
        SelectedLabelTextColor = colorSchemeKeyTokens4;
        SelectedPressedLabelTextColor = colorSchemeKeyTokens4;
        UnselectedDraggedLabelTextColor = colorSchemeKeyTokens3;
        UnselectedFocusLabelTextColor = colorSchemeKeyTokens3;
        UnselectedHoverLabelTextColor = colorSchemeKeyTokens3;
        UnselectedLabelTextColor = colorSchemeKeyTokens3;
        UnselectedPressedLabelTextColor = colorSchemeKeyTokens3;
        IconSize = C1840Dp.m23553h((float) 18.0d);
        DisabledLeadingIconColor = colorSchemeKeyTokens;
        DisabledLeadingIconOpacity = 0.38f;
        SelectedDraggedLeadingIconColor = colorSchemeKeyTokens4;
        SelectedFocusLeadingIconColor = colorSchemeKeyTokens4;
        SelectedHoverLeadingIconColor = colorSchemeKeyTokens4;
        SelectedLeadingIconColor = colorSchemeKeyTokens4;
        SelectedPressedLeadingIconColor = colorSchemeKeyTokens4;
        ColorSchemeKeyTokens colorSchemeKeyTokens5 = ColorSchemeKeyTokens.Primary;
        UnselectedDraggedLeadingIconColor = colorSchemeKeyTokens5;
        UnselectedFocusLeadingIconColor = colorSchemeKeyTokens5;
        UnselectedHoverLeadingIconColor = colorSchemeKeyTokens5;
        UnselectedLeadingIconColor = colorSchemeKeyTokens5;
        UnselectedPressedLeadingIconColor = colorSchemeKeyTokens5;
        DisabledTrailingIconColor = colorSchemeKeyTokens;
        DisabledTrailingIconOpacity = 0.38f;
        SelectedDraggedTrailingIconColor = colorSchemeKeyTokens4;
        SelectedFocusTrailingIconColor = colorSchemeKeyTokens4;
        SelectedHoverTrailingIconColor = colorSchemeKeyTokens4;
        SelectedPressedTrailingIconColor = colorSchemeKeyTokens4;
        SelectedTrailingIconColor = colorSchemeKeyTokens4;
        UnselectedDraggedTrailingIconColor = colorSchemeKeyTokens3;
        UnselectedFocusTrailingIconColor = colorSchemeKeyTokens3;
        UnselectedHoverTrailingIconColor = colorSchemeKeyTokens3;
        UnselectedPressedTrailingIconColor = colorSchemeKeyTokens3;
        UnselectedTrailingIconColor = colorSchemeKeyTokens3;
    }

    private FilterChipTokens() {
    }

    /* JADX INFO: renamed from: A */
    public final ColorSchemeKeyTokens m14274A() {
        return FlatUnselectedOutlineColor;
    }

    /* JADX INFO: renamed from: B */
    public final float m14275B() {
        return FlatUnselectedOutlineWidth;
    }

    /* JADX INFO: renamed from: C */
    public final float m14276C() {
        return IconSize;
    }

    /* JADX INFO: renamed from: D */
    public final TypographyKeyTokens m14277D() {
        return LabelTextFont;
    }

    /* JADX INFO: renamed from: E */
    public final ColorSchemeKeyTokens m14278E() {
        return SelectedLabelTextColor;
    }

    /* JADX INFO: renamed from: F */
    public final ColorSchemeKeyTokens m14279F() {
        return SelectedLeadingIconColor;
    }

    /* JADX INFO: renamed from: G */
    public final ColorSchemeKeyTokens m14280G() {
        return UnselectedLabelTextColor;
    }

    /* JADX INFO: renamed from: H */
    public final ColorSchemeKeyTokens m14281H() {
        return UnselectedLeadingIconColor;
    }

    /* JADX INFO: renamed from: a */
    public final float m14282a() {
        return ContainerHeight;
    }

    /* JADX INFO: renamed from: b */
    public final ShapeKeyTokens m14283b() {
        return ContainerShape;
    }

    /* JADX INFO: renamed from: c */
    public final ColorSchemeKeyTokens m14284c() {
        return DisabledLabelTextColor;
    }

    /* JADX INFO: renamed from: d */
    public final float m14285d() {
        return DisabledLabelTextOpacity;
    }

    /* JADX INFO: renamed from: e */
    public final ColorSchemeKeyTokens m14286e() {
        return DisabledLeadingIconColor;
    }

    /* JADX INFO: renamed from: f */
    public final float m14287f() {
        return DisabledLeadingIconOpacity;
    }

    /* JADX INFO: renamed from: g */
    public final float m14288g() {
        return DraggedContainerElevation;
    }

    /* JADX INFO: renamed from: h */
    public final float m14289h() {
        return ElevatedContainerElevation;
    }

    /* JADX INFO: renamed from: i */
    public final ColorSchemeKeyTokens m14290i() {
        return ElevatedDisabledContainerColor;
    }

    /* JADX INFO: renamed from: j */
    public final float m14291j() {
        return ElevatedDisabledContainerElevation;
    }

    /* JADX INFO: renamed from: k */
    public final float m14292k() {
        return ElevatedDisabledContainerOpacity;
    }

    /* JADX INFO: renamed from: l */
    public final float m14293l() {
        return ElevatedFocusContainerElevation;
    }

    /* JADX INFO: renamed from: m */
    public final float m14294m() {
        return ElevatedHoverContainerElevation;
    }

    /* JADX INFO: renamed from: n */
    public final float m14295n() {
        return ElevatedPressedContainerElevation;
    }

    /* JADX INFO: renamed from: o */
    public final ColorSchemeKeyTokens m14296o() {
        return ElevatedSelectedContainerColor;
    }

    /* JADX INFO: renamed from: p */
    public final ColorSchemeKeyTokens m14297p() {
        return ElevatedUnselectedContainerColor;
    }

    /* JADX INFO: renamed from: q */
    public final float m14298q() {
        return FlatContainerElevation;
    }

    /* JADX INFO: renamed from: r */
    public final ColorSchemeKeyTokens m14299r() {
        return FlatDisabledSelectedContainerColor;
    }

    /* JADX INFO: renamed from: s */
    public final float m14300s() {
        return FlatDisabledSelectedContainerOpacity;
    }

    /* JADX INFO: renamed from: t */
    public final ColorSchemeKeyTokens m14301t() {
        return FlatDisabledUnselectedOutlineColor;
    }

    /* JADX INFO: renamed from: u */
    public final float m14302u() {
        return FlatDisabledUnselectedOutlineOpacity;
    }

    /* JADX INFO: renamed from: v */
    public final ColorSchemeKeyTokens m14303v() {
        return FlatSelectedContainerColor;
    }

    /* JADX INFO: renamed from: w */
    public final float m14304w() {
        return FlatSelectedFocusContainerElevation;
    }

    /* JADX INFO: renamed from: x */
    public final float m14305x() {
        return FlatSelectedHoverContainerElevation;
    }

    /* JADX INFO: renamed from: y */
    public final float m14306y() {
        return FlatSelectedOutlineWidth;
    }

    /* JADX INFO: renamed from: z */
    public final float m14307z() {
        return FlatSelectedPressedContainerElevation;
    }
}
