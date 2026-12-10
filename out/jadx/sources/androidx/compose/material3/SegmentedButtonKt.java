package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.LayoutModifierKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.MultiContentMeasurePolicyKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.Role;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u001a\u0093\u0001\u0010\u0015\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0013\b\u0002\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0002\b\u00122\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u008d\u0001\u0010\u001a\u001a\u00020\u0004*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0013\b\u0002\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0002\b\u00122\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001aD\u0010 \u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u001c\u0010\u001f\u001a\u0018\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u001eH\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001aD\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u001c\u0010\u001f\u001a\u0018\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u001eH\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010!\u001a5\u0010#\u001a\u00020\u00042\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0002\b\u00122\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0002\b\u0012H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&*\u00020%H\u0003¢\u0006\u0004\b(\u0010)\u001a)\u0010+\u001a\u00020\b*\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\b+\u0010,\"\u0014\u0010.\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/"}, m150671d2 = {"Landroidx/compose/material3/MultiChoiceSegmentedButtonRowScope;", "", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Landroidx/compose/material3/SegmentedButtonColors;", "colors", "Landroidx/compose/foundation/BorderStroke;", "border", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "icon", "label", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/MultiChoiceSegmentedButtonRowScope;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SegmentedButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/material3/SingleChoiceSegmentedButtonRowScope;", "selected", "onClick", "c", "(Landroidx/compose/material3/SingleChoiceSegmentedButtonRowScope;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SegmentedButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/unit/Dp;", "space", "Lkotlin/ExtensionFunctionType;", "content", "e", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/interaction/InteractionSource;", "Landroidx/compose/runtime/State;", "", "h", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "interactionCount", "i", "(Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/State;)Landroidx/compose/ui/Modifier;", "F", "IconSpacing", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SegmentedButtonKt {

    /* JADX INFO: renamed from: a */
    private static final float f20063a = C1840Dp.m23553h(8);

    /* JADX INFO: renamed from: a */
    public static final void m12634a(Modifier modifier, float f3, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(155922315);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i7 != 0) {
                f3 = SegmentedButtonDefaults.f20049a.m12627f();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(155922315, i5, -1, "androidx.compose.material3.MultiChoiceSegmentedButtonRow (SegmentedButton.kt:306)");
            }
            Modifier modifierM5322b = IntrinsicKt.m5322b(SizeKt.m5456b(modifier, 0.0f, OutlinedSegmentedButtonTokens.f23799a.m14419a(), 1, null), IntrinsicSize.Min);
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5034o(C1840Dp.m23553h(-f3)), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5322b);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MultiChoiceSegmentedButtonScopeWrapper(rowScopeInstance);
                composerMo14944y.mo14902E(objMo14909L);
            }
            function3.invoke((MultiChoiceSegmentedButtonScopeWrapper) objMo14909L, composerMo14944y, Integer.valueOf(((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final float f4 = f3;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$MultiChoiceSegmentedButtonRow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12643b(Composer composer2, int i8) {
                    SegmentedButtonKt.m12634a(modifier2, f4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12643b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x0124  */
    /* JADX WARN: Code duplicated, block: B:107:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x012f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0133  */
    /* JADX WARN: Code duplicated, block: B:112:0x0139  */
    /* JADX WARN: Code duplicated, block: B:113:0x013b  */
    /* JADX WARN: Code duplicated, block: B:115:0x013f  */
    /* JADX WARN: Code duplicated, block: B:118:0x014b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0169  */
    /* JADX WARN: Code duplicated, block: B:126:0x0177  */
    /* JADX WARN: Code duplicated, block: B:136:0x019e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:147:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:158:0x020c  */
    /* JADX WARN: Code duplicated, block: B:161:0x021c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0228  */
    /* JADX WARN: Code duplicated, block: B:165:0x0232  */
    /* JADX WARN: Code duplicated, block: B:168:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:172:0x02db  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    /* JADX WARN: Code duplicated, block: B:98:0x0115  */
    /* JADX INFO: renamed from: b */
    public static final void m12635b(final MultiChoiceSegmentedButtonRowScope multiChoiceSegmentedButtonRowScope, final boolean z2, final Function1 function1, final Shape shape, Modifier modifier, boolean z3, SegmentedButtonColors segmentedButtonColors, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, Function2 function2, final Function2 function3, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier modifier2;
        SegmentedButtonColors segmentedButtonColorsM12626e;
        BorderStroke borderStrokeM12622d;
        MutableInteractionSource mutableInteractionSource2;
        Modifier modifier3;
        final Function2 function2M16516e;
        SegmentedButtonColors segmentedButtonColors2;
        int i15;
        MutableInteractionSource mutableInteractionSource3;
        Composer composer2;
        final Modifier modifier4;
        final BorderStroke borderStroke2;
        final MutableInteractionSource mutableInteractionSource4;
        final Function2 function4;
        final boolean z5;
        final SegmentedButtonColors segmentedButtonColors3;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i16;
        int i17;
        Composer composerMo14944y = composer.mo14944y(-1596038053);
        if ((Integer.MIN_VALUE & i5) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(multiChoiceSegmentedButtonRowScope) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 1) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i5 & 2) != 0) {
            i6 |= 384;
        } else if ((i3 & 384) == 0) {
            i6 |= composerMo14944y.mo14911N(function1) ? 256 : 128;
        }
        if ((i5 & 4) != 0) {
            i6 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i6 |= composerMo14944y.mo14935p(shape) ? C13781a.f101803n : 1024;
        }
        int i18 = i5 & 8;
        if (i18 == 0) {
            if ((i3 & 24576) == 0) {
                i6 |= composerMo14944y.mo14935p(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((196608 & i3) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i6 |= i8;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 32) == 0 || !composerMo14944y.mo14935p(segmentedButtonColors)) {
                        i17 = 524288;
                    } else {
                        i17 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i6 |= i17;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i5 & 64) == 0 || !composerMo14944y.mo14935p(borderStroke)) {
                        i16 = 4194304;
                    } else {
                        i16 = 8388608;
                    }
                    i6 |= i16;
                }
                i9 = i5 & 128;
                if (i9 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 256;
                if (i11 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i12 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i12;
                }
                if ((i5 & 512) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378 && (i13 & 3) == 2 && composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier;
                    segmentedButtonColors3 = segmentedButtonColors;
                    borderStroke2 = borderStroke;
                    mutableInteractionSource4 = mutableInteractionSource;
                    function4 = function2;
                    composer2 = composerMo14944y;
                    z5 = z4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i18 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                            i6 &= -3670017;
                        } else {
                            segmentedButtonColorsM12626e = segmentedButtonColors;
                        }
                        if ((i5 & 64) != 0) {
                            borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                            i6 &= -29360129;
                        } else {
                            borderStrokeM12622d = borderStroke;
                        }
                        if (i9 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i11 != 0) {
                            modifier3 = modifier2;
                            function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12644b(Composer composer3, int i19) {
                                    if ((i19 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(970447394, i19, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                                    }
                                    SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12644b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            modifier3 = modifier2;
                            function2M16516e = function2;
                        }
                        segmentedButtonColors2 = segmentedButtonColorsM12626e;
                        i15 = i6;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 32) != 0) {
                            i6 &= -3670017;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -29360129;
                        }
                        modifier3 = modifier;
                        borderStrokeM12622d = borderStroke;
                        mutableInteractionSource2 = mutableInteractionSource;
                        function2M16516e = function2;
                        i15 = i6;
                        z4 = z4;
                        segmentedButtonColors2 = segmentedButtonColors;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1596038053, i15, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:139)");
                    }
                    composerMo14944y.mo14936q(1788099965);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    long jM12618b = segmentedButtonColors2.m12618b(z4, z2);
                    long jM12619c = segmentedButtonColors2.m12619c(z4, z2);
                    int i19 = i15;
                    Modifier modifierM12642i = m12642i(AbstractC0724e.m5683a(multiChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                    ButtonDefaults buttonDefaults = ButtonDefaults.f16358a;
                    boolean z6 = z4;
                    Function2 function5 = function2M16516e;
                    SegmentedButtonColors segmentedButtonColors4 = segmentedButtonColors2;
                    composer2 = composerMo14944y;
                    SurfaceKt.m12942c(z2, function1, SizeKt.m5455a(modifierM12642i, buttonDefaults.m10959r(), buttonDefaults.m10958q()), z6, shape, jM12618b, jM12619c, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(1635710341, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12645b(Composer composer3, int i20) {
                            if ((i20 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1635710341, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:164)");
                            }
                            SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12645b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i19 >> 6) & 7168) | (57344 & (i19 << 3)) | (1879048192 & (i19 << 6)), 48, 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    borderStroke2 = borderStrokeM12622d;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    function4 = function5;
                    z5 = z6;
                    segmentedButtonColors3 = segmentedButtonColors4;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12646b(Composer composer3, int i20) {
                            SegmentedButtonKt.m12635b(multiChoiceSegmentedButtonRowScope, z2, function1, shape, modifier4, z5, segmentedButtonColors3, borderStroke2, mutableInteractionSource4, function4, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12646b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 196608;
            z4 = z3;
            if ((i3 & 1572864) != 0) {
                if ((i5 & 32) == 0) {
                    i17 = 524288;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i3 & 12582912) != 0) {
                if ((i5 & 64) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i9 = i5 & 128;
            if (i9 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i6 |= i10;
            }
            i11 = i5 & 256;
            if (i11 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i12 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i12 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i12;
            }
            if ((i5 & 512) != 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i4 | i14;
            } else {
                i13 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12644b(Composer composer3, int i110) {
                                if ((i110 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(970447394, i110, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                    i15 = i6;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12644b(Composer composer3, int i110) {
                                if ((i110 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(970447394, i110, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1596038053, i15, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:139)");
                }
                composerMo14944y.mo14936q(1788099965);
                if (mutableInteractionSource2 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                long jM12618b2 = segmentedButtonColors2.m12618b(z4, z2);
                long jM12619c2 = segmentedButtonColors2.m12619c(z4, z2);
                int i110 = i15;
                Modifier modifierM12642i2 = m12642i(AbstractC0724e.m5683a(multiChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                ButtonDefaults buttonDefaults2 = ButtonDefaults.f16358a;
                boolean z7 = z4;
                Function2 function6 = function2M16516e;
                SegmentedButtonColors segmentedButtonColors5 = segmentedButtonColors2;
                composer2 = composerMo14944y;
                SurfaceKt.m12942c(z2, function1, SizeKt.m5455a(modifierM12642i2, buttonDefaults2.m10959r(), buttonDefaults2.m10958q()), z7, shape, jM12618b2, jM12619c2, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(1635710341, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12645b(Composer composer3, int i20) {
                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1635710341, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:164)");
                        }
                        SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12645b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i110 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i110 >> 6) & 7168) | (57344 & (i110 << 3)) | (1879048192 & (i110 << 6)), 48, 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                borderStroke2 = borderStrokeM12622d;
                mutableInteractionSource4 = mutableInteractionSource2;
                function4 = function6;
                z5 = z7;
                segmentedButtonColors3 = segmentedButtonColors5;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12644b(Composer composer3, int i111) {
                                if ((i111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(970447394, i111, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                    i15 = i6;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12644b(Composer composer3, int i111) {
                                if ((i111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(970447394, i111, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1596038053, i15, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:139)");
                }
                composerMo14944y.mo14936q(1788099965);
                if (mutableInteractionSource2 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                long jM12618b3 = segmentedButtonColors2.m12618b(z4, z2);
                long jM12619c3 = segmentedButtonColors2.m12619c(z4, z2);
                int i111 = i15;
                Modifier modifierM12642i3 = m12642i(AbstractC0724e.m5683a(multiChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                ButtonDefaults buttonDefaults3 = ButtonDefaults.f16358a;
                boolean z8 = z4;
                Function2 function7 = function2M16516e;
                SegmentedButtonColors segmentedButtonColors6 = segmentedButtonColors2;
                composer2 = composerMo14944y;
                SurfaceKt.m12942c(z2, function1, SizeKt.m5455a(modifierM12642i3, buttonDefaults3.m10959r(), buttonDefaults3.m10958q()), z8, shape, jM12618b3, jM12619c3, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(1635710341, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12645b(Composer composer3, int i20) {
                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1635710341, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:164)");
                        }
                        SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12645b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i111 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i111 >> 6) & 7168) | (57344 & (i111 << 3)) | (1879048192 & (i111 << 6)), 48, 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                borderStroke2 = borderStrokeM12622d;
                mutableInteractionSource4 = mutableInteractionSource2;
                function4 = function7;
                z5 = z8;
                segmentedButtonColors3 = segmentedButtonColors6;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12646b(Composer composer3, int i20) {
                        SegmentedButtonKt.m12635b(multiChoiceSegmentedButtonRowScope, z2, function1, shape, modifier4, z5, segmentedButtonColors3, borderStroke2, mutableInteractionSource4, function4, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12646b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((196608 & i3) == 0) {
                z4 = z3;
                if (composerMo14944y.mo14938s(z4)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i6 |= i8;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 32) == 0) {
                    i17 = 524288;
                } else {
                    i17 = 524288;
                }
                i6 |= i17;
            }
            if ((i3 & 12582912) != 0) {
                if ((i5 & 64) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i9 = i5 & 128;
            if (i9 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i6 |= i10;
            }
            i11 = i5 & 256;
            if (i11 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i12 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i12 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i12;
            }
            if ((i5 & 512) != 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i4 | i14;
            } else {
                i13 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12644b(Composer composer3, int i112) {
                                if ((i112 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(970447394, i112, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                    i15 = i6;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12644b(Composer composer3, int i112) {
                                if ((i112 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(970447394, i112, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1596038053, i15, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:139)");
                }
                composerMo14944y.mo14936q(1788099965);
                if (mutableInteractionSource2 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                long jM12618b4 = segmentedButtonColors2.m12618b(z4, z2);
                long jM12619c4 = segmentedButtonColors2.m12619c(z4, z2);
                int i112 = i15;
                Modifier modifierM12642i4 = m12642i(AbstractC0724e.m5683a(multiChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                ButtonDefaults buttonDefaults4 = ButtonDefaults.f16358a;
                boolean z9 = z4;
                Function2 function8 = function2M16516e;
                SegmentedButtonColors segmentedButtonColors7 = segmentedButtonColors2;
                composer2 = composerMo14944y;
                SurfaceKt.m12942c(z2, function1, SizeKt.m5455a(modifierM12642i4, buttonDefaults4.m10959r(), buttonDefaults4.m10958q()), z9, shape, jM12618b4, jM12619c4, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(1635710341, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12645b(Composer composer3, int i20) {
                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1635710341, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:164)");
                        }
                        SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12645b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i112 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i112 >> 6) & 7168) | (57344 & (i112 << 3)) | (1879048192 & (i112 << 6)), 48, 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                borderStroke2 = borderStrokeM12622d;
                mutableInteractionSource4 = mutableInteractionSource2;
                function4 = function8;
                z5 = z9;
                segmentedButtonColors3 = segmentedButtonColors7;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12644b(Composer composer3, int i113) {
                                if ((i113 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(970447394, i113, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                    i15 = i6;
                } else {
                    if (i18 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12644b(Composer composer3, int i113) {
                                if ((i113 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(970447394, i113, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12644b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                    i15 = i6;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1596038053, i15, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:139)");
                }
                composerMo14944y.mo14936q(1788099965);
                if (mutableInteractionSource2 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                long jM12618b5 = segmentedButtonColors2.m12618b(z4, z2);
                long jM12619c5 = segmentedButtonColors2.m12619c(z4, z2);
                int i113 = i15;
                Modifier modifierM12642i5 = m12642i(AbstractC0724e.m5683a(multiChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                ButtonDefaults buttonDefaults5 = ButtonDefaults.f16358a;
                boolean z10 = z4;
                Function2 function9 = function2M16516e;
                SegmentedButtonColors segmentedButtonColors8 = segmentedButtonColors2;
                composer2 = composerMo14944y;
                SurfaceKt.m12942c(z2, function1, SizeKt.m5455a(modifierM12642i5, buttonDefaults5.m10959r(), buttonDefaults5.m10958q()), z10, shape, jM12618b5, jM12619c5, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(1635710341, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12645b(Composer composer3, int i20) {
                        if ((i20 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1635710341, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:164)");
                        }
                        SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12645b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i113 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i113 >> 6) & 7168) | (57344 & (i113 << 3)) | (1879048192 & (i113 << 6)), 48, 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                borderStroke2 = borderStrokeM12622d;
                mutableInteractionSource4 = mutableInteractionSource2;
                function4 = function9;
                z5 = z10;
                segmentedButtonColors3 = segmentedButtonColors8;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12646b(Composer composer3, int i20) {
                        SegmentedButtonKt.m12635b(multiChoiceSegmentedButtonRowScope, z2, function1, shape, modifier4, z5, segmentedButtonColors3, borderStroke2, mutableInteractionSource4, function4, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12646b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 196608;
        z4 = z3;
        if ((i3 & 1572864) != 0) {
            if ((i5 & 32) == 0) {
                i17 = 524288;
            } else {
                i17 = 524288;
            }
            i6 |= i17;
        }
        if ((i3 & 12582912) != 0) {
            if ((i5 & 64) == 0) {
                i16 = 4194304;
            } else {
                i16 = 4194304;
            }
            i6 |= i16;
        }
        i9 = i5 & 128;
        if (i9 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i6 |= i10;
        }
        i11 = i5 & 256;
        if (i11 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i12 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i12 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i12;
        }
        if ((i5 & 512) != 0) {
            i13 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i13 = i4 | i14;
        } else {
            i13 = i4;
        }
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    segmentedButtonColorsM12626e = segmentedButtonColors;
                }
                if ((i5 & 64) != 0) {
                    borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                    i6 &= -29360129;
                } else {
                    borderStrokeM12622d = borderStroke;
                }
                if (i9 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i11 != 0) {
                    modifier3 = modifier2;
                    function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12644b(Composer composer3, int i114) {
                            if ((i114 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(970447394, i114, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                            }
                            SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    modifier3 = modifier2;
                    function2M16516e = function2;
                }
                segmentedButtonColors2 = segmentedButtonColorsM12626e;
                i15 = i6;
            } else {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    segmentedButtonColorsM12626e = segmentedButtonColors;
                }
                if ((i5 & 64) != 0) {
                    borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                    i6 &= -29360129;
                } else {
                    borderStrokeM12622d = borderStroke;
                }
                if (i9 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i11 != 0) {
                    modifier3 = modifier2;
                    function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12644b(Composer composer3, int i114) {
                            if ((i114 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(970447394, i114, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                            }
                            SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    modifier3 = modifier2;
                    function2M16516e = function2;
                }
                segmentedButtonColors2 = segmentedButtonColorsM12626e;
                i15 = i6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1596038053, i15, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:139)");
            }
            composerMo14944y.mo14936q(1788099965);
            if (mutableInteractionSource2 == null) {
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            long jM12618b6 = segmentedButtonColors2.m12618b(z4, z2);
            long jM12619c6 = segmentedButtonColors2.m12619c(z4, z2);
            int i114 = i15;
            Modifier modifierM12642i6 = m12642i(AbstractC0724e.m5683a(multiChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
            ButtonDefaults buttonDefaults6 = ButtonDefaults.f16358a;
            boolean z11 = z4;
            Function2 function10 = function2M16516e;
            SegmentedButtonColors segmentedButtonColors9 = segmentedButtonColors2;
            composer2 = composerMo14944y;
            SurfaceKt.m12942c(z2, function1, SizeKt.m5455a(modifierM12642i6, buttonDefaults6.m10959r(), buttonDefaults6.m10958q()), z11, shape, jM12618b6, jM12619c6, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(1635710341, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12645b(Composer composer3, int i20) {
                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1635710341, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:164)");
                    }
                    SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12645b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i114 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i114 >> 6) & 7168) | (57344 & (i114 << 3)) | (1879048192 & (i114 << 6)), 48, 384);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            borderStroke2 = borderStrokeM12622d;
            mutableInteractionSource4 = mutableInteractionSource2;
            function4 = function10;
            z5 = z11;
            segmentedButtonColors3 = segmentedButtonColors9;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    segmentedButtonColorsM12626e = segmentedButtonColors;
                }
                if ((i5 & 64) != 0) {
                    borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                    i6 &= -29360129;
                } else {
                    borderStrokeM12622d = borderStroke;
                }
                if (i9 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i11 != 0) {
                    modifier3 = modifier2;
                    function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12644b(Composer composer3, int i115) {
                            if ((i115 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(970447394, i115, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                            }
                            SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    modifier3 = modifier2;
                    function2M16516e = function2;
                }
                segmentedButtonColors2 = segmentedButtonColorsM12626e;
                i15 = i6;
            } else {
                if (i18 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    segmentedButtonColorsM12626e = segmentedButtonColors;
                }
                if ((i5 & 64) != 0) {
                    borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                    i6 &= -29360129;
                } else {
                    borderStrokeM12622d = borderStroke;
                }
                if (i9 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i11 != 0) {
                    modifier3 = modifier2;
                    function2M16516e = ComposableLambdaKt.m16516e(970447394, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12644b(Composer composer3, int i115) {
                            if ((i115 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(970447394, i115, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:137)");
                            }
                            SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12644b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    modifier3 = modifier2;
                    function2M16516e = function2;
                }
                segmentedButtonColors2 = segmentedButtonColorsM12626e;
                i15 = i6;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1596038053, i15, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:139)");
            }
            composerMo14944y.mo14936q(1788099965);
            if (mutableInteractionSource2 == null) {
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            long jM12618b7 = segmentedButtonColors2.m12618b(z4, z2);
            long jM12619c7 = segmentedButtonColors2.m12619c(z4, z2);
            int i115 = i15;
            Modifier modifierM12642i7 = m12642i(AbstractC0724e.m5683a(multiChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
            ButtonDefaults buttonDefaults7 = ButtonDefaults.f16358a;
            boolean z12 = z4;
            Function2 function11 = function2M16516e;
            SegmentedButtonColors segmentedButtonColors10 = segmentedButtonColors2;
            composer2 = composerMo14944y;
            SurfaceKt.m12942c(z2, function1, SizeKt.m5455a(modifierM12642i7, buttonDefaults7.m10959r(), buttonDefaults7.m10958q()), z12, shape, jM12618b7, jM12619c7, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(1635710341, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12645b(Composer composer3, int i20) {
                    if ((i20 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1635710341, i20, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:164)");
                    }
                    SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12645b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i115 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i115 >> 6) & 7168) | (57344 & (i115 << 3)) | (1879048192 & (i115 << 6)), 48, 384);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            borderStroke2 = borderStrokeM12622d;
            mutableInteractionSource4 = mutableInteractionSource2;
            function4 = function11;
            z5 = z12;
            segmentedButtonColors3 = segmentedButtonColors10;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12646b(Composer composer3, int i20) {
                    SegmentedButtonKt.m12635b(multiChoiceSegmentedButtonRowScope, z2, function1, shape, modifier4, z5, segmentedButtonColors3, borderStroke2, mutableInteractionSource4, function4, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12646b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x0124  */
    /* JADX WARN: Code duplicated, block: B:107:0x012c  */
    /* JADX WARN: Code duplicated, block: B:108:0x012f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0133  */
    /* JADX WARN: Code duplicated, block: B:112:0x0139  */
    /* JADX WARN: Code duplicated, block: B:113:0x013b  */
    /* JADX WARN: Code duplicated, block: B:115:0x013f  */
    /* JADX WARN: Code duplicated, block: B:118:0x014b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0169  */
    /* JADX WARN: Code duplicated, block: B:126:0x0177  */
    /* JADX WARN: Code duplicated, block: B:136:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x019f  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:158:0x020b  */
    /* JADX WARN: Code duplicated, block: B:161:0x021b  */
    /* JADX WARN: Code duplicated, block: B:163:0x0227  */
    /* JADX WARN: Code duplicated, block: B:165:0x0231  */
    /* JADX WARN: Code duplicated, block: B:168:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:172:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    /* JADX WARN: Code duplicated, block: B:98:0x0115  */
    /* JADX INFO: renamed from: c */
    public static final void m12636c(final SingleChoiceSegmentedButtonRowScope singleChoiceSegmentedButtonRowScope, final boolean z2, final Function0 function0, final Shape shape, Modifier modifier, boolean z3, SegmentedButtonColors segmentedButtonColors, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, Function2 function2, final Function2 function3, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Modifier modifier2;
        SegmentedButtonColors segmentedButtonColorsM12626e;
        BorderStroke borderStrokeM12622d;
        MutableInteractionSource mutableInteractionSource2;
        Modifier modifier3;
        final Function2 function2M16516e;
        SegmentedButtonColors segmentedButtonColors2;
        MutableInteractionSource mutableInteractionSource3;
        Composer composer2;
        final SegmentedButtonColors segmentedButtonColors3;
        final Function2 function4;
        final Modifier modifier4;
        final BorderStroke borderStroke2;
        final MutableInteractionSource mutableInteractionSource4;
        final boolean z5;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i15;
        int i16;
        Composer composerMo14944y = composer.mo14944y(-1016574361);
        if ((Integer.MIN_VALUE & i5) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(singleChoiceSegmentedButtonRowScope) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 1) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i5 & 2) != 0) {
            i6 |= 384;
        } else if ((i3 & 384) == 0) {
            i6 |= composerMo14944y.mo14911N(function0) ? 256 : 128;
        }
        if ((i5 & 4) != 0) {
            i6 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i6 |= composerMo14944y.mo14935p(shape) ? C13781a.f101803n : 1024;
        }
        int i17 = i5 & 8;
        if (i17 == 0) {
            if ((i3 & 24576) == 0) {
                i6 |= composerMo14944y.mo14935p(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((196608 & i3) == 0) {
                    z4 = z3;
                    if (composerMo14944y.mo14938s(z4)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i6 |= i8;
                }
                if ((i3 & 1572864) != 0) {
                    if ((i5 & 32) == 0 || !composerMo14944y.mo14935p(segmentedButtonColors)) {
                        i16 = 524288;
                    } else {
                        i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i6 |= i16;
                }
                if ((i3 & 12582912) != 0) {
                    if ((i5 & 64) == 0 || !composerMo14944y.mo14935p(borderStroke)) {
                        i15 = 4194304;
                    } else {
                        i15 = 8388608;
                    }
                    i6 |= i15;
                }
                i9 = i5 & 128;
                if (i9 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 256;
                if (i11 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i12 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i12 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i12;
                }
                if ((i5 & 512) != 0) {
                    i13 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i14 = 4;
                    } else {
                        i14 = 2;
                    }
                    i13 = i4 | i14;
                } else {
                    i13 = i4;
                }
                if ((i6 & 306783379) != 306783378 && (i13 & 3) == 2 && composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier;
                    segmentedButtonColors3 = segmentedButtonColors;
                    borderStroke2 = borderStroke;
                    mutableInteractionSource4 = mutableInteractionSource;
                    function4 = function2;
                    composer2 = composerMo14944y;
                    z5 = z4;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i7 != 0) {
                            z4 = true;
                        }
                        if ((i5 & 32) != 0) {
                            segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                            i6 &= -3670017;
                        } else {
                            segmentedButtonColorsM12626e = segmentedButtonColors;
                        }
                        if ((i5 & 64) != 0) {
                            borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                            i6 &= -29360129;
                        } else {
                            borderStrokeM12622d = borderStroke;
                        }
                        if (i9 != 0) {
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if (i11 != 0) {
                            modifier3 = modifier2;
                            function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12647b(Composer composer3, int i18) {
                                    if ((i18 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1235063168, i18, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                                    }
                                    SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12647b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composerMo14944y, 54);
                        } else {
                            modifier3 = modifier2;
                            function2M16516e = function2;
                        }
                        segmentedButtonColors2 = segmentedButtonColorsM12626e;
                    } else {
                        composerMo14944y.mo14930k();
                        if ((i5 & 32) != 0) {
                            i6 &= -3670017;
                        }
                        if ((i5 & 64) != 0) {
                            i6 &= -29360129;
                        }
                        modifier3 = modifier;
                        borderStrokeM12622d = borderStroke;
                        mutableInteractionSource2 = mutableInteractionSource;
                        function2M16516e = function2;
                        i6 = i6;
                        z4 = z4;
                        segmentedButtonColors2 = segmentedButtonColors;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1016574361, i6, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:217)");
                    }
                    composerMo14944y.mo14936q(1788214045);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L = composerMo14944y.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    long jM12618b = segmentedButtonColors2.m12618b(z4, z2);
                    long jM12619c = segmentedButtonColors2.m12619c(z4, z2);
                    boolean z6 = z4;
                    Modifier modifierM12642i = m12642i(AbstractC0724e.m5683a(singleChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                    ButtonDefaults buttonDefaults = ButtonDefaults.f16358a;
                    int i18 = i6;
                    Function2 function5 = function2M16516e;
                    SegmentedButtonColors segmentedButtonColors4 = segmentedButtonColors2;
                    composer2 = composerMo14944y;
                    SurfaceKt.m12941b(z2, function0, SemanticsModifierKt.m21748d(SizeKt.m5455a(modifierM12642i, buttonDefaults.m10959r(), buttonDefaults.m10958q()), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$5
                        /* JADX INFO: renamed from: b */
                        public final void m12648b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21698e());
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12648b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    }, 1, null), z6, shape, jM12618b, jM12619c, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(383378045, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12649b(Composer composer3, int i19) {
                            if ((i19 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(383378045, i19, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:243)");
                            }
                            SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12649b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composer2, ((i18 << 6) & 1879048192) | ((i18 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i18 >> 6) & 7168) | (57344 & (i18 << 3)), 48, 384);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    segmentedButtonColors3 = segmentedButtonColors4;
                    function4 = function5;
                    modifier4 = modifier3;
                    borderStroke2 = borderStrokeM12622d;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    z5 = z6;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12650b(Composer composer3, int i19) {
                            SegmentedButtonKt.m12636c(singleChoiceSegmentedButtonRowScope, z2, function0, shape, modifier4, z5, segmentedButtonColors3, borderStroke2, mutableInteractionSource4, function4, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12650b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 196608;
            z4 = z3;
            if ((i3 & 1572864) != 0) {
                if ((i5 & 32) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i6 |= i16;
            }
            if ((i3 & 12582912) != 0) {
                if ((i5 & 64) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i6 |= i15;
            }
            i9 = i5 & 128;
            if (i9 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i6 |= i10;
            }
            i11 = i5 & 256;
            if (i11 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i12 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i12 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i12;
            }
            if ((i5 & 512) != 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i4 | i14;
            } else {
                i13 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12647b(Composer composer3, int i19) {
                                if ((i19 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1235063168, i19, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12647b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12647b(Composer composer3, int i19) {
                                if ((i19 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1235063168, i19, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12647b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1016574361, i6, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:217)");
                }
                composerMo14944y.mo14936q(1788214045);
                if (mutableInteractionSource2 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                long jM12618b2 = segmentedButtonColors2.m12618b(z4, z2);
                long jM12619c2 = segmentedButtonColors2.m12619c(z4, z2);
                boolean z7 = z4;
                Modifier modifierM12642i2 = m12642i(AbstractC0724e.m5683a(singleChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                ButtonDefaults buttonDefaults2 = ButtonDefaults.f16358a;
                int i19 = i6;
                Function2 function6 = function2M16516e;
                SegmentedButtonColors segmentedButtonColors5 = segmentedButtonColors2;
                composer2 = composerMo14944y;
                SurfaceKt.m12941b(z2, function0, SemanticsModifierKt.m21748d(SizeKt.m5455a(modifierM12642i2, buttonDefaults2.m10959r(), buttonDefaults2.m10958q()), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$5
                    /* JADX INFO: renamed from: b */
                    public final void m12648b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21698e());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12648b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }, 1, null), z7, shape, jM12618b2, jM12619c2, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(383378045, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12649b(Composer composer3, int i110) {
                        if ((i110 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(383378045, i110, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:243)");
                        }
                        SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12649b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i19 << 6) & 1879048192) | ((i19 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i19 >> 6) & 7168) | (57344 & (i19 << 3)), 48, 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                segmentedButtonColors3 = segmentedButtonColors5;
                function4 = function6;
                modifier4 = modifier3;
                borderStroke2 = borderStrokeM12622d;
                mutableInteractionSource4 = mutableInteractionSource2;
                z5 = z7;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12647b(Composer composer3, int i110) {
                                if ((i110 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1235063168, i110, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12647b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12647b(Composer composer3, int i110) {
                                if ((i110 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1235063168, i110, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12647b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1016574361, i6, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:217)");
                }
                composerMo14944y.mo14936q(1788214045);
                if (mutableInteractionSource2 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                long jM12618b3 = segmentedButtonColors2.m12618b(z4, z2);
                long jM12619c3 = segmentedButtonColors2.m12619c(z4, z2);
                boolean z8 = z4;
                Modifier modifierM12642i3 = m12642i(AbstractC0724e.m5683a(singleChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                ButtonDefaults buttonDefaults3 = ButtonDefaults.f16358a;
                int i110 = i6;
                Function2 function7 = function2M16516e;
                SegmentedButtonColors segmentedButtonColors6 = segmentedButtonColors2;
                composer2 = composerMo14944y;
                SurfaceKt.m12941b(z2, function0, SemanticsModifierKt.m21748d(SizeKt.m5455a(modifierM12642i3, buttonDefaults3.m10959r(), buttonDefaults3.m10958q()), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$5
                    /* JADX INFO: renamed from: b */
                    public final void m12648b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21698e());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12648b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }, 1, null), z8, shape, jM12618b3, jM12619c3, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(383378045, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12649b(Composer composer3, int i111) {
                        if ((i111 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(383378045, i111, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:243)");
                        }
                        SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12649b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i110 << 6) & 1879048192) | ((i110 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i110 >> 6) & 7168) | (57344 & (i110 << 3)), 48, 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                segmentedButtonColors3 = segmentedButtonColors6;
                function4 = function7;
                modifier4 = modifier3;
                borderStroke2 = borderStrokeM12622d;
                mutableInteractionSource4 = mutableInteractionSource2;
                z5 = z8;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12650b(Composer composer3, int i111) {
                        SegmentedButtonKt.m12636c(singleChoiceSegmentedButtonRowScope, z2, function0, shape, modifier4, z5, segmentedButtonColors3, borderStroke2, mutableInteractionSource4, function4, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12650b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((196608 & i3) == 0) {
                z4 = z3;
                if (composerMo14944y.mo14938s(z4)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i6 |= i8;
            }
            if ((i3 & 1572864) != 0) {
                if ((i5 & 32) == 0) {
                    i16 = 524288;
                } else {
                    i16 = 524288;
                }
                i6 |= i16;
            }
            if ((i3 & 12582912) != 0) {
                if ((i5 & 64) == 0) {
                    i15 = 4194304;
                } else {
                    i15 = 4194304;
                }
                i6 |= i15;
            }
            i9 = i5 & 128;
            if (i9 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i6 |= i10;
            }
            i11 = i5 & 256;
            if (i11 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i12 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i12 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i12;
            }
            if ((i5 & 512) != 0) {
                i13 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i14 = 4;
                } else {
                    i14 = 2;
                }
                i13 = i4 | i14;
            } else {
                i13 = i4;
            }
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12647b(Composer composer3, int i111) {
                                if ((i111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1235063168, i111, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12647b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12647b(Composer composer3, int i111) {
                                if ((i111 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1235063168, i111, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12647b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1016574361, i6, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:217)");
                }
                composerMo14944y.mo14936q(1788214045);
                if (mutableInteractionSource2 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                long jM12618b4 = segmentedButtonColors2.m12618b(z4, z2);
                long jM12619c4 = segmentedButtonColors2.m12619c(z4, z2);
                boolean z9 = z4;
                Modifier modifierM12642i4 = m12642i(AbstractC0724e.m5683a(singleChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                ButtonDefaults buttonDefaults4 = ButtonDefaults.f16358a;
                int i111 = i6;
                Function2 function8 = function2M16516e;
                SegmentedButtonColors segmentedButtonColors7 = segmentedButtonColors2;
                composer2 = composerMo14944y;
                SurfaceKt.m12941b(z2, function0, SemanticsModifierKt.m21748d(SizeKt.m5455a(modifierM12642i4, buttonDefaults4.m10959r(), buttonDefaults4.m10958q()), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$5
                    /* JADX INFO: renamed from: b */
                    public final void m12648b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21698e());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12648b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }, 1, null), z9, shape, jM12618b4, jM12619c4, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(383378045, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12649b(Composer composer3, int i112) {
                        if ((i112 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(383378045, i112, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:243)");
                        }
                        SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12649b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i111 << 6) & 1879048192) | ((i111 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i111 >> 6) & 7168) | (57344 & (i111 << 3)), 48, 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                segmentedButtonColors3 = segmentedButtonColors7;
                function4 = function8;
                modifier4 = modifier3;
                borderStroke2 = borderStrokeM12622d;
                mutableInteractionSource4 = mutableInteractionSource2;
                z5 = z9;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12647b(Composer composer3, int i112) {
                                if ((i112 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1235063168, i112, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12647b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i7 != 0) {
                        z4 = true;
                    }
                    if ((i5 & 32) != 0) {
                        segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                        i6 &= -3670017;
                    } else {
                        segmentedButtonColorsM12626e = segmentedButtonColors;
                    }
                    if ((i5 & 64) != 0) {
                        borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                        i6 &= -29360129;
                    } else {
                        borderStrokeM12622d = borderStroke;
                    }
                    if (i9 != 0) {
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    if (i11 != 0) {
                        modifier3 = modifier2;
                        function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12647b(Composer composer3, int i112) {
                                if ((i112 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1235063168, i112, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                                }
                                SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12647b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54);
                    } else {
                        modifier3 = modifier2;
                        function2M16516e = function2;
                    }
                    segmentedButtonColors2 = segmentedButtonColorsM12626e;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1016574361, i6, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:217)");
                }
                composerMo14944y.mo14936q(1788214045);
                if (mutableInteractionSource2 == null) {
                    objMo14909L = composerMo14944y.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                long jM12618b5 = segmentedButtonColors2.m12618b(z4, z2);
                long jM12619c5 = segmentedButtonColors2.m12619c(z4, z2);
                boolean z10 = z4;
                Modifier modifierM12642i5 = m12642i(AbstractC0724e.m5683a(singleChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
                ButtonDefaults buttonDefaults5 = ButtonDefaults.f16358a;
                int i112 = i6;
                Function2 function9 = function2M16516e;
                SegmentedButtonColors segmentedButtonColors8 = segmentedButtonColors2;
                composer2 = composerMo14944y;
                SurfaceKt.m12941b(z2, function0, SemanticsModifierKt.m21748d(SizeKt.m5455a(modifierM12642i5, buttonDefaults5.m10959r(), buttonDefaults5.m10958q()), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$5
                    /* JADX INFO: renamed from: b */
                    public final void m12648b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21698e());
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12648b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                }, 1, null), z10, shape, jM12618b5, jM12619c5, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(383378045, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12649b(Composer composer3, int i113) {
                        if ((i113 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(383378045, i113, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:243)");
                        }
                        SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12649b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composer2, ((i112 << 6) & 1879048192) | ((i112 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i112 >> 6) & 7168) | (57344 & (i112 << 3)), 48, 384);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                segmentedButtonColors3 = segmentedButtonColors8;
                function4 = function9;
                modifier4 = modifier3;
                borderStroke2 = borderStrokeM12622d;
                mutableInteractionSource4 = mutableInteractionSource2;
                z5 = z10;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12650b(Composer composer3, int i113) {
                        SegmentedButtonKt.m12636c(singleChoiceSegmentedButtonRowScope, z2, function0, shape, modifier4, z5, segmentedButtonColors3, borderStroke2, mutableInteractionSource4, function4, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12650b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 196608;
        z4 = z3;
        if ((i3 & 1572864) != 0) {
            if ((i5 & 32) == 0) {
                i16 = 524288;
            } else {
                i16 = 524288;
            }
            i6 |= i16;
        }
        if ((i3 & 12582912) != 0) {
            if ((i5 & 64) == 0) {
                i15 = 4194304;
            } else {
                i15 = 4194304;
            }
            i6 |= i15;
        }
        i9 = i5 & 128;
        if (i9 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i6 |= i10;
        }
        i11 = i5 & 256;
        if (i11 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i12 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i12 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i12;
        }
        if ((i5 & 512) != 0) {
            i13 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i13 = i4 | i14;
        } else {
            i13 = i4;
        }
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    segmentedButtonColorsM12626e = segmentedButtonColors;
                }
                if ((i5 & 64) != 0) {
                    borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                    i6 &= -29360129;
                } else {
                    borderStrokeM12622d = borderStroke;
                }
                if (i9 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i11 != 0) {
                    modifier3 = modifier2;
                    function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12647b(Composer composer3, int i113) {
                            if ((i113 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1235063168, i113, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                            }
                            SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12647b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    modifier3 = modifier2;
                    function2M16516e = function2;
                }
                segmentedButtonColors2 = segmentedButtonColorsM12626e;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    segmentedButtonColorsM12626e = segmentedButtonColors;
                }
                if ((i5 & 64) != 0) {
                    borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                    i6 &= -29360129;
                } else {
                    borderStrokeM12622d = borderStroke;
                }
                if (i9 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i11 != 0) {
                    modifier3 = modifier2;
                    function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12647b(Composer composer3, int i113) {
                            if ((i113 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1235063168, i113, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                            }
                            SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12647b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    modifier3 = modifier2;
                    function2M16516e = function2;
                }
                segmentedButtonColors2 = segmentedButtonColorsM12626e;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1016574361, i6, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:217)");
            }
            composerMo14944y.mo14936q(1788214045);
            if (mutableInteractionSource2 == null) {
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            long jM12618b6 = segmentedButtonColors2.m12618b(z4, z2);
            long jM12619c6 = segmentedButtonColors2.m12619c(z4, z2);
            boolean z11 = z4;
            Modifier modifierM12642i6 = m12642i(AbstractC0724e.m5683a(singleChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
            ButtonDefaults buttonDefaults6 = ButtonDefaults.f16358a;
            int i113 = i6;
            Function2 function10 = function2M16516e;
            SegmentedButtonColors segmentedButtonColors9 = segmentedButtonColors2;
            composer2 = composerMo14944y;
            SurfaceKt.m12941b(z2, function0, SemanticsModifierKt.m21748d(SizeKt.m5455a(modifierM12642i6, buttonDefaults6.m10959r(), buttonDefaults6.m10958q()), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$5
                /* JADX INFO: renamed from: b */
                public final void m12648b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21698e());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12648b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null), z11, shape, jM12618b6, jM12619c6, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(383378045, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12649b(Composer composer3, int i114) {
                    if ((i114 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(383378045, i114, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:243)");
                    }
                    SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12649b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i113 << 6) & 1879048192) | ((i113 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i113 >> 6) & 7168) | (57344 & (i113 << 3)), 48, 384);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            segmentedButtonColors3 = segmentedButtonColors9;
            function4 = function10;
            modifier4 = modifier3;
            borderStroke2 = borderStrokeM12622d;
            mutableInteractionSource4 = mutableInteractionSource2;
            z5 = z11;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    segmentedButtonColorsM12626e = segmentedButtonColors;
                }
                if ((i5 & 64) != 0) {
                    borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                    i6 &= -29360129;
                } else {
                    borderStrokeM12622d = borderStroke;
                }
                if (i9 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i11 != 0) {
                    modifier3 = modifier2;
                    function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12647b(Composer composer3, int i114) {
                            if ((i114 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1235063168, i114, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                            }
                            SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12647b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    modifier3 = modifier2;
                    function2M16516e = function2;
                }
                segmentedButtonColors2 = segmentedButtonColorsM12626e;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i7 != 0) {
                    z4 = true;
                }
                if ((i5 & 32) != 0) {
                    segmentedButtonColorsM12626e = SegmentedButtonDefaults.f20049a.m12626e(composerMo14944y, 6);
                    i6 &= -3670017;
                } else {
                    segmentedButtonColorsM12626e = segmentedButtonColors;
                }
                if ((i5 & 64) != 0) {
                    borderStrokeM12622d = SegmentedButtonDefaults.m12622d(SegmentedButtonDefaults.f20049a, segmentedButtonColorsM12626e.m12617a(z4, z2), 0.0f, 2, null);
                    i6 &= -29360129;
                } else {
                    borderStrokeM12622d = borderStroke;
                }
                if (i9 != 0) {
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                if (i11 != 0) {
                    modifier3 = modifier2;
                    function2M16516e = ComposableLambdaKt.m16516e(1235063168, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12647b(Composer composer3, int i114) {
                            if ((i114 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1235063168, i114, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:215)");
                            }
                            SegmentedButtonDefaults.f20049a.m12624b(z2, null, null, composer3, 3072, 6);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12647b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                } else {
                    modifier3 = modifier2;
                    function2M16516e = function2;
                }
                segmentedButtonColors2 = segmentedButtonColorsM12626e;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1016574361, i6, i13, "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:217)");
            }
            composerMo14944y.mo14936q(1788214045);
            if (mutableInteractionSource2 == null) {
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            long jM12618b7 = segmentedButtonColors2.m12618b(z4, z2);
            long jM12619c7 = segmentedButtonColors2.m12619c(z4, z2);
            boolean z12 = z4;
            Modifier modifierM12642i7 = m12642i(AbstractC0724e.m5683a(singleChoiceSegmentedButtonRowScope, modifier3, 1.0f, false, 2, null), z2, m12641h(mutableInteractionSource3, composerMo14944y, 0));
            ButtonDefaults buttonDefaults7 = ButtonDefaults.f16358a;
            int i114 = i6;
            Function2 function11 = function2M16516e;
            SegmentedButtonColors segmentedButtonColors10 = segmentedButtonColors2;
            composer2 = composerMo14944y;
            SurfaceKt.m12941b(z2, function0, SemanticsModifierKt.m21748d(SizeKt.m5455a(modifierM12642i7, buttonDefaults7.m10959r(), buttonDefaults7.m10958q()), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$5
                /* JADX INFO: renamed from: b */
                public final void m12648b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.m21899m0(semanticsPropertyReceiver, Role.INSTANCE.m21698e());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m12648b((SemanticsPropertyReceiver) obj);
                    return Unit.f175455a;
                }
            }, 1, null), z12, shape, jM12618b7, jM12619c7, 0.0f, 0.0f, borderStrokeM12622d, mutableInteractionSource3, ComposableLambdaKt.m16516e(383378045, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12649b(Composer composer3, int i115) {
                    if ((i115 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(383378045, i115, -1, "androidx.compose.material3.SegmentedButton.<anonymous> (SegmentedButton.kt:243)");
                    }
                    SegmentedButtonKt.m12637d(function2M16516e, function3, composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12649b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composer2, ((i114 << 6) & 1879048192) | ((i114 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i114 >> 6) & 7168) | (57344 & (i114 << 3)), 48, 384);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            segmentedButtonColors3 = segmentedButtonColors10;
            function4 = function11;
            modifier4 = modifier3;
            borderStroke2 = borderStrokeM12622d;
            mutableInteractionSource4 = mutableInteractionSource2;
            z5 = z12;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButton$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12650b(Composer composer3, int i115) {
                    SegmentedButtonKt.m12636c(singleChoiceSegmentedButtonRowScope, z2, function0, shape, modifier4, z5, segmentedButtonColors3, borderStroke2, mutableInteractionSource4, function4, function3, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12650b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m12637d(final Function2 function2, final Function2 function3, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(1464121570);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function3) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1464121570, i4, -1, "androidx.compose.material3.SegmentedButtonContent (SegmentedButton.kt:324)");
            }
            Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
            Modifier modifierM5390h = PaddingKt.m5390h(Modifier.INSTANCE, ButtonDefaults.f16358a.m10962u());
            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(alignmentM16913e, false);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5390h);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
            TextKt.m13177a(TypographyKt.m13460c(OutlinedSegmentedButtonTokens.f23799a.m14424f(), composerMo14944y, 6), ComposableLambdaKt.m16516e(1420592651, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12651b(Composer composer2, int i5) {
                    if ((i5 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1420592651, i5, -1, "androidx.compose.material3.SegmentedButtonContent.<anonymous>.<anonymous> (SegmentedButton.kt:331)");
                    }
                    Object objMo14909L = composer2.mo14909L();
                    Composer.Companion companion2 = Composer.INSTANCE;
                    if (objMo14909L == companion2.m14946a()) {
                        CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.m15224i(EmptyCoroutineContext.f175698b, composer2));
                        composer2.mo14902E(compositionScopedCoroutineScopeCanceller);
                        objMo14909L = compositionScopedCoroutineScopeCanceller;
                    }
                    CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objMo14909L).getCoroutineScope();
                    Object objMo14909L2 = composer2.mo14909L();
                    if (objMo14909L2 == companion2.m14946a()) {
                        objMo14909L2 = new SegmentedButtonContentMeasurePolicy(coroutineScope);
                        composer2.mo14902E(objMo14909L2);
                    }
                    SegmentedButtonContentMeasurePolicy segmentedButtonContentMeasurePolicy = (SegmentedButtonContentMeasurePolicy) objMo14909L2;
                    Modifier modifierM5321a = IntrinsicKt.m5321a(Modifier.INSTANCE, IntrinsicSize.Min);
                    Function2 function2M19673b = LayoutKt.m19673b(CollectionsKt.m151045q(function2, function3));
                    Object objMo14909L3 = composer2.mo14909L();
                    if (objMo14909L3 == companion2.m14946a()) {
                        objMo14909L3 = MultiContentMeasurePolicyKt.m19762a(segmentedButtonContentMeasurePolicy);
                        composer2.mo14902E(objMo14909L3);
                    }
                    MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L3;
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM5321a);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a2 = companion3.m19969a();
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.getInserting()) {
                        composer2.mo14915R(function0M19969a2);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a2 = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a2, measurePolicy, companion3.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                    Function2 function2M19970b2 = companion3.m19970b();
                    if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                    function2M19673b.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12651b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 48);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12652b(Composer composer2, int i5) {
                    SegmentedButtonKt.m12637d(function2, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12652b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m12638e(Modifier modifier, float f3, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-1520863498);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14939t(f3) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i7 != 0) {
                f3 = SegmentedButtonDefaults.f20049a.m12627f();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1520863498, i5, -1, "androidx.compose.material3.SingleChoiceSegmentedButtonRow (SegmentedButton.kt:268)");
            }
            Modifier modifierM5322b = IntrinsicKt.m5322b(SizeKt.m5456b(SelectableGroupKt.m6833a(modifier), 0.0f, OutlinedSegmentedButtonTokens.f23799a.m14419a(), 1, null), IntrinsicSize.Min);
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5034o(C1840Dp.m23553h(-f3)), Alignment.INSTANCE.m16917i(), composerMo14944y, 48);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5322b);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new SingleChoiceSegmentedButtonScopeWrapper(rowScopeInstance);
                composerMo14944y.mo14902E(objMo14909L);
            }
            function3.invoke((SingleChoiceSegmentedButtonScopeWrapper) objMo14909L, composerMo14944y, Integer.valueOf(((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final float f4 = f3;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$SingleChoiceSegmentedButtonRow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12653b(Composer composer2, int i8) {
                    SegmentedButtonKt.m12638e(modifier2, f4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12653b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    private static final State m12641h(InteractionSource interactionSource, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(281890131, i3, -1, "androidx.compose.material3.interactionCountAsState (SegmentedButton.kt:396)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = SnapshotIntStateKt.m15798a(0);
            composer.mo14902E(objMo14909L);
        }
        MutableIntState mutableIntState = (MutableIntState) objMo14909L;
        int i4 = i3 & 14;
        boolean z2 = ((i4 ^ 6) > 4 && composer.mo14935p(interactionSource)) || (i3 & 6) == 4;
        Object objMo14909L2 = composer.mo14909L();
        if (z2 || objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new SegmentedButtonKt$interactionCountAsState$1$1(interactionSource, mutableIntState, null);
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15220e(interactionSource, (Function2) objMo14909L2, composer, i4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return mutableIntState;
    }

    /* JADX INFO: renamed from: i */
    private static final Modifier m12642i(Modifier modifier, final boolean z2, final State state) {
        return LayoutModifierKt.m19681a(modifier, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.material3.SegmentedButtonKt$interactionZIndex$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final MeasureResult m12655b(MeasureScope measureScope, Measurable measurable, long j3) {
                final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
                int width = placeableMo19637f0.getWidth();
                int height = placeableMo19637f0.getHeight();
                final State state2 = state;
                final boolean z3 = z2;
                return AbstractC1627e.m19872b(measureScope, width, height, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.SegmentedButtonKt$interactionZIndex$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12656b(Placeable.PlacementScope placementScope) {
                        placementScope.m19808h(placeableMo19637f0, 0, 0, ((Number) state2.getValue()).floatValue() + (z3 ? 5.0f : 0.0f));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12656b((Placeable.PlacementScope) obj);
                        return Unit.f175455a;
                    }
                }, 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m12655b((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).getValue());
            }
        });
    }
}
