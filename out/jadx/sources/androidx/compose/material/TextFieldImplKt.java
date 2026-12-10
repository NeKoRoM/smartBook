package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.AlphaKt;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001aÛ\u0001\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b2\u0013\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001aT\u0010&\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2 \u0010%\u001a\u001c\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a#\u0010*\u001a\u00020(*\u00020(2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u0002H\u0000¢\u0006\u0004\b*\u0010+\u001a\u0019\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b/\u00100\u001a\u0019\u00101\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b1\u00100\"\u001a\u00106\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u00103\u001a\u0004\b4\u00105\"\u001a\u0010;\u001a\u0002078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u00108\u001a\u0004\b9\u0010:\"\u001a\u0010=\u001a\u0002078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u00108\u001a\u0004\b<\u0010:\"\u001a\u0010A\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u0010>\u001a\u0004\b?\u0010@\"\u001a\u0010F\u001a\u0004\u0018\u00010C*\u00020B8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006G"}, m150671d2 = {"Landroidx/compose/material/TextFieldType;", "type", "", "value", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "innerTextField", "Landroidx/compose/ui/text/input/VisualTransformation;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "", "singleLine", "enabled", "isError", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/material/TextFieldColors;", "colors", "border", "a", "(Landroidx/compose/material/TextFieldType;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/Color;", "contentColor", "Landroidx/compose/ui/text/TextStyle;", "typography", "", "contentAlpha", "Landroidx/compose/runtime/ComposableOpenTarget;", "index", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JLandroidx/compose/ui/text/TextStyle;Ljava/lang/Float;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/Modifier;", "defaultErrorMessage", "c", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/Placeable;", "placeable", "", "j", "(Landroidx/compose/ui/layout/Placeable;)I", "i", "Landroidx/compose/ui/unit/Constraints;", "J", "h", "()J", "ZeroConstraints", "Landroidx/compose/ui/unit/Dp;", "F", "g", "()F", "TextFieldPadding", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "HorizontalIconPadding", "Landroidx/compose/ui/Modifier;", "e", "()Landroidx/compose/ui/Modifier;", "IconDefaultSizeModifier", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "f", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Ljava/lang/Object;", "layoutId", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldImplKt {

    /* JADX INFO: renamed from: a */
    private static final long f15040a = ConstraintsKt.m23530a(0, 0, 0, 0);

    /* JADX INFO: renamed from: b */
    private static final float f15041b = C1840Dp.m23553h(16);

    /* JADX INFO: renamed from: c */
    private static final float f15042c = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: d */
    private static final Modifier f15043d;

    static {
        float f3 = 48;
        f15043d = SizeKt.m5455a(Modifier.INSTANCE, C1840Dp.m23553h(f3), C1840Dp.m23553h(f3));
    }

    /* JADX INFO: renamed from: a */
    public static final void m10394a(final TextFieldType textFieldType, final String str, final Function2 function2, final VisualTransformation visualTransformation, final Function2 function3, final Function2 function4, final Function2 function5, final Function2 function6, final boolean z2, final boolean z3, final boolean z4, final InteractionSource interactionSource, final PaddingValues paddingValues, final Shape shape, final TextFieldColors textFieldColors, final Function2 function7, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        InputPhase inputPhase;
        Composer composer2;
        Composer composerMo14944y = composer.mo14944y(341783750);
        if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(textFieldType) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14935p(visualTransformation) ? C13781a.f101803n : 1024;
        }
        int i7 = i3 & 24576;
        int i8 = Segment.SIZE;
        if (i7 == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i3 & 196608) == 0) {
            i5 |= composerMo14944y.mo14911N(function4) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= composerMo14944y.mo14911N(function5) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= composerMo14944y.mo14911N(function6) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= composerMo14944y.mo14938s(z2) ? 67108864 : 33554432;
        }
        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            i5 |= composerMo14944y.mo14938s(z3) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (composerMo14944y.mo14938s(z4) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14935p(interactionSource) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerMo14944y.mo14935p(paddingValues) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= composerMo14944y.mo14935p(shape) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 24576) == 0) {
            if (composerMo14944y.mo14935p(textFieldColors)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            }
            i6 |= i8;
        }
        if ((196608 & i4) == 0) {
            i6 |= composerMo14944y.mo14911N(function7) ? 131072 : 65536;
        }
        int i9 = i6;
        if ((i5 & 306783379) == 306783378 && (74899 & i9) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            composer2 = composerMo14944y;
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(341783750, i5, i9, "androidx.compose.material.CommonDecorationBox (TextFieldImpl.kt:81)");
            }
            boolean z5 = ((i5 & 7168) == 2048) | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z5 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = visualTransformation.mo11610a(new AnnotatedString(str, null, null, 6, null));
                composerMo14944y.mo14902E(objMo14909L);
            }
            final String text = ((TransformedText) objMo14909L).getText().getText();
            if (((Boolean) FocusInteractionKt.m4962a(interactionSource, composerMo14944y, (i9 >> 3) & 14).getValue()).booleanValue()) {
                inputPhase = InputPhase.Focused;
            } else {
                inputPhase = text.length() == 0 ? InputPhase.UnfocusedEmpty : InputPhase.UnfocusedNotEmpty;
            }
            InputPhase inputPhase2 = inputPhase;
            Function3<InputPhase, Composer, Integer, Color> function8 = new Function3<InputPhase, Composer, Integer, Color>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$labelColor$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final long m10412b(InputPhase inputPhase3, Composer composer3, int i10) {
                    composer3.mo14936q(-1272940975);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1272940975, i10, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:94)");
                    }
                    long value = ((Color) textFieldColors.mo9514g(z3, inputPhase3 == InputPhase.UnfocusedEmpty ? false : z4, interactionSource, composer3, 0).getValue()).getValue();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer3.mo14933n();
                    return value;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return Color.m17822h(m10412b((InputPhase) obj, (Composer) obj2, ((Number) obj3).intValue()));
                }
            };
            MaterialTheme materialTheme = MaterialTheme.f13391a;
            Typography typographyM9758c = materialTheme.m9758c(composerMo14944y, 6);
            TextStyle subtitle1 = typographyM9758c.getSubtitle1();
            TextStyle caption = typographyM9758c.getCaption();
            long jM22427h = subtitle1.m22427h();
            Color.Companion companion = Color.INSTANCE;
            final boolean z6 = (Color.m17828n(jM22427h, companion.m17842f()) && !Color.m17828n(caption.m22427h(), companion.m17842f())) || (!Color.m17828n(subtitle1.m22427h(), companion.m17842f()) && Color.m17828n(caption.m22427h(), companion.m17842f()));
            TextFieldTransitionScope textFieldTransitionScope = TextFieldTransitionScope.f15263a;
            composerMo14944y.mo14936q(1578865765);
            long jM22427h2 = materialTheme.m9758c(composerMo14944y, 6).getCaption().m22427h();
            if (z6) {
                composerMo14944y.mo14936q(-1572851052);
                if (jM22427h2 == 16) {
                    jM22427h2 = ((Color) function8.invoke(inputPhase2, composerMo14944y, 0)).getValue();
                }
            } else {
                composerMo14944y.mo14936q(780548205);
            }
            composerMo14944y.mo14933n();
            long j3 = jM22427h2;
            composerMo14944y.mo14933n();
            composerMo14944y.mo14936q(1578871879);
            long jM22427h3 = materialTheme.m9758c(composerMo14944y, 6).getSubtitle1().m22427h();
            if (z6) {
                composerMo14944y.mo14936q(-1572659596);
                if (jM22427h3 == 16) {
                    jM22427h3 = ((Color) function8.invoke(inputPhase2, composerMo14944y, 0)).getValue();
                }
            } else {
                composerMo14944y.mo14936q(780554381);
            }
            composerMo14944y.mo14933n();
            long j4 = jM22427h3;
            composerMo14944y.mo14933n();
            composer2 = composerMo14944y;
            textFieldTransitionScope.m10458a(inputPhase2, j3, j4, function8, function3 != null, ComposableLambdaKt.m16516e(225557475, true, new Function6<Float, Color, Color, Float, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3

                /* JADX INFO: loaded from: classes14.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                public /* synthetic */ class WhenMappings {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ int[] f15062a;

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
                        f15062a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(6);
                }

                /* JADX INFO: renamed from: b */
                public final void m10404b(final float f3, final long j5, final long j6, final float f4, Composer composer3, int i10) {
                    int i11;
                    boolean z7;
                    ComposableLambda composableLambda;
                    ComposableLambda composableLambda2;
                    ComposableLambda composableLambda3;
                    ComposableLambda composableLambda4;
                    if ((i10 & 6) == 0) {
                        i11 = (composer3.mo14939t(f3) ? 4 : 2) | i10;
                    } else {
                        i11 = i10;
                    }
                    if ((i10 & 48) == 0) {
                        i11 |= composer3.mo14941v(j5) ? 32 : 16;
                    }
                    if ((i10 & 384) == 0) {
                        i11 |= composer3.mo14941v(j6) ? 256 : 128;
                    }
                    if ((i10 & 3072) == 0) {
                        i11 |= composer3.mo14939t(f4) ? C13781a.f101803n : 1024;
                    }
                    int i12 = i11;
                    if ((i12 & 9363) == 9362 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(225557475, i12, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:122)");
                    }
                    final Function2 function9 = function3;
                    if (function9 == null) {
                        composer3.mo14936q(-1572365903);
                        composer3.mo14933n();
                        composableLambda = null;
                        z7 = true;
                    } else {
                        composer3.mo14936q(-1572365902);
                        final boolean z8 = z6;
                        z7 = true;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-1865025495, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLabel$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10406b(Composer composer4, int i13) {
                                if ((i13 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1865025495, i13, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:124)");
                                }
                                MaterialTheme materialTheme2 = MaterialTheme.f13391a;
                                TextStyle textStyleM22449c = TextStyleKt.m22449c(materialTheme2.m9758c(composer4, 6).getSubtitle1(), materialTheme2.m9758c(composer4, 6).getCaption(), f3);
                                TextFieldImplKt.m10395b(j6, z8 ? textStyleM22449c.m22422b((15695871 & 1) != 0 ? textStyleM22449c.spanStyle.m22277g() : j5, (15695871 & 2) != 0 ? textStyleM22449c.spanStyle.getFontSize() : 0L, (15695871 & 4) != 0 ? textStyleM22449c.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? textStyleM22449c.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? textStyleM22449c.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? textStyleM22449c.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? textStyleM22449c.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? textStyleM22449c.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? textStyleM22449c.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? textStyleM22449c.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? textStyleM22449c.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? textStyleM22449c.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? textStyleM22449c.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? textStyleM22449c.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? textStyleM22449c.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? textStyleM22449c.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? textStyleM22449c.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? textStyleM22449c.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? textStyleM22449c.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? textStyleM22449c.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? textStyleM22449c.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? textStyleM22449c.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? textStyleM22449c.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? textStyleM22449c.paragraphStyle.getTextMotion() : null) : textStyleM22449c, null, function9, composer4, 384, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10406b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        composableLambda = composableLambdaM16516e;
                    }
                    if (function4 == null || text.length() != 0 || f4 <= 0.0f) {
                        composer3.mo14936q(-1571160716);
                        composer3.mo14933n();
                        composableLambda2 = null;
                    } else {
                        composer3.mo14936q(-1571586748);
                        final TextFieldColors textFieldColors2 = textFieldColors;
                        final boolean z9 = z3;
                        final Function2 function10 = function4;
                        ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-413527723, z7, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10408b(Modifier modifier, Composer composer4, int i13) {
                                if ((i13 & 6) == 0) {
                                    i13 |= composer4.mo14935p(modifier) ? 4 : 2;
                                }
                                if ((i13 & 19) == 18 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-413527723, i13, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:140)");
                                }
                                Modifier modifierM17106a = AlphaKt.m17106a(modifier, f4);
                                TextFieldColors textFieldColors3 = textFieldColors2;
                                boolean z10 = z9;
                                Function2 function11 = function10;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM17106a);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer4.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.mo14943x()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                TextFieldImplKt.m10395b(((Color) textFieldColors3.mo9513f(z10, composer4, 0).getValue()).getValue(), MaterialTheme.f13391a.m9758c(composer4, 6).getSubtitle1(), null, function11, composer4, 0, 4);
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m10408b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        composableLambda2 = composableLambdaM16516e2;
                    }
                    final long value = ((Color) textFieldColors.mo9511d(z3, z4, interactionSource, composer3, 0).getValue()).getValue();
                    final Function2 function11 = function5;
                    if (function11 == null) {
                        composer3.mo14936q(-1570983241);
                        composer3.mo14933n();
                        composableLambda3 = null;
                    } else {
                        composer3.mo14936q(-1570983240);
                        ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-1165144581, z7, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedLeading$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10407b(Composer composer4, int i13) {
                                if ((i13 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1165144581, i13, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:153)");
                                }
                                TextFieldImplKt.m10395b(value, null, null, function11, composer4, 0, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10407b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        composableLambda3 = composableLambdaM16516e3;
                    }
                    final long value2 = ((Color) textFieldColors.mo9516i(z3, z4, interactionSource, composer3, 0).getValue()).getValue();
                    final Function2 function12 = function6;
                    if (function12 == null) {
                        composer3.mo14936q(-1570681642);
                        composer3.mo14933n();
                        composableLambda4 = null;
                    } else {
                        composer3.mo14936q(-1570681641);
                        ComposableLambda composableLambdaM16516e4 = ComposableLambdaKt.m16516e(1694126319, z7, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$decoratedTrailing$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10409b(Composer composer4, int i13) {
                                if ((i13 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1694126319, i13, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:160)");
                                }
                                TextFieldImplKt.m10395b(value2, null, null, function12, composer4, 0, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10409b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        composableLambda4 = composableLambdaM16516e4;
                    }
                    Modifier modifierM3851a = BackgroundKt.m3851a(Modifier.INSTANCE, ((Color) textFieldColors.mo9508a(z3, composer3, 0).getValue()).getValue(), shape);
                    int i13 = WhenMappings.f15062a[textFieldType.ordinal()];
                    if (i13 == z7) {
                        composer3.mo14936q(-1570370153);
                        TextFieldKt.m10421e(modifierM3851a, function2, composableLambda, composableLambda2, composableLambda3, composableLambda4, z2, f3, paddingValues, composer3, (i12 << 21) & 29360128);
                        composer3.mo14933n();
                    } else if (i13 != 2) {
                        composer3.mo14936q(-1568365383);
                        composer3.mo14933n();
                    } else {
                        composer3.mo14936q(-1569791817);
                        Object objMo14909L2 = composer3.mo14909L();
                        Composer.Companion companion2 = Composer.INSTANCE;
                        if (objMo14909L2 == companion2.m14946a()) {
                            objMo14909L2 = SnapshotStateKt__SnapshotStateKt.m15856e(Size.m17531c(Size.INSTANCE.m17543b()), null, 2, null);
                            composer3.mo14902E(objMo14909L2);
                        }
                        final MutableState mutableState = (MutableState) objMo14909L2;
                        final PaddingValues paddingValues2 = paddingValues;
                        final Function2 function13 = function7;
                        ComposableLambda composableLambdaM16516e5 = ComposableLambdaKt.m16516e(-1212965554, z7, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$drawBorder$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10410b(Composer composer4, int i14) {
                                if ((i14 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1212965554, i14, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:185)");
                                }
                                Modifier modifierM9880m = OutlinedTextFieldKt.m9880m(LayoutIdKt.m19667b(Modifier.INSTANCE, "border"), ((Size) mutableState.getValue()).getPackedValue(), paddingValues2);
                                Function2 function14 = function13;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM9880m);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion3.m19969a();
                                if (!(composer4.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.mo14943x()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                if (function14 == null) {
                                    composer4.mo14936q(719996434);
                                } else {
                                    composer4.mo14936q(-392416305);
                                    function14.invoke(composer4, 0);
                                }
                                composer4.mo14933n();
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10410b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        Function2 function14 = function2;
                        boolean z10 = z2;
                        boolean z11 = (i12 & 14) == 4;
                        Object objMo14909L3 = composer3.mo14909L();
                        if (z11 || objMo14909L3 == companion2.m14946a()) {
                            objMo14909L3 = new Function1<Size, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$3$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10405b(long j7) {
                                    float fM17537i = Size.m17537i(j7) * f3;
                                    float fM17535g = Size.m17535g(j7) * f3;
                                    if (Size.m17537i(((Size) mutableState.getValue()).getPackedValue()) == fM17537i && Size.m17535g(((Size) mutableState.getValue()).getPackedValue()) == fM17535g) {
                                        return;
                                    }
                                    mutableState.setValue(Size.m17531c(androidx.compose.p005ui.geometry.SizeKt.m17544a(fM17537i, fM17535g)));
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m10405b(((Size) obj).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer3.mo14902E(objMo14909L3);
                        }
                        OutlinedTextFieldKt.m9872e(modifierM3851a, function14, composableLambda2, composableLambda, composableLambda3, composableLambda4, z10, f3, (Function1) objMo14909L3, composableLambdaM16516e5, paddingValues, composer3, ((i12 << 21) & 29360128) | DriveFile.MODE_READ_WRITE, 0);
                        composer3.mo14933n();
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function6
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    m10404b(((Number) obj).floatValue(), ((Color) obj2).getValue(), ((Color) obj3).getValue(), ((Number) obj4).floatValue(), (Composer) obj5, ((Number) obj6).intValue());
                    return Unit.f175455a;
                }
            }, composer2, 54), composer2, 1769472);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$CommonDecorationBox$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10411b(Composer composer3, int i10) {
                    TextFieldImplKt.m10394a(textFieldType, str, function2, visualTransformation, function3, function4, function5, function6, z2, z3, z4, interactionSource, paddingValues, shape, textFieldColors, function7, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10411b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0042  */
    /* JADX WARN: Code duplicated, block: B:28:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x004b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0053  */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:37:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x0064  */
    /* JADX WARN: Code duplicated, block: B:42:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x006d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0076  */
    /* JADX WARN: Code duplicated, block: B:52:0x0082  */
    /* JADX WARN: Code duplicated, block: B:54:0x0085  */
    /* JADX WARN: Code duplicated, block: B:56:0x0088  */
    /* JADX WARN: Code duplicated, block: B:59:0x008f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m10395b(final long j3, TextStyle textStyle, Float f3, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        final Float f4;
        int i7;
        int i8;
        ComposableLambda composableLambdaM16516e;
        final Float f5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-399493340);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14941v(j3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i9 = i4 & 2;
        if (i9 == 0) {
            if ((i3 & 48) == 0) {
                i5 |= composerMo14944y.mo14935p(textStyle) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    f4 = f3;
                    if (composerMo14944y.mo14935p(f4)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i4 & 8) != 0) {
                    i5 |= 3072;
                } else if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i5 |= i8;
                }
                if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                    if (i9 != 0) {
                        textStyle = null;
                    }
                    if (i6 != 0) {
                        f4 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-399493340, i5, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:229)");
                    }
                    composableLambdaM16516e = ComposableLambdaKt.m16516e(494684590, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10414b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(494684590, i10, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:231)");
                            }
                            ProvidedValue providedValueM15383d = ContentColorKt.m9483a().m15383d(Color.m17822h(j3));
                            final Float f6 = f4;
                            final Function2 function3 = function2;
                            final long j4 = j3;
                            CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1132188434, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10415b(Composer composer3, int i11) {
                                    if ((i11 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1132188434, i11, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:232)");
                                    }
                                    if (f6 != null) {
                                        composer3.mo14936q(-1178229056);
                                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(f6), function3, composer3, ProvidedValue.f24868i);
                                        composer3.mo14933n();
                                    } else {
                                        composer3.mo14936q(-1178050310);
                                        CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j4))), function3, composer3, ProvidedValue.f24868i);
                                        composer3.mo14933n();
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10415b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10414b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    if (textStyle != null) {
                        composerMo14944y.mo14936q(2115969060);
                        TextKt.m10465a(textStyle, composableLambdaM16516e, composerMo14944y, ((i5 >> 3) & 14) | 48);
                    } else {
                        composerMo14944y.mo14936q(2115970696);
                        composableLambdaM16516e.invoke(composerMo14944y, 6);
                    }
                    composerMo14944y.mo14933n();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                } else {
                    composerMo14944y.mo14930k();
                }
                f5 = f4;
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final TextStyle textStyle2 = textStyle;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10413b(Composer composer2, int i10) {
                            TextFieldImplKt.m10395b(j3, textStyle2, f5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10413b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            f4 = f3;
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i5 |= i8;
            }
            if ((i5 & 1171) == 1170) {
                if (i9 != 0) {
                    textStyle = null;
                }
                if (i6 != 0) {
                    f4 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-399493340, i5, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:229)");
                }
                composableLambdaM16516e = ComposableLambdaKt.m16516e(494684590, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10414b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(494684590, i10, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:231)");
                        }
                        ProvidedValue providedValueM15383d = ContentColorKt.m9483a().m15383d(Color.m17822h(j3));
                        final Float f6 = f4;
                        final Function2 function3 = function2;
                        final long j4 = j3;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1132188434, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10415b(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1132188434, i11, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:232)");
                                }
                                if (f6 != null) {
                                    composer3.mo14936q(-1178229056);
                                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(f6), function3, composer3, ProvidedValue.f24868i);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-1178050310);
                                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j4))), function3, composer3, ProvidedValue.f24868i);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10415b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10414b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                if (textStyle != null) {
                    composerMo14944y.mo14936q(2115969060);
                    TextKt.m10465a(textStyle, composableLambdaM16516e, composerMo14944y, ((i5 >> 3) & 14) | 48);
                } else {
                    composerMo14944y.mo14936q(2115970696);
                    composableLambdaM16516e.invoke(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                if (i9 != 0) {
                    textStyle = null;
                }
                if (i6 != 0) {
                    f4 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-399493340, i5, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:229)");
                }
                composableLambdaM16516e = ComposableLambdaKt.m16516e(494684590, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10414b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(494684590, i10, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:231)");
                        }
                        ProvidedValue providedValueM15383d = ContentColorKt.m9483a().m15383d(Color.m17822h(j3));
                        final Float f6 = f4;
                        final Function2 function3 = function2;
                        final long j4 = j3;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1132188434, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10415b(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1132188434, i11, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:232)");
                                }
                                if (f6 != null) {
                                    composer3.mo14936q(-1178229056);
                                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(f6), function3, composer3, ProvidedValue.f24868i);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-1178050310);
                                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j4))), function3, composer3, ProvidedValue.f24868i);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10415b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10414b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                if (textStyle != null) {
                    composerMo14944y.mo14936q(2115969060);
                    TextKt.m10465a(textStyle, composableLambdaM16516e, composerMo14944y, ((i5 >> 3) & 14) | 48);
                } else {
                    composerMo14944y.mo14936q(2115970696);
                    composableLambdaM16516e.invoke(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            f5 = f4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final TextStyle textStyle3 = textStyle;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10413b(Composer composer2, int i10) {
                        TextFieldImplKt.m10395b(j3, textStyle3, f5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10413b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                f4 = f3;
                if (composerMo14944y.mo14935p(f4)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i5 |= i8;
            }
            if ((i5 & 1171) == 1170) {
                if (i9 != 0) {
                    textStyle = null;
                }
                if (i6 != 0) {
                    f4 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-399493340, i5, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:229)");
                }
                composableLambdaM16516e = ComposableLambdaKt.m16516e(494684590, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10414b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(494684590, i10, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:231)");
                        }
                        ProvidedValue providedValueM15383d = ContentColorKt.m9483a().m15383d(Color.m17822h(j3));
                        final Float f6 = f4;
                        final Function2 function3 = function2;
                        final long j4 = j3;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1132188434, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10415b(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1132188434, i11, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:232)");
                                }
                                if (f6 != null) {
                                    composer3.mo14936q(-1178229056);
                                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(f6), function3, composer3, ProvidedValue.f24868i);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-1178050310);
                                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j4))), function3, composer3, ProvidedValue.f24868i);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10415b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10414b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                if (textStyle != null) {
                    composerMo14944y.mo14936q(2115969060);
                    TextKt.m10465a(textStyle, composableLambdaM16516e, composerMo14944y, ((i5 >> 3) & 14) | 48);
                } else {
                    composerMo14944y.mo14936q(2115970696);
                    composableLambdaM16516e.invoke(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                if (i9 != 0) {
                    textStyle = null;
                }
                if (i6 != 0) {
                    f4 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-399493340, i5, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:229)");
                }
                composableLambdaM16516e = ComposableLambdaKt.m16516e(494684590, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10414b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(494684590, i10, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:231)");
                        }
                        ProvidedValue providedValueM15383d = ContentColorKt.m9483a().m15383d(Color.m17822h(j3));
                        final Float f6 = f4;
                        final Function2 function3 = function2;
                        final long j4 = j3;
                        CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1132188434, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10415b(Composer composer3, int i11) {
                                if ((i11 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1132188434, i11, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:232)");
                                }
                                if (f6 != null) {
                                    composer3.mo14936q(-1178229056);
                                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(f6), function3, composer3, ProvidedValue.f24868i);
                                    composer3.mo14933n();
                                } else {
                                    composer3.mo14936q(-1178050310);
                                    CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j4))), function3, composer3, ProvidedValue.f24868i);
                                    composer3.mo14933n();
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10415b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10414b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                if (textStyle != null) {
                    composerMo14944y.mo14936q(2115969060);
                    TextKt.m10465a(textStyle, composableLambdaM16516e, composerMo14944y, ((i5 >> 3) & 14) | 48);
                } else {
                    composerMo14944y.mo14936q(2115970696);
                    composableLambdaM16516e.invoke(composerMo14944y, 6);
                }
                composerMo14944y.mo14933n();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }
            f5 = f4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final TextStyle textStyle4 = textStyle;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10413b(Composer composer2, int i10) {
                        TextFieldImplKt.m10395b(j3, textStyle4, f5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10413b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        f4 = f3;
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i8 = C13781a.f101803n;
            } else {
                i8 = 1024;
            }
            i5 |= i8;
        }
        if ((i5 & 1171) == 1170) {
            if (i9 != 0) {
                textStyle = null;
            }
            if (i6 != 0) {
                f4 = null;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-399493340, i5, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:229)");
            }
            composableLambdaM16516e = ComposableLambdaKt.m16516e(494684590, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10414b(Composer composer2, int i10) {
                    if ((i10 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(494684590, i10, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:231)");
                    }
                    ProvidedValue providedValueM15383d = ContentColorKt.m9483a().m15383d(Color.m17822h(j3));
                    final Float f6 = f4;
                    final Function2 function3 = function2;
                    final long j4 = j3;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1132188434, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10415b(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1132188434, i11, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:232)");
                            }
                            if (f6 != null) {
                                composer3.mo14936q(-1178229056);
                                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(f6), function3, composer3, ProvidedValue.f24868i);
                                composer3.mo14933n();
                            } else {
                                composer3.mo14936q(-1178050310);
                                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j4))), function3, composer3, ProvidedValue.f24868i);
                                composer3.mo14933n();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10415b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10414b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            if (textStyle != null) {
                composerMo14944y.mo14936q(2115969060);
                TextKt.m10465a(textStyle, composableLambdaM16516e, composerMo14944y, ((i5 >> 3) & 14) | 48);
            } else {
                composerMo14944y.mo14936q(2115970696);
                composableLambdaM16516e.invoke(composerMo14944y, 6);
            }
            composerMo14944y.mo14933n();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i9 != 0) {
                textStyle = null;
            }
            if (i6 != 0) {
                f4 = null;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-399493340, i5, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:229)");
            }
            composableLambdaM16516e = ComposableLambdaKt.m16516e(494684590, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10414b(Composer composer2, int i10) {
                    if ((i10 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(494684590, i10, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:231)");
                    }
                    ProvidedValue providedValueM15383d = ContentColorKt.m9483a().m15383d(Color.m17822h(j3));
                    final Float f6 = f4;
                    final Function2 function3 = function2;
                    final long j4 = j3;
                    CompositionLocalKt.m15169b(providedValueM15383d, ComposableLambdaKt.m16516e(-1132188434, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$colorAndEmphasis$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10415b(Composer composer3, int i11) {
                            if ((i11 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1132188434, i11, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:232)");
                            }
                            if (f6 != null) {
                                composer3.mo14936q(-1178229056);
                                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(f6), function3, composer3, ProvidedValue.f24868i);
                                composer3.mo14933n();
                            } else {
                                composer3.mo14936q(-1178050310);
                                CompositionLocalKt.m15169b(ContentAlphaKt.m9481a().m15383d(Float.valueOf(Color.m17829o(j4))), function3, composer3, ProvidedValue.f24868i);
                                composer3.mo14933n();
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10415b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10414b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            if (textStyle != null) {
                composerMo14944y.mo14936q(2115969060);
                TextKt.m10465a(textStyle, composableLambdaM16516e, composerMo14944y, ((i5 >> 3) & 14) | 48);
            } else {
                composerMo14944y.mo14936q(2115970696);
                composableLambdaM16516e.invoke(composerMo14944y, 6);
            }
            composerMo14944y.mo14933n();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        f5 = f4;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final TextStyle textStyle5 = textStyle;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$Decoration$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10413b(Composer composer2, int i10) {
                    TextFieldImplKt.m10395b(j3, textStyle5, f5, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10413b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Modifier m10396c(Modifier modifier, boolean z2, final String str) {
        return z2 ? SemanticsModifierKt.m21748d(modifier, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material.TextFieldImplKt$defaultErrorSemantics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m10416b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                SemanticsPropertiesKt.m21902o(semanticsPropertyReceiver, str);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10416b((SemanticsPropertyReceiver) obj);
                return Unit.f175455a;
            }
        }, 1, null) : modifier;
    }

    /* JADX INFO: renamed from: d */
    public static final float m10397d() {
        return f15042c;
    }

    /* JADX INFO: renamed from: e */
    public static final Modifier m10398e() {
        return f15043d;
    }

    /* JADX INFO: renamed from: f */
    public static final Object m10399f(IntrinsicMeasurable intrinsicMeasurable) {
        Object parentData = intrinsicMeasurable.getParentData();
        LayoutIdParentData layoutIdParentData = parentData instanceof LayoutIdParentData ? (LayoutIdParentData) parentData : null;
        if (layoutIdParentData != null) {
            return layoutIdParentData.getLayoutId();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final float m10400g() {
        return f15041b;
    }

    /* JADX INFO: renamed from: h */
    public static final long m10401h() {
        return f15040a;
    }

    /* JADX INFO: renamed from: i */
    public static final int m10402i(Placeable placeable) {
        if (placeable != null) {
            return placeable.getHeight();
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public static final int m10403j(Placeable placeable) {
        if (placeable != null) {
            return placeable.getWidth();
        }
        return 0;
    }
}
