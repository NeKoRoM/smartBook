package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.internal.TextFieldType;
import androidx.compose.material3.tokens.OutlinedTextFieldTokens;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.text.input.VisualTransformation;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u009e\u0002\u0010'\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00120\u0017¢\u0006\u0002\b\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0015\b\u0002\u0010\u001d\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001e\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010 \u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010!\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\"\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010#\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017¢\u0006\u0002\b\u00182\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020$2\u0013\b\u0002\u0010&\u001a\r\u0012\u0004\u0012\u00020\u00120\u0017¢\u0006\u0002\b\u0018H\u0007¢\u0006\u0004\b'\u0010(J8\u0010-\u001a\u00020$2\b\b\u0002\u0010)\u001a\u00020\u000f2\b\b\u0002\u0010*\u001a\u00020\u000f2\b\b\u0002\u0010+\u001a\u00020\u000f2\b\b\u0002\u0010,\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0007¢\u0006\u0004\b/\u00100JÂ\u0003\u0010^\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u0002012\b\b\u0002\u00104\u001a\u0002012\b\b\u0002\u00105\u001a\u0002012\b\b\u0002\u00106\u001a\u0002012\b\b\u0002\u00107\u001a\u0002012\b\b\u0002\u00108\u001a\u0002012\b\b\u0002\u00109\u001a\u0002012\b\b\u0002\u0010:\u001a\u0002012\b\b\u0002\u0010;\u001a\u0002012\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<2\b\b\u0002\u0010>\u001a\u0002012\b\b\u0002\u0010?\u001a\u0002012\b\b\u0002\u0010@\u001a\u0002012\b\b\u0002\u0010A\u001a\u0002012\b\b\u0002\u0010B\u001a\u0002012\b\b\u0002\u0010C\u001a\u0002012\b\b\u0002\u0010D\u001a\u0002012\b\b\u0002\u0010E\u001a\u0002012\b\b\u0002\u0010F\u001a\u0002012\b\b\u0002\u0010G\u001a\u0002012\b\b\u0002\u0010H\u001a\u0002012\b\b\u0002\u0010I\u001a\u0002012\b\b\u0002\u0010J\u001a\u0002012\b\b\u0002\u0010K\u001a\u0002012\b\b\u0002\u0010L\u001a\u0002012\b\b\u0002\u0010M\u001a\u0002012\b\b\u0002\u0010N\u001a\u0002012\b\b\u0002\u0010O\u001a\u0002012\b\b\u0002\u0010P\u001a\u0002012\b\b\u0002\u0010Q\u001a\u0002012\b\b\u0002\u0010R\u001a\u0002012\b\b\u0002\u0010S\u001a\u0002012\b\b\u0002\u0010T\u001a\u0002012\b\b\u0002\u0010U\u001a\u0002012\b\b\u0002\u0010V\u001a\u0002012\b\b\u0002\u0010W\u001a\u0002012\b\b\u0002\u0010X\u001a\u0002012\b\b\u0002\u0010Y\u001a\u0002012\b\b\u0002\u0010Z\u001a\u0002012\b\b\u0002\u0010[\u001a\u0002012\b\b\u0002\u0010\\\u001a\u0002012\b\b\u0002\u0010]\u001a\u000201H\u0007ø\u0001\u0000¢\u0006\u0004\b^\u0010_JR\u0010`\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b`\u0010aR\u001d\u0010e\u001a\u00020\u000f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b`\u0010b\u001a\u0004\bc\u0010dR\u001d\u0010g\u001a\u00020\u000f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b'\u0010b\u001a\u0004\bf\u0010dR\u001d\u0010i\u001a\u00020\u000f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b/\u0010b\u001a\u0004\bh\u0010dR\u001d\u0010k\u001a\u00020\u000f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b^\u0010b\u001a\u0004\bj\u0010dR\u0011\u0010\u000e\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0018\u0010q\u001a\u00020\u000b*\u00020n8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010p\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006r"}, m150671d2 = {"Landroidx/compose/material3/OutlinedTextFieldDefaults;", "", "<init>", "()V", "", "enabled", "isError", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/material3/TextFieldColors;", "colors", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/unit/Dp;", "focusedBorderThickness", "unfocusedBorderThickness", "", "a", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "", "value", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "innerTextField", "singleLine", "Landroidx/compose/ui/text/input/VisualTransformation;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "container", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "start", "top", TtmlNode.END, "bottom", "f", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "Landroidx/compose/ui/graphics/Color;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "selectionColors", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "e", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIIII)Landroidx/compose/material3/TextFieldColors;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "F", "j", "()F", "MinHeight", CampaignEx.JSON_KEY_AD_K, "MinWidth", "m", "UnfocusedBorderThickness", "i", "FocusedBorderThickness", "l", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/material3/ColorScheme;", "h", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "defaultOutlinedTextFieldColors", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class OutlinedTextFieldDefaults {

    /* JADX INFO: renamed from: a */
    public static final OutlinedTextFieldDefaults f19197a = new OutlinedTextFieldDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float MinHeight = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float MinWidth = C1840Dp.m23553h(280);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float UnfocusedBorderThickness = C1840Dp.m23553h(1);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float FocusedBorderThickness = C1840Dp.m23553h(2);

    private OutlinedTextFieldDefaults() {
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ PaddingValues m12335g(OutlinedTextFieldDefaults outlinedTextFieldDefaults, float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = TextFieldImplKt.m13875r();
        }
        if ((i3 & 2) != 0) {
            f4 = TextFieldImplKt.m13875r();
        }
        if ((i3 & 4) != 0) {
            f5 = TextFieldImplKt.m13875r();
        }
        if ((i3 & 8) != 0) {
            f6 = TextFieldImplKt.m13875r();
        }
        return outlinedTextFieldDefaults.m12341f(f3, f4, f5, f6);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x011a  */
    /* JADX WARN: Code duplicated, block: B:106:0x012b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0158  */
    /* JADX WARN: Code duplicated, block: B:125:0x015b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0160  */
    /* JADX WARN: Code duplicated, block: B:131:0x016f  */
    /* JADX WARN: Code duplicated, block: B:134:0x017c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0185  */
    /* JADX WARN: Code duplicated, block: B:138:0x0191  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:144:0x021f  */
    /* JADX WARN: Code duplicated, block: B:148:0x022b  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x00fa  */
    /* JADX INFO: renamed from: a */
    public final void m12336a(final boolean z2, final boolean z3, final InteractionSource interactionSource, Modifier modifier, TextFieldColors textFieldColors, Shape shape, float f3, float f4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        TextFieldColors textFieldColors2;
        Shape shapeM12346l;
        float f5;
        float f6;
        int i6;
        Modifier modifier3;
        float f7;
        float f8;
        Modifier modifier4;
        Composer composer2;
        final Shape shape2;
        final TextFieldColors textFieldColors3;
        final Modifier modifier5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i7;
        Composer composerMo14944y = composer.mo14944y(1035477640);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14938s(z3) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(interactionSource) ? 256 : 128;
        }
        int i8 = i4 & 8;
        if (i8 == 0) {
            if ((i3 & 3072) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? C13781a.f101803n : 1024;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    textFieldColors2 = textFieldColors;
                    if (composerMo14944y.mo14935p(textFieldColors2)) {
                        i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i7;
                } else {
                    textFieldColors2 = textFieldColors;
                }
                i7 = Segment.SIZE;
                i5 |= i7;
            } else {
                textFieldColors2 = textFieldColors;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    shapeM12346l = shape;
                    int i9 = composerMo14944y.mo14935p(shapeM12346l) ? 131072 : 65536;
                    i5 |= i9;
                } else {
                    shapeM12346l = shape;
                }
                i5 |= i9;
            } else {
                shapeM12346l = shape;
            }
            if ((1572864 & i3) == 0) {
                if ((i4 & 64) == 0) {
                    f5 = f3;
                    int i10 = composerMo14944y.mo14939t(f5) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                    i5 |= i10;
                } else {
                    f5 = f3;
                }
                i5 |= i10;
            } else {
                f5 = f3;
            }
            if ((12582912 & i3) == 0) {
                if ((i4 & 128) == 0) {
                    f6 = f4;
                    int i11 = composerMo14944y.mo14939t(f6) ? 8388608 : 4194304;
                    i5 |= i11;
                } else {
                    f6 = f4;
                }
                i5 |= i11;
            } else {
                f6 = f4;
            }
            if ((i4 & 256) != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i6 = 67108864;
                } else {
                    i6 = 33554432;
                }
                i5 |= i6;
            }
            if ((38347923 & i5) == 38347922 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i8 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 16) != 0) {
                        TextFieldColors textFieldColorsM12339d = m12339d(composerMo14944y, (i5 >> 24) & 14);
                        i5 &= -57345;
                        textFieldColors2 = textFieldColorsM12339d;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        shapeM12346l = f19197a.m12346l(composerMo14944y, 6);
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                        f5 = FocusedBorderThickness;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                        modifier4 = modifier3;
                        f8 = UnfocusedBorderThickness;
                        f7 = f5;
                    } else {
                        f7 = f5;
                        f8 = f6;
                        modifier4 = modifier3;
                    }
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                    }
                    if ((i4 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    if ((i4 & 128) != 0) {
                        i5 &= -29360129;
                    }
                    f7 = f5;
                    f8 = f6;
                    modifier4 = modifier2;
                }
                TextFieldColors textFieldColors4 = textFieldColors2;
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1035477640, i5, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:776)");
                }
                int i12 = i5 >> 6;
                boolean zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(interactionSource, composerMo14944y, i12 & 14).getValue()).booleanValue();
                Shape shape3 = shapeM12346l;
                Modifier modifier6 = modifier4;
                State stateM13865h = TextFieldImplKt.m13865h(z2, z3, zBooleanValue, textFieldColors4, f7, f8, composerMo14944y, ((i5 >> 3) & 7168) | (i5 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i12) | (i12 & 458752));
                composer2 = composerMo14944y;
                final State stateM3128a = SingleValueAnimationKt.m3128a(textFieldColors4.m13104a(z2, z3, zBooleanValue), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
                BoxKt.m5073a(TextFieldImplKt.m13878u(BorderKt.m3907e(modifier6, (BorderStroke) stateM13865h.getValue(), shape3), new C1291x758e63df(new PropertyReference0Impl(stateM3128a) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((State) this.receiver).getValue();
                    }
                }), shape3), composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape2 = shape3;
                textFieldColors3 = textFieldColors4;
                modifier5 = modifier6;
            } else {
                composerMo14944y.mo14930k();
                f7 = f5;
                f8 = f6;
                textFieldColors3 = textFieldColors2;
                shape2 = shapeM12346l;
                modifier5 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final float f9 = f7;
                final float f10 = f8;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12348b(Composer composer3, int i13) {
                        this.f19202g.m12336a(z2, z3, interactionSource, modifier5, textFieldColors3, shape2, f9, f10, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12348b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        modifier2 = modifier;
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                textFieldColors2 = textFieldColors;
                if (composerMo14944y.mo14935p(textFieldColors2)) {
                    i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i7;
            } else {
                textFieldColors2 = textFieldColors;
            }
            i7 = Segment.SIZE;
            i5 |= i7;
        } else {
            textFieldColors2 = textFieldColors;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                shapeM12346l = shape;
                if (composerMo14944y.mo14935p(shapeM12346l)) {
                }
                i5 |= i9;
            } else {
                shapeM12346l = shape;
            }
            i5 |= i9;
        } else {
            shapeM12346l = shape;
        }
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                f5 = f3;
                if (composerMo14944y.mo14939t(f5)) {
                }
                i5 |= i10;
            } else {
                f5 = f3;
            }
            i5 |= i10;
        } else {
            f5 = f3;
        }
        if ((12582912 & i3) == 0) {
            if ((i4 & 128) == 0) {
                f6 = f4;
                if (composerMo14944y.mo14939t(f6)) {
                }
                i5 |= i11;
            } else {
                f6 = f4;
            }
            i5 |= i11;
        } else {
            f6 = f4;
        }
        if ((i4 & 256) != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i6 = 67108864;
            } else {
                i6 = 33554432;
            }
            i5 |= i6;
        }
        if ((38347923 & i5) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 16) != 0) {
                    TextFieldColors textFieldColorsM12339d2 = m12339d(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -57345;
                    textFieldColors2 = textFieldColorsM12339d2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    shapeM12346l = f19197a.m12346l(composerMo14944y, 6);
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    f5 = FocusedBorderThickness;
                }
                if ((i4 & 128) != 0) {
                    i5 &= -29360129;
                    modifier4 = modifier3;
                    f8 = UnfocusedBorderThickness;
                    f7 = f5;
                } else {
                    f7 = f5;
                    f8 = f6;
                    modifier4 = modifier3;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 16) != 0) {
                    TextFieldColors textFieldColorsM12339d3 = m12339d(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -57345;
                    textFieldColors2 = textFieldColorsM12339d3;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    shapeM12346l = f19197a.m12346l(composerMo14944y, 6);
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    f5 = FocusedBorderThickness;
                }
                if ((i4 & 128) != 0) {
                    i5 &= -29360129;
                    modifier4 = modifier3;
                    f8 = UnfocusedBorderThickness;
                    f7 = f5;
                } else {
                    f7 = f5;
                    f8 = f6;
                    modifier4 = modifier3;
                }
            }
            TextFieldColors textFieldColors5 = textFieldColors2;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1035477640, i5, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:776)");
            }
            int i13 = i5 >> 6;
            boolean zBooleanValue2 = ((Boolean) FocusInteractionKt.m4962a(interactionSource, composerMo14944y, i13 & 14).getValue()).booleanValue();
            Shape shape4 = shapeM12346l;
            Modifier modifier7 = modifier4;
            State stateM13865h2 = TextFieldImplKt.m13865h(z2, z3, zBooleanValue2, textFieldColors5, f7, f8, composerMo14944y, ((i5 >> 3) & 7168) | (i5 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i13) | (i13 & 458752));
            composer2 = composerMo14944y;
            final Object stateM3128a2 = SingleValueAnimationKt.m3128a(textFieldColors5.m13104a(z2, z3, zBooleanValue2), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
            BoxKt.m5073a(TextFieldImplKt.m13878u(BorderKt.m3907e(modifier7, (BorderStroke) stateM13865h2.getValue(), shape4), new C1291x758e63df(new PropertyReference0Impl(stateM3128a2) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((State) this.receiver).getValue();
                }
            }), shape4), composer2, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shape2 = shape4;
            textFieldColors3 = textFieldColors5;
            modifier5 = modifier7;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 16) != 0) {
                    TextFieldColors textFieldColorsM12339d4 = m12339d(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -57345;
                    textFieldColors2 = textFieldColorsM12339d4;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    shapeM12346l = f19197a.m12346l(composerMo14944y, 6);
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    f5 = FocusedBorderThickness;
                }
                if ((i4 & 128) != 0) {
                    i5 &= -29360129;
                    modifier4 = modifier3;
                    f8 = UnfocusedBorderThickness;
                    f7 = f5;
                } else {
                    f7 = f5;
                    f8 = f6;
                    modifier4 = modifier3;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 16) != 0) {
                    TextFieldColors textFieldColorsM12339d5 = m12339d(composerMo14944y, (i5 >> 24) & 14);
                    i5 &= -57345;
                    textFieldColors2 = textFieldColorsM12339d5;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    shapeM12346l = f19197a.m12346l(composerMo14944y, 6);
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                    f5 = FocusedBorderThickness;
                }
                if ((i4 & 128) != 0) {
                    i5 &= -29360129;
                    modifier4 = modifier3;
                    f8 = UnfocusedBorderThickness;
                    f7 = f5;
                } else {
                    f7 = f5;
                    f8 = f6;
                    modifier4 = modifier3;
                }
            }
            TextFieldColors textFieldColors6 = textFieldColors2;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1035477640, i5, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:776)");
            }
            int i14 = i5 >> 6;
            boolean zBooleanValue3 = ((Boolean) FocusInteractionKt.m4962a(interactionSource, composerMo14944y, i14 & 14).getValue()).booleanValue();
            Shape shape5 = shapeM12346l;
            Modifier modifier8 = modifier4;
            State stateM13865h3 = TextFieldImplKt.m13865h(z2, z3, zBooleanValue3, textFieldColors6, f7, f8, composerMo14944y, ((i5 >> 3) & 7168) | (i5 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i14) | (i14 & 458752));
            composer2 = composerMo14944y;
            final Object stateM3128a3 = SingleValueAnimationKt.m3128a(textFieldColors6.m13104a(z2, z3, zBooleanValue3), AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer2, 48, 12);
            BoxKt.m5073a(TextFieldImplKt.m13878u(BorderKt.m3907e(modifier8, (BorderStroke) stateM13865h3.getValue(), shape5), new C1291x758e63df(new PropertyReference0Impl(stateM3128a3) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((State) this.receiver).getValue();
                }
            }), shape5), composer2, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shape2 = shape5;
            textFieldColors3 = textFieldColors6;
            modifier5 = modifier8;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final float f11 = f7;
            final float f12 = f8;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12348b(Composer composer3, int i15) {
                    this.f19202g.m12336a(z2, z3, interactionSource, modifier5, textFieldColors3, shape2, f11, f12, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12348b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12337b(final boolean z2, final boolean z3, final InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f3, float f4, Composer composer, final int i3, final int i4) {
        int i5;
        TextFieldColors textFieldColorsM12339d;
        Shape shapeM12346l;
        float f5;
        float f6;
        final TextFieldColors textFieldColors2;
        final Shape shape2;
        final float f7;
        final float f8;
        int i6;
        Composer composerMo14944y = composer.mo14944y(1461761386);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14938s(z3) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(interactionSource) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                textFieldColorsM12339d = textFieldColors;
                int i7 = composerMo14944y.mo14935p(textFieldColorsM12339d) ? C13781a.f101803n : 1024;
                i5 |= i7;
            } else {
                textFieldColorsM12339d = textFieldColors;
            }
            i5 |= i7;
        } else {
            textFieldColorsM12339d = textFieldColors;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                shapeM12346l = shape;
                if (composerMo14944y.mo14935p(shapeM12346l)) {
                    i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i6;
            } else {
                shapeM12346l = shape;
            }
            i6 = Segment.SIZE;
            i5 |= i6;
        } else {
            shapeM12346l = shape;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                f5 = f3;
                int i8 = composerMo14944y.mo14939t(f5) ? 131072 : 65536;
                i5 |= i8;
            } else {
                f5 = f3;
            }
            i5 |= i8;
        } else {
            f5 = f3;
        }
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                f6 = f4;
                int i9 = composerMo14944y.mo14939t(f6) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                i5 |= i9;
            } else {
                f6 = f4;
            }
            i5 |= i9;
        } else {
            f6 = f4;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            i5 |= composerMo14944y.mo14935p(this) ? 8388608 : 4194304;
        }
        if ((4793491 & i5) == 4793490 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            shape2 = shapeM12346l;
            f7 = f5;
            f8 = f6;
            textFieldColors2 = textFieldColorsM12339d;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                if ((i4 & 8) != 0) {
                    textFieldColorsM12339d = m12339d(composerMo14944y, (i5 >> 21) & 14);
                    i5 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    shapeM12346l = f19197a.m12346l(composerMo14944y, 6);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    f5 = FocusedBorderThickness;
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    f6 = UnfocusedBorderThickness;
                    i5 &= -3670017;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                }
            }
            TextFieldColors textFieldColors3 = textFieldColorsM12339d;
            Shape shape3 = shapeM12346l;
            float f9 = f5;
            float f10 = f6;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1461761386, i5, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.ContainerBox (TextFieldDefaults.kt:1179)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            int i10 = (i5 & 14) | 3072 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i5 & 896);
            int i11 = i5 << 3;
            m12336a(z2, z3, interactionSource, companion, textFieldColors3, shape3, f9, f10, composerMo14944y, i10 | (57344 & i11) | (458752 & i11) | (3670016 & i11) | (29360128 & i11) | (i11 & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            textFieldColors2 = textFieldColors3;
            shape2 = shape3;
            f7 = f9;
            f8 = f10;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$ContainerBox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12349b(Composer composer2, int i12) {
                    this.f19213g.m12337b(z2, z3, interactionSource, textFieldColors2, shape2, f7, f8, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12349b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0133  */
    /* JADX WARN: Code duplicated, block: B:104:0x0136  */
    /* JADX WARN: Code duplicated, block: B:108:0x013e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0143  */
    /* JADX WARN: Code duplicated, block: B:111:0x0149  */
    /* JADX WARN: Code duplicated, block: B:113:0x014f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0152  */
    /* JADX WARN: Code duplicated, block: B:116:0x0157  */
    /* JADX WARN: Code duplicated, block: B:119:0x015d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0162  */
    /* JADX WARN: Code duplicated, block: B:123:0x0168  */
    /* JADX WARN: Code duplicated, block: B:125:0x016e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0171  */
    /* JADX WARN: Code duplicated, block: B:130:0x017a  */
    /* JADX WARN: Code duplicated, block: B:132:0x017f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0183  */
    /* JADX WARN: Code duplicated, block: B:136:0x018b  */
    /* JADX WARN: Code duplicated, block: B:137:0x018e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0196  */
    /* JADX WARN: Code duplicated, block: B:143:0x019b  */
    /* JADX WARN: Code duplicated, block: B:145:0x019f  */
    /* JADX WARN: Code duplicated, block: B:147:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01af  */
    /* JADX WARN: Code duplicated, block: B:153:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:156:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:161:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:163:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:166:0x01db  */
    /* JADX WARN: Code duplicated, block: B:168:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:171:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:172:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:174:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:176:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:177:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:181:0x0202  */
    /* JADX WARN: Code duplicated, block: B:182:0x0205  */
    /* JADX WARN: Code duplicated, block: B:184:0x0209  */
    /* JADX WARN: Code duplicated, block: B:186:0x020f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0212  */
    /* JADX WARN: Code duplicated, block: B:191:0x0220  */
    /* JADX WARN: Code duplicated, block: B:197:0x024b  */
    /* JADX WARN: Code duplicated, block: B:199:0x0252  */
    /* JADX WARN: Code duplicated, block: B:209:0x0287 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x0289  */
    /* JADX WARN: Code duplicated, block: B:211:0x028b  */
    /* JADX WARN: Code duplicated, block: B:214:0x0290  */
    /* JADX WARN: Code duplicated, block: B:215:0x0292  */
    /* JADX WARN: Code duplicated, block: B:217:0x0296  */
    /* JADX WARN: Code duplicated, block: B:218:0x0298  */
    /* JADX WARN: Code duplicated, block: B:220:0x029c  */
    /* JADX WARN: Code duplicated, block: B:221:0x029e  */
    /* JADX WARN: Code duplicated, block: B:223:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:224:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:226:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:227:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:229:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:230:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:233:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:236:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:237:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:240:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:241:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:244:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:246:0x0321  */
    /* JADX WARN: Code duplicated, block: B:249:0x0337  */
    /* JADX WARN: Code duplicated, block: B:252:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:256:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:258:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x0104  */
    /* JADX WARN: Code duplicated, block: B:89:0x0109  */
    /* JADX WARN: Code duplicated, block: B:91:0x010f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115  */
    /* JADX WARN: Code duplicated, block: B:94:0x0118  */
    /* JADX WARN: Code duplicated, block: B:98:0x0122  */
    /* JADX WARN: Code duplicated, block: B:99:0x0127  */
    /* JADX INFO: renamed from: c */
    public final void m12338c(final String str, final Function2 function2, final boolean z2, final boolean z3, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z4, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function10, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        final boolean z5;
        Function2 function11;
        Function2 function12;
        Function2 function13;
        Function2 function14;
        Function2 function15;
        Function2 function16;
        Function2 function17;
        final TextFieldColors textFieldColorsM12339d;
        PaddingValues paddingValuesM12335g;
        Function2 function18;
        Function2 function19;
        Function2 function20;
        int i33;
        boolean z6;
        PaddingValues paddingValues2;
        final Function2 function21;
        final PaddingValues paddingValues3;
        final Function2 function22;
        final TextFieldColors textFieldColors2;
        final Function2 function23;
        final Function2 function24;
        final Function2 function25;
        final Function2 function26;
        final Function2 function27;
        final Function2 function28;
        final boolean z7;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i34;
        Composer composerMo14944y = composer.mo14944y(-350442135);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) == 0) {
            if ((i3 & 48) == 0) {
                i6 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
            }
            if ((i5 & 4) != 0) {
                i6 |= 384;
            } else if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14938s(z2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i6 |= i7;
            }
            if ((i5 & 8) != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 16;
                i10 = Segment.SIZE;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(visualTransformation)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i6 |= i11;
                    }
                    if ((i5 & 32) != 0) {
                        i6 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(interactionSource)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 64;
                    if (i13 != 0) {
                        i6 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z4)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        i6 |= 12582912;
                    } else if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i5 & 256;
                    if (i17 != 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i6 |= i18;
                    }
                    i19 = i5 & 512;
                    if (i19 != 0) {
                        i6 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i20 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i20 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i20;
                    }
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    i24 = i5 & C13781a.f101803n;
                    if (i24 != 0) {
                        i22 |= 48;
                    } else if ((i4 & 48) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i25 = 32;
                        } else {
                            i25 = 16;
                        }
                        i22 |= i25;
                    }
                    i26 = i22;
                    i27 = i5 & 4096;
                    if (i27 != 0) {
                        if ((i4 & 384) == 0) {
                            if (composerMo14944y.mo14911N(function8)) {
                                i28 = 256;
                            } else {
                                i28 = 128;
                            }
                            i26 |= i28;
                        }
                        i29 = i5 & Segment.SIZE;
                        if (i29 != 0) {
                            if ((i4 & 3072) == 0) {
                                i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                            }
                            if ((i4 & 24576) != 0) {
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0 && composerMo14944y.mo14935p(textFieldColors)) {
                                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                                }
                                i26 |= i10;
                            }
                            if ((i4 & 196608) != 0) {
                                if ((i5 & 32768) == 0 || !composerMo14944y.mo14935p(paddingValues)) {
                                    i34 = 65536;
                                } else {
                                    i34 = 131072;
                                }
                                i26 |= i34;
                            }
                            i30 = i5 & 65536;
                            if (i30 != 0) {
                                i26 |= 1572864;
                            } else if ((i4 & 1572864) == 0) {
                                if (composerMo14944y.mo14911N(function10)) {
                                    i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                                } else {
                                    i31 = 524288;
                                }
                                i26 |= i31;
                            }
                            if ((i5 & 131072) != 0) {
                                i26 |= 12582912;
                            } else if ((i4 & 12582912) == 0) {
                                if (composerMo14944y.mo14935p(this)) {
                                    i32 = 8388608;
                                } else {
                                    i32 = 4194304;
                                }
                                i26 |= i32;
                            }
                            if ((i6 & 306783379) != 306783378 && (4793491 & i26) == 4793490 && composerMo14944y.mo14921b()) {
                                composerMo14944y.mo14930k();
                                z7 = z4;
                                function28 = function3;
                                function23 = function4;
                                function26 = function5;
                                function21 = function6;
                                function27 = function7;
                                function22 = function8;
                                function24 = function9;
                                textFieldColors2 = textFieldColors;
                                paddingValues3 = paddingValues;
                                function25 = function10;
                            } else {
                                composerMo14944y.mo14912O();
                                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                    if (i13 != 0) {
                                        z5 = false;
                                    } else {
                                        z5 = z4;
                                    }
                                    if (i15 != 0) {
                                        function11 = null;
                                    } else {
                                        function11 = function3;
                                    }
                                    if (i17 != 0) {
                                        function12 = null;
                                    } else {
                                        function12 = function4;
                                    }
                                    if (i19 != 0) {
                                        function13 = null;
                                    } else {
                                        function13 = function5;
                                    }
                                    if (i21 != 0) {
                                        function14 = null;
                                    } else {
                                        function14 = function6;
                                    }
                                    if (i24 != 0) {
                                        function15 = null;
                                    } else {
                                        function15 = function7;
                                    }
                                    if (i27 != 0) {
                                        function16 = null;
                                    } else {
                                        function16 = function8;
                                    }
                                    function17 = i29 == 0 ? function9 : null;
                                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                        i26 &= -57345;
                                    } else {
                                        textFieldColorsM12339d = textFieldColors;
                                    }
                                    if ((i5 & 32768) != 0) {
                                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                        i26 &= -458753;
                                    } else {
                                        paddingValuesM12335g = paddingValues;
                                    }
                                    function18 = function13;
                                    if (i30 != 0) {
                                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(2);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m12350b(Composer composer2, int i35) {
                                                if ((i35 & 3) == 2 && composer2.mo14921b()) {
                                                    composer2.mo14930k();
                                                    return;
                                                }
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15078S(-1448570018, i35, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                                }
                                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                                if (ComposerKt.m15069J()) {
                                                    ComposerKt.m15077R();
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.f175455a;
                                            }
                                        }, composerMo14944y, 54);
                                        function15 = function15;
                                        function19 = function14;
                                        function20 = composableLambdaM16516e;
                                    } else {
                                        function19 = function14;
                                        function20 = function10;
                                    }
                                    i33 = i26;
                                    z6 = z5;
                                    paddingValues2 = paddingValuesM12335g;
                                } else {
                                    composerMo14944y.mo14930k();
                                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                        i26 &= -57345;
                                    }
                                    if ((32768 & i5) != 0) {
                                        i26 &= -458753;
                                    }
                                    z6 = z4;
                                    function11 = function3;
                                    function12 = function4;
                                    function18 = function5;
                                    function19 = function6;
                                    function15 = function7;
                                    function16 = function8;
                                    function17 = function9;
                                    textFieldColorsM12339d = textFieldColors;
                                    function20 = function10;
                                    i33 = i26;
                                    paddingValues2 = paddingValues;
                                }
                                composerMo14944y.mo14903F();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                                }
                                int i35 = i6 << 3;
                                int i36 = i6 >> 3;
                                int i37 = i6 >> 9;
                                int i38 = i33 << 21;
                                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i35 & 896) | (i35 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i36 & 7168) | (i37 & 57344) | (i37 & 458752) | (i37 & 3670016) | (i38 & 29360128) | (i38 & 234881024) | (i38 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i37 & 7168) | (57344 & i36) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                                function21 = function19;
                                paddingValues3 = paddingValues2;
                                function22 = function16;
                                textFieldColors2 = textFieldColorsM12339d;
                                function23 = function12;
                                function24 = function17;
                                function25 = function20;
                                function26 = function18;
                                function27 = function15;
                                function28 = function11;
                                z7 = z6;
                            }
                            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                            if (scopeUpdateScopeMo14898A != null) {
                                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12351b(Composer composer2, int i39) {
                                        this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12351b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        }
                        i26 |= 3072;
                        if ((i4 & 24576) != 0) {
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            i26 |= i10;
                        }
                        if ((i4 & 196608) != 0) {
                            if ((i5 & 32768) == 0) {
                                i34 = 65536;
                            } else {
                                i34 = 65536;
                            }
                            i26 |= i34;
                        }
                        i30 = i5 & 65536;
                        if (i30 != 0) {
                            i26 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function10)) {
                                i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i31 = 524288;
                            }
                            i26 |= i31;
                        }
                        if ((i5 & 131072) != 0) {
                            i26 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(this)) {
                                i32 = 8388608;
                            } else {
                                i32 = 4194304;
                            }
                            i26 |= i32;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i39) {
                                            if ((i39 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i39, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e2;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i39) {
                                            if ((i39 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i39, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e3;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i39 = i6 << 3;
                            int i310 = i6 >> 3;
                            int i311 = i6 >> 9;
                            int i312 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i39 & 896) | (i39 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i310 & 7168) | (i311 & 57344) | (i311 & 458752) | (i311 & 3670016) | (i312 & 29360128) | (i312 & 234881024) | (i312 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311 & 7168) | (57344 & i310) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e4 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i313) {
                                            if ((i313 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i313, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e4;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e5 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i313) {
                                            if ((i313 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i313, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e5;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i313 = i6 << 3;
                            int i314 = i6 >> 3;
                            int i315 = i6 >> 9;
                            int i316 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i313 & 896) | (i313 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i314 & 7168) | (i315 & 57344) | (i315 & 458752) | (i315 & 3670016) | (i316 & 29360128) | (i316 & 234881024) | (i316 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i315 & 7168) | (57344 & i314) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12351b(Composer composer2, int i317) {
                                    this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12351b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i26 |= 384;
                    i29 = i5 & Segment.SIZE;
                    if (i29 != 0) {
                        if ((i4 & 3072) == 0) {
                            i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                        }
                        if ((i4 & 24576) != 0) {
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            i26 |= i10;
                        }
                        if ((i4 & 196608) != 0) {
                            if ((i5 & 32768) == 0) {
                                i34 = 65536;
                            } else {
                                i34 = 65536;
                            }
                            i26 |= i34;
                        }
                        i30 = i5 & 65536;
                        if (i30 != 0) {
                            i26 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function10)) {
                                i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i31 = 524288;
                            }
                            i26 |= i31;
                        }
                        if ((i5 & 131072) != 0) {
                            i26 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(this)) {
                                i32 = 8388608;
                            } else {
                                i32 = 4194304;
                            }
                            i26 |= i32;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e6 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i317) {
                                            if ((i317 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i317, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e6;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e7 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i317) {
                                            if ((i317 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i317, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e7;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i317 = i6 << 3;
                            int i318 = i6 >> 3;
                            int i319 = i6 >> 9;
                            int i3110 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i317 & 896) | (i317 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i318 & 7168) | (i319 & 57344) | (i319 & 458752) | (i319 & 3670016) | (i3110 & 29360128) | (i3110 & 234881024) | (i3110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i319 & 7168) | (57344 & i318) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e8 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i3111) {
                                            if ((i3111 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i3111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e8;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e9 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i3111) {
                                            if ((i3111 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i3111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e9;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i3111 = i6 << 3;
                            int i3112 = i6 >> 3;
                            int i3113 = i6 >> 9;
                            int i3114 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111 & 896) | (i3111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3112 & 7168) | (i3113 & 57344) | (i3113 & 458752) | (i3113 & 3670016) | (i3114 & 29360128) | (i3114 & 234881024) | (i3114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3113 & 7168) | (57344 & i3112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12351b(Composer composer2, int i3115) {
                                    this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12351b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i26 |= 3072;
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e10 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3115) {
                                        if ((i3115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e10;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3115) {
                                        if ((i3115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i3115 = i6 << 3;
                        int i3116 = i6 >> 3;
                        int i3117 = i6 >> 9;
                        int i3118 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3115 & 896) | (i3115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3116 & 7168) | (i3117 & 57344) | (i3117 & 458752) | (i3117 & 3670016) | (i3118 & 29360128) | (i3118 & 234881024) | (i3118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3117 & 7168) | (57344 & i3116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e12 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3119) {
                                        if ((i3119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e12;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e13 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3119) {
                                        if ((i3119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e13;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i3119 = i6 << 3;
                        int i31110 = i6 >> 3;
                        int i31111 = i6 >> 9;
                        int i31112 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3119 & 896) | (i3119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31110 & 7168) | (i31111 & 57344) | (i31111 & 458752) | (i31111 & 3670016) | (i31112 & 29360128) | (i31112 & 234881024) | (i31112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111 & 7168) | (57344 & i31110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i31113) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i20 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i20 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                i24 = i5 & C13781a.f101803n;
                if (i24 != 0) {
                    i22 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i22 |= i25;
                }
                i26 = i22;
                i27 = i5 & 4096;
                if (i27 != 0) {
                    if ((i4 & 384) == 0) {
                        if (composerMo14944y.mo14911N(function8)) {
                            i28 = 256;
                        } else {
                            i28 = 128;
                        }
                        i26 |= i28;
                    }
                    i29 = i5 & Segment.SIZE;
                    if (i29 != 0) {
                        if ((i4 & 3072) == 0) {
                            i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                        }
                        if ((i4 & 24576) != 0) {
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            i26 |= i10;
                        }
                        if ((i4 & 196608) != 0) {
                            if ((i5 & 32768) == 0) {
                                i34 = 65536;
                            } else {
                                i34 = 65536;
                            }
                            i26 |= i34;
                        }
                        i30 = i5 & 65536;
                        if (i30 != 0) {
                            i26 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function10)) {
                                i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i31 = 524288;
                            }
                            i26 |= i31;
                        }
                        if ((i5 & 131072) != 0) {
                            i26 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(this)) {
                                i32 = 8388608;
                            } else {
                                i32 = 4194304;
                            }
                            i26 |= i32;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e14 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31113) {
                                            if ((i31113 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e14;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e15 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31113) {
                                            if ((i31113 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e15;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i31113 = i6 << 3;
                            int i31114 = i6 >> 3;
                            int i31115 = i6 >> 9;
                            int i31116 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31113 & 896) | (i31113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31114 & 7168) | (i31115 & 57344) | (i31115 & 458752) | (i31115 & 3670016) | (i31116 & 29360128) | (i31116 & 234881024) | (i31116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31115 & 7168) | (57344 & i31114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e16 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31117) {
                                            if ((i31117 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e16;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e17 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31117) {
                                            if ((i31117 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e17;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i31117 = i6 << 3;
                            int i31118 = i6 >> 3;
                            int i31119 = i6 >> 9;
                            int i311110 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31117 & 896) | (i31117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31118 & 7168) | (i31119 & 57344) | (i31119 & 458752) | (i31119 & 3670016) | (i311110 & 29360128) | (i311110 & 234881024) | (i311110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31119 & 7168) | (57344 & i31118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12351b(Composer composer2, int i311111) {
                                    this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12351b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i26 |= 3072;
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e18 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111) {
                                        if ((i311111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e18;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e19 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111) {
                                        if ((i311111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e19;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311111 = i6 << 3;
                        int i311112 = i6 >> 3;
                        int i311113 = i6 >> 9;
                        int i311114 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111 & 896) | (i311111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311112 & 7168) | (i311113 & 57344) | (i311113 & 458752) | (i311113 & 3670016) | (i311114 & 29360128) | (i311114 & 234881024) | (i311114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311113 & 7168) | (57344 & i311112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311115) {
                                        if ((i311115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e110;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311115) {
                                        if ((i311115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e111;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311115 = i6 << 3;
                        int i311116 = i6 >> 3;
                        int i311117 = i6 >> 9;
                        int i311118 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311115 & 896) | (i311115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311116 & 7168) | (i311117 & 57344) | (i311117 & 458752) | (i311117 & 3670016) | (i311118 & 29360128) | (i311118 & 234881024) | (i311118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311117 & 7168) | (57344 & i311116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i311119) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i26 |= 384;
                i29 = i5 & Segment.SIZE;
                if (i29 != 0) {
                    if ((i4 & 3072) == 0) {
                        i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311119) {
                                        if ((i311119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e112;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311119) {
                                        if ((i311119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e113;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311119 = i6 << 3;
                        int i3111110 = i6 >> 3;
                        int i3111111 = i6 >> 9;
                        int i3111112 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311119 & 896) | (i311119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111110 & 7168) | (i3111111 & 57344) | (i3111111 & 458752) | (i3111111 & 3670016) | (i3111112 & 29360128) | (i3111112 & 234881024) | (i3111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111 & 7168) | (57344 & i3111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111113) {
                                        if ((i3111113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e114;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111113) {
                                        if ((i3111113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e115;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i3111113 = i6 << 3;
                        int i3111114 = i6 >> 3;
                        int i3111115 = i6 >> 9;
                        int i3111116 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111113 & 896) | (i3111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111114 & 7168) | (i3111115 & 57344) | (i3111115 & 458752) | (i3111115 & 3670016) | (i3111116 & 29360128) | (i3111116 & 234881024) | (i3111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111115 & 7168) | (57344 & i3111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i3111117) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i26 |= 3072;
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111117) {
                                    if ((i3111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e116;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111117) {
                                    if ((i3111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e117;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i3111117 = i6 << 3;
                    int i3111118 = i6 >> 3;
                    int i3111119 = i6 >> 9;
                    int i31111110 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111117 & 896) | (i3111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111118 & 7168) | (i3111119 & 57344) | (i3111119 & 458752) | (i3111119 & 3670016) | (i31111110 & 29360128) | (i31111110 & 234881024) | (i31111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111119 & 7168) | (57344 & i3111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111) {
                                    if ((i31111111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e118;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111) {
                                    if ((i31111111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e119;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i31111111 = i6 << 3;
                    int i31111112 = i6 >> 3;
                    int i31111113 = i6 >> 9;
                    int i31111114 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111 & 896) | (i31111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111112 & 7168) | (i31111113 & 57344) | (i31111113 & 458752) | (i31111113 & 3670016) | (i31111114 & 29360128) | (i31111114 & 234881024) | (i31111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111113 & 7168) | (57344 & i31111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i31111115) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            i9 = i5 & 16;
            i10 = Segment.SIZE;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(visualTransformation)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i6 |= i11;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i20 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i20 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                i24 = i5 & C13781a.f101803n;
                if (i24 != 0) {
                    i22 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i22 |= i25;
                }
                i26 = i22;
                i27 = i5 & 4096;
                if (i27 != 0) {
                    if ((i4 & 384) == 0) {
                        if (composerMo14944y.mo14911N(function8)) {
                            i28 = 256;
                        } else {
                            i28 = 128;
                        }
                        i26 |= i28;
                    }
                    i29 = i5 & Segment.SIZE;
                    if (i29 != 0) {
                        if ((i4 & 3072) == 0) {
                            i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                        }
                        if ((i4 & 24576) != 0) {
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            i26 |= i10;
                        }
                        if ((i4 & 196608) != 0) {
                            if ((i5 & 32768) == 0) {
                                i34 = 65536;
                            } else {
                                i34 = 65536;
                            }
                            i26 |= i34;
                        }
                        i30 = i5 & 65536;
                        if (i30 != 0) {
                            i26 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function10)) {
                                i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i31 = 524288;
                            }
                            i26 |= i31;
                        }
                        if ((i5 & 131072) != 0) {
                            i26 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(this)) {
                                i32 = 8388608;
                            } else {
                                i32 = 4194304;
                            }
                            i26 |= i32;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e1110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31111115) {
                                            if ((i31111115 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e1110;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e1111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31111115) {
                                            if ((i31111115 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e1111;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i31111115 = i6 << 3;
                            int i31111116 = i6 >> 3;
                            int i31111117 = i6 >> 9;
                            int i31111118 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111115 & 896) | (i31111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111116 & 7168) | (i31111117 & 57344) | (i31111117 & 458752) | (i31111117 & 3670016) | (i31111118 & 29360128) | (i31111118 & 234881024) | (i31111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111117 & 7168) | (57344 & i31111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e1112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31111119) {
                                            if ((i31111119 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e1112;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e1113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31111119) {
                                            if ((i31111119 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e1113;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i31111119 = i6 << 3;
                            int i311111110 = i6 >> 3;
                            int i311111111 = i6 >> 9;
                            int i311111112 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111119 & 896) | (i31111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111110 & 7168) | (i311111111 & 57344) | (i311111111 & 458752) | (i311111111 & 3670016) | (i311111112 & 29360128) | (i311111112 & 234881024) | (i311111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111 & 7168) | (57344 & i311111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12351b(Composer composer2, int i311111113) {
                                    this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12351b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i26 |= 3072;
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111113) {
                                        if ((i311111113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1114;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111113) {
                                        if ((i311111113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1115;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311111113 = i6 << 3;
                        int i311111114 = i6 >> 3;
                        int i311111115 = i6 >> 9;
                        int i311111116 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111113 & 896) | (i311111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111114 & 7168) | (i311111115 & 57344) | (i311111115 & 458752) | (i311111115 & 3670016) | (i311111116 & 29360128) | (i311111116 & 234881024) | (i311111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111115 & 7168) | (57344 & i311111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111117) {
                                        if ((i311111117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1116;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111117) {
                                        if ((i311111117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1117;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311111117 = i6 << 3;
                        int i311111118 = i6 >> 3;
                        int i311111119 = i6 >> 9;
                        int i3111111110 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111117 & 896) | (i311111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111118 & 7168) | (i311111119 & 57344) | (i311111119 & 458752) | (i311111119 & 3670016) | (i3111111110 & 29360128) | (i3111111110 & 234881024) | (i3111111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111119 & 7168) | (57344 & i311111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i3111111111) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i26 |= 384;
                i29 = i5 & Segment.SIZE;
                if (i29 != 0) {
                    if ((i4 & 3072) == 0) {
                        i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111111) {
                                        if ((i3111111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1118;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111111) {
                                        if ((i3111111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1119;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i3111111111 = i6 << 3;
                        int i3111111112 = i6 >> 3;
                        int i3111111113 = i6 >> 9;
                        int i3111111114 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111 & 896) | (i3111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111112 & 7168) | (i3111111113 & 57344) | (i3111111113 & 458752) | (i3111111113 & 3670016) | (i3111111114 & 29360128) | (i3111111114 & 234881024) | (i3111111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111113 & 7168) | (57344 & i3111111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111115) {
                                        if ((i3111111115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11110;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111115) {
                                        if ((i3111111115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11111;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i3111111115 = i6 << 3;
                        int i3111111116 = i6 >> 3;
                        int i3111111117 = i6 >> 9;
                        int i3111111118 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111115 & 896) | (i3111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111116 & 7168) | (i3111111117 & 57344) | (i3111111117 & 458752) | (i3111111117 & 3670016) | (i3111111118 & 29360128) | (i3111111118 & 234881024) | (i3111111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111117 & 7168) | (57344 & i3111111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i3111111119) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i26 |= 3072;
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111119) {
                                    if ((i3111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11112;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111119) {
                                    if ((i3111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11113;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i3111111119 = i6 << 3;
                    int i31111111110 = i6 >> 3;
                    int i31111111111 = i6 >> 9;
                    int i31111111112 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111119 & 896) | (i3111111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111110 & 7168) | (i31111111111 & 57344) | (i31111111111 & 458752) | (i31111111111 & 3670016) | (i31111111112 & 29360128) | (i31111111112 & 234881024) | (i31111111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111 & 7168) | (57344 & i31111111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111113) {
                                    if ((i31111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11114;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111113) {
                                    if ((i31111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11115;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i31111111113 = i6 << 3;
                    int i31111111114 = i6 >> 3;
                    int i31111111115 = i6 >> 9;
                    int i31111111116 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111113 & 896) | (i31111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111114 & 7168) | (i31111111115 & 57344) | (i31111111115 & 458752) | (i31111111115 & 3670016) | (i31111111116 & 29360128) | (i31111111116 & 234881024) | (i31111111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111115 & 7168) | (57344 & i31111111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i31111111117) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i20 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i20 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            i24 = i5 & C13781a.f101803n;
            if (i24 != 0) {
                i22 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14911N(function7)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i22 |= i25;
            }
            i26 = i22;
            i27 = i5 & 4096;
            if (i27 != 0) {
                if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14911N(function8)) {
                        i28 = 256;
                    } else {
                        i28 = 128;
                    }
                    i26 |= i28;
                }
                i29 = i5 & Segment.SIZE;
                if (i29 != 0) {
                    if ((i4 & 3072) == 0) {
                        i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i31111111117) {
                                        if ((i31111111117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i31111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11116;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i31111111117) {
                                        if ((i31111111117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i31111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11117;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i31111111117 = i6 << 3;
                        int i31111111118 = i6 >> 3;
                        int i31111111119 = i6 >> 9;
                        int i311111111110 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111117 & 896) | (i31111111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111118 & 7168) | (i31111111119 & 57344) | (i31111111119 & 458752) | (i31111111119 & 3670016) | (i311111111110 & 29360128) | (i311111111110 & 234881024) | (i311111111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111119 & 7168) | (57344 & i31111111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111) {
                                        if ((i311111111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11118;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111) {
                                        if ((i311111111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11119;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311111111111 = i6 << 3;
                        int i311111111112 = i6 >> 3;
                        int i311111111113 = i6 >> 9;
                        int i311111111114 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111 & 896) | (i311111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111112 & 7168) | (i311111111113 & 57344) | (i311111111113 & 458752) | (i311111111113 & 3670016) | (i311111111114 & 29360128) | (i311111111114 & 234881024) | (i311111111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111113 & 7168) | (57344 & i311111111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i311111111115) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i26 |= 3072;
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111115) {
                                    if ((i311111111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111110;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111115) {
                                    if ((i311111111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i311111111115 = i6 << 3;
                    int i311111111116 = i6 >> 3;
                    int i311111111117 = i6 >> 9;
                    int i311111111118 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111115 & 896) | (i311111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111116 & 7168) | (i311111111117 & 57344) | (i311111111117 & 458752) | (i311111111117 & 3670016) | (i311111111118 & 29360128) | (i311111111118 & 234881024) | (i311111111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111117 & 7168) | (57344 & i311111111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111119) {
                                    if ((i311111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111112;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111119) {
                                    if ((i311111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111113;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i311111111119 = i6 << 3;
                    int i3111111111110 = i6 >> 3;
                    int i3111111111111 = i6 >> 9;
                    int i3111111111112 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111119 & 896) | (i311111111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111110 & 7168) | (i3111111111111 & 57344) | (i3111111111111 & 458752) | (i3111111111111 & 3670016) | (i3111111111112 & 29360128) | (i3111111111112 & 234881024) | (i3111111111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111 & 7168) | (57344 & i3111111111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i3111111111113) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i26 |= 384;
            i29 = i5 & Segment.SIZE;
            if (i29 != 0) {
                if ((i4 & 3072) == 0) {
                    i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                }
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111113) {
                                    if ((i3111111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111114;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111113) {
                                    if ((i3111111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111115;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i3111111111113 = i6 << 3;
                    int i3111111111114 = i6 >> 3;
                    int i3111111111115 = i6 >> 9;
                    int i3111111111116 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111113 & 896) | (i3111111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111114 & 7168) | (i3111111111115 & 57344) | (i3111111111115 & 458752) | (i3111111111115 & 3670016) | (i3111111111116 & 29360128) | (i3111111111116 & 234881024) | (i3111111111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111115 & 7168) | (57344 & i3111111111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111117) {
                                    if ((i3111111111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111116;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111117) {
                                    if ((i3111111111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111117;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i3111111111117 = i6 << 3;
                    int i3111111111118 = i6 >> 3;
                    int i3111111111119 = i6 >> 9;
                    int i31111111111110 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111117 & 896) | (i3111111111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111118 & 7168) | (i3111111111119 & 57344) | (i3111111111119 & 458752) | (i3111111111119 & 3670016) | (i31111111111110 & 29360128) | (i31111111111110 & 234881024) | (i31111111111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111119 & 7168) | (57344 & i3111111111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i31111111111111) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i26 |= 3072;
            if ((i4 & 24576) != 0) {
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i26 |= i10;
            }
            if ((i4 & 196608) != 0) {
                if ((i5 & 32768) == 0) {
                    i34 = 65536;
                } else {
                    i34 = 65536;
                }
                i26 |= i34;
            }
            i30 = i5 & 65536;
            if (i30 != 0) {
                i26 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function10)) {
                    i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i31 = 524288;
                }
                i26 |= i31;
            }
            if ((i5 & 131072) != 0) {
                i26 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i32 = 8388608;
                } else {
                    i32 = 4194304;
                }
                i26 |= i32;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e111118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111) {
                                if ((i31111111111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e111118;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e111119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111) {
                                if ((i31111111111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e111119;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i31111111111111 = i6 << 3;
                int i31111111111112 = i6 >> 3;
                int i31111111111113 = i6 >> 9;
                int i31111111111114 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111 & 896) | (i31111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111112 & 7168) | (i31111111111113 & 57344) | (i31111111111113 & 458752) | (i31111111111113 & 3670016) | (i31111111111114 & 29360128) | (i31111111111114 & 234881024) | (i31111111111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111113 & 7168) | (57344 & i31111111111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e1111110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111115) {
                                if ((i31111111111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e1111110;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e1111111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111115) {
                                if ((i31111111111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e1111111;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i31111111111115 = i6 << 3;
                int i31111111111116 = i6 >> 3;
                int i31111111111117 = i6 >> 9;
                int i31111111111118 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111115 & 896) | (i31111111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111116 & 7168) | (i31111111111117 & 57344) | (i31111111111117 & 458752) | (i31111111111117 & 3670016) | (i31111111111118 & 29360128) | (i31111111111118 & 234881024) | (i31111111111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111117 & 7168) | (57344 & i31111111111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12351b(Composer composer2, int i31111111111119) {
                        this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12351b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i3 & 384) == 0) {
            if (composerMo14944y.mo14938s(z2)) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i6 |= i7;
        }
        if ((i5 & 8) != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i5 & 16;
            i10 = Segment.SIZE;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(visualTransformation)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i6 |= i11;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i20 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i20 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                i24 = i5 & C13781a.f101803n;
                if (i24 != 0) {
                    i22 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i22 |= i25;
                }
                i26 = i22;
                i27 = i5 & 4096;
                if (i27 != 0) {
                    if ((i4 & 384) == 0) {
                        if (composerMo14944y.mo14911N(function8)) {
                            i28 = 256;
                        } else {
                            i28 = 128;
                        }
                        i26 |= i28;
                    }
                    i29 = i5 & Segment.SIZE;
                    if (i29 != 0) {
                        if ((i4 & 3072) == 0) {
                            i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                        }
                        if ((i4 & 24576) != 0) {
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            i26 |= i10;
                        }
                        if ((i4 & 196608) != 0) {
                            if ((i5 & 32768) == 0) {
                                i34 = 65536;
                            } else {
                                i34 = 65536;
                            }
                            i26 |= i34;
                        }
                        i30 = i5 & 65536;
                        if (i30 != 0) {
                            i26 |= 1572864;
                        } else if ((i4 & 1572864) == 0) {
                            if (composerMo14944y.mo14911N(function10)) {
                                i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                            } else {
                                i31 = 524288;
                            }
                            i26 |= i31;
                        }
                        if ((i5 & 131072) != 0) {
                            i26 |= 12582912;
                        } else if ((i4 & 12582912) == 0) {
                            if (composerMo14944y.mo14935p(this)) {
                                i32 = 8388608;
                            } else {
                                i32 = 4194304;
                            }
                            i26 |= i32;
                        }
                        if ((i6 & 306783379) != 306783378) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e1111112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31111111111119) {
                                            if ((i31111111111119 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e1111112;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e1111113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i31111111111119) {
                                            if ((i31111111111119 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i31111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e1111113;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i31111111111119 = i6 << 3;
                            int i311111111111110 = i6 >> 3;
                            int i311111111111111 = i6 >> 9;
                            int i311111111111112 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111119 & 896) | (i31111111111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111110 & 7168) | (i311111111111111 & 57344) | (i311111111111111 & 458752) | (i311111111111111 & 3670016) | (i311111111111112 & 29360128) | (i311111111111112 & 234881024) | (i311111111111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111 & 7168) | (57344 & i311111111111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e1111114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i311111111111113) {
                                            if ((i311111111111113 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i311111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e1111114;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            } else {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function3;
                                }
                                if (i17 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function4;
                                }
                                if (i19 != 0) {
                                    function13 = null;
                                } else {
                                    function13 = function5;
                                }
                                if (i21 != 0) {
                                    function14 = null;
                                } else {
                                    function14 = function6;
                                }
                                if (i24 != 0) {
                                    function15 = null;
                                } else {
                                    function15 = function7;
                                }
                                if (i27 != 0) {
                                    function16 = null;
                                } else {
                                    function16 = function8;
                                }
                                if (i29 == 0) {
                                }
                                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                    i26 &= -57345;
                                } else {
                                    textFieldColorsM12339d = textFieldColors;
                                }
                                if ((i5 & 32768) != 0) {
                                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i26 &= -458753;
                                } else {
                                    paddingValuesM12335g = paddingValues;
                                }
                                function18 = function13;
                                if (i30 != 0) {
                                    ComposableLambda composableLambdaM16516e1111115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12350b(Composer composer2, int i311111111111113) {
                                            if ((i311111111111113 & 3) == 2 && composer2.mo14921b()) {
                                                composer2.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-1448570018, i311111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                            }
                                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m12350b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composerMo14944y, 54);
                                    function15 = function15;
                                    function19 = function14;
                                    function20 = composableLambdaM16516e1111115;
                                } else {
                                    function19 = function14;
                                    function20 = function10;
                                }
                                i33 = i26;
                                z6 = z5;
                                paddingValues2 = paddingValuesM12335g;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                            }
                            int i311111111111113 = i6 << 3;
                            int i311111111111114 = i6 >> 3;
                            int i311111111111115 = i6 >> 9;
                            int i311111111111116 = i33 << 21;
                            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111113 & 896) | (i311111111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111114 & 7168) | (i311111111111115 & 57344) | (i311111111111115 & 458752) | (i311111111111115 & 3670016) | (i311111111111116 & 29360128) | (i311111111111116 & 234881024) | (i311111111111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111115 & 7168) | (57344 & i311111111111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            function21 = function19;
                            paddingValues3 = paddingValues2;
                            function22 = function16;
                            textFieldColors2 = textFieldColorsM12339d;
                            function23 = function12;
                            function24 = function17;
                            function25 = function20;
                            function26 = function18;
                            function27 = function15;
                            function28 = function11;
                            z7 = z6;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12351b(Composer composer2, int i311111111111117) {
                                    this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12351b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i26 |= 3072;
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1111116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111117) {
                                        if ((i311111111111117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1111116;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1111117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111117) {
                                        if ((i311111111111117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1111117;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311111111111117 = i6 << 3;
                        int i311111111111118 = i6 >> 3;
                        int i311111111111119 = i6 >> 9;
                        int i3111111111111110 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111117 & 896) | (i311111111111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111118 & 7168) | (i311111111111119 & 57344) | (i311111111111119 & 458752) | (i311111111111119 & 3670016) | (i3111111111111110 & 29360128) | (i3111111111111110 & 234881024) | (i3111111111111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111119 & 7168) | (57344 & i311111111111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1111118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111111111111) {
                                        if ((i3111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1111118;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1111119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111111111111) {
                                        if ((i3111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1111119;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i3111111111111111 = i6 << 3;
                        int i3111111111111112 = i6 >> 3;
                        int i3111111111111113 = i6 >> 9;
                        int i3111111111111114 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111111 & 896) | (i3111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111112 & 7168) | (i3111111111111113 & 57344) | (i3111111111111113 & 458752) | (i3111111111111113 & 3670016) | (i3111111111111114 & 29360128) | (i3111111111111114 & 234881024) | (i3111111111111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111113 & 7168) | (57344 & i3111111111111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i3111111111111115) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i26 |= 384;
                i29 = i5 & Segment.SIZE;
                if (i29 != 0) {
                    if ((i4 & 3072) == 0) {
                        i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11111110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111111111115) {
                                        if ((i3111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11111110;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11111111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111111111115) {
                                        if ((i3111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11111111;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i3111111111111115 = i6 << 3;
                        int i3111111111111116 = i6 >> 3;
                        int i3111111111111117 = i6 >> 9;
                        int i3111111111111118 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111115 & 896) | (i3111111111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111116 & 7168) | (i3111111111111117 & 57344) | (i3111111111111117 & 458752) | (i3111111111111117 & 3670016) | (i3111111111111118 & 29360128) | (i3111111111111118 & 234881024) | (i3111111111111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111117 & 7168) | (57344 & i3111111111111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11111112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111111111119) {
                                        if ((i3111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11111112;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11111113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i3111111111111119) {
                                        if ((i3111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i3111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11111113;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i3111111111111119 = i6 << 3;
                        int i31111111111111110 = i6 >> 3;
                        int i31111111111111111 = i6 >> 9;
                        int i31111111111111112 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111119 & 896) | (i3111111111111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111110 & 7168) | (i31111111111111111 & 57344) | (i31111111111111111 & 458752) | (i31111111111111111 & 3670016) | (i31111111111111112 & 29360128) | (i31111111111111112 & 234881024) | (i31111111111111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111111 & 7168) | (57344 & i31111111111111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i31111111111111113) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i26 |= 3072;
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111111111113) {
                                    if ((i31111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111114;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111111111113) {
                                    if ((i31111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111115;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i31111111111111113 = i6 << 3;
                    int i31111111111111114 = i6 >> 3;
                    int i31111111111111115 = i6 >> 9;
                    int i31111111111111116 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111113 & 896) | (i31111111111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111114 & 7168) | (i31111111111111115 & 57344) | (i31111111111111115 & 458752) | (i31111111111111115 & 3670016) | (i31111111111111116 & 29360128) | (i31111111111111116 & 234881024) | (i31111111111111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111115 & 7168) | (57344 & i31111111111111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111111111117) {
                                    if ((i31111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111116;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111111111117) {
                                    if ((i31111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111117;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i31111111111111117 = i6 << 3;
                    int i31111111111111118 = i6 >> 3;
                    int i31111111111111119 = i6 >> 9;
                    int i311111111111111110 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111117 & 896) | (i31111111111111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111118 & 7168) | (i31111111111111119 & 57344) | (i31111111111111119 & 458752) | (i31111111111111119 & 3670016) | (i311111111111111110 & 29360128) | (i311111111111111110 & 234881024) | (i311111111111111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111119 & 7168) | (57344 & i31111111111111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i311111111111111111) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i20 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i20 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            i24 = i5 & C13781a.f101803n;
            if (i24 != 0) {
                i22 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14911N(function7)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i22 |= i25;
            }
            i26 = i22;
            i27 = i5 & 4096;
            if (i27 != 0) {
                if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14911N(function8)) {
                        i28 = 256;
                    } else {
                        i28 = 128;
                    }
                    i26 |= i28;
                }
                i29 = i5 & Segment.SIZE;
                if (i29 != 0) {
                    if ((i4 & 3072) == 0) {
                        i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11111118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111111111) {
                                        if ((i311111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11111118;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e11111119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111111111) {
                                        if ((i311111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e11111119;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311111111111111111 = i6 << 3;
                        int i311111111111111112 = i6 >> 3;
                        int i311111111111111113 = i6 >> 9;
                        int i311111111111111114 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111111111 & 896) | (i311111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111111112 & 7168) | (i311111111111111113 & 57344) | (i311111111111111113 & 458752) | (i311111111111111113 & 3670016) | (i311111111111111114 & 29360128) | (i311111111111111114 & 234881024) | (i311111111111111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111113 & 7168) | (57344 & i311111111111111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e111111110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111111115) {
                                        if ((i311111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e111111110;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e111111111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111111115) {
                                        if ((i311111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e111111111;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311111111111111115 = i6 << 3;
                        int i311111111111111116 = i6 >> 3;
                        int i311111111111111117 = i6 >> 9;
                        int i311111111111111118 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111111115 & 896) | (i311111111111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111111116 & 7168) | (i311111111111111117 & 57344) | (i311111111111111117 & 458752) | (i311111111111111117 & 3670016) | (i311111111111111118 & 29360128) | (i311111111111111118 & 234881024) | (i311111111111111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111117 & 7168) | (57344 & i311111111111111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i311111111111111119) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i26 |= 3072;
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111111111119) {
                                    if ((i311111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111112;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111111111119) {
                                    if ((i311111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111113;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i311111111111111119 = i6 << 3;
                    int i3111111111111111110 = i6 >> 3;
                    int i3111111111111111111 = i6 >> 9;
                    int i3111111111111111112 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111111119 & 896) | (i311111111111111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111111110 & 7168) | (i3111111111111111111 & 57344) | (i3111111111111111111 & 458752) | (i3111111111111111111 & 3670016) | (i3111111111111111112 & 29360128) | (i3111111111111111112 & 234881024) | (i3111111111111111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111111111 & 7168) | (57344 & i3111111111111111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111113) {
                                    if ((i3111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111114;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111113) {
                                    if ((i3111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111115;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i3111111111111111113 = i6 << 3;
                    int i3111111111111111114 = i6 >> 3;
                    int i3111111111111111115 = i6 >> 9;
                    int i3111111111111111116 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111111113 & 896) | (i3111111111111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111111114 & 7168) | (i3111111111111111115 & 57344) | (i3111111111111111115 & 458752) | (i3111111111111111115 & 3670016) | (i3111111111111111116 & 29360128) | (i3111111111111111116 & 234881024) | (i3111111111111111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111111115 & 7168) | (57344 & i3111111111111111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i3111111111111111117) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i26 |= 384;
            i29 = i5 & Segment.SIZE;
            if (i29 != 0) {
                if ((i4 & 3072) == 0) {
                    i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                }
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111117) {
                                    if ((i3111111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111116;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111117) {
                                    if ((i3111111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111117;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i3111111111111111117 = i6 << 3;
                    int i3111111111111111118 = i6 >> 3;
                    int i3111111111111111119 = i6 >> 9;
                    int i31111111111111111110 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111111117 & 896) | (i3111111111111111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111111118 & 7168) | (i3111111111111111119 & 57344) | (i3111111111111111119 & 458752) | (i3111111111111111119 & 3670016) | (i31111111111111111110 & 29360128) | (i31111111111111111110 & 234881024) | (i31111111111111111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111111119 & 7168) | (57344 & i3111111111111111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111111111111111) {
                                    if ((i31111111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111118;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111111111111111) {
                                    if ((i31111111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111119;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i31111111111111111111 = i6 << 3;
                    int i31111111111111111112 = i6 >> 3;
                    int i31111111111111111113 = i6 >> 9;
                    int i31111111111111111114 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111111111 & 896) | (i31111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111111112 & 7168) | (i31111111111111111113 & 57344) | (i31111111111111111113 & 458752) | (i31111111111111111113 & 3670016) | (i31111111111111111114 & 29360128) | (i31111111111111111114 & 234881024) | (i31111111111111111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111111113 & 7168) | (57344 & i31111111111111111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i31111111111111111115) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i26 |= 3072;
            if ((i4 & 24576) != 0) {
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i26 |= i10;
            }
            if ((i4 & 196608) != 0) {
                if ((i5 & 32768) == 0) {
                    i34 = 65536;
                } else {
                    i34 = 65536;
                }
                i26 |= i34;
            }
            i30 = i5 & 65536;
            if (i30 != 0) {
                i26 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function10)) {
                    i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i31 = 524288;
                }
                i26 |= i31;
            }
            if ((i5 & 131072) != 0) {
                i26 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i32 = 8388608;
                } else {
                    i32 = 4194304;
                }
                i26 |= i32;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e1111111110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111115) {
                                if ((i31111111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e1111111110;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e1111111111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111115) {
                                if ((i31111111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e1111111111;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i31111111111111111115 = i6 << 3;
                int i31111111111111111116 = i6 >> 3;
                int i31111111111111111117 = i6 >> 9;
                int i31111111111111111118 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111111115 & 896) | (i31111111111111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111111116 & 7168) | (i31111111111111111117 & 57344) | (i31111111111111111117 & 458752) | (i31111111111111111117 & 3670016) | (i31111111111111111118 & 29360128) | (i31111111111111111118 & 234881024) | (i31111111111111111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111111117 & 7168) | (57344 & i31111111111111111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e1111111112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111119) {
                                if ((i31111111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e1111111112;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e1111111113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111119) {
                                if ((i31111111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e1111111113;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i31111111111111111119 = i6 << 3;
                int i311111111111111111110 = i6 >> 3;
                int i311111111111111111111 = i6 >> 9;
                int i311111111111111111112 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111111119 & 896) | (i31111111111111111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111111111110 & 7168) | (i311111111111111111111 & 57344) | (i311111111111111111111 & 458752) | (i311111111111111111111 & 3670016) | (i311111111111111111112 & 29360128) | (i311111111111111111112 & 234881024) | (i311111111111111111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111111111 & 7168) | (57344 & i311111111111111111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12351b(Composer composer2, int i311111111111111111113) {
                        this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12351b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i9 = i5 & 16;
        i10 = Segment.SIZE;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(visualTransformation)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i6 |= i11;
            }
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i20 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i20 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            i24 = i5 & C13781a.f101803n;
            if (i24 != 0) {
                i22 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14911N(function7)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i22 |= i25;
            }
            i26 = i22;
            i27 = i5 & 4096;
            if (i27 != 0) {
                if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14911N(function8)) {
                        i28 = 256;
                    } else {
                        i28 = 128;
                    }
                    i26 |= i28;
                }
                i29 = i5 & Segment.SIZE;
                if (i29 != 0) {
                    if ((i4 & 3072) == 0) {
                        i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                    }
                    if ((i4 & 24576) != 0) {
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i26 |= i10;
                    }
                    if ((i4 & 196608) != 0) {
                        if ((i5 & 32768) == 0) {
                            i34 = 65536;
                        } else {
                            i34 = 65536;
                        }
                        i26 |= i34;
                    }
                    i30 = i5 & 65536;
                    if (i30 != 0) {
                        i26 |= 1572864;
                    } else if ((i4 & 1572864) == 0) {
                        if (composerMo14944y.mo14911N(function10)) {
                            i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i31 = 524288;
                        }
                        i26 |= i31;
                    }
                    if ((i5 & 131072) != 0) {
                        i26 |= 12582912;
                    } else if ((i4 & 12582912) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i32 = 8388608;
                        } else {
                            i32 = 4194304;
                        }
                        i26 |= i32;
                    }
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1111111114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111111111113) {
                                        if ((i311111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1111111114;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1111111115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111111111113) {
                                        if ((i311111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1111111115;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311111111111111111113 = i6 << 3;
                        int i311111111111111111114 = i6 >> 3;
                        int i311111111111111111115 = i6 >> 9;
                        int i311111111111111111116 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111111111113 & 896) | (i311111111111111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111111111114 & 7168) | (i311111111111111111115 & 57344) | (i311111111111111111115 & 458752) | (i311111111111111111115 & 3670016) | (i311111111111111111116 & 29360128) | (i311111111111111111116 & 234881024) | (i311111111111111111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111111115 & 7168) | (57344 & i311111111111111111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1111111116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111111111117) {
                                        if ((i311111111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1111111116;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function11 = null;
                            } else {
                                function11 = function3;
                            }
                            if (i17 != 0) {
                                function12 = null;
                            } else {
                                function12 = function4;
                            }
                            if (i19 != 0) {
                                function13 = null;
                            } else {
                                function13 = function5;
                            }
                            if (i21 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (i24 != 0) {
                                function15 = null;
                            } else {
                                function15 = function7;
                            }
                            if (i27 != 0) {
                                function16 = null;
                            } else {
                                function16 = function8;
                            }
                            if (i29 == 0) {
                            }
                            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                                i26 &= -57345;
                            } else {
                                textFieldColorsM12339d = textFieldColors;
                            }
                            if ((i5 & 32768) != 0) {
                                paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i26 &= -458753;
                            } else {
                                paddingValuesM12335g = paddingValues;
                            }
                            function18 = function13;
                            if (i30 != 0) {
                                ComposableLambda composableLambdaM16516e1111111117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12350b(Composer composer2, int i311111111111111111117) {
                                        if ((i311111111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                            composer2.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-1448570018, i311111111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                        }
                                        OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                        outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m12350b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composerMo14944y, 54);
                                function15 = function15;
                                function19 = function14;
                                function20 = composableLambdaM16516e1111111117;
                            } else {
                                function19 = function14;
                                function20 = function10;
                            }
                            i33 = i26;
                            z6 = z5;
                            paddingValues2 = paddingValuesM12335g;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                        }
                        int i311111111111111111117 = i6 << 3;
                        int i311111111111111111118 = i6 >> 3;
                        int i311111111111111111119 = i6 >> 9;
                        int i3111111111111111111110 = i33 << 21;
                        TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111111111117 & 896) | (i311111111111111111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111111111118 & 7168) | (i311111111111111111119 & 57344) | (i311111111111111111119 & 458752) | (i311111111111111111119 & 3670016) | (i3111111111111111111110 & 29360128) | (i3111111111111111111110 & 234881024) | (i3111111111111111111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111111119 & 7168) | (57344 & i311111111111111111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        function21 = function19;
                        paddingValues3 = paddingValues2;
                        function22 = function16;
                        textFieldColors2 = textFieldColorsM12339d;
                        function23 = function12;
                        function24 = function17;
                        function25 = function20;
                        function26 = function18;
                        function27 = function15;
                        function28 = function11;
                        z7 = z6;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12351b(Composer composer2, int i3111111111111111111111) {
                                this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12351b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i26 |= 3072;
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e1111111118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111111111) {
                                    if ((i3111111111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e1111111118;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e1111111119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111111111) {
                                    if ((i3111111111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e1111111119;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i3111111111111111111111 = i6 << 3;
                    int i3111111111111111111112 = i6 >> 3;
                    int i3111111111111111111113 = i6 >> 9;
                    int i3111111111111111111114 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111111111111 & 896) | (i3111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111111111112 & 7168) | (i3111111111111111111113 & 57344) | (i3111111111111111111113 & 458752) | (i3111111111111111111113 & 3670016) | (i3111111111111111111114 & 29360128) | (i3111111111111111111114 & 234881024) | (i3111111111111111111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111111111113 & 7168) | (57344 & i3111111111111111111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111111110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111111115) {
                                    if ((i3111111111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111111110;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111111111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111111115) {
                                    if ((i3111111111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111111111;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i3111111111111111111115 = i6 << 3;
                    int i3111111111111111111116 = i6 >> 3;
                    int i3111111111111111111117 = i6 >> 9;
                    int i3111111111111111111118 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111111111115 & 896) | (i3111111111111111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111111111116 & 7168) | (i3111111111111111111117 & 57344) | (i3111111111111111111117 & 458752) | (i3111111111111111111117 & 3670016) | (i3111111111111111111118 & 29360128) | (i3111111111111111111118 & 234881024) | (i3111111111111111111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111111111117 & 7168) | (57344 & i3111111111111111111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i3111111111111111111119) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i26 |= 384;
            i29 = i5 & Segment.SIZE;
            if (i29 != 0) {
                if ((i4 & 3072) == 0) {
                    i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                }
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111111112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111111119) {
                                    if ((i3111111111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111111112;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111111113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i3111111111111111111119) {
                                    if ((i3111111111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i3111111111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111111113;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i3111111111111111111119 = i6 << 3;
                    int i31111111111111111111110 = i6 >> 3;
                    int i31111111111111111111111 = i6 >> 9;
                    int i31111111111111111111112 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111111111119 & 896) | (i3111111111111111111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111111111110 & 7168) | (i31111111111111111111111 & 57344) | (i31111111111111111111111 & 458752) | (i31111111111111111111111 & 3670016) | (i31111111111111111111112 & 29360128) | (i31111111111111111111112 & 234881024) | (i31111111111111111111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111111111111 & 7168) | (57344 & i31111111111111111111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111111114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111111111111111113) {
                                    if ((i31111111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111111114;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e11111111115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i31111111111111111111113) {
                                    if ((i31111111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i31111111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e11111111115;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i31111111111111111111113 = i6 << 3;
                    int i31111111111111111111114 = i6 >> 3;
                    int i31111111111111111111115 = i6 >> 9;
                    int i31111111111111111111116 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111111111113 & 896) | (i31111111111111111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111111111114 & 7168) | (i31111111111111111111115 & 57344) | (i31111111111111111111115 & 458752) | (i31111111111111111111115 & 3670016) | (i31111111111111111111116 & 29360128) | (i31111111111111111111116 & 234881024) | (i31111111111111111111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111111111115 & 7168) | (57344 & i31111111111111111111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i31111111111111111111117) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i26 |= 3072;
            if ((i4 & 24576) != 0) {
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i26 |= i10;
            }
            if ((i4 & 196608) != 0) {
                if ((i5 & 32768) == 0) {
                    i34 = 65536;
                } else {
                    i34 = 65536;
                }
                i26 |= i34;
            }
            i30 = i5 & 65536;
            if (i30 != 0) {
                i26 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function10)) {
                    i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i31 = 524288;
                }
                i26 |= i31;
            }
            if ((i5 & 131072) != 0) {
                i26 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i32 = 8388608;
                } else {
                    i32 = 4194304;
                }
                i26 |= i32;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e11111111116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111111117) {
                                if ((i31111111111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e11111111116;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e11111111117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111111117) {
                                if ((i31111111111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e11111111117;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i31111111111111111111117 = i6 << 3;
                int i31111111111111111111118 = i6 >> 3;
                int i31111111111111111111119 = i6 >> 9;
                int i311111111111111111111110 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111111111117 & 896) | (i31111111111111111111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111111111118 & 7168) | (i31111111111111111111119 & 57344) | (i31111111111111111111119 & 458752) | (i31111111111111111111119 & 3670016) | (i311111111111111111111110 & 29360128) | (i311111111111111111111110 & 234881024) | (i311111111111111111111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111111111119 & 7168) | (57344 & i31111111111111111111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e11111111118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i311111111111111111111111) {
                                if ((i311111111111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i311111111111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e11111111118;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e11111111119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i311111111111111111111111) {
                                if ((i311111111111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i311111111111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e11111111119;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i311111111111111111111111 = i6 << 3;
                int i311111111111111111111112 = i6 >> 3;
                int i311111111111111111111113 = i6 >> 9;
                int i311111111111111111111114 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111111111111111 & 896) | (i311111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111111111111112 & 7168) | (i311111111111111111111113 & 57344) | (i311111111111111111111113 & 458752) | (i311111111111111111111113 & 3670016) | (i311111111111111111111114 & 29360128) | (i311111111111111111111114 & 234881024) | (i311111111111111111111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111111111113 & 7168) | (57344 & i311111111111111111111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12351b(Composer composer2, int i311111111111111111111115) {
                        this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12351b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        if ((i5 & 32) != 0) {
            i6 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14935p(interactionSource)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i6 |= i12;
        }
        i13 = i5 & 64;
        if (i13 != 0) {
            i6 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i14 = 524288;
            }
            i6 |= i14;
        }
        i15 = i5 & 128;
        if (i15 != 0) {
            i6 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i6 |= i16;
        }
        i17 = i5 & 256;
        if (i17 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i6 |= i18;
        }
        i19 = i5 & 512;
        if (i19 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function5)) {
                i20 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i20 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i20;
        }
        i21 = i5 & 1024;
        if (i21 != 0) {
            i22 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function6)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i4 | i23;
        } else {
            i22 = i4;
        }
        i24 = i5 & C13781a.f101803n;
        if (i24 != 0) {
            i22 |= 48;
        } else if ((i4 & 48) == 0) {
            if (composerMo14944y.mo14911N(function7)) {
                i25 = 32;
            } else {
                i25 = 16;
            }
            i22 |= i25;
        }
        i26 = i22;
        i27 = i5 & 4096;
        if (i27 != 0) {
            if ((i4 & 384) == 0) {
                if (composerMo14944y.mo14911N(function8)) {
                    i28 = 256;
                } else {
                    i28 = 128;
                }
                i26 |= i28;
            }
            i29 = i5 & Segment.SIZE;
            if (i29 != 0) {
                if ((i4 & 3072) == 0) {
                    i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
                }
                if ((i4 & 24576) != 0) {
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i26 |= i10;
                }
                if ((i4 & 196608) != 0) {
                    if ((i5 & 32768) == 0) {
                        i34 = 65536;
                    } else {
                        i34 = 65536;
                    }
                    i26 |= i34;
                }
                i30 = i5 & 65536;
                if (i30 != 0) {
                    i26 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    if (composerMo14944y.mo14911N(function10)) {
                        i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i31 = 524288;
                    }
                    i26 |= i31;
                }
                if ((i5 & 131072) != 0) {
                    i26 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i32 = 8388608;
                    } else {
                        i32 = 4194304;
                    }
                    i26 |= i32;
                }
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111111110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111111111111111115) {
                                    if ((i311111111111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111111110;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111111111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111111111111111115) {
                                    if ((i311111111111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111111111;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i311111111111111111111115 = i6 << 3;
                    int i311111111111111111111116 = i6 >> 3;
                    int i311111111111111111111117 = i6 >> 9;
                    int i311111111111111111111118 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111111111111115 & 896) | (i311111111111111111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111111111111116 & 7168) | (i311111111111111111111117 & 57344) | (i311111111111111111111117 & 458752) | (i311111111111111111111117 & 3670016) | (i311111111111111111111118 & 29360128) | (i311111111111111111111118 & 234881024) | (i311111111111111111111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111111111117 & 7168) | (57344 & i311111111111111111111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111111112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111111111111111119) {
                                    if ((i311111111111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111111112;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function11 = null;
                        } else {
                            function11 = function3;
                        }
                        if (i17 != 0) {
                            function12 = null;
                        } else {
                            function12 = function4;
                        }
                        if (i19 != 0) {
                            function13 = null;
                        } else {
                            function13 = function5;
                        }
                        if (i21 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (i24 != 0) {
                            function15 = null;
                        } else {
                            function15 = function7;
                        }
                        if (i27 != 0) {
                            function16 = null;
                        } else {
                            function16 = function8;
                        }
                        if (i29 == 0) {
                        }
                        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                            textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                            i26 &= -57345;
                        } else {
                            textFieldColorsM12339d = textFieldColors;
                        }
                        if ((i5 & 32768) != 0) {
                            paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i26 &= -458753;
                        } else {
                            paddingValuesM12335g = paddingValues;
                        }
                        function18 = function13;
                        if (i30 != 0) {
                            ComposableLambda composableLambdaM16516e111111111113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12350b(Composer composer2, int i311111111111111111111119) {
                                    if ((i311111111111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                        composer2.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1448570018, i311111111111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                    }
                                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                    outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12350b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                            function15 = function15;
                            function19 = function14;
                            function20 = composableLambdaM16516e111111111113;
                        } else {
                            function19 = function14;
                            function20 = function10;
                        }
                        i33 = i26;
                        z6 = z5;
                        paddingValues2 = paddingValuesM12335g;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                    }
                    int i311111111111111111111119 = i6 << 3;
                    int i3111111111111111111111110 = i6 >> 3;
                    int i3111111111111111111111111 = i6 >> 9;
                    int i3111111111111111111111112 = i33 << 21;
                    TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111111111111119 & 896) | (i311111111111111111111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111111111111110 & 7168) | (i3111111111111111111111111 & 57344) | (i3111111111111111111111111 & 458752) | (i3111111111111111111111111 & 3670016) | (i3111111111111111111111112 & 29360128) | (i3111111111111111111111112 & 234881024) | (i3111111111111111111111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111111111111111 & 7168) | (57344 & i3111111111111111111111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function21 = function19;
                    paddingValues3 = paddingValues2;
                    function22 = function16;
                    textFieldColors2 = textFieldColorsM12339d;
                    function23 = function12;
                    function24 = function17;
                    function25 = function20;
                    function26 = function18;
                    function27 = function15;
                    function28 = function11;
                    z7 = z6;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12351b(Composer composer2, int i3111111111111111111111113) {
                            this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12351b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i26 |= 3072;
            if ((i4 & 24576) != 0) {
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i26 |= i10;
            }
            if ((i4 & 196608) != 0) {
                if ((i5 & 32768) == 0) {
                    i34 = 65536;
                } else {
                    i34 = 65536;
                }
                i26 |= i34;
            }
            i30 = i5 & 65536;
            if (i30 != 0) {
                i26 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function10)) {
                    i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i31 = 524288;
                }
                i26 |= i31;
            }
            if ((i5 & 131072) != 0) {
                i26 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i32 = 8388608;
                } else {
                    i32 = 4194304;
                }
                i26 |= i32;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e111111111114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i3111111111111111111111113) {
                                if ((i3111111111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i3111111111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e111111111114;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e111111111115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i3111111111111111111111113) {
                                if ((i3111111111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i3111111111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e111111111115;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i3111111111111111111111113 = i6 << 3;
                int i3111111111111111111111114 = i6 >> 3;
                int i3111111111111111111111115 = i6 >> 9;
                int i3111111111111111111111116 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111111111111113 & 896) | (i3111111111111111111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111111111111114 & 7168) | (i3111111111111111111111115 & 57344) | (i3111111111111111111111115 & 458752) | (i3111111111111111111111115 & 3670016) | (i3111111111111111111111116 & 29360128) | (i3111111111111111111111116 & 234881024) | (i3111111111111111111111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111111111111115 & 7168) | (57344 & i3111111111111111111111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e111111111116 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i3111111111111111111111117) {
                                if ((i3111111111111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i3111111111111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e111111111116;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e111111111117 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i3111111111111111111111117) {
                                if ((i3111111111111111111111117 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i3111111111111111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e111111111117;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i3111111111111111111111117 = i6 << 3;
                int i3111111111111111111111118 = i6 >> 3;
                int i3111111111111111111111119 = i6 >> 9;
                int i31111111111111111111111110 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i3111111111111111111111117 & 896) | (i3111111111111111111111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i3111111111111111111111118 & 7168) | (i3111111111111111111111119 & 57344) | (i3111111111111111111111119 & 458752) | (i3111111111111111111111119 & 3670016) | (i31111111111111111111111110 & 29360128) | (i31111111111111111111111110 & 234881024) | (i31111111111111111111111110 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i3111111111111111111111119 & 7168) | (57344 & i3111111111111111111111118) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12351b(Composer composer2, int i31111111111111111111111111) {
                        this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12351b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i26 |= 384;
        i29 = i5 & Segment.SIZE;
        if (i29 != 0) {
            if ((i4 & 3072) == 0) {
                i26 |= composerMo14944y.mo14911N(function9) ? C13781a.f101803n : 1024;
            }
            if ((i4 & 24576) != 0) {
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i26 |= i10;
            }
            if ((i4 & 196608) != 0) {
                if ((i5 & 32768) == 0) {
                    i34 = 65536;
                } else {
                    i34 = 65536;
                }
                i26 |= i34;
            }
            i30 = i5 & 65536;
            if (i30 != 0) {
                i26 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function10)) {
                    i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i31 = 524288;
                }
                i26 |= i31;
            }
            if ((i5 & 131072) != 0) {
                i26 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i32 = 8388608;
                } else {
                    i32 = 4194304;
                }
                i26 |= i32;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e111111111118 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111111111111) {
                                if ((i31111111111111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e111111111118;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e111111111119 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111111111111) {
                                if ((i31111111111111111111111111 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e111111111119;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i31111111111111111111111111 = i6 << 3;
                int i31111111111111111111111112 = i6 >> 3;
                int i31111111111111111111111113 = i6 >> 9;
                int i31111111111111111111111114 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111111111111111 & 896) | (i31111111111111111111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111111111111112 & 7168) | (i31111111111111111111111113 & 57344) | (i31111111111111111111111113 & 458752) | (i31111111111111111111111113 & 3670016) | (i31111111111111111111111114 & 29360128) | (i31111111111111111111111114 & 234881024) | (i31111111111111111111111114 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111111111111113 & 7168) | (57344 & i31111111111111111111111112) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e1111111111110 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111111111115) {
                                if ((i31111111111111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e1111111111110;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function11 = null;
                    } else {
                        function11 = function3;
                    }
                    if (i17 != 0) {
                        function12 = null;
                    } else {
                        function12 = function4;
                    }
                    if (i19 != 0) {
                        function13 = null;
                    } else {
                        function13 = function5;
                    }
                    if (i21 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (i24 != 0) {
                        function15 = null;
                    } else {
                        function15 = function7;
                    }
                    if (i27 != 0) {
                        function16 = null;
                    } else {
                        function16 = function8;
                    }
                    if (i29 == 0) {
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                        i26 &= -57345;
                    } else {
                        textFieldColorsM12339d = textFieldColors;
                    }
                    if ((i5 & 32768) != 0) {
                        paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i26 &= -458753;
                    } else {
                        paddingValuesM12335g = paddingValues;
                    }
                    function18 = function13;
                    if (i30 != 0) {
                        ComposableLambda composableLambdaM16516e1111111111111 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12350b(Composer composer2, int i31111111111111111111111115) {
                                if ((i31111111111111111111111115 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1448570018, i31111111111111111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                                }
                                OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                                outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12350b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                        function15 = function15;
                        function19 = function14;
                        function20 = composableLambdaM16516e1111111111111;
                    } else {
                        function19 = function14;
                        function20 = function10;
                    }
                    i33 = i26;
                    z6 = z5;
                    paddingValues2 = paddingValuesM12335g;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
                }
                int i31111111111111111111111115 = i6 << 3;
                int i31111111111111111111111116 = i6 >> 3;
                int i31111111111111111111111117 = i6 >> 9;
                int i31111111111111111111111118 = i33 << 21;
                TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111111111111115 & 896) | (i31111111111111111111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i31111111111111111111111116 & 7168) | (i31111111111111111111111117 & 57344) | (i31111111111111111111111117 & 458752) | (i31111111111111111111111117 & 3670016) | (i31111111111111111111111118 & 29360128) | (i31111111111111111111111118 & 234881024) | (i31111111111111111111111118 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i31111111111111111111111117 & 7168) | (57344 & i31111111111111111111111116) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function21 = function19;
                paddingValues3 = paddingValues2;
                function22 = function16;
                textFieldColors2 = textFieldColorsM12339d;
                function23 = function12;
                function24 = function17;
                function25 = function20;
                function26 = function18;
                function27 = function15;
                function28 = function11;
                z7 = z6;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12351b(Composer composer2, int i31111111111111111111111119) {
                        this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12351b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i26 |= 3072;
        if ((i4 & 24576) != 0) {
            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) == 0) {
                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            }
            i26 |= i10;
        }
        if ((i4 & 196608) != 0) {
            if ((i5 & 32768) == 0) {
                i34 = 65536;
            } else {
                i34 = 65536;
            }
            i26 |= i34;
        }
        i30 = i5 & 65536;
        if (i30 != 0) {
            i26 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function10)) {
                i31 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i31 = 524288;
            }
            i26 |= i31;
        }
        if ((i5 & 131072) != 0) {
            i26 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i32 = 8388608;
            } else {
                i32 = 4194304;
            }
            i26 |= i32;
        }
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function11 = null;
                } else {
                    function11 = function3;
                }
                if (i17 != 0) {
                    function12 = null;
                } else {
                    function12 = function4;
                }
                if (i19 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i21 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i24 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i27 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i29 == 0) {
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                    i26 &= -57345;
                } else {
                    textFieldColorsM12339d = textFieldColors;
                }
                if ((i5 & 32768) != 0) {
                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i26 &= -458753;
                } else {
                    paddingValuesM12335g = paddingValues;
                }
                function18 = function13;
                if (i30 != 0) {
                    ComposableLambda composableLambdaM16516e1111111111112 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12350b(Composer composer2, int i31111111111111111111111119) {
                            if ((i31111111111111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1448570018, i31111111111111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                            }
                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12350b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    function15 = function15;
                    function19 = function14;
                    function20 = composableLambdaM16516e1111111111112;
                } else {
                    function19 = function14;
                    function20 = function10;
                }
                i33 = i26;
                z6 = z5;
                paddingValues2 = paddingValuesM12335g;
            } else {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function11 = null;
                } else {
                    function11 = function3;
                }
                if (i17 != 0) {
                    function12 = null;
                } else {
                    function12 = function4;
                }
                if (i19 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i21 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i24 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i27 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i29 == 0) {
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                    i26 &= -57345;
                } else {
                    textFieldColorsM12339d = textFieldColors;
                }
                if ((i5 & 32768) != 0) {
                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i26 &= -458753;
                } else {
                    paddingValuesM12335g = paddingValues;
                }
                function18 = function13;
                if (i30 != 0) {
                    ComposableLambda composableLambdaM16516e1111111111113 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12350b(Composer composer2, int i31111111111111111111111119) {
                            if ((i31111111111111111111111119 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1448570018, i31111111111111111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                            }
                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12350b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    function15 = function15;
                    function19 = function14;
                    function20 = composableLambdaM16516e1111111111113;
                } else {
                    function19 = function14;
                    function20 = function10;
                }
                i33 = i26;
                z6 = z5;
                paddingValues2 = paddingValuesM12335g;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
            }
            int i31111111111111111111111119 = i6 << 3;
            int i311111111111111111111111110 = i6 >> 3;
            int i311111111111111111111111111 = i6 >> 9;
            int i311111111111111111111111112 = i33 << 21;
            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i31111111111111111111111119 & 896) | (i31111111111111111111111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111111111111111110 & 7168) | (i311111111111111111111111111 & 57344) | (i311111111111111111111111111 & 458752) | (i311111111111111111111111111 & 3670016) | (i311111111111111111111111112 & 29360128) | (i311111111111111111111111112 & 234881024) | (i311111111111111111111111112 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111111111111111 & 7168) | (57344 & i311111111111111111111111110) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function21 = function19;
            paddingValues3 = paddingValues2;
            function22 = function16;
            textFieldColors2 = textFieldColorsM12339d;
            function23 = function12;
            function24 = function17;
            function25 = function20;
            function26 = function18;
            function27 = function15;
            function28 = function11;
            z7 = z6;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function11 = null;
                } else {
                    function11 = function3;
                }
                if (i17 != 0) {
                    function12 = null;
                } else {
                    function12 = function4;
                }
                if (i19 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i21 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i24 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i27 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i29 == 0) {
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                    i26 &= -57345;
                } else {
                    textFieldColorsM12339d = textFieldColors;
                }
                if ((i5 & 32768) != 0) {
                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i26 &= -458753;
                } else {
                    paddingValuesM12335g = paddingValues;
                }
                function18 = function13;
                if (i30 != 0) {
                    ComposableLambda composableLambdaM16516e1111111111114 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12350b(Composer composer2, int i311111111111111111111111113) {
                            if ((i311111111111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1448570018, i311111111111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                            }
                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12350b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    function15 = function15;
                    function19 = function14;
                    function20 = composableLambdaM16516e1111111111114;
                } else {
                    function19 = function14;
                    function20 = function10;
                }
                i33 = i26;
                z6 = z5;
                paddingValues2 = paddingValuesM12335g;
            } else {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function11 = null;
                } else {
                    function11 = function3;
                }
                if (i17 != 0) {
                    function12 = null;
                } else {
                    function12 = function4;
                }
                if (i19 != 0) {
                    function13 = null;
                } else {
                    function13 = function5;
                }
                if (i21 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (i24 != 0) {
                    function15 = null;
                } else {
                    function15 = function7;
                }
                if (i27 != 0) {
                    function16 = null;
                } else {
                    function16 = function8;
                }
                if (i29 == 0) {
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    textFieldColorsM12339d = m12339d(composerMo14944y, (i26 >> 21) & 14);
                    i26 &= -57345;
                } else {
                    textFieldColorsM12339d = textFieldColors;
                }
                if ((i5 & 32768) != 0) {
                    paddingValuesM12335g = m12335g(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i26 &= -458753;
                } else {
                    paddingValuesM12335g = paddingValues;
                }
                function18 = function13;
                if (i30 != 0) {
                    ComposableLambda composableLambdaM16516e1111111111115 = ComposableLambdaKt.m16516e(-1448570018, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12350b(Composer composer2, int i311111111111111111111111113) {
                            if ((i311111111111111111111111113 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1448570018, i311111111111111111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:873)");
                            }
                            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.f19197a;
                            outlinedTextFieldDefaults.m12336a(z2, z5, interactionSource, Modifier.INSTANCE, textFieldColorsM12339d, outlinedTextFieldDefaults.m12346l(composer2, 6), outlinedTextFieldDefaults.m12343i(), outlinedTextFieldDefaults.m12347m(), composer2, 114822144, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12350b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    function15 = function15;
                    function19 = function14;
                    function20 = composableLambdaM16516e1111111111115;
                } else {
                    function19 = function14;
                    function20 = function10;
                }
                i33 = i26;
                z6 = z5;
                paddingValues2 = paddingValuesM12335g;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-350442135, i6, i33, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:884)");
            }
            int i311111111111111111111111113 = i6 << 3;
            int i311111111111111111111111114 = i6 >> 3;
            int i311111111111111111111111115 = i6 >> 9;
            int i311111111111111111111111116 = i33 << 21;
            TextFieldImplKt.m13858a(TextFieldType.Outlined, str, function2, visualTransformation, function11, function12, function18, function19, function15, function16, function17, z3, z2, z6, interactionSource, paddingValues2, textFieldColorsM12339d, function20, composerMo14944y, (i311111111111111111111111113 & 896) | (i311111111111111111111111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | (i311111111111111111111111114 & 7168) | (i311111111111111111111111115 & 57344) | (i311111111111111111111111115 & 458752) | (i311111111111111111111111115 & 3670016) | (i311111111111111111111111116 & 29360128) | (i311111111111111111111111116 & 234881024) | (i311111111111111111111111116 & 1879048192), (i6 & 896) | ((i33 >> 9) & 14) | ((i6 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i311111111111111111111111115 & 7168) | (57344 & i311111111111111111111111114) | (458752 & i33) | ((i33 << 6) & 3670016) | ((i33 << 3) & 29360128), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function21 = function19;
            paddingValues3 = paddingValues2;
            function22 = function16;
            textFieldColors2 = textFieldColorsM12339d;
            function23 = function12;
            function24 = function17;
            function25 = function20;
            function26 = function18;
            function27 = function15;
            function28 = function11;
            z7 = z6;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12351b(Composer composer2, int i311111111111111111111111117) {
                    this.f19228g.m12338c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function28, function23, function26, function21, function27, function22, function24, textFieldColors2, paddingValues3, function25, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12351b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public final TextFieldColors m12339d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-471651810, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:921)");
        }
        TextFieldColors textFieldColorsM12342h = m12342h(MaterialTheme.f18408a.m12007a(composer, 6), composer, (i3 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return textFieldColorsM12342h;
    }

    /* JADX INFO: renamed from: e */
    public final TextFieldColors m12340e(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, SelectionColors selectionColors, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, Composer composer, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        long jM17842f = (i8 & 1) != 0 ? Color.INSTANCE.m17842f() : j3;
        long jM17842f2 = (i8 & 2) != 0 ? Color.INSTANCE.m17842f() : j4;
        long jM17842f3 = (i8 & 4) != 0 ? Color.INSTANCE.m17842f() : j5;
        long jM17842f4 = (i8 & 8) != 0 ? Color.INSTANCE.m17842f() : j6;
        long jM17842f5 = (i8 & 16) != 0 ? Color.INSTANCE.m17842f() : j7;
        long jM17842f6 = (i8 & 32) != 0 ? Color.INSTANCE.m17842f() : j8;
        long jM17842f7 = (i8 & 64) != 0 ? Color.INSTANCE.m17842f() : j9;
        long jM17842f8 = (i8 & 128) != 0 ? Color.INSTANCE.m17842f() : j10;
        long jM17842f9 = (i8 & 256) != 0 ? Color.INSTANCE.m17842f() : j11;
        long jM17842f10 = (i8 & 512) != 0 ? Color.INSTANCE.m17842f() : j12;
        SelectionColors selectionColors2 = (i8 & 1024) != 0 ? null : selectionColors;
        long jM17842f11 = (i8 & C13781a.f101803n) != 0 ? Color.INSTANCE.m17842f() : j13;
        long jM17842f12 = (i8 & 4096) != 0 ? Color.INSTANCE.m17842f() : j14;
        long jM17842f13 = (i8 & Segment.SIZE) != 0 ? Color.INSTANCE.m17842f() : j15;
        long jM17842f14 = (i8 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? Color.INSTANCE.m17842f() : j16;
        long jM17842f15 = (32768 & i8) != 0 ? Color.INSTANCE.m17842f() : j17;
        long jM17842f16 = (65536 & i8) != 0 ? Color.INSTANCE.m17842f() : j18;
        long jM17842f17 = (131072 & i8) != 0 ? Color.INSTANCE.m17842f() : j19;
        long jM17842f18 = (262144 & i8) != 0 ? Color.INSTANCE.m17842f() : j20;
        long jM17842f19 = (524288 & i8) != 0 ? Color.INSTANCE.m17842f() : j21;
        long jM17842f20 = (1048576 & i8) != 0 ? Color.INSTANCE.m17842f() : j22;
        long jM17842f21 = (2097152 & i8) != 0 ? Color.INSTANCE.m17842f() : j23;
        long jM17842f22 = (4194304 & i8) != 0 ? Color.INSTANCE.m17842f() : j24;
        long jM17842f23 = (8388608 & i8) != 0 ? Color.INSTANCE.m17842f() : j25;
        long jM17842f24 = (16777216 & i8) != 0 ? Color.INSTANCE.m17842f() : j26;
        long jM17842f25 = (33554432 & i8) != 0 ? Color.INSTANCE.m17842f() : j27;
        long jM17842f26 = (67108864 & i8) != 0 ? Color.INSTANCE.m17842f() : j28;
        long jM17842f27 = (134217728 & i8) != 0 ? Color.INSTANCE.m17842f() : j29;
        long jM17842f28 = (268435456 & i8) != 0 ? Color.INSTANCE.m17842f() : j30;
        long jM17842f29 = (536870912 & i8) != 0 ? Color.INSTANCE.m17842f() : j31;
        long jM17842f30 = (i8 & 1073741824) != 0 ? Color.INSTANCE.m17842f() : j32;
        long jM17842f31 = (i9 & 1) != 0 ? Color.INSTANCE.m17842f() : j33;
        long jM17842f32 = (i9 & 2) != 0 ? Color.INSTANCE.m17842f() : j34;
        long jM17842f33 = (i9 & 4) != 0 ? Color.INSTANCE.m17842f() : j35;
        long jM17842f34 = (i9 & 8) != 0 ? Color.INSTANCE.m17842f() : j36;
        long jM17842f35 = (i9 & 16) != 0 ? Color.INSTANCE.m17842f() : j37;
        long jM17842f36 = (i9 & 32) != 0 ? Color.INSTANCE.m17842f() : j38;
        long jM17842f37 = (i9 & 64) != 0 ? Color.INSTANCE.m17842f() : j39;
        long jM17842f38 = (i9 & 128) != 0 ? Color.INSTANCE.m17842f() : j40;
        long jM17842f39 = (i9 & 256) != 0 ? Color.INSTANCE.m17842f() : j41;
        long jM17842f40 = (i9 & 512) != 0 ? Color.INSTANCE.m17842f() : j42;
        long jM17842f41 = (i9 & 1024) != 0 ? Color.INSTANCE.m17842f() : j43;
        long jM17842f42 = (i9 & C13781a.f101803n) != 0 ? Color.INSTANCE.m17842f() : j44;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1767617725, i3, i4, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1023)");
        }
        TextFieldColors textFieldColorsM13105b = m12342h(MaterialTheme.f18408a.m12007a(composer, 6), composer, (i7 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED).m13105b(jM17842f, jM17842f2, jM17842f3, jM17842f4, jM17842f5, jM17842f6, jM17842f7, jM17842f8, jM17842f9, jM17842f10, selectionColors2, jM17842f11, jM17842f12, jM17842f13, jM17842f14, jM17842f15, jM17842f16, jM17842f17, jM17842f18, jM17842f19, jM17842f20, jM17842f21, jM17842f22, jM17842f23, jM17842f24, jM17842f25, jM17842f26, jM17842f27, jM17842f28, jM17842f29, jM17842f30, jM17842f31, jM17842f32, jM17842f33, jM17842f34, jM17842f35, jM17842f36, jM17842f37, jM17842f38, jM17842f39, jM17842f40, jM17842f41, jM17842f42);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return textFieldColorsM13105b;
    }

    /* JADX INFO: renamed from: f */
    public final PaddingValues m12341f(float start, float top, float end, float bottom) {
        return PaddingKt.m5386d(start, top, end, bottom);
    }

    /* JADX INFO: renamed from: h */
    public final TextFieldColors m12342h(ColorScheme colorScheme, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-292363577, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-defaultOutlinedTextFieldColors> (TextFieldDefaults.kt:1071)");
        }
        TextFieldColors defaultOutlinedTextFieldColorsCached = colorScheme.getDefaultOutlinedTextFieldColorsCached();
        composer.mo14936q(1540400102);
        if (defaultOutlinedTextFieldColorsCached == null) {
            OutlinedTextFieldTokens outlinedTextFieldTokens = OutlinedTextFieldTokens.f23851a;
            long jM11249e = ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14449p());
            long jM11249e2 = ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14455v());
            long jM17826l = Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14436c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            long jM11249e3 = ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14443j());
            Color.Companion companion = Color.INSTANCE;
            defaultOutlinedTextFieldColorsCached = new TextFieldColors(jM11249e, jM11249e2, jM17826l, jM11249e3, companion.m17841e(), companion.m17841e(), companion.m17841e(), companion.m17841e(), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14434a()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14442i()), (SelectionColors) composer.mo14900C(TextSelectionColorsKt.m9024b()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14452s()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14431B()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14439f()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14446m()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14451r()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14430A()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14438e()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14445l()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14454u()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14433D()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14441h()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14448o()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14450q()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14459z()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14437d()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14444k()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14456w()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14456w()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14436c()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14456w()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14453t()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14432C()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14440g()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14447n()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14457x()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14457x()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14457x()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14457x()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14458y()), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14458y()), Color.m17826l(ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14458y()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.m11249e(colorScheme, outlinedTextFieldTokens.m14458y()), null);
            colorScheme.m11188c1(defaultOutlinedTextFieldColorsCached);
        }
        composer.mo14933n();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultOutlinedTextFieldColorsCached;
    }

    /* JADX INFO: renamed from: i */
    public final float m12343i() {
        return FocusedBorderThickness;
    }

    /* JADX INFO: renamed from: j */
    public final float m12344j() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: k */
    public final float m12345k() {
        return MinWidth;
    }

    /* JADX INFO: renamed from: l */
    public final Shape m12346l(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1066756961, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-shape> (TextFieldDefaults.kt:729)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(OutlinedTextFieldTokens.f23851a.m14435b(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: m */
    public final float m12347m() {
        return UnfocusedBorderThickness;
    }
}
