package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.tokens.BadgeTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AlignmentLineKt;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0005\u001aU\u0010\t\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001aR\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2 \b\u0002\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u0017\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014\"\u001a\u0010\u001a\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u001a\u0010\u001d\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m150671d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "badge", "Landroidx/compose/ui/Modifier;", "modifier", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/Color;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/RowScope;", "a", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "F", "getBadgeWithContentHorizontalPadding", "()F", "BadgeWithContentHorizontalPadding", "t", "BadgeWithContentHorizontalOffset", "c", "u", "BadgeWithContentVerticalOffset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "s", "BadgeOffset", "", "layoutAbsoluteLeft", "layoutAbsoluteTop", "greatGrandParentAbsoluteRight", "greatGrandParentAbsoluteTop", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BadgeKt {

    /* JADX INFO: renamed from: a */
    private static final float f16179a = C1840Dp.m23553h(4);

    /* JADX INFO: renamed from: b */
    private static final float f16180b = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: c */
    private static final float f16181c = C1840Dp.m23553h(14);

    /* JADX INFO: renamed from: d */
    private static final float f16182d = C1840Dp.m23553h(6);

    /* JADX WARN: Code duplicated, block: B:102:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00da  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:83:0x0103  */
    /* JADX WARN: Code duplicated, block: B:86:0x0120  */
    /* JADX WARN: Code duplicated, block: B:87:0x012a  */
    /* JADX WARN: Code duplicated, block: B:90:0x015d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0169  */
    /* JADX WARN: Code duplicated, block: B:94:0x016d  */
    /* JADX WARN: Code duplicated, block: B:97:0x018c  */
    /* JADX WARN: Code duplicated, block: B:99:0x019a  */
    /* JADX INFO: renamed from: a */
    public static final void m10857a(Modifier modifier, long j3, long j4, Function3 function3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM10856a;
        long jM11247c;
        final Function3 function4;
        Modifier modifier3;
        BadgeTokens badgeTokens;
        float fM14051f;
        Shape shapeM12687e;
        Modifier modifierM5393k;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final RowScopeInstance rowScopeInstance;
        final long j5;
        final Function3 function5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1298144073);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerMo14944y.mo14935p(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            jM10856a = j3;
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14941v(jM10856a)) ? 32 : 16;
        } else {
            jM10856a = j3;
        }
        if ((i3 & 384) == 0) {
            jM11247c = j4;
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(jM11247c)) ? 256 : 128;
        } else {
            jM11247c = j4;
        }
        int i7 = i4 & 8;
        if (i7 == 0) {
            if ((i3 & 3072) == 0) {
                function4 = function3;
                i5 |= composerMo14944y.mo14911N(function4) ? C13781a.f101803n : 1024;
            }
            if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                    if (i6 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i4 & 2) != 0) {
                        jM10856a = BadgeDefaults.f16178a.m10856a(composerMo14944y, 6);
                        i5 &= -113;
                    }
                    if ((i4 & 4) != 0) {
                        jM11247c = ColorSchemeKt.m11247c(jM10856a, composerMo14944y, (i5 >> 3) & 14);
                        i5 &= -897;
                    }
                    if (i7 != 0) {
                        function4 = null;
                    }
                } else {
                    composerMo14944y.mo14930k();
                    if ((i4 & 2) != 0) {
                        i5 &= -113;
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                    }
                    modifier3 = modifier2;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1298144073, i5, -1, "androidx.compose.material3.Badge (Badge.kt:183)");
                }
                badgeTokens = BadgeTokens.f22696a;
                if (function4 != null) {
                    fM14051f = badgeTokens.m14049d();
                } else {
                    fM14051f = badgeTokens.m14051f();
                }
                if (function4 != null) {
                    composerMo14944y.mo14936q(-1271801170);
                    shapeM12687e = ShapesKt.m12687e(BadgeTokens.f22696a.m14048c(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(-1271743789);
                    shapeM12687e = ShapesKt.m12687e(BadgeTokens.f22696a.m14050e(), composerMo14944y, 6);
                    composerMo14944y.mo14933n();
                }
                Modifier modifierM3851a = BackgroundKt.m3851a(SizeKt.m5455a(modifier3, fM14051f, fM14051f), jM10856a, shapeM12687e);
                if (function4 != null) {
                    modifierM5393k = PaddingKt.m5393k(Modifier.INSTANCE, f16179a, 0.0f, 2, null);
                } else {
                    modifierM5393k = Modifier.INSTANCE;
                }
                Modifier modifierMo2732j0 = modifierM3851a.mo2732j0(modifierM5393k);
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5021b(), Alignment.INSTANCE.m16917i(), composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierMo2732j0);
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                function0M19969a = companion.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                function2M19970b = companion.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                rowScopeInstance = RowScopeInstance.f7721a;
                composerMo14944y.mo14936q(-1705294841);
                if (function4 != null) {
                    ProvideContentColorTextStyleKt.m13848a(jM11247c, TypographyKt.m13460c(BadgeTokens.f22696a.m14047b(), composerMo14944y, 6), ComposableLambdaKt.m16516e(719214594, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BadgeKt$Badge$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10878b(Composer composer2, int i8) {
                            if ((i8 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(719214594, i8, -1, "androidx.compose.material3.Badge.<anonymous>.<anonymous> (Badge.kt:212)");
                            }
                            function4.invoke(rowScopeInstance, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10878b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i5 >> 6) & 14) | 384);
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            j5 = jM11247c;
            function5 = function4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j6 = jM10856a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BadgeKt$Badge$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10879b(Composer composer2, int i8) {
                        BadgeKt.m10857a(modifier4, j6, j5, function5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10879b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        function4 = function3;
        if ((i5 & 1171) == 1170) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM10856a = BadgeDefaults.f16178a.m10856a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM10856a, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i7 != 0) {
                    function4 = null;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM10856a = BadgeDefaults.f16178a.m10856a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM10856a, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i7 != 0) {
                    function4 = null;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1298144073, i5, -1, "androidx.compose.material3.Badge (Badge.kt:183)");
            }
            badgeTokens = BadgeTokens.f22696a;
            if (function4 != null) {
                fM14051f = badgeTokens.m14049d();
            } else {
                fM14051f = badgeTokens.m14051f();
            }
            if (function4 != null) {
                composerMo14944y.mo14936q(-1271801170);
                shapeM12687e = ShapesKt.m12687e(BadgeTokens.f22696a.m14048c(), composerMo14944y, 6);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1271743789);
                shapeM12687e = ShapesKt.m12687e(BadgeTokens.f22696a.m14050e(), composerMo14944y, 6);
                composerMo14944y.mo14933n();
            }
            Modifier modifierM3851a2 = BackgroundKt.m3851a(SizeKt.m5455a(modifier3, fM14051f, fM14051f), jM10856a, shapeM12687e);
            if (function4 != null) {
                modifierM5393k = PaddingKt.m5393k(Modifier.INSTANCE, f16179a, 0.0f, 2, null);
            } else {
                modifierM5393k = Modifier.INSTANCE;
            }
            Modifier modifierMo2732j1 = modifierM3851a2.mo2732j0(modifierM5393k);
            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5021b(), Alignment.INSTANCE.m16917i(), composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo2732j1);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            function0M19969a = companion2.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b2, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
            function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
            rowScopeInstance = RowScopeInstance.f7721a;
            composerMo14944y.mo14936q(-1705294841);
            if (function4 != null) {
                ProvideContentColorTextStyleKt.m13848a(jM11247c, TypographyKt.m13460c(BadgeTokens.f22696a.m14047b(), composerMo14944y, 6), ComposableLambdaKt.m16516e(719214594, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BadgeKt$Badge$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10878b(Composer composer2, int i8) {
                        if ((i8 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(719214594, i8, -1, "androidx.compose.material3.Badge.<anonymous>.<anonymous> (Badge.kt:212)");
                        }
                        function4.invoke(rowScopeInstance, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10878b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 6) & 14) | 384);
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM10856a = BadgeDefaults.f16178a.m10856a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM10856a, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i7 != 0) {
                    function4 = null;
                }
            } else {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i4 & 2) != 0) {
                    jM10856a = BadgeDefaults.f16178a.m10856a(composerMo14944y, 6);
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM11247c = ColorSchemeKt.m11247c(jM10856a, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i7 != 0) {
                    function4 = null;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1298144073, i5, -1, "androidx.compose.material3.Badge (Badge.kt:183)");
            }
            badgeTokens = BadgeTokens.f22696a;
            if (function4 != null) {
                fM14051f = badgeTokens.m14049d();
            } else {
                fM14051f = badgeTokens.m14051f();
            }
            if (function4 != null) {
                composerMo14944y.mo14936q(-1271801170);
                shapeM12687e = ShapesKt.m12687e(BadgeTokens.f22696a.m14048c(), composerMo14944y, 6);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(-1271743789);
                shapeM12687e = ShapesKt.m12687e(BadgeTokens.f22696a.m14050e(), composerMo14944y, 6);
                composerMo14944y.mo14933n();
            }
            Modifier modifierM3851a3 = BackgroundKt.m3851a(SizeKt.m5455a(modifier3, fM14051f, fM14051f), jM10856a, shapeM12687e);
            if (function4 != null) {
                modifierM5393k = PaddingKt.m5393k(Modifier.INSTANCE, f16179a, 0.0f, 2, null);
            } else {
                modifierM5393k = Modifier.INSTANCE;
            }
            Modifier modifierMo2732j2 = modifierM3851a3.mo2732j0(modifierM5393k);
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(Arrangement.f7231a.m5021b(), Alignment.INSTANCE.m16917i(), composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierMo2732j2);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            function0M19969a = companion3.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5432b3, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
            function2M19970b = companion3.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
            rowScopeInstance = RowScopeInstance.f7721a;
            composerMo14944y.mo14936q(-1705294841);
            if (function4 != null) {
                ProvideContentColorTextStyleKt.m13848a(jM11247c, TypographyKt.m13460c(BadgeTokens.f22696a.m14047b(), composerMo14944y, 6), ComposableLambdaKt.m16516e(719214594, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BadgeKt$Badge$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10878b(Composer composer2, int i8) {
                        if ((i8 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(719214594, i8, -1, "androidx.compose.material3.Badge.<anonymous>.<anonymous> (Badge.kt:212)");
                        }
                        function4.invoke(rowScopeInstance, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10878b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i5 >> 6) & 14) | 384);
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        j5 = jM11247c;
        function5 = function4;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j7 = jM10856a;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BadgeKt$Badge$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10879b(Composer composer2, int i8) {
                    BadgeKt.m10857a(modifier5, j7, j5, function5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10879b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0295  */
    /* JADX WARN: Code duplicated, block: B:105:0x029e  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00da  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:66:0x0117  */
    /* JADX WARN: Code duplicated, block: B:69:0x0123  */
    /* JADX WARN: Code duplicated, block: B:70:0x0127  */
    /* JADX WARN: Code duplicated, block: B:73:0x0146  */
    /* JADX WARN: Code duplicated, block: B:75:0x0154  */
    /* JADX WARN: Code duplicated, block: B:78:0x0199  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:90:0x022a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0236  */
    /* JADX WARN: Code duplicated, block: B:94:0x023a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0259  */
    /* JADX WARN: Code duplicated, block: B:99:0x0267  */
    /* JADX INFO: renamed from: b */
    public static final void m10858b(final Function3 function3, Modifier modifier, final Function3 function4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
        Object objMo14909L;
        Composer.Companion companion;
        final MutableFloatState mutableFloatState;
        Object objMo14909L2;
        final MutableFloatState mutableFloatState2;
        Object objMo14909L3;
        final MutableFloatState mutableFloatState3;
        Object objMo14909L4;
        final MutableFloatState mutableFloatState4;
        Object objMo14909L5;
        Object objMo14909L6;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        int iM14891a3;
        Function0 function0M19969a3;
        Composer composerM15873a3;
        Function2 function2M19970b3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1404022535);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function3) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 4) != 0) {
                i5 |= 384;
            } else if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i5 |= i6;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1404022535, i5, -1, "androidx.compose.material3.BadgedBox (Badge.kt:72)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = PrimitiveSnapshotStateKt.m15370a(0.0f);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                mutableFloatState = (MutableFloatState) objMo14909L;
                objMo14909L2 = composerMo14944y.mo14909L();
                if (objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = PrimitiveSnapshotStateKt.m15370a(0.0f);
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                mutableFloatState2 = (MutableFloatState) objMo14909L2;
                objMo14909L3 = composerMo14944y.mo14909L();
                if (objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = PrimitiveSnapshotStateKt.m15370a(Float.POSITIVE_INFINITY);
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                mutableFloatState3 = (MutableFloatState) objMo14909L3;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (objMo14909L4 == companion.m14946a()) {
                    objMo14909L4 = PrimitiveSnapshotStateKt.m15370a(Float.NEGATIVE_INFINITY);
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                mutableFloatState4 = (MutableFloatState) objMo14909L4;
                objMo14909L5 = composerMo14944y.mo14909L();
                if (objMo14909L5 == companion.m14946a()) {
                    objMo14909L5 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10880b(LayoutCoordinates layoutCoordinates) {
                            LayoutCoordinates layoutCoordinatesMo19643B;
                            Rect rectM19658c = LayoutCoordinatesKt.m19658c(layoutCoordinates);
                            BadgeKt.m10862f(mutableFloatState, rectM19658c.m17496o());
                            BadgeKt.m10864h(mutableFloatState2, rectM19658c.m17499r());
                            LayoutCoordinates layoutCoordinatesMo19643B2 = layoutCoordinates.mo19643B();
                            LayoutCoordinates layoutCoordinatesMo19646M = (layoutCoordinatesMo19643B2 == null || (layoutCoordinatesMo19643B = layoutCoordinatesMo19643B2.mo19643B()) == null) ? null : layoutCoordinatesMo19643B.mo19646M();
                            if (layoutCoordinatesMo19646M != null) {
                                MutableFloatState mutableFloatState5 = mutableFloatState3;
                                MutableFloatState mutableFloatState6 = mutableFloatState4;
                                Rect rectM19658c2 = LayoutCoordinatesKt.m19658c(layoutCoordinatesMo19646M);
                                BadgeKt.m10866j(mutableFloatState5, rectM19658c2.m17497p());
                                BadgeKt.m10861e(mutableFloatState6, rectM19658c2.m17499r());
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m10880b((LayoutCoordinates) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(modifier3, (Function1) objMo14909L5);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == companion.m14946a()) {
                    objMo14909L6 = new MeasurePolicy() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$3$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(final MeasureScope measureScope, List list, long j3) {
                            int size = list.size();
                            for (int i8 = 0; i8 < size; i8++) {
                                Measurable measurable = (Measurable) list.get(i8);
                                if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), "badge")) {
                                    final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, 0, 0, 0, 0, 11, null));
                                    int size2 = list.size();
                                    for (int i9 = 0; i9 < size2; i9++) {
                                        Measurable measurable2 = (Measurable) list.get(i9);
                                        if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable2), "anchor")) {
                                            final Placeable placeableMo19637f1 = measurable2.mo19637f0(j3);
                                            int iMo19640g0 = placeableMo19637f1.mo19640g0(AlignmentLineKt.m19572a());
                                            int iMo19640g1 = placeableMo19637f1.mo19640g0(AlignmentLineKt.m19573b());
                                            int width = placeableMo19637f1.getWidth();
                                            int height = placeableMo19637f1.getHeight();
                                            Map mapO = MapsKt.m151210o(TuplesKt.m150704a(AlignmentLineKt.m19572a(), Integer.valueOf(iMo19640g0)), TuplesKt.m150704a(AlignmentLineKt.m19573b(), Integer.valueOf(iMo19640g1)));
                                            final MutableFloatState mutableFloatState5 = mutableFloatState2;
                                            final MutableFloatState mutableFloatState6 = mutableFloatState;
                                            final MutableFloatState mutableFloatState7 = mutableFloatState3;
                                            final MutableFloatState mutableFloatState8 = mutableFloatState4;
                                            return measureScope.mo6278o1(width, height, mapO, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$3$1.1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m10881b(Placeable.PlacementScope placementScope) {
                                                    boolean z2 = placeableMo19637f0.getWidth() > measureScope.mo4391b1(BadgeTokens.f22696a.m14051f());
                                                    float fM10876t = z2 ? BadgeKt.m10876t() : BadgeKt.m10875s();
                                                    float fM10877u = z2 ? BadgeKt.m10877u() : BadgeKt.m10875s();
                                                    Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f1, 0, 0, 0.0f, 4, null);
                                                    int width2 = placeableMo19637f1.getWidth() - measureScope.mo4391b1(fM10876t);
                                                    int iMo4391b1 = (-placeableMo19637f0.getHeight()) + measureScope.mo4391b1(fM10877u);
                                                    float fM10863g = BadgeKt.m10863g(mutableFloatState5) + iMo4391b1;
                                                    float fM10865i = BadgeKt.m10865i(mutableFloatState7) - ((BadgeKt.m10859c(mutableFloatState6) + width2) + placeableMo19637f0.getWidth());
                                                    float fM10860d = fM10863g - BadgeKt.m10860d(mutableFloatState8);
                                                    if (fM10865i < 0.0f) {
                                                        width2 += MathKt.m151831d(fM10865i);
                                                    }
                                                    int i10 = width2;
                                                    if (fM10860d < 0.0f) {
                                                        iMo4391b1 -= MathKt.m151831d(fM10860d);
                                                    }
                                                    Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, i10, iMo4391b1, 0.0f, 4, null);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                    m10881b((Placeable.PlacementScope) obj);
                                                    return Unit.f175455a;
                                                }
                                            });
                                        }
                                    }
                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i8);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i8);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i8);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i8) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i8);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L6;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a);
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                function0M19969a = companion2.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy, companion2.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                function2M19970b = companion2.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM19667b = LayoutIdKt.m19667b(companion3, "anchor");
                Alignment.Companion companion4 = Alignment.INSTANCE;
                int i8 = ((i5 << 3) & 7168) | 54;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16913e(), false);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b);
                function0M19969a2 = companion2.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion2.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                function2M19970b2 = companion2.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                function4.invoke(boxScopeInstance, composerMo14944y, Integer.valueOf(((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                Modifier modifierM19667b2 = LayoutIdKt.m19667b(companion3, "badge");
                int i9 = ((i5 << 9) & 7168) | 6;
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion4.m16923o(), false);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b2);
                function0M19969a3 = companion2.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a3);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion2.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion2.m19973e());
                function2M19970b3 = companion2.m19970b();
                if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e3, companion2.m19972d());
                function3.invoke(boxScopeInstance, composerMo14944y, Integer.valueOf(((i9 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10882b(Composer composer2, int i10) {
                        BadgeKt.m10858b(function3, modifier4, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10882b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i5 |= i6;
        }
        if ((i5 & 147) == 146) {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1404022535, i5, -1, "androidx.compose.material3.BadgedBox (Badge.kt:72)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = PrimitiveSnapshotStateKt.m15370a(0.0f);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableFloatState = (MutableFloatState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = PrimitiveSnapshotStateKt.m15370a(0.0f);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableFloatState2 = (MutableFloatState) objMo14909L2;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = PrimitiveSnapshotStateKt.m15370a(Float.POSITIVE_INFINITY);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            mutableFloatState3 = (MutableFloatState) objMo14909L3;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = PrimitiveSnapshotStateKt.m15370a(Float.NEGATIVE_INFINITY);
                composerMo14944y.mo14902E(objMo14909L4);
            }
            mutableFloatState4 = (MutableFloatState) objMo14909L4;
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10880b(LayoutCoordinates layoutCoordinates) {
                        LayoutCoordinates layoutCoordinatesMo19643B;
                        Rect rectM19658c = LayoutCoordinatesKt.m19658c(layoutCoordinates);
                        BadgeKt.m10862f(mutableFloatState, rectM19658c.m17496o());
                        BadgeKt.m10864h(mutableFloatState2, rectM19658c.m17499r());
                        LayoutCoordinates layoutCoordinatesMo19643B2 = layoutCoordinates.mo19643B();
                        LayoutCoordinates layoutCoordinatesMo19646M = (layoutCoordinatesMo19643B2 == null || (layoutCoordinatesMo19643B = layoutCoordinatesMo19643B2.mo19643B()) == null) ? null : layoutCoordinatesMo19643B.mo19646M();
                        if (layoutCoordinatesMo19646M != null) {
                            MutableFloatState mutableFloatState5 = mutableFloatState3;
                            MutableFloatState mutableFloatState6 = mutableFloatState4;
                            Rect rectM19658c2 = LayoutCoordinatesKt.m19658c(layoutCoordinatesMo19646M);
                            BadgeKt.m10866j(mutableFloatState5, rectM19658c2.m17497p());
                            BadgeKt.m10861e(mutableFloatState6, rectM19658c2.m17499r());
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10880b((LayoutCoordinates) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L5);
            }
            Modifier modifierM19765a2 = OnGloballyPositionedModifierKt.m19765a(modifier3, (Function1) objMo14909L5);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (objMo14909L6 == companion.m14946a()) {
                objMo14909L6 = new MeasurePolicy() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$3$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(final MeasureScope measureScope, List list, long j3) {
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            Measurable measurable = (Measurable) list.get(i10);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), "badge")) {
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, 0, 0, 0, 0, 11, null));
                                int size2 = list.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    Measurable measurable2 = (Measurable) list.get(i11);
                                    if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable2), "anchor")) {
                                        final Placeable placeableMo19637f1 = measurable2.mo19637f0(j3);
                                        int iMo19640g0 = placeableMo19637f1.mo19640g0(AlignmentLineKt.m19572a());
                                        int iMo19640g1 = placeableMo19637f1.mo19640g0(AlignmentLineKt.m19573b());
                                        int width = placeableMo19637f1.getWidth();
                                        int height = placeableMo19637f1.getHeight();
                                        Map mapO = MapsKt.m151210o(TuplesKt.m150704a(AlignmentLineKt.m19572a(), Integer.valueOf(iMo19640g0)), TuplesKt.m150704a(AlignmentLineKt.m19573b(), Integer.valueOf(iMo19640g1)));
                                        final MutableFloatState mutableFloatState5 = mutableFloatState2;
                                        final MutableFloatState mutableFloatState6 = mutableFloatState;
                                        final MutableFloatState mutableFloatState7 = mutableFloatState3;
                                        final MutableFloatState mutableFloatState8 = mutableFloatState4;
                                        return measureScope.mo6278o1(width, height, mapO, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$3$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m10881b(Placeable.PlacementScope placementScope) {
                                                boolean z2 = placeableMo19637f0.getWidth() > measureScope.mo4391b1(BadgeTokens.f22696a.m14051f());
                                                float fM10876t = z2 ? BadgeKt.m10876t() : BadgeKt.m10875s();
                                                float fM10877u = z2 ? BadgeKt.m10877u() : BadgeKt.m10875s();
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f1, 0, 0, 0.0f, 4, null);
                                                int width2 = placeableMo19637f1.getWidth() - measureScope.mo4391b1(fM10876t);
                                                int iMo4391b1 = (-placeableMo19637f0.getHeight()) + measureScope.mo4391b1(fM10877u);
                                                float fM10863g = BadgeKt.m10863g(mutableFloatState5) + iMo4391b1;
                                                float fM10865i = BadgeKt.m10865i(mutableFloatState7) - ((BadgeKt.m10859c(mutableFloatState6) + width2) + placeableMo19637f0.getWidth());
                                                float fM10860d = fM10863g - BadgeKt.m10860d(mutableFloatState8);
                                                if (fM10865i < 0.0f) {
                                                    width2 += MathKt.m151831d(fM10865i);
                                                }
                                                int i12 = width2;
                                                if (fM10860d < 0.0f) {
                                                    iMo4391b1 -= MathKt.m151831d(fM10860d);
                                                }
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, i12, iMo4391b1, 0.0f, 4, null);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m10881b((Placeable.PlacementScope) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i10) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i10);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i10) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i10);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i10) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i10);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i10) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i10);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            MeasurePolicy measurePolicy2 = (MeasurePolicy) objMo14909L6;
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a2);
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            function0M19969a = companion5.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy2, companion5.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion5.m19973e());
            function2M19970b = companion5.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e4, companion5.m19972d());
            Modifier.Companion companion6 = Modifier.INSTANCE;
            Modifier modifierM19667b3 = LayoutIdKt.m19667b(companion6, "anchor");
            Alignment.Companion companion7 = Alignment.INSTANCE;
            int i10 = ((i5 << 3) & 7168) | 54;
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion7.m16913e(), false);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b3);
            function0M19969a2 = companion5.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion5.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d5, companion5.m19973e());
            function2M19970b2 = companion5.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e5, companion5.m19972d());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            function4.invoke(boxScopeInstance2, composerMo14944y, Integer.valueOf(((i10 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            Modifier modifierM19667b4 = LayoutIdKt.m19667b(companion6, "badge");
            int i11 = ((i5 << 9) & 7168) | 6;
            MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(companion7.m16923o(), false);
            iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b4);
            function0M19969a3 = companion5.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a3);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a3, measurePolicyM5080h4, companion5.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d6, companion5.m19973e());
            function2M19970b3 = companion5.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e6, companion5.m19972d());
            function3.invoke(boxScopeInstance2, composerMo14944y, Integer.valueOf(((i11 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1404022535, i5, -1, "androidx.compose.material3.BadgedBox (Badge.kt:72)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = PrimitiveSnapshotStateKt.m15370a(0.0f);
                composerMo14944y.mo14902E(objMo14909L);
            }
            mutableFloatState = (MutableFloatState) objMo14909L;
            objMo14909L2 = composerMo14944y.mo14909L();
            if (objMo14909L2 == companion.m14946a()) {
                objMo14909L2 = PrimitiveSnapshotStateKt.m15370a(0.0f);
                composerMo14944y.mo14902E(objMo14909L2);
            }
            mutableFloatState2 = (MutableFloatState) objMo14909L2;
            objMo14909L3 = composerMo14944y.mo14909L();
            if (objMo14909L3 == companion.m14946a()) {
                objMo14909L3 = PrimitiveSnapshotStateKt.m15370a(Float.POSITIVE_INFINITY);
                composerMo14944y.mo14902E(objMo14909L3);
            }
            mutableFloatState3 = (MutableFloatState) objMo14909L3;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (objMo14909L4 == companion.m14946a()) {
                objMo14909L4 = PrimitiveSnapshotStateKt.m15370a(Float.NEGATIVE_INFINITY);
                composerMo14944y.mo14902E(objMo14909L4);
            }
            mutableFloatState4 = (MutableFloatState) objMo14909L4;
            objMo14909L5 = composerMo14944y.mo14909L();
            if (objMo14909L5 == companion.m14946a()) {
                objMo14909L5 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10880b(LayoutCoordinates layoutCoordinates) {
                        LayoutCoordinates layoutCoordinatesMo19643B;
                        Rect rectM19658c = LayoutCoordinatesKt.m19658c(layoutCoordinates);
                        BadgeKt.m10862f(mutableFloatState, rectM19658c.m17496o());
                        BadgeKt.m10864h(mutableFloatState2, rectM19658c.m17499r());
                        LayoutCoordinates layoutCoordinatesMo19643B2 = layoutCoordinates.mo19643B();
                        LayoutCoordinates layoutCoordinatesMo19646M = (layoutCoordinatesMo19643B2 == null || (layoutCoordinatesMo19643B = layoutCoordinatesMo19643B2.mo19643B()) == null) ? null : layoutCoordinatesMo19643B.mo19646M();
                        if (layoutCoordinatesMo19646M != null) {
                            MutableFloatState mutableFloatState5 = mutableFloatState3;
                            MutableFloatState mutableFloatState6 = mutableFloatState4;
                            Rect rectM19658c2 = LayoutCoordinatesKt.m19658c(layoutCoordinatesMo19646M);
                            BadgeKt.m10866j(mutableFloatState5, rectM19658c2.m17497p());
                            BadgeKt.m10861e(mutableFloatState6, rectM19658c2.m17499r());
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m10880b((LayoutCoordinates) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L5);
            }
            Modifier modifierM19765a3 = OnGloballyPositionedModifierKt.m19765a(modifier3, (Function1) objMo14909L5);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (objMo14909L6 == companion.m14946a()) {
                objMo14909L6 = new MeasurePolicy() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$3$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(final MeasureScope measureScope, List list, long j3) {
                        int size = list.size();
                        for (int i12 = 0; i12 < size; i12++) {
                            Measurable measurable = (Measurable) list.get(i12);
                            if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable), "badge")) {
                                final Placeable placeableMo19637f0 = measurable.mo19637f0(Constraints.m23510d(j3, 0, 0, 0, 0, 11, null));
                                int size2 = list.size();
                                for (int i13 = 0; i13 < size2; i13++) {
                                    Measurable measurable2 = (Measurable) list.get(i13);
                                    if (Intrinsics.m151739e(LayoutIdKt.m19666a(measurable2), "anchor")) {
                                        final Placeable placeableMo19637f1 = measurable2.mo19637f0(j3);
                                        int iMo19640g0 = placeableMo19637f1.mo19640g0(AlignmentLineKt.m19572a());
                                        int iMo19640g1 = placeableMo19637f1.mo19640g0(AlignmentLineKt.m19573b());
                                        int width = placeableMo19637f1.getWidth();
                                        int height = placeableMo19637f1.getHeight();
                                        Map mapO = MapsKt.m151210o(TuplesKt.m150704a(AlignmentLineKt.m19572a(), Integer.valueOf(iMo19640g0)), TuplesKt.m150704a(AlignmentLineKt.m19573b(), Integer.valueOf(iMo19640g1)));
                                        final MutableFloatState mutableFloatState5 = mutableFloatState2;
                                        final MutableFloatState mutableFloatState6 = mutableFloatState;
                                        final MutableFloatState mutableFloatState7 = mutableFloatState3;
                                        final MutableFloatState mutableFloatState8 = mutableFloatState4;
                                        return measureScope.mo6278o1(width, height, mapO, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$3$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m10881b(Placeable.PlacementScope placementScope) {
                                                boolean z2 = placeableMo19637f0.getWidth() > measureScope.mo4391b1(BadgeTokens.f22696a.m14051f());
                                                float fM10876t = z2 ? BadgeKt.m10876t() : BadgeKt.m10875s();
                                                float fM10877u = z2 ? BadgeKt.m10877u() : BadgeKt.m10875s();
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f1, 0, 0, 0.0f, 4, null);
                                                int width2 = placeableMo19637f1.getWidth() - measureScope.mo4391b1(fM10876t);
                                                int iMo4391b1 = (-placeableMo19637f0.getHeight()) + measureScope.mo4391b1(fM10877u);
                                                float fM10863g = BadgeKt.m10863g(mutableFloatState5) + iMo4391b1;
                                                float fM10865i = BadgeKt.m10865i(mutableFloatState7) - ((BadgeKt.m10859c(mutableFloatState6) + width2) + placeableMo19637f0.getWidth());
                                                float fM10860d = fM10863g - BadgeKt.m10860d(mutableFloatState8);
                                                if (fM10865i < 0.0f) {
                                                    width2 += MathKt.m151831d(fM10865i);
                                                }
                                                int i14 = width2;
                                                if (fM10860d < 0.0f) {
                                                    iMo4391b1 -= MathKt.m151831d(fM10860d);
                                                }
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, i14, iMo4391b1, 0.0f, 4, null);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m10881b((Placeable.PlacementScope) obj);
                                                return Unit.f175455a;
                                            }
                                        });
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i12) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i12);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i12) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i12);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i12) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i12);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i12) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i12);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            MeasurePolicy measurePolicy3 = (MeasurePolicy) objMo14909L6;
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
            Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a3);
            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
            function0M19969a = companion8.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy3, companion8.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion8.m19973e());
            function2M19970b = companion8.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e7, companion8.m19972d());
            Modifier.Companion companion9 = Modifier.INSTANCE;
            Modifier modifierM19667b5 = LayoutIdKt.m19667b(companion9, "anchor");
            Alignment.Companion companion10 = Alignment.INSTANCE;
            int i12 = ((i5 << 3) & 7168) | 54;
            MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(companion10.m16913e(), false);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
            Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b5);
            function0M19969a2 = companion8.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a2);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a2 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a2, measurePolicyM5080h5, companion8.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion8.m19973e());
            function2M19970b2 = companion8.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e8, companion8.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            function4.invoke(boxScopeInstance3, composerMo14944y, Integer.valueOf(((i12 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            Modifier modifierM19667b6 = LayoutIdKt.m19667b(companion9, "badge");
            int i13 = ((i5 << 9) & 7168) | 6;
            MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(companion10.m16923o(), false);
            iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
            Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b6);
            function0M19969a3 = companion8.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a3);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a3, measurePolicyM5080h6, companion8.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d9, companion8.m19973e());
            function2M19970b3 = companion8.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e9, companion8.m19972d());
            function3.invoke(boxScopeInstance3, composerMo14944y, Integer.valueOf(((i13 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.BadgeKt$BadgedBox$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10882b(Composer composer2, int i14) {
                    BadgeKt.m10858b(function3, modifier5, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10882b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final float m10859c(MutableFloatState mutableFloatState) {
        return mutableFloatState.mo15227c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final float m10860d(MutableFloatState mutableFloatState) {
        return mutableFloatState.mo15227c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m10861e(MutableFloatState mutableFloatState, float f3) {
        mutableFloatState.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m10862f(MutableFloatState mutableFloatState, float f3) {
        mutableFloatState.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final float m10863g(MutableFloatState mutableFloatState) {
        return mutableFloatState.mo15227c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m10864h(MutableFloatState mutableFloatState, float f3) {
        mutableFloatState.mo15325o(f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final float m10865i(MutableFloatState mutableFloatState) {
        return mutableFloatState.mo15227c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m10866j(MutableFloatState mutableFloatState, float f3) {
        mutableFloatState.mo15325o(f3);
    }

    /* JADX INFO: renamed from: s */
    public static final float m10875s() {
        return f16182d;
    }

    /* JADX INFO: renamed from: t */
    public static final float m10876t() {
        return f16180b;
    }

    /* JADX INFO: renamed from: u */
    public static final float m10877u() {
        return f16181c;
    }
}
