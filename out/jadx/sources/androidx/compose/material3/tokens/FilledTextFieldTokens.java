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

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\bs\n\u0002\u0018\u0002\n\u0002\b \bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000f\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001d\u0010\u001d\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010 \u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u001a\u0010&\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b%\u0010\u000eR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010*\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u001a\u0010.\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010\f\u001a\u0004\b!\u0010\u000eR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b$\u0010\bR\u001a\u00102\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b'\u0010\u000eR\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b)\u0010\bR\u001a\u00106\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b5\u0010\f\u001a\u0004\b+\u0010\u000eR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b-\u0010\bR\u001a\u0010:\u001a\u00020\u001e8\u0006X\u0086D¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b/\u0010\u000eR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b3\u0010\bR\u0017\u0010D\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\bC\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010P\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bO\u0010\bR\u0017\u0010S\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bR\u0010\bR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bU\u0010\bR\u0017\u0010X\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\bW\u0010\bR\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bZ\u0010\bR\u0017\u0010^\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\\\u0010\u0006\u001a\u0004\b]\u0010\bR\u0017\u0010a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\b`\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u0010e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010g\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bf\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010i\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bh\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010k\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\b=\u0010\bR\u0017\u0010m\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bl\u0010\u0006\u001a\u0004\b@\u0010\bR\u001d\u0010p\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bn\u0010\f\u001a\u0004\bo\u0010\u000eR\u0017\u0010r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bs\u0010\u0006\u001a\u0004\bE\u0010\bR\u0017\u0010v\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bu\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010x\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bw\u0010\u0006\u001a\u0004\bK\u0010\bR\u0017\u0010z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\by\u0010\u0006\u001a\u0004\bN\u0010\bR\u0017\u0010}\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\b|\u0010\bR\u001e\u0010\u0080\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b~\u0010\f\u001a\u0004\b\u007f\u0010\u000eR\u001a\u0010\u0083\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\u0006\u001a\u0005\b\u0082\u0001\u0010\bR\u001a\u0010\u0086\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0006\u001a\u0005\b\u0085\u0001\u0010\bR\u001a\u0010\u0089\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u0006\u001a\u0005\b\u0088\u0001\u0010\bR\u001a\u0010\u008c\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u0006\u001a\u0005\b\u008b\u0001\u0010\bR\u001a\u0010\u008f\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u0006\u001a\u0005\b\u008e\u0001\u0010\bR\u0019\u0010\u0091\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0090\u0001\u0010\u0006\u001a\u0004\bQ\u0010\bR\u001d\u0010\u0097\u0001\u001a\u00030\u0092\u00018\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\u0099\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0098\u0001\u0010\u0006\u001a\u0004\bT\u0010\bR\u0019\u0010\u009b\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u009a\u0001\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0019\u0010\u009d\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u009c\u0001\u0010\u0006\u001a\u0004\bY\u0010\bR\u0019\u0010\u009f\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u009e\u0001\u0010\u0006\u001a\u0004\b\\\u0010\bR\u001d\u0010¢\u0001\u001a\u00030\u0092\u00018\u0006¢\u0006\u0010\n\u0006\b \u0001\u0010\u0094\u0001\u001a\u0006\b¡\u0001\u0010\u0096\u0001R\u0019\u0010¤\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b£\u0001\u0010\u0006\u001a\u0004\b_\u0010\bR \u0010§\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¥\u0001\u0010\f\u001a\u0005\b¦\u0001\u0010\u000eR\u0019\u0010©\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b¨\u0001\u0010\u0006\u001a\u0004\bb\u0010\bR\u001d\u0010¬\u0001\u001a\u00030\u0092\u00018\u0006¢\u0006\u0010\n\u0006\bª\u0001\u0010\u0094\u0001\u001a\u0006\b«\u0001\u0010\u0096\u0001R\u0019\u0010®\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u00ad\u0001\u0010\u0006\u001a\u0004\bd\u0010\bR \u0010±\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b¯\u0001\u0010\f\u001a\u0005\b°\u0001\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006²\u0001"}, m150671d2 = {"Landroidx/compose/material3/tokens/FilledTextFieldTokens;", "", "<init>", "()V", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "a", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ActiveIndicatorColor", "Landroidx/compose/ui/unit/Dp;", "c", "F", "getActiveIndicatorHeight-D9Ej5fM", "()F", "ActiveIndicatorHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "CaretColor", "e", "ContainerColor", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "f", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ContainerShape", "g", "DisabledActiveIndicatorColor", "h", "getDisabledActiveIndicatorHeight-D9Ej5fM", "DisabledActiveIndicatorHeight", "", "i", "DisabledActiveIndicatorOpacity", "j", "getDisabledContainerColor", "DisabledContainerColor", CampaignEx.JSON_KEY_AD_K, "getDisabledContainerOpacity", "DisabledContainerOpacity", "l", "DisabledInputColor", "m", "DisabledInputOpacity", C13832nb.f102296q, "DisabledLabelColor", "o", "DisabledLabelOpacity", TtmlNode.TAG_P, "DisabledLeadingIconColor", CampaignEx.JSON_KEY_AD_Q, "DisabledLeadingIconOpacity", "r", "DisabledSupportingColor", "s", "DisabledSupportingOpacity", "t", "DisabledTrailingIconColor", "u", "DisabledTrailingIconOpacity", "v", "ErrorActiveIndicatorColor", "w", "getErrorFocusActiveIndicatorColor", "ErrorFocusActiveIndicatorColor", "x", "ErrorFocusCaretColor", "y", "getErrorFocusInputColor", "ErrorFocusInputColor", "z", "getErrorFocusLabelColor", "ErrorFocusLabelColor", "A", "getErrorFocusLeadingIconColor", "ErrorFocusLeadingIconColor", "B", "getErrorFocusSupportingColor", "ErrorFocusSupportingColor", "C", "getErrorFocusTrailingIconColor", "ErrorFocusTrailingIconColor", "D", "getErrorHoverActiveIndicatorColor", "ErrorHoverActiveIndicatorColor", "E", "getErrorHoverInputColor", "ErrorHoverInputColor", "getErrorHoverLabelColor", "ErrorHoverLabelColor", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "getErrorHoverLeadingIconColor", "ErrorHoverLeadingIconColor", "H", "getErrorHoverSupportingColor", "ErrorHoverSupportingColor", "I", "getErrorHoverTrailingIconColor", "ErrorHoverTrailingIconColor", "J", "ErrorInputColor", "K", "ErrorLabelColor", "L", "ErrorLeadingIconColor", "M", "ErrorSupportingColor", "N", "ErrorTrailingIconColor", "O", "FocusActiveIndicatorColor", "P", "getFocusActiveIndicatorHeight-D9Ej5fM", "FocusActiveIndicatorHeight", "Q", "FocusInputColor", "R", "FocusLabelColor", "S", "FocusLeadingIconColor", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "FocusSupportingColor", "U", "FocusTrailingIconColor", "V", "getHoverActiveIndicatorColor", "HoverActiveIndicatorColor", "W", "getHoverActiveIndicatorHeight-D9Ej5fM", "HoverActiveIndicatorHeight", "X", "getHoverInputColor", "HoverInputColor", "Y", "getHoverLabelColor", "HoverLabelColor", "Z", "getHoverLeadingIconColor", "HoverLeadingIconColor", "a0", "getHoverSupportingColor", "HoverSupportingColor", "b0", "getHoverTrailingIconColor", "HoverTrailingIconColor", "c0", "InputColor", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "d0", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "getInputFont", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;", "InputFont", "e0", "InputPlaceholderColor", "f0", "InputPrefixColor", "g0", "InputSuffixColor", "h0", "LabelColor", "i0", "getLabelFont", "LabelFont", "j0", "LeadingIconColor", "k0", "getLeadingIconSize-D9Ej5fM", "LeadingIconSize", "l0", "SupportingColor", "m0", "getSupportingFont", "SupportingFont", "n0", "TrailingIconColor", "o0", "getTrailingIconSize-D9Ej5fM", "TrailingIconSize", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FilledTextFieldTokens {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorFocusLeadingIconColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorFocusSupportingColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorFocusTrailingIconColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorHoverActiveIndicatorColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorHoverInputColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorHoverLabelColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorHoverLeadingIconColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorHoverSupportingColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorHoverTrailingIconColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorInputColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorLabelColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorLeadingIconColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorSupportingColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorTrailingIconColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusActiveIndicatorColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final float FocusActiveIndicatorHeight;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusInputColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusLabelColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusLeadingIconColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusSupportingColor;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusTrailingIconColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens HoverActiveIndicatorColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final float HoverActiveIndicatorHeight;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens HoverInputColor;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens HoverLabelColor;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens HoverLeadingIconColor;

    /* JADX INFO: renamed from: a */
    public static final FilledTextFieldTokens f23279a = new FilledTextFieldTokens();

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens HoverSupportingColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ActiveIndicatorColor;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens HoverTrailingIconColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float ActiveIndicatorHeight;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InputColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens CaretColor;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private static final TypographyKeyTokens InputFont;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ContainerColor;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InputPlaceholderColor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final ShapeKeyTokens ContainerShape;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InputPrefixColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledActiveIndicatorColor;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens InputSuffixColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final float DisabledActiveIndicatorHeight;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens LabelColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float DisabledActiveIndicatorOpacity;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private static final TypographyKeyTokens LabelFont;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledContainerColor;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens LeadingIconColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final float DisabledContainerOpacity;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private static final float LeadingIconSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledInputColor;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens SupportingColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final float DisabledInputOpacity;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private static final TypographyKeyTokens SupportingFont;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledLabelColor;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens TrailingIconColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final float DisabledLabelOpacity;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private static final float TrailingIconSize;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledLeadingIconColor;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final float DisabledLeadingIconOpacity;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledSupportingColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final float DisabledSupportingOpacity;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledTrailingIconColor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final float DisabledTrailingIconOpacity;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorActiveIndicatorColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorFocusActiveIndicatorColor;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorFocusCaretColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorFocusInputColor;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ErrorFocusLabelColor;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurfaceVariant;
        ActiveIndicatorColor = colorSchemeKeyTokens;
        float f3 = (float) 1.0d;
        ActiveIndicatorHeight = C1840Dp.m23553h(f3);
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.Primary;
        CaretColor = colorSchemeKeyTokens2;
        ContainerColor = ColorSchemeKeyTokens.SurfaceContainerHighest;
        ContainerShape = ShapeKeyTokens.CornerExtraSmallTop;
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.OnSurface;
        DisabledActiveIndicatorColor = colorSchemeKeyTokens3;
        DisabledActiveIndicatorHeight = C1840Dp.m23553h(f3);
        DisabledActiveIndicatorOpacity = 0.38f;
        DisabledContainerColor = colorSchemeKeyTokens3;
        DisabledContainerOpacity = 0.04f;
        DisabledInputColor = colorSchemeKeyTokens3;
        DisabledInputOpacity = 0.38f;
        DisabledLabelColor = colorSchemeKeyTokens3;
        DisabledLabelOpacity = 0.38f;
        DisabledLeadingIconColor = colorSchemeKeyTokens3;
        DisabledLeadingIconOpacity = 0.38f;
        DisabledSupportingColor = colorSchemeKeyTokens3;
        DisabledSupportingOpacity = 0.38f;
        DisabledTrailingIconColor = colorSchemeKeyTokens3;
        DisabledTrailingIconOpacity = 0.38f;
        ColorSchemeKeyTokens colorSchemeKeyTokens4 = ColorSchemeKeyTokens.Error;
        ErrorActiveIndicatorColor = colorSchemeKeyTokens4;
        ErrorFocusActiveIndicatorColor = colorSchemeKeyTokens4;
        ErrorFocusCaretColor = colorSchemeKeyTokens4;
        ErrorFocusInputColor = colorSchemeKeyTokens3;
        ErrorFocusLabelColor = colorSchemeKeyTokens4;
        ErrorFocusLeadingIconColor = colorSchemeKeyTokens;
        ErrorFocusSupportingColor = colorSchemeKeyTokens4;
        ErrorFocusTrailingIconColor = colorSchemeKeyTokens4;
        ColorSchemeKeyTokens colorSchemeKeyTokens5 = ColorSchemeKeyTokens.OnErrorContainer;
        ErrorHoverActiveIndicatorColor = colorSchemeKeyTokens5;
        ErrorHoverInputColor = colorSchemeKeyTokens3;
        ErrorHoverLabelColor = colorSchemeKeyTokens5;
        ErrorHoverLeadingIconColor = colorSchemeKeyTokens;
        ErrorHoverSupportingColor = colorSchemeKeyTokens4;
        ErrorHoverTrailingIconColor = colorSchemeKeyTokens5;
        ErrorInputColor = colorSchemeKeyTokens3;
        ErrorLabelColor = colorSchemeKeyTokens4;
        ErrorLeadingIconColor = colorSchemeKeyTokens;
        ErrorSupportingColor = colorSchemeKeyTokens4;
        ErrorTrailingIconColor = colorSchemeKeyTokens4;
        FocusActiveIndicatorColor = colorSchemeKeyTokens2;
        FocusActiveIndicatorHeight = C1840Dp.m23553h((float) 2.0d);
        FocusInputColor = colorSchemeKeyTokens3;
        FocusLabelColor = colorSchemeKeyTokens2;
        FocusLeadingIconColor = colorSchemeKeyTokens;
        FocusSupportingColor = colorSchemeKeyTokens;
        FocusTrailingIconColor = colorSchemeKeyTokens;
        HoverActiveIndicatorColor = colorSchemeKeyTokens3;
        HoverActiveIndicatorHeight = C1840Dp.m23553h(f3);
        HoverInputColor = colorSchemeKeyTokens3;
        HoverLabelColor = colorSchemeKeyTokens;
        HoverLeadingIconColor = colorSchemeKeyTokens;
        HoverSupportingColor = colorSchemeKeyTokens;
        HoverTrailingIconColor = colorSchemeKeyTokens;
        InputColor = colorSchemeKeyTokens3;
        TypographyKeyTokens typographyKeyTokens = TypographyKeyTokens.BodyLarge;
        InputFont = typographyKeyTokens;
        InputPlaceholderColor = colorSchemeKeyTokens;
        InputPrefixColor = colorSchemeKeyTokens;
        InputSuffixColor = colorSchemeKeyTokens;
        LabelColor = colorSchemeKeyTokens;
        LabelFont = typographyKeyTokens;
        LeadingIconColor = colorSchemeKeyTokens;
        float f4 = (float) 24.0d;
        LeadingIconSize = C1840Dp.m23553h(f4);
        SupportingColor = colorSchemeKeyTokens;
        SupportingFont = TypographyKeyTokens.BodySmall;
        TrailingIconColor = colorSchemeKeyTokens;
        TrailingIconSize = C1840Dp.m23553h(f4);
    }

    private FilledTextFieldTokens() {
    }

    /* JADX INFO: renamed from: A */
    public final ColorSchemeKeyTokens m14218A() {
        return FocusLeadingIconColor;
    }

    /* JADX INFO: renamed from: B */
    public final ColorSchemeKeyTokens m14219B() {
        return FocusSupportingColor;
    }

    /* JADX INFO: renamed from: C */
    public final ColorSchemeKeyTokens m14220C() {
        return FocusTrailingIconColor;
    }

    /* JADX INFO: renamed from: D */
    public final ColorSchemeKeyTokens m14221D() {
        return InputColor;
    }

    /* JADX INFO: renamed from: E */
    public final ColorSchemeKeyTokens m14222E() {
        return InputPlaceholderColor;
    }

    /* JADX INFO: renamed from: F */
    public final ColorSchemeKeyTokens m14223F() {
        return InputPrefixColor;
    }

    /* JADX INFO: renamed from: G */
    public final ColorSchemeKeyTokens m14224G() {
        return InputSuffixColor;
    }

    /* JADX INFO: renamed from: H */
    public final ColorSchemeKeyTokens m14225H() {
        return LabelColor;
    }

    /* JADX INFO: renamed from: I */
    public final ColorSchemeKeyTokens m14226I() {
        return LeadingIconColor;
    }

    /* JADX INFO: renamed from: J */
    public final ColorSchemeKeyTokens m14227J() {
        return SupportingColor;
    }

    /* JADX INFO: renamed from: K */
    public final ColorSchemeKeyTokens m14228K() {
        return TrailingIconColor;
    }

    /* JADX INFO: renamed from: a */
    public final ColorSchemeKeyTokens m14229a() {
        return ActiveIndicatorColor;
    }

    /* JADX INFO: renamed from: b */
    public final ColorSchemeKeyTokens m14230b() {
        return CaretColor;
    }

    /* JADX INFO: renamed from: c */
    public final ColorSchemeKeyTokens m14231c() {
        return ContainerColor;
    }

    /* JADX INFO: renamed from: d */
    public final ShapeKeyTokens m14232d() {
        return ContainerShape;
    }

    /* JADX INFO: renamed from: e */
    public final ColorSchemeKeyTokens m14233e() {
        return DisabledActiveIndicatorColor;
    }

    /* JADX INFO: renamed from: f */
    public final float m14234f() {
        return DisabledActiveIndicatorOpacity;
    }

    /* JADX INFO: renamed from: g */
    public final ColorSchemeKeyTokens m14235g() {
        return DisabledInputColor;
    }

    /* JADX INFO: renamed from: h */
    public final float m14236h() {
        return DisabledInputOpacity;
    }

    /* JADX INFO: renamed from: i */
    public final ColorSchemeKeyTokens m14237i() {
        return DisabledLabelColor;
    }

    /* JADX INFO: renamed from: j */
    public final float m14238j() {
        return DisabledLabelOpacity;
    }

    /* JADX INFO: renamed from: k */
    public final ColorSchemeKeyTokens m14239k() {
        return DisabledLeadingIconColor;
    }

    /* JADX INFO: renamed from: l */
    public final float m14240l() {
        return DisabledLeadingIconOpacity;
    }

    /* JADX INFO: renamed from: m */
    public final ColorSchemeKeyTokens m14241m() {
        return DisabledSupportingColor;
    }

    /* JADX INFO: renamed from: n */
    public final float m14242n() {
        return DisabledSupportingOpacity;
    }

    /* JADX INFO: renamed from: o */
    public final ColorSchemeKeyTokens m14243o() {
        return DisabledTrailingIconColor;
    }

    /* JADX INFO: renamed from: p */
    public final float m14244p() {
        return DisabledTrailingIconOpacity;
    }

    /* JADX INFO: renamed from: q */
    public final ColorSchemeKeyTokens m14245q() {
        return ErrorActiveIndicatorColor;
    }

    /* JADX INFO: renamed from: r */
    public final ColorSchemeKeyTokens m14246r() {
        return ErrorFocusCaretColor;
    }

    /* JADX INFO: renamed from: s */
    public final ColorSchemeKeyTokens m14247s() {
        return ErrorInputColor;
    }

    /* JADX INFO: renamed from: t */
    public final ColorSchemeKeyTokens m14248t() {
        return ErrorLabelColor;
    }

    /* JADX INFO: renamed from: u */
    public final ColorSchemeKeyTokens m14249u() {
        return ErrorLeadingIconColor;
    }

    /* JADX INFO: renamed from: v */
    public final ColorSchemeKeyTokens m14250v() {
        return ErrorSupportingColor;
    }

    /* JADX INFO: renamed from: w */
    public final ColorSchemeKeyTokens m14251w() {
        return ErrorTrailingIconColor;
    }

    /* JADX INFO: renamed from: x */
    public final ColorSchemeKeyTokens m14252x() {
        return FocusActiveIndicatorColor;
    }

    /* JADX INFO: renamed from: y */
    public final ColorSchemeKeyTokens m14253y() {
        return FocusInputColor;
    }

    /* JADX INFO: renamed from: z */
    public final ColorSchemeKeyTokens m14254z() {
        return FocusLabelColor;
    }
}
