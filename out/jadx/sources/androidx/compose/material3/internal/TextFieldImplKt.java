package androidx.compose.material3.internal;

import androidx.compose.animation.ColorVectorConverterKt;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldKt;
import androidx.compose.material3.Typography;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.CacheDrawScope;
import androidx.compose.p005ui.draw.DrawModifierKt;
import androidx.compose.p005ui.draw.DrawResult;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorProducer;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.OutlineKt;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.colorspace.ColorSpace;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.drawscope.Fill;
import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.LayoutIdParentData;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.TextStyleKt;
import androidx.compose.p005ui.text.input.TransformedText;
import androidx.compose.p005ui.text.input.VisualTransformation;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a¢\u0002\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b2\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0015\b\u0002\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010#\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0003ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a-\u0010%\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0011\u0010\"\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0003ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a#\u0010)\u001a\u00020'*\u00020'2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0002H\u0000¢\u0006\u0004\b)\u0010*\u001a#\u0010/\u001a\u00020'*\u00020'2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101H\u0000¢\u0006\u0004\b4\u00105\u001a\u0019\u00106\u001a\u0002032\b\u00102\u001a\u0004\u0018\u000101H\u0000¢\u0006\u0004\b6\u00105\u001aH\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u000208H\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010>\"\u001a\u0010C\u001a\u00020?8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010@\u001a\u0004\bA\u0010B\"\u001a\u0010H\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u001a\u0010K\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010G\"\u001a\u0010M\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010E\u001a\u0004\bL\u0010G\"\u001a\u0010O\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010E\u001a\u0004\bN\u0010G\"\u001a\u0010R\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010E\u001a\u0004\bQ\u0010G\"\u001a\u0010U\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u0010E\u001a\u0004\bT\u0010G\"\u001a\u0010W\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010E\u001a\u0004\bV\u0010G\"\u001a\u0010[\u001a\u00020'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010X\u001a\u0004\bY\u0010Z\"\u001a\u0010`\u001a\u0004\u0018\u00010]*\u00020\\8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006c²\u0006\f\u0010a\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010b\u001a\u00020\u00118\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/material3/internal/TextFieldType;", "type", "", "value", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "innerTextField", "Landroidx/compose/ui/text/input/VisualTransformation;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "", "singleLine", "enabled", "isError", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Landroidx/compose/material3/TextFieldColors;", "colors", "container", "a", "(Landroidx/compose/material3/internal/TextFieldType;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/material3/TextFieldColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/graphics/Color;", "contentColor", "Landroidx/compose/ui/text/TextStyle;", "textStyle", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(JLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "e", "(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/Modifier;", "defaultErrorMessage", "i", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/ColorProducer;", "color", "Landroidx/compose/ui/graphics/Shape;", "shape", "u", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/ColorProducer;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/Placeable;", "placeable", "", "v", "(Landroidx/compose/ui/layout/Placeable;)I", "t", "focused", "Landroidx/compose/ui/unit/Dp;", "focusedBorderThickness", "unfocusedBorderThickness", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/BorderStroke;", "h", "(ZZZLandroidx/compose/material3/TextFieldColors;FFLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "Landroidx/compose/ui/unit/Constraints;", "J", "s", "()J", "ZeroConstraints", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "r", "()F", "TextFieldPadding", "c", "j", "HorizontalIconPadding", CampaignEx.JSON_KEY_AD_Q, "SupportingTopPadding", TtmlNode.TAG_P, "PrefixSuffixTextPadding", "f", "o", "MinTextLineHeight", "g", "m", "MinFocusedLabelLineHeight", C13832nb.f102296q, "MinSupportingTextLineHeight", "Landroidx/compose/ui/Modifier;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/ui/Modifier;", "IconDefaultSizeModifier", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "l", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;", "layoutId", "showPlaceholder", "showPrefixSuffix", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldImplKt {

    /* JADX INFO: renamed from: b */
    private static final float f22472b;

    /* JADX INFO: renamed from: g */
    private static final float f22477g;

    /* JADX INFO: renamed from: h */
    private static final float f22478h;

    /* JADX INFO: renamed from: i */
    private static final Modifier f22479i;

    /* JADX INFO: renamed from: a */
    private static final long f22471a = ConstraintsKt.m23530a(0, 0, 0, 0);

    /* JADX INFO: renamed from: c */
    private static final float f22473c = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: d */
    private static final float f22474d = C1840Dp.m23553h(4);

    /* JADX INFO: renamed from: e */
    private static final float f22475e = C1840Dp.m23553h(2);

    /* JADX INFO: renamed from: f */
    private static final float f22476f = C1840Dp.m23553h(24);

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22550a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f22551b;

        static {
            int[] iArr = new int[TextFieldType.values().length];
            try {
                iArr[TextFieldType.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextFieldType.Outlined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f22550a = iArr;
            int[] iArr2 = new int[InputPhase.values().length];
            try {
                iArr2[InputPhase.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[InputPhase.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[InputPhase.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f22551b = iArr2;
        }
    }

    static {
        float f3 = 16;
        f22472b = C1840Dp.m23553h(f3);
        f22477g = C1840Dp.m23553h(f3);
        f22478h = C1840Dp.m23553h(f3);
        float f4 = 48;
        f22479i = SizeKt.m5455a(Modifier.INSTANCE, C1840Dp.m23553h(f4), C1840Dp.m23553h(f4));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0141  */
    /* JADX WARN: Code duplicated, block: B:105:0x0147  */
    /* JADX WARN: Code duplicated, block: B:106:0x014a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0153  */
    /* JADX WARN: Code duplicated, block: B:110:0x0158  */
    /* JADX WARN: Code duplicated, block: B:112:0x015e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0165  */
    /* JADX WARN: Code duplicated, block: B:117:0x016a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0172  */
    /* JADX WARN: Code duplicated, block: B:122:0x0177  */
    /* JADX WARN: Code duplicated, block: B:124:0x017d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0183  */
    /* JADX WARN: Code duplicated, block: B:130:0x018c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0195  */
    /* JADX WARN: Code duplicated, block: B:134:0x019b  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:151:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:157:0x01db  */
    /* JADX WARN: Code duplicated, block: B:160:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:164:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:166:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:170:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:171:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:175:0x0204  */
    /* JADX WARN: Code duplicated, block: B:177:0x0209  */
    /* JADX WARN: Code duplicated, block: B:179:0x020d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0213  */
    /* JADX WARN: Code duplicated, block: B:182:0x0216  */
    /* JADX WARN: Code duplicated, block: B:186:0x021d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0220  */
    /* JADX WARN: Code duplicated, block: B:189:0x0224  */
    /* JADX WARN: Code duplicated, block: B:191:0x022a  */
    /* JADX WARN: Code duplicated, block: B:192:0x022d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0261 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:203:0x0263  */
    /* JADX WARN: Code duplicated, block: B:204:0x0265  */
    /* JADX WARN: Code duplicated, block: B:206:0x0269  */
    /* JADX WARN: Code duplicated, block: B:207:0x026b  */
    /* JADX WARN: Code duplicated, block: B:209:0x026f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0271  */
    /* JADX WARN: Code duplicated, block: B:212:0x0275  */
    /* JADX WARN: Code duplicated, block: B:213:0x0277  */
    /* JADX WARN: Code duplicated, block: B:215:0x027b  */
    /* JADX WARN: Code duplicated, block: B:216:0x027d  */
    /* JADX WARN: Code duplicated, block: B:218:0x0281  */
    /* JADX WARN: Code duplicated, block: B:219:0x0283  */
    /* JADX WARN: Code duplicated, block: B:221:0x0287  */
    /* JADX WARN: Code duplicated, block: B:222:0x028a  */
    /* JADX WARN: Code duplicated, block: B:224:0x028e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0290  */
    /* JADX WARN: Code duplicated, block: B:227:0x0294  */
    /* JADX WARN: Code duplicated, block: B:228:0x0296  */
    /* JADX WARN: Code duplicated, block: B:231:0x029e  */
    /* JADX WARN: Code duplicated, block: B:234:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:235:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:238:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:239:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:242:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:246:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:249:0x030c  */
    /* JADX WARN: Code duplicated, block: B:251:0x0311  */
    /* JADX WARN: Code duplicated, block: B:253:0x0317  */
    /* JADX WARN: Code duplicated, block: B:254:0x031a  */
    /* JADX WARN: Code duplicated, block: B:257:0x034a  */
    /* JADX WARN: Code duplicated, block: B:259:0x0358  */
    /* JADX WARN: Code duplicated, block: B:267:0x037d  */
    /* JADX WARN: Code duplicated, block: B:273:0x038c  */
    /* JADX WARN: Code duplicated, block: B:279:0x0399  */
    /* JADX WARN: Code duplicated, block: B:280:0x039b  */
    /* JADX WARN: Code duplicated, block: B:283:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:284:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:287:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:289:0x03e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:290:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:291:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:293:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:296:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:299:0x0417  */
    /* JADX WARN: Code duplicated, block: B:300:0x0423  */
    /* JADX WARN: Code duplicated, block: B:303:0x0430  */
    /* JADX WARN: Code duplicated, block: B:305:0x0433  */
    /* JADX WARN: Code duplicated, block: B:307:0x0436  */
    /* JADX WARN: Code duplicated, block: B:308:0x0439  */
    /* JADX WARN: Code duplicated, block: B:310:0x043f  */
    /* JADX WARN: Code duplicated, block: B:313:0x0446  */
    /* JADX WARN: Code duplicated, block: B:316:0x048f  */
    /* JADX WARN: Code duplicated, block: B:319:0x049f  */
    /* JADX WARN: Code duplicated, block: B:321:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:324:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:326:0x04ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:331:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:334:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:335:0x04de  */
    /* JADX WARN: Code duplicated, block: B:338:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:340:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:343:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:345:0x04f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:350:0x0502  */
    /* JADX WARN: Code duplicated, block: B:353:0x054b  */
    /* JADX WARN: Code duplicated, block: B:356:0x055b  */
    /* JADX WARN: Code duplicated, block: B:358:0x055e  */
    /* JADX WARN: Code duplicated, block: B:360:0x0561  */
    /* JADX WARN: Code duplicated, block: B:361:0x0564  */
    /* JADX WARN: Code duplicated, block: B:363:0x056a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:364:0x056c  */
    /* JADX WARN: Code duplicated, block: B:367:0x0573  */
    /* JADX WARN: Code duplicated, block: B:370:0x058f  */
    /* JADX WARN: Code duplicated, block: B:373:0x059f  */
    /* JADX WARN: Code duplicated, block: B:375:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:377:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:378:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:380:0x05ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:381:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:384:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:387:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    /* JADX WARN: Code duplicated, block: B:390:0x060c  */
    /* JADX WARN: Code duplicated, block: B:391:0x060f  */
    /* JADX WARN: Code duplicated, block: B:394:0x0617  */
    /* JADX WARN: Code duplicated, block: B:397:0x062b  */
    /* JADX WARN: Code duplicated, block: B:399:0x0633  */
    /* JADX WARN: Code duplicated, block: B:402:0x0653  */
    /* JADX WARN: Code duplicated, block: B:405:0x0661  */
    /* JADX WARN: Code duplicated, block: B:406:0x0664  */
    /* JADX WARN: Code duplicated, block: B:409:0x066c  */
    /* JADX WARN: Code duplicated, block: B:40:0x008f  */
    /* JADX WARN: Code duplicated, block: B:412:0x0685  */
    /* JADX WARN: Code duplicated, block: B:415:0x0693  */
    /* JADX WARN: Code duplicated, block: B:418:0x069b  */
    /* JADX WARN: Code duplicated, block: B:421:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:424:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:427:0x0701  */
    /* JADX WARN: Code duplicated, block: B:429:0x0709  */
    /* JADX WARN: Code duplicated, block: B:42:0x0095  */
    /* JADX WARN: Code duplicated, block: B:432:0x0729  */
    /* JADX WARN: Code duplicated, block: B:435:0x0734  */
    /* JADX WARN: Code duplicated, block: B:438:0x074d  */
    /* JADX WARN: Code duplicated, block: B:439:0x0753  */
    /* JADX WARN: Code duplicated, block: B:43:0x0098  */
    /* JADX WARN: Code duplicated, block: B:442:0x075a  */
    /* JADX WARN: Code duplicated, block: B:445:0x079e  */
    /* JADX WARN: Code duplicated, block: B:446:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:449:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:452:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:457:0x081a  */
    /* JADX WARN: Code duplicated, block: B:460:0x082d  */
    /* JADX WARN: Code duplicated, block: B:463:0x0847  */
    /* JADX WARN: Code duplicated, block: B:466:0x0869  */
    /* JADX WARN: Code duplicated, block: B:469:0x087a  */
    /* JADX WARN: Code duplicated, block: B:472:0x089a  */
    /* JADX WARN: Code duplicated, block: B:475:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:476:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:479:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:480:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:483:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:484:0x0903  */
    /* JADX WARN: Code duplicated, block: B:487:0x091f  */
    /* JADX WARN: Code duplicated, block: B:489:0x0922  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:490:0x0939  */
    /* JADX WARN: Code duplicated, block: B:492:0x0949  */
    /* JADX WARN: Code duplicated, block: B:495:0x0983  */
    /* JADX WARN: Code duplicated, block: B:497:0x0989  */
    /* JADX WARN: Code duplicated, block: B:499:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:502:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:506:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:508:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:82:0x0102  */
    /* JADX WARN: Code duplicated, block: B:84:0x0108  */
    /* JADX WARN: Code duplicated, block: B:85:0x010b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0116  */
    /* JADX WARN: Code duplicated, block: B:90:0x011b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0121  */
    /* JADX WARN: Code duplicated, block: B:94:0x0127  */
    /* JADX WARN: Code duplicated, block: B:95:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134 A[PHI: r38
      0x0134: PHI (r38v13 int) = (r38v4 int), (r38v7 int), (r38v8 int) binds: [B:98:0x0132, B:106:0x014a, B:105:0x0147] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:360:0x0561, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:377:0x05a5, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final void m13858a(final TextFieldType textFieldType, final String str, final Function2 function2, final VisualTransformation visualTransformation, final Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, boolean z2, boolean z3, boolean z4, final InteractionSource interactionSource, final PaddingValues paddingValues, final TextFieldColors textFieldColors, final Function2 function10, Composer composer, final int i3, final int i4, final int i5) {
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
        Function2 function11;
        Function2 function12;
        Function2 function13;
        Function2 function14;
        Function2 function15;
        Function2 function16;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i32;
        boolean z9;
        boolean z10;
        Object objMo11610a;
        String text;
        boolean zBooleanValue;
        InputPhase inputPhase;
        long jM13109f;
        int i33;
        final TextStyle bodyLarge;
        final TextStyle bodySmall;
        final Function2 function17;
        Function2 function18;
        Color.Companion companion;
        final Function2 function19;
        boolean z11;
        long jM22427h;
        long jM22427h2;
        long j3;
        boolean z12;
        Function2 function20;
        int[] iArr;
        int i34;
        float f3;
        int i35;
        float f4;
        int i36;
        float f5;
        int i37;
        float f6;
        final State stateM3661d;
        int i38;
        float f7;
        int i39;
        float f8;
        final State stateM3661d2;
        InputPhase inputPhase2;
        long j4;
        ColorSpace colorSpaceM17831q;
        boolean zMo14935p;
        Object objMo14909L;
        InputPhase inputPhase3;
        long j5;
        InputPhase inputPhase4;
        final State stateM3661d3;
        ColorSpace colorSpaceM17831q2;
        boolean zMo14935p2;
        Object objMo14909L2;
        int i40;
        final State stateM3661d4;
        final float fFloatValue;
        ComposableLambda composableLambdaM16516e;
        boolean z13;
        Object objMo14909L3;
        Composer.Companion companion2;
        ComposableLambda composableLambdaM16516e2;
        Object objMo14909L4;
        ComposableLambda composableLambdaM16516e3;
        ComposableLambda composableLambdaM16516e4;
        final long jM13110g;
        final Function2 function21;
        ComposableLambda composableLambdaM16516e5;
        final long jM13117n;
        final Function2 function22;
        int i41;
        ComposableLambda composableLambdaM16516e6;
        final long jM13114k;
        final Function2 function23;
        int i42;
        ComposableLambda composableLambdaM16516e7;
        int i43;
        final boolean z14;
        final Function2 function24;
        final Function2 function25;
        final Function2 function26;
        final Function2 function27;
        final Function2 function28;
        Object objMo14909L5;
        final MutableState mutableState;
        boolean zMo14939t;
        Object objMo14909L6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1514469103);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (composerMo14944y.mo14935p(textFieldType) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(str) ? 32 : 16;
        }
        int i44 = i6;
        if ((i5 & 4) == 0) {
            if ((i3 & 384) == 0) {
                i44 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
            }
            if ((i5 & 8) != 0) {
                i44 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14935p(visualTransformation)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i44 |= i7;
            }
            if ((i5 & 16) != 0) {
                i44 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i44 |= i8;
            }
            i9 = i5 & 32;
            if (i9 != 0) {
                i44 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i44 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i44 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i44 |= i12;
            }
            i13 = i5 & 128;
            if (i13 != 0) {
                i44 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i44 |= i14;
            }
            i15 = i5 & 256;
            if (i15 != 0) {
                i44 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function7)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i44 |= i16;
            }
            i17 = i5 & 512;
            i18 = DriveFile.MODE_READ_WRITE;
            if (i17 == 0) {
                i44 |= i18;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function8)) {
                    i18 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i18 = DriveFile.MODE_READ_ONLY;
                }
                i44 |= i18;
            }
            i19 = i5 & 1024;
            if (i19 != 0) {
                i20 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                i20 = i4 | (composerMo14944y.mo14911N(function9) ? 4 : 2);
            } else {
                i20 = i4;
            }
            i21 = i5 & C13781a.f101803n;
            if (i21 != 0) {
                i20 |= 48;
            } else if ((i4 & 48) == 0) {
                i20 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
            }
            i22 = i20;
            i23 = i5 & 4096;
            if (i23 != 0) {
                i22 |= 384;
                i24 = i23;
            } else {
                i24 = i23;
                if ((i4 & 384) != 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i22 |= i25;
                }
            }
            i26 = i5 & Segment.SIZE;
            if (i26 != 0) {
                i22 |= 3072;
            } else if ((i4 & 3072) != 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i27 = C13781a.f101803n;
                } else {
                    i27 = 1024;
                }
                i22 |= i27;
            }
            i28 = Http2.INITIAL_MAX_FRAME_SIZE;
            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                i22 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (!composerMo14944y.mo14935p(interactionSource)) {
                    i28 = Segment.SIZE;
                }
                i22 |= i28;
            }
            if ((32768 & i5) != 0) {
                i22 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(paddingValues)) {
                    i29 = 131072;
                } else {
                    i29 = 65536;
                }
                i22 |= i29;
            }
            if ((65536 & i5) != 0) {
                i22 |= 1572864;
            } else if ((i4 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(textFieldColors)) {
                    i30 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i30 = 524288;
                }
                i22 |= i30;
            }
            if ((131072 & i5) != 0) {
                i22 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function10)) {
                    i31 = 8388608;
                } else {
                    i31 = 4194304;
                }
                i22 |= i31;
            }
            if ((306783379 & i44) != 306783378 && (4793491 & i22) == 4793490 && composerMo14944y.mo14921b()) {
                composerMo14944y.mo14930k();
                function28 = function4;
                function27 = function5;
                function26 = function6;
                function24 = function7;
                function25 = function8;
                function23 = function9;
                z5 = z2;
                z13 = z3;
                z14 = z4;
            } else {
                if (i9 != 0) {
                    function11 = null;
                } else {
                    function11 = function4;
                }
                if (i11 != 0) {
                    function12 = null;
                } else {
                    function12 = function5;
                }
                if (i13 != 0) {
                    function13 = null;
                } else {
                    function13 = function6;
                }
                if (i15 != 0) {
                    function14 = null;
                } else {
                    function14 = function7;
                }
                if (i17 != 0) {
                    function15 = null;
                } else {
                    function15 = function8;
                }
                if (i19 != 0) {
                    function16 = null;
                } else {
                    function16 = function9;
                }
                if (i21 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i24 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i26 != 0) {
                    z7 = false;
                } else {
                    z7 = z4;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1514469103, i44, i22, "androidx.compose.material3.internal.CommonDecorationBox (TextFieldImpl.kt:96)");
                }
                if ((i44 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                i32 = i44;
                if ((i44 & 7168) == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | z8;
                Object objMo14909L7 = composerMo14944y.mo14909L();
                if (!z10 || objMo14909L7 == Composer.INSTANCE.m14946a()) {
                    objMo11610a = visualTransformation.mo11610a(new AnnotatedString(str, null, null, 6, null));
                    composerMo14944y.mo14902E(objMo11610a);
                } else {
                    objMo11610a = objMo14909L7;
                }
                text = ((TransformedText) objMo11610a).getText().getText();
                zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(interactionSource, composerMo14944y, (i22 >> 12) & 14).getValue()).booleanValue();
                if (zBooleanValue) {
                    inputPhase = InputPhase.Focused;
                } else if (text.length() == 0) {
                    inputPhase = InputPhase.UnfocusedEmpty;
                } else {
                    inputPhase = InputPhase.UnfocusedNotEmpty;
                }
                InputPhase inputPhase5 = inputPhase;
                jM13109f = textFieldColors.m13109f(z6, z7, zBooleanValue);
                i33 = i22;
                Typography typographyM12009c = MaterialTheme.f18408a.m12009c(composerMo14944y, 6);
                bodyLarge = typographyM12009c.getBodyLarge();
                bodySmall = typographyM12009c.getBodySmall();
                function17 = function14;
                function18 = function16;
                long jM22427h3 = bodyLarge.m22427h();
                companion = Color.INSTANCE;
                function19 = function15;
                z11 = !(Color.m17828n(jM22427h3, companion.m17842f()) || Color.m17828n(bodySmall.m22427h(), companion.m17842f())) || (!Color.m17828n(bodyLarge.m22427h(), companion.m17842f()) && Color.m17828n(bodySmall.m22427h(), companion.m17842f()));
                jM22427h = bodySmall.m22427h();
                if (z11 && jM22427h == 16) {
                    jM22427h = jM13109f;
                }
                jM22427h2 = bodyLarge.m22427h();
                if (z11 && jM22427h2 == 16) {
                    jM22427h2 = jM13109f;
                }
                j3 = jM22427h;
                if (function3 != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                Transition transitionM3665h = TransitionKt.m3665h(inputPhase5, "TextFieldInputState", composerMo14944y, 48, 0);
                TextFieldImplKt$TextFieldTransitionScope$labelProgress$1 textFieldImplKt$TextFieldTransitionScope$labelProgress$1 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelProgress$1
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m13897b(Transition.Segment segment, Composer composer2, int i45) {
                        composer2.mo14936q(1276209157);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1276209157, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:354)");
                        }
                        TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m13897b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                FloatCompanionObject floatCompanionObject = FloatCompanionObject.f175956a;
                TwoWayConverter twoWayConverterM3696i = VectorConvertersKt.m3696i(floatCompanionObject);
                InputPhase inputPhase6 = (InputPhase) transitionM3665h.m3604i();
                function20 = function13;
                composerMo14944y.mo14936q(-2036730335);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2036730335, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)");
                }
                iArr = WhenMappings.f22551b;
                i34 = iArr[inputPhase6.ordinal()];
                if (i34 == 1) {
                    f3 = 1.0f;
                } else if (i34 != 2) {
                    if (i34 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Float fValueOf = Float.valueOf(f3);
                InputPhase inputPhase7 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-2036730335);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2036730335, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)");
                }
                i35 = iArr[inputPhase7.ordinal()];
                if (i35 == 1) {
                    f4 = 1.0f;
                } else if (i35 != 2) {
                    if (i35 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                State stateM3661d5 = TransitionKt.m3661d(transitionM3665h, fValueOf, Float.valueOf(f4), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$labelProgress$1.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i, "LabelProgress", composerMo14944y, 196608);
                TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 textFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m13899b(Transition.Segment segment, Composer composer2, int i45) {
                        FiniteAnimationSpec finiteAnimationSpecM3257m;
                        composer2.mo14936q(-1154662212);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1154662212, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:367)");
                        }
                        InputPhase inputPhase8 = InputPhase.Focused;
                        InputPhase inputPhase9 = InputPhase.UnfocusedEmpty;
                        if (segment.mo2716a(inputPhase8, inputPhase9)) {
                            finiteAnimationSpecM3257m = AnimationSpecKt.m3258n(67, 0, EasingKt.m3363e(), 2, null);
                        } else {
                            finiteAnimationSpecM3257m = (segment.mo2716a(inputPhase9, inputPhase8) || segment.mo2716a(InputPhase.UnfocusedNotEmpty, inputPhase9)) ? AnimationSpecKt.m3257m(83, 67, EasingKt.m3363e()) : AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return finiteAnimationSpecM3257m;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m13899b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                TwoWayConverter twoWayConverterM3696i2 = VectorConvertersKt.m3696i(floatCompanionObject);
                InputPhase inputPhase8 = (InputPhase) transitionM3665h.m3604i();
                composerMo14944y.mo14936q(1435837472);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1435837472, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)");
                }
                i36 = iArr[inputPhase8.ordinal()];
                if (i36 == 1) {
                    f5 = 1.0f;
                } else {
                    if (i36 != 2) {
                        if (i36 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else if (!z12) {
                        f5 = 1.0f;
                    }
                    f5 = 0.0f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Float fValueOf2 = Float.valueOf(f5);
                InputPhase inputPhase9 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(1435837472);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1435837472, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)");
                }
                i37 = iArr[inputPhase9.ordinal()];
                if (i37 == 1) {
                    f6 = 1.0f;
                } else {
                    if (i37 != 2) {
                        if (i37 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else if (!z12) {
                        f6 = 1.0f;
                    }
                    f6 = 0.0f;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                stateM3661d = TransitionKt.m3661d(transitionM3665h, fValueOf2, Float.valueOf(f6), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i2, "PlaceholderOpacity", composerMo14944y, 196608);
                TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1 textFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m13900b(Transition.Segment segment, Composer composer2, int i45) {
                        composer2.mo14936q(-1868044898);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1868044898, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:396)");
                        }
                        TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m13900b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                TwoWayConverter twoWayConverterM3696i3 = VectorConvertersKt.m3696i(floatCompanionObject);
                InputPhase inputPhase10 = (InputPhase) transitionM3665h.m3604i();
                composerMo14944y.mo14936q(1128033978);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1128033978, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:398)");
                }
                i38 = iArr[inputPhase10.ordinal()];
                if (i38 != 1) {
                    if (i38 == 2) {
                        f7 = z12 ? 0.0f : 1.0f;
                    } else if (i38 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Float fValueOf3 = Float.valueOf(f7);
                InputPhase inputPhase11 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(1128033978);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1128033978, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:398)");
                }
                i39 = iArr[inputPhase11.ordinal()];
                if (i39 != 1) {
                    if (i39 == 2) {
                        f8 = z12 ? 0.0f : 1.0f;
                    } else if (i39 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                stateM3661d2 = TransitionKt.m3661d(transitionM3665h, fValueOf3, Float.valueOf(f8), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverterM3696i3, "PrefixSuffixOpacity", composerMo14944y, 196608);
                TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1 textFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m13898b(Transition.Segment segment, Composer composer2, int i45) {
                        composer2.mo14936q(1528582156);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1528582156, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:407)");
                        }
                        TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m13898b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                inputPhase2 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-107432127);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-107432127, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)");
                }
                if (iArr[inputPhase2.ordinal()] == 1) {
                    j4 = j3;
                } else {
                    j4 = jM22427h2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                colorSpaceM17831q = Color.m17831q(j4);
                zMo14935p = composerMo14944y.mo14935p(colorSpaceM17831q);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                TwoWayConverter twoWayConverter = (TwoWayConverter) objMo14909L;
                inputPhase3 = (InputPhase) transitionM3665h.m3604i();
                composerMo14944y.mo14936q(-107432127);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-107432127, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)");
                }
                if (iArr[inputPhase3.ordinal()] == 1) {
                    j5 = j3;
                } else {
                    j5 = jM22427h2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Color colorM17822h = Color.m17822h(j5);
                inputPhase4 = (InputPhase) transitionM3665h.m3612q();
                composerMo14944y.mo14936q(-107432127);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-107432127, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)");
                }
                if (iArr[inputPhase4.ordinal()] == 1) {
                    jM22427h2 = j3;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                stateM3661d3 = TransitionKt.m3661d(transitionM3665h, colorM17822h, Color.m17822h(jM22427h2), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1.invoke(transitionM3665h.m3610o(), composerMo14944y, 0), twoWayConverter, "LabelTextStyleColor", composerMo14944y, 196608);
                TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1 textFieldImplKt$TextFieldTransitionScope$labelContentColor$1 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1
                    /* JADX INFO: renamed from: b */
                    public final FiniteAnimationSpec m13896b(Transition.Segment segment, Composer composer2, int i45) {
                        composer2.mo14936q(-543659263);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-543659263, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:419)");
                        }
                        TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return tweenSpecM3258n;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m13896b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                };
                composerMo14944y.mo14936q(1023351670);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1023351670, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)");
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                colorSpaceM17831q2 = Color.m17831q(jM13109f);
                zMo14935p2 = composerMo14944y.mo14935p(colorSpaceM17831q2);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q2);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                TwoWayConverter twoWayConverter2 = (TwoWayConverter) objMo14909L2;
                composerMo14944y.mo14936q(1023351670);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1023351670, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)");
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                Color colorM17822h2 = Color.m17822h(jM13109f);
                composerMo14944y.mo14936q(1023351670);
                if (ComposerKt.m15069J()) {
                    i40 = 0;
                    ComposerKt.m15078S(1023351670, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)");
                } else {
                    i40 = 0;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composerMo14944y.mo14933n();
                stateM3661d4 = TransitionKt.m3661d(transitionM3665h, colorM17822h2, Color.m17822h(jM13109f), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$labelContentColor$1.invoke(transitionM3665h.m3610o(), composerMo14944y, Integer.valueOf(i40)), twoWayConverter2, "LabelContentColor", composerMo14944y, 196608);
                fFloatValue = ((Number) stateM3661d5.getValue()).floatValue();
                composerMo14944y.mo14936q(-156998101);
                if (function3 == null) {
                    composableLambdaM16516e = null;
                } else {
                    final boolean z15 = z11;
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(-1236585568, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13883b(Composer composer2, int i45) {
                            if ((i45 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1236585568, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
                            }
                            TextStyle textStyleM22449c = TextStyleKt.m22449c(bodyLarge, bodySmall, fFloatValue);
                            boolean z16 = z15;
                            State state = stateM3661d3;
                            if (z16) {
                                textStyleM22449c = textStyleM22449c.m22422b((15695871 & 1) != 0 ? textStyleM22449c.spanStyle.m22277g() : ((Color) state.getValue()).getValue(), (15695871 & 2) != 0 ? textStyleM22449c.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyleM22449c.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyleM22449c.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM22449c.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM22449c.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM22449c.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM22449c.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyleM22449c.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM22449c.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM22449c.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM22449c.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM22449c.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM22449c.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM22449c.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM22449c.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM22449c.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM22449c.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyleM22449c.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM22449c.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM22449c.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM22449c.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM22449c.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM22449c.paragraphStyle.getTextMotion() : null);
                            }
                            TextFieldImplKt.m13861d(((Color) stateM3661d4.getValue()).getValue(), textStyleM22449c, function3, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13883b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                z13 = z6;
                boolean z16 = z7;
                final long jM13111h = textFieldColors.m13111h(z13, z16, zBooleanValue);
                objMo14909L3 = composerMo14944y.mo14909L();
                companion2 = Composer.INSTANCE;
                if (objMo14909L3 == companion2.m14946a()) {
                    objMo14909L3 = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Boolean>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPlaceholder$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(((Number) stateM3661d.getValue()).floatValue() > 0.0f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                State state = (State) objMo14909L3;
                composerMo14944y.mo14936q(-156965270);
                if (function11 == 0 && text.length() == 0 && m13859b(state)) {
                    final Function2 function29 = function11;
                    composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-660524084, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13885b(Modifier modifier, Composer composer2, int i45) {
                            if ((i45 & 6) == 0) {
                                i45 |= composer2.mo14935p(modifier) ? 4 : 2;
                            }
                            if ((i45 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-660524084, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:161)");
                            }
                            boolean zMo14935p3 = composer2.mo14935p(stateM3661d);
                            final State state2 = stateM3661d;
                            Object objMo14909L8 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                                objMo14909L8 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13886b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state2.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13886b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L8);
                            }
                            Modifier modifierM17909a = GraphicsLayerModifierKt.m17909a(modifier, (Function1) objMo14909L8);
                            long j6 = jM13111h;
                            TextStyle textStyle = bodyLarge;
                            Function2 function30 = function29;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM17909a);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            TextFieldImplKt.m13861d(j6, textStyle, function30, composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m13885b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e2 = null;
                }
                composerMo14944y.mo14933n();
                final long jM13112i = textFieldColors.m13112i(z13, z16, zBooleanValue);
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion2.m14946a()) {
                    objMo14909L4 = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Boolean>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPrefixSuffix$2$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean invoke() {
                            return Boolean.valueOf(((Number) stateM3661d2.getValue()).floatValue() > 0.0f);
                        }
                    });
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                State state2 = (State) objMo14909L4;
                composerMo14944y.mo14936q(-156940524);
                if (function17 == null && m13860c(state2)) {
                    composableLambdaM16516e3 = ComposableLambdaKt.m16516e(274398694, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13887b(Composer composer2, int i45) {
                            if ((i45 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(274398694, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:178)");
                            }
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            boolean zMo14935p3 = composer2.mo14935p(stateM3661d2);
                            final State state3 = stateM3661d2;
                            Object objMo14909L8 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                                objMo14909L8 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13888b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state3.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13888b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L8);
                            }
                            Modifier modifierM17909a = GraphicsLayerModifierKt.m17909a(companion3, (Function1) objMo14909L8);
                            long j6 = jM13112i;
                            TextStyle textStyle = bodyLarge;
                            Function2 function30 = function17;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM17909a);
                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion4.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion4.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                            Function2 function2M19970b = companion4.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            TextFieldImplKt.m13861d(j6, textStyle, function30, composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13887b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e3 = null;
                }
                composerMo14944y.mo14933n();
                final long jM13113j = textFieldColors.m13113j(z13, z16, zBooleanValue);
                composerMo14944y.mo14936q(-156921964);
                if (function19 == null && m13860c(state2)) {
                    composableLambdaM16516e4 = ComposableLambdaKt.m16516e(-1526229403, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13889b(Composer composer2, int i45) {
                            if ((i45 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1526229403, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:192)");
                            }
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            boolean zMo14935p3 = composer2.mo14935p(stateM3661d2);
                            final State state3 = stateM3661d2;
                            Object objMo14909L8 = composer2.mo14909L();
                            if (zMo14935p3 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                                objMo14909L8 = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m13890b(GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.mo17924c(((Number) state3.getValue()).floatValue());
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m13890b((GraphicsLayerScope) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L8);
                            }
                            Modifier modifierM17909a = GraphicsLayerModifierKt.m17909a(companion3, (Function1) objMo14909L8);
                            long j6 = jM13113j;
                            TextStyle textStyle = bodyLarge;
                            Function2 function30 = function19;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM17909a);
                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion4.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion4.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                            Function2 function2M19970b = companion4.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            TextFieldImplKt.m13861d(j6, textStyle, function30, composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13889b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    composableLambdaM16516e4 = null;
                }
                composerMo14944y.mo14933n();
                jM13110g = textFieldColors.m13110g(z13, z16, zBooleanValue);
                composerMo14944y.mo14936q(-156902962);
                if (function12 == 0) {
                    function21 = function12;
                    composableLambdaM16516e5 = null;
                } else {
                    function21 = function12;
                    composableLambdaM16516e5 = ComposableLambdaKt.m16516e(-130107406, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13884b(Composer composer2, int i45) {
                            if ((i45 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-130107406, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:205)");
                            }
                            TextFieldImplKt.m13862e(jM13110g, function21, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13884b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                jM13117n = textFieldColors.m13117n(z13, z16, zBooleanValue);
                composerMo14944y.mo14936q(-156893937);
                if (function20 == null) {
                    function22 = function20;
                    i41 = 54;
                    composableLambdaM16516e6 = null;
                } else {
                    function22 = function20;
                    i41 = 54;
                    composableLambdaM16516e6 = ComposableLambdaKt.m16516e(2079816678, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13892b(Composer composer2, int i45) {
                            if ((i45 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2079816678, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:211)");
                            }
                            TextFieldImplKt.m13862e(jM13117n, function22, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13892b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                }
                composerMo14944y.mo14933n();
                jM13114k = textFieldColors.m13114k(z13, z16, zBooleanValue);
                composerMo14944y.mo14936q(-156884470);
                if (function18 == null) {
                    function23 = function18;
                    composableLambdaM16516e7 = null;
                    i42 = 1;
                } else {
                    function23 = function18;
                    i42 = 1;
                    composableLambdaM16516e7 = ComposableLambdaKt.m16516e(1263707005, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedSupporting$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13891b(Composer composer2, int i45) {
                            if ((i45 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1263707005, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:218)");
                            }
                            TextFieldImplKt.m13861d(jM13114k, bodySmall, function23, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13891b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, i41);
                }
                composerMo14944y.mo14933n();
                i43 = WhenMappings.f22550a[textFieldType.ordinal()];
                if (i43 == i42) {
                    composerMo14944y.mo14936q(-568105095);
                    TextFieldKt.m13145c(Modifier.INSTANCE, function2, composableLambdaM16516e, composableLambdaM16516e2, composableLambdaM16516e5, composableLambdaM16516e6, composableLambdaM16516e3, composableLambdaM16516e4, z5, fFloatValue, ComposableLambdaKt.m16516e(1750327932, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$containerWithId$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13882b(Composer composer2, int i45) {
                            if ((i45 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1750327932, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:229)");
                            }
                            Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "Container");
                            Function2 function30 = function10;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19667b);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function30.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13882b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composableLambdaM16516e7, paddingValues, composerMo14944y, ((i32 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i33 << 21) & 234881024), ((i33 >> 9) & 896) | 6);
                    composerMo14944y.mo14933n();
                    Unit unit = Unit.f175455a;
                } else if (i43 != 2) {
                    composerMo14944y.mo14936q(-565271199);
                    composerMo14944y.mo14933n();
                    Unit unit2 = Unit.f175455a;
                } else {
                    composerMo14944y.mo14936q(-567018607);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (objMo14909L5 == companion2.m14946a()) {
                        objMo14909L5 = SnapshotStateKt__SnapshotStateKt.m15856e(Size.m17531c(Size.INSTANCE.m17543b()), null, 2, null);
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    mutableState = (MutableState) objMo14909L5;
                    ComposableLambda composableLambdaM16516e8 = ComposableLambdaKt.m16516e(157291737, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13881b(Composer composer2, int i45) {
                            if ((i45 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(157291737, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:255)");
                            }
                            Modifier modifierM12363l = OutlinedTextFieldKt.m12363l(LayoutIdKt.m19667b(Modifier.INSTANCE, "Container"), new MutablePropertyReference0Impl(mutableState) { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1.1
                                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                                public Object get() {
                                    return ((MutableState) this.receiver).getValue();
                                }

                                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                                public void set(Object obj) {
                                    ((MutableState) this.receiver).setValue(obj);
                                }
                            }, paddingValues);
                            Function2 function30 = function10;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM12363l);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function30.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m13881b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    zMo14939t = composerMo14944y.mo14939t(fFloatValue);
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (zMo14939t || objMo14909L6 == companion2.m14946a()) {
                        objMo14909L6 = new Function1<Size, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m13880b(long j6) {
                                float fM17537i = Size.m17537i(j6) * fFloatValue;
                                float fM17535g = Size.m17535g(j6) * fFloatValue;
                                if (Size.m17537i(((Size) mutableState.getValue()).getPackedValue()) == fM17537i && Size.m17535g(((Size) mutableState.getValue()).getPackedValue()) == fM17535g) {
                                    return;
                                }
                                mutableState.setValue(Size.m17531c(androidx.compose.p005ui.geometry.SizeKt.m17544a(fM17537i, fM17535g)));
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m13880b(((Size) obj).getPackedValue());
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    OutlinedTextFieldKt.m12354c(companion3, function2, composableLambdaM16516e2, composableLambdaM16516e, composableLambdaM16516e5, composableLambdaM16516e6, composableLambdaM16516e3, composableLambdaM16516e4, z5, fFloatValue, (Function1) objMo14909L6, composableLambdaM16516e8, composableLambdaM16516e7, paddingValues, composerMo14944y, ((i32 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i33 << 21) & 234881024), ((i33 >> 6) & 7168) | 48);
                    composerMo14944y.mo14933n();
                    Unit unit3 = Unit.f175455a;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z14 = z16;
                function24 = function17;
                function25 = function19;
                function26 = function22;
                function27 = function21;
                function28 = function11;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final boolean z17 = z5;
                final boolean z18 = z13;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13893b(Composer composer2, int i45) {
                        TextFieldImplKt.m13858a(textFieldType, str, function2, visualTransformation, function3, function28, function27, function26, function24, function25, function23, z17, z18, z14, interactionSource, paddingValues, textFieldColors, function10, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13893b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i44 |= 384;
        if ((i5 & 8) != 0) {
            i44 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14935p(visualTransformation)) {
                i7 = C13781a.f101803n;
            } else {
                i7 = 1024;
            }
            i44 |= i7;
        }
        if ((i5 & 16) != 0) {
            i44 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i8 = Segment.SIZE;
            }
            i44 |= i8;
        }
        i9 = i5 & 32;
        if (i9 != 0) {
            i44 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i44 |= i10;
        }
        i11 = i5 & 64;
        if (i11 != 0) {
            i44 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14911N(function5)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i44 |= i12;
        }
        i13 = i5 & 128;
        if (i13 != 0) {
            i44 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function6)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i44 |= i14;
        }
        i15 = i5 & 256;
        if (i15 != 0) {
            i44 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function7)) {
                i16 = 67108864;
            } else {
                i16 = 33554432;
            }
            i44 |= i16;
        }
        i17 = i5 & 512;
        i18 = DriveFile.MODE_READ_WRITE;
        if (i17 == 0) {
            i44 |= i18;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function8)) {
                i18 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i18 = DriveFile.MODE_READ_ONLY;
            }
            i44 |= i18;
        }
        i19 = i5 & 1024;
        if (i19 != 0) {
            i20 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i20 = i4 | (composerMo14944y.mo14911N(function9) ? 4 : 2);
        } else {
            i20 = i4;
        }
        i21 = i5 & C13781a.f101803n;
        if (i21 != 0) {
            i20 |= 48;
        } else if ((i4 & 48) == 0) {
            i20 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        i22 = i20;
        i23 = i5 & 4096;
        if (i23 != 0) {
            i22 |= 384;
            i24 = i23;
        } else {
            i24 = i23;
            if ((i4 & 384) != 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i22 |= i25;
            }
        }
        i26 = i5 & Segment.SIZE;
        if (i26 != 0) {
            i22 |= 3072;
        } else if ((i4 & 3072) != 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i27 = C13781a.f101803n;
            } else {
                i27 = 1024;
            }
            i22 |= i27;
        }
        i28 = Http2.INITIAL_MAX_FRAME_SIZE;
        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            i22 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (!composerMo14944y.mo14935p(interactionSource)) {
                i28 = Segment.SIZE;
            }
            i22 |= i28;
        }
        if ((32768 & i5) != 0) {
            i22 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (composerMo14944y.mo14935p(paddingValues)) {
                i29 = 131072;
            } else {
                i29 = 65536;
            }
            i22 |= i29;
        }
        if ((65536 & i5) != 0) {
            i22 |= 1572864;
        } else if ((i4 & 1572864) == 0) {
            if (composerMo14944y.mo14935p(textFieldColors)) {
                i30 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i30 = 524288;
            }
            i22 |= i30;
        }
        if ((131072 & i5) != 0) {
            i22 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function10)) {
                i31 = 8388608;
            } else {
                i31 = 4194304;
            }
            i22 |= i31;
        }
        if ((306783379 & i44) != 306783378) {
            if (i9 != 0) {
                function11 = null;
            } else {
                function11 = function4;
            }
            if (i11 != 0) {
                function12 = null;
            } else {
                function12 = function5;
            }
            if (i13 != 0) {
                function13 = null;
            } else {
                function13 = function6;
            }
            if (i15 != 0) {
                function14 = null;
            } else {
                function14 = function7;
            }
            if (i17 != 0) {
                function15 = null;
            } else {
                function15 = function8;
            }
            if (i19 != 0) {
                function16 = null;
            } else {
                function16 = function9;
            }
            if (i21 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i24 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            if (i26 != 0) {
                z7 = false;
            } else {
                z7 = z4;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1514469103, i44, i22, "androidx.compose.material3.internal.CommonDecorationBox (TextFieldImpl.kt:96)");
            }
            if ((i44 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            i32 = i44;
            if ((i44 & 7168) == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | z8;
            Object objMo14909L8 = composerMo14944y.mo14909L();
            if (z10) {
                objMo11610a = visualTransformation.mo11610a(new AnnotatedString(str, null, null, 6, null));
                composerMo14944y.mo14902E(objMo11610a);
            } else {
                objMo11610a = visualTransformation.mo11610a(new AnnotatedString(str, null, null, 6, null));
                composerMo14944y.mo14902E(objMo11610a);
            }
            text = ((TransformedText) objMo11610a).getText().getText();
            zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(interactionSource, composerMo14944y, (i22 >> 12) & 14).getValue()).booleanValue();
            if (zBooleanValue) {
                inputPhase = InputPhase.Focused;
            } else if (text.length() == 0) {
                inputPhase = InputPhase.UnfocusedEmpty;
            } else {
                inputPhase = InputPhase.UnfocusedNotEmpty;
            }
            InputPhase inputPhase12 = inputPhase;
            jM13109f = textFieldColors.m13109f(z6, z7, zBooleanValue);
            i33 = i22;
            Typography typographyM12009c2 = MaterialTheme.f18408a.m12009c(composerMo14944y, 6);
            bodyLarge = typographyM12009c2.getBodyLarge();
            bodySmall = typographyM12009c2.getBodySmall();
            function17 = function14;
            function18 = function16;
            long jM22427h4 = bodyLarge.m22427h();
            companion = Color.INSTANCE;
            function19 = function15;
            if (Color.m17828n(jM22427h4, companion.m17842f())) {
            }
            jM22427h = bodySmall.m22427h();
            if (z11) {
                jM22427h = jM13109f;
            }
            jM22427h2 = bodyLarge.m22427h();
            if (z11) {
                jM22427h2 = jM13109f;
            }
            j3 = jM22427h;
            if (function3 != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            Transition transitionM3665h2 = TransitionKt.m3665h(inputPhase12, "TextFieldInputState", composerMo14944y, 48, 0);
            TextFieldImplKt$TextFieldTransitionScope$labelProgress$1 textFieldImplKt$TextFieldTransitionScope$labelProgress$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelProgress$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13897b(Transition.Segment segment, Composer composer2, int i45) {
                    composer2.mo14936q(1276209157);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1276209157, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:354)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13897b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.f175956a;
            TwoWayConverter twoWayConverterM3696i4 = VectorConvertersKt.m3696i(floatCompanionObject2);
            InputPhase inputPhase13 = (InputPhase) transitionM3665h2.m3604i();
            function20 = function13;
            composerMo14944y.mo14936q(-2036730335);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2036730335, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)");
            }
            iArr = WhenMappings.f22551b;
            i34 = iArr[inputPhase13.ordinal()];
            if (i34 == 1) {
                f3 = 1.0f;
            } else if (i34 != 2) {
                if (i34 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf4 = Float.valueOf(f3);
            InputPhase inputPhase14 = (InputPhase) transitionM3665h2.m3612q();
            composerMo14944y.mo14936q(-2036730335);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2036730335, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)");
            }
            i35 = iArr[inputPhase14.ordinal()];
            if (i35 == 1) {
                f4 = 1.0f;
            } else if (i35 != 2) {
                if (i35 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            State stateM3661d6 = TransitionKt.m3661d(transitionM3665h2, fValueOf4, Float.valueOf(f4), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$labelProgress$2.invoke(transitionM3665h2.m3610o(), composerMo14944y, 0), twoWayConverterM3696i4, "LabelProgress", composerMo14944y, 196608);
            TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 textFieldImplKt$TextFieldTransitionScope$placeholderOpacity$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13899b(Transition.Segment segment, Composer composer2, int i45) {
                    FiniteAnimationSpec finiteAnimationSpecM3257m;
                    composer2.mo14936q(-1154662212);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1154662212, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:367)");
                    }
                    InputPhase inputPhase15 = InputPhase.Focused;
                    InputPhase inputPhase16 = InputPhase.UnfocusedEmpty;
                    if (segment.mo2716a(inputPhase15, inputPhase16)) {
                        finiteAnimationSpecM3257m = AnimationSpecKt.m3258n(67, 0, EasingKt.m3363e(), 2, null);
                    } else {
                        finiteAnimationSpecM3257m = (segment.mo2716a(inputPhase16, inputPhase15) || segment.mo2716a(InputPhase.UnfocusedNotEmpty, inputPhase16)) ? AnimationSpecKt.m3257m(83, 67, EasingKt.m3363e()) : AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return finiteAnimationSpecM3257m;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13899b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i5 = VectorConvertersKt.m3696i(floatCompanionObject2);
            InputPhase inputPhase15 = (InputPhase) transitionM3665h2.m3604i();
            composerMo14944y.mo14936q(1435837472);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1435837472, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)");
            }
            i36 = iArr[inputPhase15.ordinal()];
            if (i36 == 1) {
                f5 = 1.0f;
            } else {
                if (i36 != 2) {
                    if (i36 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z12) {
                    f5 = 1.0f;
                }
                f5 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf5 = Float.valueOf(f5);
            InputPhase inputPhase16 = (InputPhase) transitionM3665h2.m3612q();
            composerMo14944y.mo14936q(1435837472);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1435837472, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)");
            }
            i37 = iArr[inputPhase16.ordinal()];
            if (i37 == 1) {
                f6 = 1.0f;
            } else {
                if (i37 != 2) {
                    if (i37 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z12) {
                    f6 = 1.0f;
                }
                f6 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d = TransitionKt.m3661d(transitionM3665h2, fValueOf5, Float.valueOf(f6), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$placeholderOpacity$2.invoke(transitionM3665h2.m3610o(), composerMo14944y, 0), twoWayConverterM3696i5, "PlaceholderOpacity", composerMo14944y, 196608);
            TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1 textFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13900b(Transition.Segment segment, Composer composer2, int i45) {
                    composer2.mo14936q(-1868044898);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1868044898, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:396)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13900b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i6 = VectorConvertersKt.m3696i(floatCompanionObject2);
            InputPhase inputPhase17 = (InputPhase) transitionM3665h2.m3604i();
            composerMo14944y.mo14936q(1128033978);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1128033978, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:398)");
            }
            i38 = iArr[inputPhase17.ordinal()];
            if (i38 != 1) {
                if (i38 == 2) {
                    if (i38 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z12) {
                }
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf6 = Float.valueOf(f7);
            InputPhase inputPhase18 = (InputPhase) transitionM3665h2.m3612q();
            composerMo14944y.mo14936q(1128033978);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1128033978, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:398)");
            }
            i39 = iArr[inputPhase18.ordinal()];
            if (i39 != 1) {
                if (i39 == 2) {
                    if (i39 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z12) {
                }
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d2 = TransitionKt.m3661d(transitionM3665h2, fValueOf6, Float.valueOf(f8), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$2.invoke(transitionM3665h2.m3610o(), composerMo14944y, 0), twoWayConverterM3696i6, "PrefixSuffixOpacity", composerMo14944y, 196608);
            TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1 textFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13898b(Transition.Segment segment, Composer composer2, int i45) {
                    composer2.mo14936q(1528582156);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1528582156, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:407)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13898b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            inputPhase2 = (InputPhase) transitionM3665h2.m3612q();
            composerMo14944y.mo14936q(-107432127);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-107432127, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)");
            }
            if (iArr[inputPhase2.ordinal()] == 1) {
                j4 = j3;
            } else {
                j4 = jM22427h2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            colorSpaceM17831q = Color.m17831q(j4);
            zMo14935p = composerMo14944y.mo14935p(colorSpaceM17831q);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q);
                composerMo14944y.mo14902E(objMo14909L);
            }
            TwoWayConverter twoWayConverter3 = (TwoWayConverter) objMo14909L;
            inputPhase3 = (InputPhase) transitionM3665h2.m3604i();
            composerMo14944y.mo14936q(-107432127);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-107432127, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)");
            }
            if (iArr[inputPhase3.ordinal()] == 1) {
                j5 = j3;
            } else {
                j5 = jM22427h2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Color colorM17822h3 = Color.m17822h(j5);
            inputPhase4 = (InputPhase) transitionM3665h2.m3612q();
            composerMo14944y.mo14936q(-107432127);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-107432127, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)");
            }
            if (iArr[inputPhase4.ordinal()] == 1) {
                jM22427h2 = j3;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d3 = TransitionKt.m3661d(transitionM3665h2, colorM17822h3, Color.m17822h(jM22427h2), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$2.invoke(transitionM3665h2.m3610o(), composerMo14944y, 0), twoWayConverter3, "LabelTextStyleColor", composerMo14944y, 196608);
            TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1 textFieldImplKt$TextFieldTransitionScope$labelContentColor$2 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13896b(Transition.Segment segment, Composer composer2, int i45) {
                    composer2.mo14936q(-543659263);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-543659263, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:419)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13896b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            composerMo14944y.mo14936q(1023351670);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1023351670, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            colorSpaceM17831q2 = Color.m17831q(jM13109f);
            zMo14935p2 = composerMo14944y.mo14935p(colorSpaceM17831q2);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q2);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q2);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            TwoWayConverter twoWayConverter4 = (TwoWayConverter) objMo14909L2;
            composerMo14944y.mo14936q(1023351670);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1023351670, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Color colorM17822h4 = Color.m17822h(jM13109f);
            composerMo14944y.mo14936q(1023351670);
            if (ComposerKt.m15069J()) {
                i40 = 0;
                ComposerKt.m15078S(1023351670, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)");
            } else {
                i40 = 0;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d4 = TransitionKt.m3661d(transitionM3665h2, colorM17822h4, Color.m17822h(jM13109f), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$labelContentColor$2.invoke(transitionM3665h2.m3610o(), composerMo14944y, Integer.valueOf(i40)), twoWayConverter4, "LabelContentColor", composerMo14944y, 196608);
            fFloatValue = ((Number) stateM3661d6.getValue()).floatValue();
            composerMo14944y.mo14936q(-156998101);
            if (function3 == null) {
                composableLambdaM16516e = null;
            } else {
                final boolean z19 = z11;
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-1236585568, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13883b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1236585568, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
                        }
                        TextStyle textStyleM22449c = TextStyleKt.m22449c(bodyLarge, bodySmall, fFloatValue);
                        boolean z110 = z19;
                        State state3 = stateM3661d3;
                        if (z110) {
                            textStyleM22449c = textStyleM22449c.m22422b((15695871 & 1) != 0 ? textStyleM22449c.spanStyle.m22277g() : ((Color) state3.getValue()).getValue(), (15695871 & 2) != 0 ? textStyleM22449c.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyleM22449c.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyleM22449c.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM22449c.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM22449c.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM22449c.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM22449c.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyleM22449c.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM22449c.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM22449c.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM22449c.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM22449c.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM22449c.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM22449c.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM22449c.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM22449c.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM22449c.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyleM22449c.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM22449c.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM22449c.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM22449c.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM22449c.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM22449c.paragraphStyle.getTextMotion() : null);
                        }
                        TextFieldImplKt.m13861d(((Color) stateM3661d4.getValue()).getValue(), textStyleM22449c, function3, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13883b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            z13 = z6;
            boolean z110 = z7;
            final long jM13111h2 = textFieldColors.m13111h(z13, z110, zBooleanValue);
            objMo14909L3 = composerMo14944y.mo14909L();
            companion2 = Composer.INSTANCE;
            if (objMo14909L3 == companion2.m14946a()) {
                objMo14909L3 = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Boolean>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPlaceholder$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(((Number) stateM3661d.getValue()).floatValue() > 0.0f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L3);
            }
            State state3 = (State) objMo14909L3;
            composerMo14944y.mo14936q(-156965270);
            if (function11 == 0) {
                composableLambdaM16516e2 = null;
            } else {
                composableLambdaM16516e2 = null;
            }
            composerMo14944y.mo14933n();
            final long jM13112i2 = textFieldColors.m13112i(z13, z110, zBooleanValue);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion2.m14946a()) {
                objMo14909L4 = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Boolean>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPrefixSuffix$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(((Number) stateM3661d2.getValue()).floatValue() > 0.0f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L4);
            }
            State state4 = (State) objMo14909L4;
            composerMo14944y.mo14936q(-156940524);
            if (function17 == null) {
                composableLambdaM16516e3 = null;
            } else {
                composableLambdaM16516e3 = null;
            }
            composerMo14944y.mo14933n();
            final long jM13113j2 = textFieldColors.m13113j(z13, z110, zBooleanValue);
            composerMo14944y.mo14936q(-156921964);
            if (function19 == null) {
                composableLambdaM16516e4 = null;
            } else {
                composableLambdaM16516e4 = null;
            }
            composerMo14944y.mo14933n();
            jM13110g = textFieldColors.m13110g(z13, z110, zBooleanValue);
            composerMo14944y.mo14936q(-156902962);
            if (function12 == 0) {
                function21 = function12;
                composableLambdaM16516e5 = null;
            } else {
                function21 = function12;
                composableLambdaM16516e5 = ComposableLambdaKt.m16516e(-130107406, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13884b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-130107406, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:205)");
                        }
                        TextFieldImplKt.m13862e(jM13110g, function21, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13884b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            jM13117n = textFieldColors.m13117n(z13, z110, zBooleanValue);
            composerMo14944y.mo14936q(-156893937);
            if (function20 == null) {
                function22 = function20;
                i41 = 54;
                composableLambdaM16516e6 = null;
            } else {
                function22 = function20;
                i41 = 54;
                composableLambdaM16516e6 = ComposableLambdaKt.m16516e(2079816678, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13892b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2079816678, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:211)");
                        }
                        TextFieldImplKt.m13862e(jM13117n, function22, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13892b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            jM13114k = textFieldColors.m13114k(z13, z110, zBooleanValue);
            composerMo14944y.mo14936q(-156884470);
            if (function18 == null) {
                function23 = function18;
                composableLambdaM16516e7 = null;
                i42 = 1;
            } else {
                function23 = function18;
                i42 = 1;
                composableLambdaM16516e7 = ComposableLambdaKt.m16516e(1263707005, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedSupporting$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13891b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1263707005, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:218)");
                        }
                        TextFieldImplKt.m13861d(jM13114k, bodySmall, function23, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13891b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, i41);
            }
            composerMo14944y.mo14933n();
            i43 = WhenMappings.f22550a[textFieldType.ordinal()];
            if (i43 == i42) {
                composerMo14944y.mo14936q(-568105095);
                TextFieldKt.m13145c(Modifier.INSTANCE, function2, composableLambdaM16516e, composableLambdaM16516e2, composableLambdaM16516e5, composableLambdaM16516e6, composableLambdaM16516e3, composableLambdaM16516e4, z5, fFloatValue, ComposableLambdaKt.m16516e(1750327932, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$containerWithId$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13882b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1750327932, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:229)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "Container");
                        Function2 function30 = function10;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19667b);
                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion4.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion4.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                        Function2 function2M19970b = companion4.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function30.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13882b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composableLambdaM16516e7, paddingValues, composerMo14944y, ((i32 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i33 << 21) & 234881024), ((i33 >> 9) & 896) | 6);
                composerMo14944y.mo14933n();
                Unit unit4 = Unit.f175455a;
            } else if (i43 != 2) {
                composerMo14944y.mo14936q(-565271199);
                composerMo14944y.mo14933n();
                Unit unit5 = Unit.f175455a;
            } else {
                composerMo14944y.mo14936q(-567018607);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion2.m14946a()) {
                    objMo14909L5 = SnapshotStateKt__SnapshotStateKt.m15856e(Size.m17531c(Size.INSTANCE.m17543b()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                mutableState = (MutableState) objMo14909L5;
                ComposableLambda composableLambdaM16516e9 = ComposableLambdaKt.m16516e(157291737, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13881b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(157291737, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:255)");
                        }
                        Modifier modifierM12363l = OutlinedTextFieldKt.m12363l(LayoutIdKt.m19667b(Modifier.INSTANCE, "Container"), new MutablePropertyReference0Impl(mutableState) { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1.1
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            public Object get() {
                                return ((MutableState) this.receiver).getValue();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(Object obj) {
                                ((MutableState) this.receiver).setValue(obj);
                            }
                        }, paddingValues);
                        Function2 function30 = function10;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM12363l);
                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion4.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion4.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                        Function2 function2M19970b = companion4.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function30.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13881b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                zMo14939t = composerMo14944y.mo14939t(fFloatValue);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (zMo14939t) {
                    objMo14909L6 = new Function1<Size, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13880b(long j6) {
                            float fM17537i = Size.m17537i(j6) * fFloatValue;
                            float fM17535g = Size.m17535g(j6) * fFloatValue;
                            if (Size.m17537i(((Size) mutableState.getValue()).getPackedValue()) == fM17537i && Size.m17535g(((Size) mutableState.getValue()).getPackedValue()) == fM17535g) {
                                return;
                            }
                            mutableState.setValue(Size.m17531c(androidx.compose.p005ui.geometry.SizeKt.m17544a(fM17537i, fM17535g)));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13880b(((Size) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                } else {
                    objMo14909L6 = new Function1<Size, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13880b(long j6) {
                            float fM17537i = Size.m17537i(j6) * fFloatValue;
                            float fM17535g = Size.m17535g(j6) * fFloatValue;
                            if (Size.m17537i(((Size) mutableState.getValue()).getPackedValue()) == fM17537i && Size.m17535g(((Size) mutableState.getValue()).getPackedValue()) == fM17535g) {
                                return;
                            }
                            mutableState.setValue(Size.m17531c(androidx.compose.p005ui.geometry.SizeKt.m17544a(fM17537i, fM17535g)));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13880b(((Size) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                OutlinedTextFieldKt.m12354c(companion4, function2, composableLambdaM16516e2, composableLambdaM16516e, composableLambdaM16516e5, composableLambdaM16516e6, composableLambdaM16516e3, composableLambdaM16516e4, z5, fFloatValue, (Function1) objMo14909L6, composableLambdaM16516e9, composableLambdaM16516e7, paddingValues, composerMo14944y, ((i32 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i33 << 21) & 234881024), ((i33 >> 6) & 7168) | 48);
                composerMo14944y.mo14933n();
                Unit unit6 = Unit.f175455a;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z14 = z110;
            function24 = function17;
            function25 = function19;
            function26 = function22;
            function27 = function21;
            function28 = function11;
        } else {
            if (i9 != 0) {
                function11 = null;
            } else {
                function11 = function4;
            }
            if (i11 != 0) {
                function12 = null;
            } else {
                function12 = function5;
            }
            if (i13 != 0) {
                function13 = null;
            } else {
                function13 = function6;
            }
            if (i15 != 0) {
                function14 = null;
            } else {
                function14 = function7;
            }
            if (i17 != 0) {
                function15 = null;
            } else {
                function15 = function8;
            }
            if (i19 != 0) {
                function16 = null;
            } else {
                function16 = function9;
            }
            if (i21 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i24 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            if (i26 != 0) {
                z7 = false;
            } else {
                z7 = z4;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1514469103, i44, i22, "androidx.compose.material3.internal.CommonDecorationBox (TextFieldImpl.kt:96)");
            }
            if ((i44 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            i32 = i44;
            if ((i44 & 7168) == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | z8;
            Object objMo14909L9 = composerMo14944y.mo14909L();
            if (z10) {
                objMo11610a = visualTransformation.mo11610a(new AnnotatedString(str, null, null, 6, null));
                composerMo14944y.mo14902E(objMo11610a);
            } else {
                objMo11610a = visualTransformation.mo11610a(new AnnotatedString(str, null, null, 6, null));
                composerMo14944y.mo14902E(objMo11610a);
            }
            text = ((TransformedText) objMo11610a).getText().getText();
            zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(interactionSource, composerMo14944y, (i22 >> 12) & 14).getValue()).booleanValue();
            if (zBooleanValue) {
                inputPhase = InputPhase.Focused;
            } else if (text.length() == 0) {
                inputPhase = InputPhase.UnfocusedEmpty;
            } else {
                inputPhase = InputPhase.UnfocusedNotEmpty;
            }
            InputPhase inputPhase19 = inputPhase;
            jM13109f = textFieldColors.m13109f(z6, z7, zBooleanValue);
            i33 = i22;
            Typography typographyM12009c3 = MaterialTheme.f18408a.m12009c(composerMo14944y, 6);
            bodyLarge = typographyM12009c3.getBodyLarge();
            bodySmall = typographyM12009c3.getBodySmall();
            function17 = function14;
            function18 = function16;
            long jM22427h5 = bodyLarge.m22427h();
            companion = Color.INSTANCE;
            function19 = function15;
            if (Color.m17828n(jM22427h5, companion.m17842f())) {
            }
            jM22427h = bodySmall.m22427h();
            if (z11) {
                jM22427h = jM13109f;
            }
            jM22427h2 = bodyLarge.m22427h();
            if (z11) {
                jM22427h2 = jM13109f;
            }
            j3 = jM22427h;
            if (function3 != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            Transition transitionM3665h3 = TransitionKt.m3665h(inputPhase19, "TextFieldInputState", composerMo14944y, 48, 0);
            TextFieldImplKt$TextFieldTransitionScope$labelProgress$1 textFieldImplKt$TextFieldTransitionScope$labelProgress$3 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelProgress$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13897b(Transition.Segment segment, Composer composer2, int i45) {
                    composer2.mo14936q(1276209157);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1276209157, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:354)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13897b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            FloatCompanionObject floatCompanionObject3 = FloatCompanionObject.f175956a;
            TwoWayConverter twoWayConverterM3696i7 = VectorConvertersKt.m3696i(floatCompanionObject3);
            InputPhase inputPhase110 = (InputPhase) transitionM3665h3.m3604i();
            function20 = function13;
            composerMo14944y.mo14936q(-2036730335);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2036730335, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)");
            }
            iArr = WhenMappings.f22551b;
            i34 = iArr[inputPhase110.ordinal()];
            if (i34 == 1) {
                f3 = 1.0f;
            } else if (i34 != 2) {
                if (i34 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf7 = Float.valueOf(f3);
            InputPhase inputPhase111 = (InputPhase) transitionM3665h3.m3612q();
            composerMo14944y.mo14936q(-2036730335);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2036730335, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:356)");
            }
            i35 = iArr[inputPhase111.ordinal()];
            if (i35 == 1) {
                f4 = 1.0f;
            } else if (i35 != 2) {
                if (i35 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f4 = 1.0f;
            } else {
                f4 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            State stateM3661d7 = TransitionKt.m3661d(transitionM3665h3, fValueOf7, Float.valueOf(f4), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$labelProgress$3.invoke(transitionM3665h3.m3610o(), composerMo14944y, 0), twoWayConverterM3696i7, "LabelProgress", composerMo14944y, 196608);
            TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 textFieldImplKt$TextFieldTransitionScope$placeholderOpacity$3 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13899b(Transition.Segment segment, Composer composer2, int i45) {
                    FiniteAnimationSpec finiteAnimationSpecM3257m;
                    composer2.mo14936q(-1154662212);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1154662212, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:367)");
                    }
                    InputPhase inputPhase112 = InputPhase.Focused;
                    InputPhase inputPhase113 = InputPhase.UnfocusedEmpty;
                    if (segment.mo2716a(inputPhase112, inputPhase113)) {
                        finiteAnimationSpecM3257m = AnimationSpecKt.m3258n(67, 0, EasingKt.m3363e(), 2, null);
                    } else {
                        finiteAnimationSpecM3257m = (segment.mo2716a(inputPhase113, inputPhase112) || segment.mo2716a(InputPhase.UnfocusedNotEmpty, inputPhase113)) ? AnimationSpecKt.m3257m(83, 67, EasingKt.m3363e()) : AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return finiteAnimationSpecM3257m;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13899b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i8 = VectorConvertersKt.m3696i(floatCompanionObject3);
            InputPhase inputPhase112 = (InputPhase) transitionM3665h3.m3604i();
            composerMo14944y.mo14936q(1435837472);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1435837472, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)");
            }
            i36 = iArr[inputPhase112.ordinal()];
            if (i36 == 1) {
                f5 = 1.0f;
            } else {
                if (i36 != 2) {
                    if (i36 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z12) {
                    f5 = 1.0f;
                }
                f5 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf8 = Float.valueOf(f5);
            InputPhase inputPhase113 = (InputPhase) transitionM3665h3.m3612q();
            composerMo14944y.mo14936q(1435837472);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1435837472, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:386)");
            }
            i37 = iArr[inputPhase113.ordinal()];
            if (i37 == 1) {
                f6 = 1.0f;
            } else {
                if (i37 != 2) {
                    if (i37 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (!z12) {
                    f6 = 1.0f;
                }
                f6 = 0.0f;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d = TransitionKt.m3661d(transitionM3665h3, fValueOf8, Float.valueOf(f6), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$placeholderOpacity$3.invoke(transitionM3665h3.m3610o(), composerMo14944y, 0), twoWayConverterM3696i8, "PlaceholderOpacity", composerMo14944y, 196608);
            TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1 textFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$3 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Float>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13900b(Transition.Segment segment, Composer composer2, int i45) {
                    composer2.mo14936q(-1868044898);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1868044898, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:396)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13900b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            TwoWayConverter twoWayConverterM3696i9 = VectorConvertersKt.m3696i(floatCompanionObject3);
            InputPhase inputPhase114 = (InputPhase) transitionM3665h3.m3604i();
            composerMo14944y.mo14936q(1128033978);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1128033978, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:398)");
            }
            i38 = iArr[inputPhase114.ordinal()];
            if (i38 != 1) {
                if (i38 == 2) {
                    if (i38 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z12) {
                }
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Float fValueOf9 = Float.valueOf(f7);
            InputPhase inputPhase115 = (InputPhase) transitionM3665h3.m3612q();
            composerMo14944y.mo14936q(1128033978);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1128033978, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:398)");
            }
            i39 = iArr[inputPhase115.ordinal()];
            if (i39 != 1) {
                if (i39 == 2) {
                    if (i39 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else if (z12) {
                }
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d2 = TransitionKt.m3661d(transitionM3665h3, fValueOf9, Float.valueOf(f8), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$prefixSuffixOpacity$3.invoke(transitionM3665h3.m3610o(), composerMo14944y, 0), twoWayConverterM3696i9, "PrefixSuffixOpacity", composerMo14944y, 196608);
            TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1 textFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$3 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13898b(Transition.Segment segment, Composer composer2, int i45) {
                    composer2.mo14936q(1528582156);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1528582156, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:407)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13898b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            inputPhase2 = (InputPhase) transitionM3665h3.m3612q();
            composerMo14944y.mo14936q(-107432127);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-107432127, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)");
            }
            if (iArr[inputPhase2.ordinal()] == 1) {
                j4 = j3;
            } else {
                j4 = jM22427h2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            colorSpaceM17831q = Color.m17831q(j4);
            zMo14935p = composerMo14944y.mo14935p(colorSpaceM17831q);
            objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q);
                composerMo14944y.mo14902E(objMo14909L);
            }
            TwoWayConverter twoWayConverter5 = (TwoWayConverter) objMo14909L;
            inputPhase3 = (InputPhase) transitionM3665h3.m3604i();
            composerMo14944y.mo14936q(-107432127);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-107432127, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)");
            }
            if (iArr[inputPhase3.ordinal()] == 1) {
                j5 = j3;
            } else {
                j5 = jM22427h2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Color colorM17822h5 = Color.m17822h(j5);
            inputPhase4 = (InputPhase) transitionM3665h3.m3612q();
            composerMo14944y.mo14936q(-107432127);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-107432127, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:410)");
            }
            if (iArr[inputPhase4.ordinal()] == 1) {
                jM22427h2 = j3;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d3 = TransitionKt.m3661d(transitionM3665h3, colorM17822h5, Color.m17822h(jM22427h2), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$3.invoke(transitionM3665h3.m3610o(), composerMo14944y, 0), twoWayConverter5, "LabelTextStyleColor", composerMo14944y, 196608);
            TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1 textFieldImplKt$TextFieldTransitionScope$labelContentColor$3 = new Function3<Transition.Segment<InputPhase>, Composer, Integer, FiniteAnimationSpec<Color>>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelContentColor$1
                /* JADX INFO: renamed from: b */
                public final FiniteAnimationSpec m13896b(Transition.Segment segment, Composer composer2, int i45) {
                    composer2.mo14936q(-543659263);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-543659263, i45, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:419)");
                    }
                    TweenSpec tweenSpecM3258n = AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return tweenSpecM3258n;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m13896b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            };
            composerMo14944y.mo14936q(1023351670);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1023351670, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            colorSpaceM17831q2 = Color.m17831q(jM13109f);
            zMo14935p2 = composerMo14944y.mo14935p(colorSpaceM17831q2);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q2);
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = (TwoWayConverter) ColorVectorConverterKt.m2814a(companion).invoke(colorSpaceM17831q2);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            TwoWayConverter twoWayConverter6 = (TwoWayConverter) objMo14909L2;
            composerMo14944y.mo14936q(1023351670);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1023351670, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            Color colorM17822h6 = Color.m17822h(jM13109f);
            composerMo14944y.mo14936q(1023351670);
            if (ComposerKt.m15069J()) {
                i40 = 0;
                ComposerKt.m15078S(1023351670, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:421)");
            } else {
                i40 = 0;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composerMo14944y.mo14933n();
            stateM3661d4 = TransitionKt.m3661d(transitionM3665h3, colorM17822h6, Color.m17822h(jM13109f), (FiniteAnimationSpec) textFieldImplKt$TextFieldTransitionScope$labelContentColor$3.invoke(transitionM3665h3.m3610o(), composerMo14944y, Integer.valueOf(i40)), twoWayConverter6, "LabelContentColor", composerMo14944y, 196608);
            fFloatValue = ((Number) stateM3661d7.getValue()).floatValue();
            composerMo14944y.mo14936q(-156998101);
            if (function3 == null) {
                composableLambdaM16516e = null;
            } else {
                final boolean z111 = z11;
                composableLambdaM16516e = ComposableLambdaKt.m16516e(-1236585568, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13883b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1236585568, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
                        }
                        TextStyle textStyleM22449c = TextStyleKt.m22449c(bodyLarge, bodySmall, fFloatValue);
                        boolean z112 = z111;
                        State state5 = stateM3661d3;
                        if (z112) {
                            textStyleM22449c = textStyleM22449c.m22422b((15695871 & 1) != 0 ? textStyleM22449c.spanStyle.m22277g() : ((Color) state5.getValue()).getValue(), (15695871 & 2) != 0 ? textStyleM22449c.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyleM22449c.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyleM22449c.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM22449c.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM22449c.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM22449c.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM22449c.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyleM22449c.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM22449c.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM22449c.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM22449c.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM22449c.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM22449c.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM22449c.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM22449c.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM22449c.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM22449c.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyleM22449c.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM22449c.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM22449c.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM22449c.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM22449c.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM22449c.paragraphStyle.getTextMotion() : null);
                        }
                        TextFieldImplKt.m13861d(((Color) stateM3661d4.getValue()).getValue(), textStyleM22449c, function3, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13883b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            z13 = z6;
            boolean z112 = z7;
            final long jM13111h3 = textFieldColors.m13111h(z13, z112, zBooleanValue);
            objMo14909L3 = composerMo14944y.mo14909L();
            companion2 = Composer.INSTANCE;
            if (objMo14909L3 == companion2.m14946a()) {
                objMo14909L3 = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Boolean>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPlaceholder$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(((Number) stateM3661d.getValue()).floatValue() > 0.0f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L3);
            }
            State state5 = (State) objMo14909L3;
            composerMo14944y.mo14936q(-156965270);
            if (function11 == 0) {
                composableLambdaM16516e2 = null;
            } else {
                composableLambdaM16516e2 = null;
            }
            composerMo14944y.mo14933n();
            final long jM13112i3 = textFieldColors.m13112i(z13, z112, zBooleanValue);
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion2.m14946a()) {
                objMo14909L4 = SnapshotStateKt.m15821d(SnapshotStateKt.m15834q(), new Function0<Boolean>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$showPrefixSuffix$2$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(((Number) stateM3661d2.getValue()).floatValue() > 0.0f);
                    }
                });
                composerMo14944y.mo14902E(objMo14909L4);
            }
            State state6 = (State) objMo14909L4;
            composerMo14944y.mo14936q(-156940524);
            if (function17 == null) {
                composableLambdaM16516e3 = null;
            } else {
                composableLambdaM16516e3 = null;
            }
            composerMo14944y.mo14933n();
            final long jM13113j3 = textFieldColors.m13113j(z13, z112, zBooleanValue);
            composerMo14944y.mo14936q(-156921964);
            if (function19 == null) {
                composableLambdaM16516e4 = null;
            } else {
                composableLambdaM16516e4 = null;
            }
            composerMo14944y.mo14933n();
            jM13110g = textFieldColors.m13110g(z13, z112, zBooleanValue);
            composerMo14944y.mo14936q(-156902962);
            if (function12 == 0) {
                function21 = function12;
                composableLambdaM16516e5 = null;
            } else {
                function21 = function12;
                composableLambdaM16516e5 = ComposableLambdaKt.m16516e(-130107406, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13884b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-130107406, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:205)");
                        }
                        TextFieldImplKt.m13862e(jM13110g, function21, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13884b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            jM13117n = textFieldColors.m13117n(z13, z112, zBooleanValue);
            composerMo14944y.mo14936q(-156893937);
            if (function20 == null) {
                function22 = function20;
                i41 = 54;
                composableLambdaM16516e6 = null;
            } else {
                function22 = function20;
                i41 = 54;
                composableLambdaM16516e6 = ComposableLambdaKt.m16516e(2079816678, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13892b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(2079816678, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:211)");
                        }
                        TextFieldImplKt.m13862e(jM13117n, function22, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13892b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
            }
            composerMo14944y.mo14933n();
            jM13114k = textFieldColors.m13114k(z13, z112, zBooleanValue);
            composerMo14944y.mo14936q(-156884470);
            if (function18 == null) {
                function23 = function18;
                composableLambdaM16516e7 = null;
                i42 = 1;
            } else {
                function23 = function18;
                i42 = 1;
                composableLambdaM16516e7 = ComposableLambdaKt.m16516e(1263707005, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$decoratedSupporting$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13891b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1263707005, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:218)");
                        }
                        TextFieldImplKt.m13861d(jM13114k, bodySmall, function23, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13891b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, i41);
            }
            composerMo14944y.mo14933n();
            i43 = WhenMappings.f22550a[textFieldType.ordinal()];
            if (i43 == i42) {
                composerMo14944y.mo14936q(-568105095);
                TextFieldKt.m13145c(Modifier.INSTANCE, function2, composableLambdaM16516e, composableLambdaM16516e2, composableLambdaM16516e5, composableLambdaM16516e6, composableLambdaM16516e3, composableLambdaM16516e4, z5, fFloatValue, ComposableLambdaKt.m16516e(1750327932, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$containerWithId$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13882b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1750327932, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:229)");
                        }
                        Modifier modifierM19667b = LayoutIdKt.m19667b(Modifier.INSTANCE, "Container");
                        Function2 function30 = function10;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM19667b);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion5.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion5.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion5.m19973e());
                        Function2 function2M19970b = companion5.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion5.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function30.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13882b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composableLambdaM16516e7, paddingValues, composerMo14944y, ((i32 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i33 << 21) & 234881024), ((i33 >> 9) & 896) | 6);
                composerMo14944y.mo14933n();
                Unit unit7 = Unit.f175455a;
            } else if (i43 != 2) {
                composerMo14944y.mo14936q(-565271199);
                composerMo14944y.mo14933n();
                Unit unit8 = Unit.f175455a;
            } else {
                composerMo14944y.mo14936q(-567018607);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion2.m14946a()) {
                    objMo14909L5 = SnapshotStateKt__SnapshotStateKt.m15856e(Size.m17531c(Size.INSTANCE.m17543b()), null, 2, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                mutableState = (MutableState) objMo14909L5;
                ComposableLambda composableLambdaM16516e10 = ComposableLambdaKt.m16516e(157291737, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13881b(Composer composer2, int i45) {
                        if ((i45 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(157291737, i45, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:255)");
                        }
                        Modifier modifierM12363l = OutlinedTextFieldKt.m12363l(LayoutIdKt.m19667b(Modifier.INSTANCE, "Container"), new MutablePropertyReference0Impl(mutableState) { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1.1
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            public Object get() {
                                return ((MutableState) this.receiver).getValue();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(Object obj) {
                                ((MutableState) this.receiver).setValue(obj);
                            }
                        }, paddingValues);
                        Function2 function30 = function10;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM12363l);
                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion5.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion5.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion5.m19973e());
                        Function2 function2M19970b = companion5.m19970b();
                        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion5.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function30.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m13881b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                Modifier.Companion companion5 = Modifier.INSTANCE;
                zMo14939t = composerMo14944y.mo14939t(fFloatValue);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (zMo14939t) {
                    objMo14909L6 = new Function1<Size, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13880b(long j6) {
                            float fM17537i = Size.m17537i(j6) * fFloatValue;
                            float fM17535g = Size.m17535g(j6) * fFloatValue;
                            if (Size.m17537i(((Size) mutableState.getValue()).getPackedValue()) == fM17537i && Size.m17535g(((Size) mutableState.getValue()).getPackedValue()) == fM17535g) {
                                return;
                            }
                            mutableState.setValue(Size.m17531c(androidx.compose.p005ui.geometry.SizeKt.m17544a(fM17537i, fM17535g)));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13880b(((Size) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                } else {
                    objMo14909L6 = new Function1<Size, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$3$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m13880b(long j6) {
                            float fM17537i = Size.m17537i(j6) * fFloatValue;
                            float fM17535g = Size.m17535g(j6) * fFloatValue;
                            if (Size.m17537i(((Size) mutableState.getValue()).getPackedValue()) == fM17537i && Size.m17535g(((Size) mutableState.getValue()).getPackedValue()) == fM17535g) {
                                return;
                            }
                            mutableState.setValue(Size.m17531c(androidx.compose.p005ui.geometry.SizeKt.m17544a(fM17537i, fM17535g)));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m13880b(((Size) obj).getPackedValue());
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                OutlinedTextFieldKt.m12354c(companion5, function2, composableLambdaM16516e2, composableLambdaM16516e, composableLambdaM16516e5, composableLambdaM16516e6, composableLambdaM16516e3, composableLambdaM16516e4, z5, fFloatValue, (Function1) objMo14909L6, composableLambdaM16516e10, composableLambdaM16516e7, paddingValues, composerMo14944y, ((i32 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i33 << 21) & 234881024), ((i33 >> 6) & 7168) | 48);
                composerMo14944y.mo14933n();
                Unit unit9 = Unit.f175455a;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z14 = z112;
            function24 = function17;
            function25 = function19;
            function26 = function22;
            function27 = function21;
            function28 = function11;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final boolean z113 = z5;
            final boolean z114 = z13;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$CommonDecorationBox$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13893b(Composer composer2, int i45) {
                    TextFieldImplKt.m13858a(textFieldType, str, function2, visualTransformation, function3, function28, function27, function26, function24, function25, function23, z113, z114, z14, interactionSource, paddingValues, textFieldColors, function10, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13893b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    private static final boolean m13859b(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m13860c(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m13861d(final long j3, final TextStyle textStyle, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(1208685580);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14941v(j3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14935p(textStyle) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1208685580, i4, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:298)");
            }
            ProvideContentColorTextStyleKt.m13848a(j3, textStyle, function2, composerMo14944y, i4 & 1022);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$Decoration$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13894b(Composer composer2, int i5) {
                    TextFieldImplKt.m13861d(j3, textStyle, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13894b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m13862e(final long j3, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(660142980);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14941v(j3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(660142980, i4, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:303)");
            }
            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j3)), function2, composerMo14944y, (i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$Decoration$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m13895b(Composer composer2, int i5) {
                    TextFieldImplKt.m13862e(j3, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m13895b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public static final State m13865h(boolean z2, boolean z3, boolean z4, TextFieldColors textFieldColors, float f3, float f4, Composer composer, int i3) {
        State stateM15832o;
        State stateM15832o2;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2047013045, i3, -1, "androidx.compose.material3.internal.animateBorderStrokeAsState (TextFieldImpl.kt:441)");
        }
        long jM13108e = textFieldColors.m13108e(z2, z3, z4);
        if (z2) {
            composer.mo14936q(1023053998);
            stateM15832o = SingleValueAnimationKt.m3128a(jM13108e, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer, 48, 12);
            composer.mo14933n();
        } else {
            composer.mo14936q(1023165505);
            stateM15832o = SnapshotStateKt.m15832o(Color.m17822h(jM13108e), composer, 0);
            composer.mo14933n();
        }
        State state = stateM15832o;
        if (z2) {
            composer.mo14936q(1023269417);
            stateM15832o2 = AnimateAsStateKt.m3211c(z4 ? f3 : f4, AnimationSpecKt.m3258n(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 0, null, 6, null), null, null, composer, 48, 12);
            composer.mo14933n();
        } else {
            composer.mo14936q(1023478388);
            stateM15832o2 = SnapshotStateKt.m15832o(C1840Dp.m23551d(f4), composer, (i3 >> 15) & 14);
            composer.mo14933n();
        }
        State stateM15832o3 = SnapshotStateKt.m15832o(BorderStrokeKt.m3936a(((C1840Dp) stateM15832o2.getValue()).getValue(), ((Color) state.getValue()).getValue()), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM15832o3;
    }

    /* JADX INFO: renamed from: i */
    public static final Modifier m13866i(Modifier modifier, boolean z2, final String str) {
        return z2 ? SemanticsModifierKt.m21748d(modifier, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$defaultErrorSemantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13901b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                SemanticsPropertiesKt.m21902o(semanticsPropertyReceiver, str);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13901b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        }, 1, null) : modifier;
    }

    /* JADX INFO: renamed from: j */
    public static final float m13867j() {
        return f22473c;
    }

    /* JADX INFO: renamed from: k */
    public static final Modifier m13868k() {
        return f22479i;
    }

    /* JADX INFO: renamed from: l */
    public static final Object m13869l(IntrinsicMeasurable intrinsicMeasurable) {
        Object parentData = intrinsicMeasurable.getParentData();
        LayoutIdParentData layoutIdParentData = parentData instanceof LayoutIdParentData ? (LayoutIdParentData) parentData : null;
        if (layoutIdParentData != null) {
            return layoutIdParentData.getLayoutId();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final float m13870m() {
        return f22477g;
    }

    /* JADX INFO: renamed from: n */
    public static final float m13871n() {
        return f22478h;
    }

    /* JADX INFO: renamed from: o */
    public static final float m13872o() {
        return f22476f;
    }

    /* JADX INFO: renamed from: p */
    public static final float m13873p() {
        return f22475e;
    }

    /* JADX INFO: renamed from: q */
    public static final float m13874q() {
        return f22474d;
    }

    /* JADX INFO: renamed from: r */
    public static final float m13875r() {
        return f22472b;
    }

    /* JADX INFO: renamed from: s */
    public static final long m13876s() {
        return f22471a;
    }

    /* JADX INFO: renamed from: t */
    public static final int m13877t(Placeable placeable) {
        if (placeable != null) {
            return placeable.getHeight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: u */
    public static final Modifier m13878u(Modifier modifier, final ColorProducer colorProducer, final Shape shape) {
        return DrawModifierKt.m17139c(modifier, new Function1<CacheDrawScope, DrawResult>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$textFieldBackground$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DrawResult invoke(CacheDrawScope cacheDrawScope) {
                final Outline outlineMo3980a = shape.mo3980a(cacheDrawScope.m17120b(), cacheDrawScope.getLayoutDirection(), cacheDrawScope);
                final ColorProducer colorProducer2 = colorProducer;
                return cacheDrawScope.m17123p(new Function1<DrawScope, Unit>() { // from class: androidx.compose.material3.internal.TextFieldImplKt$textFieldBackground$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m13903b(DrawScope drawScope) {
                        OutlineKt.m18022d(drawScope, outlineMo3980a, colorProducer2.mo9527a(), (60 & 4) != 0 ? 1.0f : 0.0f, (60 & 8) != 0 ? Fill.f26874a : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? DrawScope.INSTANCE.m18477a() : 0);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m13903b((DrawScope) obj);
                        return Unit.f175455a;
                    }
                });
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public static final int m13879v(Placeable placeable) {
        if (placeable != null) {
            return placeable.getWidth();
        }
        return 0;
    }
}
