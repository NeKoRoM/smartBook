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

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u001b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0019\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001b\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u001d\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001c\u0010\u0012R\u001d\u0010\u001f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010!\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b \u0010\u0011\u001a\u0004\b \u0010\u0012R\u001d\u0010#\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b\"\u0010\bR\u001a\u0010&\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b%\u0010\bR\u001d\u0010(\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b$\u0010\bR\u001d\u0010*\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b'\u0010\bR\u001d\u0010,\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b)\u0010\bR\u001d\u0010.\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u00100\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u0010\u0011\u001a\u0004\b-\u0010\u0012R\u001a\u00102\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u00105\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b3\u0010\u0011\u001a\u0004\b4\u0010\u0012R\u0017\u00107\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b6\u0010\u0011\u001a\u0004\b1\u0010\u0012R\u001d\u00109\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b3\u0010\bR\u0017\u0010<\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010\u0011\u001a\u0004\b;\u0010\u0012R\u0017\u0010?\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010\u0011\u001a\u0004\b>\u0010\u0012R\u0017\u0010B\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b@\u0010\u0011\u001a\u0004\bA\u0010\u0012R\u0017\u0010D\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bC\u0010\u0011\u001a\u0004\b6\u0010\u0012R\u0017\u0010I\u001a\u00020E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b8\u0010HR\u0017\u0010L\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bJ\u0010\u0011\u001a\u0004\bK\u0010\u0012R\u0017\u0010N\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bM\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010P\u001a\u00020\u00148\u0006X\u0086D¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010S\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bQ\u0010\u0011\u001a\u0004\bR\u0010\u0012R\u0017\u0010V\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bT\u0010\u0011\u001a\u0004\bU\u0010\u0012R\u0017\u0010X\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\bW\u0010\u0012R\u0017\u0010Z\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bY\u0010\u0011\u001a\u0004\b:\u0010\u0012R\u001d\u0010\\\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b=\u0010\bR\u0017\u0010_\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b]\u0010\u0011\u001a\u0004\b^\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006`"}, m150671d2 = {"Landroidx/compose/material3/tokens/SuggestionChipTokens;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "a", "()F", "ContainerHeight", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "c", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "()Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ContainerShape", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "DisabledLabelTextColor", "", "e", "DisabledLabelTextOpacity", "f", "g", "DraggedContainerElevation", "getDraggedLabelTextColor", "DraggedLabelTextColor", "h", "ElevatedContainerColor", "i", "ElevatedContainerElevation", "j", "ElevatedDisabledContainerColor", CampaignEx.JSON_KEY_AD_K, "ElevatedDisabledContainerElevation", "l", "getElevatedDisabledContainerOpacity", "ElevatedDisabledContainerOpacity", "m", "ElevatedFocusContainerElevation", C13832nb.f102296q, "ElevatedHoverContainerElevation", "o", "ElevatedPressedContainerElevation", TtmlNode.TAG_P, "FlatContainerElevation", CampaignEx.JSON_KEY_AD_Q, "FlatDisabledOutlineColor", "r", "FlatDisabledOutlineOpacity", "s", "getFlatFocusOutlineColor", "FlatFocusOutlineColor", "t", "FlatOutlineColor", "u", "FlatOutlineWidth", "v", "getFocusIndicatorColor", "FocusIndicatorColor", "w", "getFocusLabelTextColor", "FocusLabelTextColor", "x", "getHoverLabelTextColor", "HoverLabelTextColor", "y", "LabelTextColor", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "z", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "()Landroidx/compose/material3/tokens/TypographyKeyTokens;", "LabelTextFont", "A", "getPressedLabelTextColor", "PressedLabelTextColor", "B", "DisabledLeadingIconColor", "C", "DisabledLeadingIconOpacity", "D", "getDraggedLeadingIconColor", "DraggedLeadingIconColor", "E", "getFocusLeadingIconColor", "FocusLeadingIconColor", "getHoverLeadingIconColor", "HoverLeadingIconColor", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "LeadingIconColor", "H", "LeadingIconSize", "I", "getPressedLeadingIconColor", "PressedLeadingIconColor", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SuggestionChipTokens {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens PressedLabelTextColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledLeadingIconColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final float DisabledLeadingIconOpacity;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DraggedLeadingIconColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusLeadingIconColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens HoverLeadingIconColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens LeadingIconColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final float LeadingIconSize;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens PressedLeadingIconColor;

    /* JADX INFO: renamed from: a */
    public static final SuggestionChipTokens f24211a = new SuggestionChipTokens();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float ContainerHeight = C1840Dp.m23553h((float) 32.0d);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final ShapeKeyTokens ContainerShape = ShapeKeyTokens.CornerSmall;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DisabledLabelTextColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float DisabledLabelTextOpacity;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float DraggedContainerElevation;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens DraggedLabelTextColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ElevatedContainerColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float ElevatedContainerElevation;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens ElevatedDisabledContainerColor;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final float ElevatedDisabledContainerElevation;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final float ElevatedDisabledContainerOpacity;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final float ElevatedFocusContainerElevation;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final float ElevatedHoverContainerElevation;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final float ElevatedPressedContainerElevation;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final float FlatContainerElevation;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlatDisabledOutlineColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final float FlatDisabledOutlineOpacity;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlatFocusOutlineColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FlatOutlineColor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final float FlatOutlineWidth;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusIndicatorColor;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens FocusLabelTextColor;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens HoverLabelTextColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final ColorSchemeKeyTokens LabelTextColor;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final TypographyKeyTokens LabelTextFont;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        DisabledLabelTextColor = colorSchemeKeyTokens;
        DisabledLabelTextOpacity = 0.38f;
        ElevationTokens elevationTokens = ElevationTokens.f23024a;
        DraggedContainerElevation = elevationTokens.m14168e();
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurfaceVariant;
        DraggedLabelTextColor = colorSchemeKeyTokens2;
        ElevatedContainerColor = ColorSchemeKeyTokens.SurfaceContainerLow;
        ElevatedContainerElevation = elevationTokens.m14165b();
        ElevatedDisabledContainerColor = colorSchemeKeyTokens;
        ElevatedDisabledContainerElevation = elevationTokens.m14164a();
        ElevatedDisabledContainerOpacity = 0.12f;
        ElevatedFocusContainerElevation = elevationTokens.m14165b();
        ElevatedHoverContainerElevation = elevationTokens.m14166c();
        ElevatedPressedContainerElevation = elevationTokens.m14165b();
        FlatContainerElevation = elevationTokens.m14164a();
        FlatDisabledOutlineColor = colorSchemeKeyTokens;
        FlatDisabledOutlineOpacity = 0.12f;
        FlatFocusOutlineColor = colorSchemeKeyTokens2;
        FlatOutlineColor = ColorSchemeKeyTokens.Outline;
        FlatOutlineWidth = C1840Dp.m23553h((float) 1.0d);
        FocusIndicatorColor = ColorSchemeKeyTokens.Secondary;
        FocusLabelTextColor = colorSchemeKeyTokens2;
        HoverLabelTextColor = colorSchemeKeyTokens2;
        LabelTextColor = colorSchemeKeyTokens2;
        LabelTextFont = TypographyKeyTokens.LabelLarge;
        PressedLabelTextColor = colorSchemeKeyTokens2;
        DisabledLeadingIconColor = colorSchemeKeyTokens;
        DisabledLeadingIconOpacity = 0.38f;
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.Primary;
        DraggedLeadingIconColor = colorSchemeKeyTokens3;
        FocusLeadingIconColor = colorSchemeKeyTokens3;
        HoverLeadingIconColor = colorSchemeKeyTokens3;
        LeadingIconColor = colorSchemeKeyTokens3;
        LeadingIconSize = C1840Dp.m23553h((float) 18.0d);
        PressedLeadingIconColor = colorSchemeKeyTokens3;
    }

    private SuggestionChipTokens() {
    }

    /* JADX INFO: renamed from: a */
    public final float m14625a() {
        return ContainerHeight;
    }

    /* JADX INFO: renamed from: b */
    public final ShapeKeyTokens m14626b() {
        return ContainerShape;
    }

    /* JADX INFO: renamed from: c */
    public final ColorSchemeKeyTokens m14627c() {
        return DisabledLabelTextColor;
    }

    /* JADX INFO: renamed from: d */
    public final float m14628d() {
        return DisabledLabelTextOpacity;
    }

    /* JADX INFO: renamed from: e */
    public final ColorSchemeKeyTokens m14629e() {
        return DisabledLeadingIconColor;
    }

    /* JADX INFO: renamed from: f */
    public final float m14630f() {
        return DisabledLeadingIconOpacity;
    }

    /* JADX INFO: renamed from: g */
    public final float m14631g() {
        return DraggedContainerElevation;
    }

    /* JADX INFO: renamed from: h */
    public final ColorSchemeKeyTokens m14632h() {
        return ElevatedContainerColor;
    }

    /* JADX INFO: renamed from: i */
    public final float m14633i() {
        return ElevatedContainerElevation;
    }

    /* JADX INFO: renamed from: j */
    public final ColorSchemeKeyTokens m14634j() {
        return ElevatedDisabledContainerColor;
    }

    /* JADX INFO: renamed from: k */
    public final float m14635k() {
        return ElevatedDisabledContainerElevation;
    }

    /* JADX INFO: renamed from: l */
    public final float m14636l() {
        return ElevatedFocusContainerElevation;
    }

    /* JADX INFO: renamed from: m */
    public final float m14637m() {
        return ElevatedHoverContainerElevation;
    }

    /* JADX INFO: renamed from: n */
    public final float m14638n() {
        return ElevatedPressedContainerElevation;
    }

    /* JADX INFO: renamed from: o */
    public final float m14639o() {
        return FlatContainerElevation;
    }

    /* JADX INFO: renamed from: p */
    public final ColorSchemeKeyTokens m14640p() {
        return FlatDisabledOutlineColor;
    }

    /* JADX INFO: renamed from: q */
    public final float m14641q() {
        return FlatDisabledOutlineOpacity;
    }

    /* JADX INFO: renamed from: r */
    public final ColorSchemeKeyTokens m14642r() {
        return FlatOutlineColor;
    }

    /* JADX INFO: renamed from: s */
    public final float m14643s() {
        return FlatOutlineWidth;
    }

    /* JADX INFO: renamed from: t */
    public final ColorSchemeKeyTokens m14644t() {
        return LabelTextColor;
    }

    /* JADX INFO: renamed from: u */
    public final TypographyKeyTokens m14645u() {
        return LabelTextFont;
    }

    /* JADX INFO: renamed from: v */
    public final ColorSchemeKeyTokens m14646v() {
        return LeadingIconColor;
    }

    /* JADX INFO: renamed from: w */
    public final float m14647w() {
        return LeadingIconSize;
    }
}
