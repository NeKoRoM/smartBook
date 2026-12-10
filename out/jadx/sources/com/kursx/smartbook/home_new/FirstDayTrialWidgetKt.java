package com.kursx.smartbook.home_new;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.draw.PainterModifierKt;
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.p225ui.BlueClickableTextKt;
import com.kursx.smartbook.p225ui.ButtonsKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"", "description", "Lkotlin/Function0;", "", "onClickClose", "onClickOpen", "onClickMore", "Landroidx/compose/ui/Modifier;", "modifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "home_new_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FirstDayTrialWidgetKt {
    /* JADX WARN: Code duplicated, block: B:100:0x039a  */
    /* JADX WARN: Code duplicated, block: B:103:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:107:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x014f  */
    /* JADX WARN: Code duplicated, block: B:70:0x015b  */
    /* JADX WARN: Code duplicated, block: B:71:0x015f  */
    /* JADX WARN: Code duplicated, block: B:74:0x017e  */
    /* JADX WARN: Code duplicated, block: B:76:0x018c  */
    /* JADX WARN: Code duplicated, block: B:79:0x022d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0239  */
    /* JADX WARN: Code duplicated, block: B:83:0x023d  */
    /* JADX WARN: Code duplicated, block: B:86:0x025c  */
    /* JADX WARN: Code duplicated, block: B:88:0x026a  */
    /* JADX WARN: Code duplicated, block: B:91:0x035d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0369  */
    /* JADX WARN: Code duplicated, block: B:95:0x036d  */
    /* JADX WARN: Code duplicated, block: B:98:0x038c  */
    /* JADX INFO: renamed from: b */
    public static final void m103570b(final String description, final Function0 onClickClose, final Function0 onClickOpen, final Function0 onClickMore, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        Composer composer2;
        int iM14891a3;
        Function0 function0M19969a3;
        Composer composerM15873a3;
        Function2 function2M19970b3;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Intrinsics.m151744j(description, "description");
        Intrinsics.m151744j(onClickClose, "onClickClose");
        Intrinsics.m151744j(onClickOpen, "onClickOpen");
        Intrinsics.m151744j(onClickMore, "onClickMore");
        Composer composerMo14944y = composer.mo14944y(-400087170);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(description) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickClose) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickOpen) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(onClickMore) ? C13781a.f101803n : 1024;
        }
        int i6 = i4 & 16;
        if (i6 == 0) {
            if ((i3 & 24576) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
            if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                Modifier modifier4 = modifier2;
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-400087170, i5, -1, "com.kursx.smartbook.home_new.FirstDayTrialWidget (FirstDayTrialWidget.kt:46)");
                }
                Colors colors = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
                float f3 = 12;
                float f4 = 8;
                Modifier modifierM17150b = PainterModifierKt.m17150b(ClipKt.m17131a(PaddingKt.m5395m(PaddingKt.m5393k(SizeKt.m5462h(modifier4, 0.0f, 1, null), C1840Dp.m23553h(16), 0.0f, 2, null), 0.0f, C1840Dp.m23553h(f3), 0.0f, C1840Dp.m23553h(f4), 5, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f4))), VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.bg_feedback_item, composerMo14944y, 6), composerMo14944y, 0), false, null, ContentScale.INSTANCE.m19620b(), 0.0f, null, 54, null);
                Alignment.Companion companion = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b);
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
                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion2.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                function2M19970b = companion2.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                VectorPainter vectorPainterM19039h = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_close_dark, composerMo14944y, 6), composerMo14944y, 0);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5391i(companion3, C1840Dp.m23553h(f4)), C1840Dp.m23553h(24));
                composerMo14944y.mo14936q(2018539114);
                Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5474t, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.home_new.FirstDayTrialWidgetKt$FirstDayTrialWidget$lambda$2$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m103572b(Modifier composed, Composer composer3, int i7) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L = composer3.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClickClose;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.home_new.FirstDayTrialWidgetKt$FirstDayTrialWidget$lambda$2$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m103573b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m103573b();
                                return Unit.f175455a;
                            }
                        });
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer3.mo14933n();
                        return modifierM3945a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m103572b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composerMo14944y.mo14933n();
                ImageKt.m4091a(vectorPainterM19039h, null, boxScopeInstance.mo5089a(modifierM16932c, companion.m16922n()), null, null, 0.0f, null, composerMo14944y, VectorPainter.f27333n | 48, 120);
                Modifier modifierM5391i = PaddingKt.m5391i(SizeKt.m5462h(companion3, 0.0f, 1, null), C1840Dp.m23553h(f3));
                Arrangement arrangement = Arrangement.f7231a;
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(arrangement.m5027h(), companion.m16919k(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i);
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
                Updater.m15877e(composerM15873a2, measurePolicyM5098a, companion2.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                function2M19970b2 = companion2.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                TextKt.m13179c(StringResKt.m109986d(StringRes.first_day_offer, new Object[0], composerMo14944y, 6), PaddingKt.m5395m(companion3, 0.0f, 0.0f, C1840Dp.m23553h(32), 0.0f, 11, null), colors.getFigmaText(), TextUnitKt.m23667f(18), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, TextUnitKt.m23667f(20), 0, false, 0, 0, null, null, composerMo14944y, 199728, 6, 130000);
                SpacersKt.m111133e(4, composerMo14944y, 6);
                int i7 = i5;
                TextKt.m13179c(description, companion3, colors.getFigmaText(), TextUnitKt.m23667f(14), null, null, null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, (14 & i7) | 3120, 6, 130032);
                composer2 = composerMo14944y;
                SpacersKt.m111133e(8, composer2, 6);
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(arrangement.m5026g(), companion.m16917i(), composer2, 48);
                iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, companion3);
                function0M19969a3 = companion2.m19969a();
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.getInserting()) {
                    composer2.mo14915R(function0M19969a3);
                } else {
                    composer2.mo14924e();
                }
                composerM15873a3 = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a3, measurePolicyM5432b, companion2.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion2.m19973e());
                function2M19970b3 = companion2.m19970b();
                if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e3, companion2.m19972d());
                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                ButtonsKt.m111000l(StringResKt.m109986d(StringRes.start, new Object[0], composer2, 6), onClickOpen, null, false, 0L, null, composer2, (i7 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 60);
                SpacersKt.m111131c(16, composer2, 6);
                BlueClickableTextKt.m110987b(StringResKt.m109986d(StringRes.more_details, new Object[0], composer2, 6), null, 0L, onClickMore, composer2, i7 & 7168, 6);
                composer2.mo14926g();
                composer2.mo14926g();
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier4;
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FirstDayTrialWidgetKt.m103571c(description, onClickClose, onClickOpen, onClickMore, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        modifier2 = modifier;
        if ((i5 & 9363) == 9362) {
            if (i6 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            Modifier modifier5 = modifier2;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-400087170, i5, -1, "com.kursx.smartbook.home_new.FirstDayTrialWidget (FirstDayTrialWidget.kt:46)");
            }
            Colors colors2 = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
            float f5 = 12;
            float f6 = 8;
            Modifier modifierM17150b2 = PainterModifierKt.m17150b(ClipKt.m17131a(PaddingKt.m5395m(PaddingKt.m5393k(SizeKt.m5462h(modifier5, 0.0f, 1, null), C1840Dp.m23553h(16), 0.0f, 2, null), 0.0f, C1840Dp.m23553h(f5), 0.0f, C1840Dp.m23553h(f6), 5, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f6))), VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.bg_feedback_item, composerMo14944y, 6), composerMo14944y, 0), false, null, ContentScale.INSTANCE.m19620b(), 0.0f, null, 54, null);
            Alignment.Companion companion4 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion4.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b2);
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion5.m19971c());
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
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            VectorPainter vectorPainterM19039h2 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_close_dark, composerMo14944y, 6), composerMo14944y, 0);
            Modifier.Companion companion6 = Modifier.INSTANCE;
            Modifier modifierM5474t2 = SizeKt.m5474t(PaddingKt.m5391i(companion6, C1840Dp.m23553h(f6)), C1840Dp.m23553h(24));
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c2 = ComposedModifierKt.m16932c(modifierM5474t2, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.home_new.FirstDayTrialWidgetKt$FirstDayTrialWidget$lambda$2$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103572b(Modifier composed, Composer composer3, int i8) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i8, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L = composer3.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickClose;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.home_new.FirstDayTrialWidgetKt$FirstDayTrialWidget$lambda$2$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103573b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103573b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer3.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m103572b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            ImageKt.m4091a(vectorPainterM19039h2, null, boxScopeInstance2.mo5089a(modifierM16932c2, companion4.m16922n()), null, null, 0.0f, null, composerMo14944y, VectorPainter.f27333n | 48, 120);
            Modifier modifierM5391i2 = PaddingKt.m5391i(SizeKt.m5462h(companion6, 0.0f, 1, null), C1840Dp.m23553h(f5));
            Arrangement arrangement2 = Arrangement.f7231a;
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(arrangement2.m5027h(), companion4.m16919k(), composerMo14944y, 0);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i2);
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
            Updater.m15877e(composerM15873a2, measurePolicyM5098a2, companion5.m19971c());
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
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
            TextKt.m13179c(StringResKt.m109986d(StringRes.first_day_offer, new Object[0], composerMo14944y, 6), PaddingKt.m5395m(companion6, 0.0f, 0.0f, C1840Dp.m23553h(32), 0.0f, 11, null), colors2.getFigmaText(), TextUnitKt.m23667f(18), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, TextUnitKt.m23667f(20), 0, false, 0, 0, null, null, composerMo14944y, 199728, 6, 130000);
            SpacersKt.m111133e(4, composerMo14944y, 6);
            int i8 = i5;
            TextKt.m13179c(description, companion6, colors2.getFigmaText(), TextUnitKt.m23667f(14), null, null, null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, (14 & i8) | 3120, 6, 130032);
            composer2 = composerMo14944y;
            SpacersKt.m111133e(8, composer2, 6);
            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(arrangement2.m5026g(), companion4.m16917i(), composer2, 48);
            iM14891a3 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, companion6);
            function0M19969a3 = companion5.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a3);
            } else {
                composer2.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a3, measurePolicyM5432b2, companion5.m19971c());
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
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
            ButtonsKt.m111000l(StringResKt.m109986d(StringRes.start, new Object[0], composer2, 6), onClickOpen, null, false, 0L, null, composer2, (i8 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 60);
            SpacersKt.m111131c(16, composer2, 6);
            BlueClickableTextKt.m110987b(StringResKt.m109986d(StringRes.more_details, new Object[0], composer2, 6), null, 0L, onClickMore, composer2, i8 & 7168, 6);
            composer2.mo14926g();
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier5;
        } else {
            if (i6 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            Modifier modifier6 = modifier2;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-400087170, i5, -1, "com.kursx.smartbook.home_new.FirstDayTrialWidget (FirstDayTrialWidget.kt:46)");
            }
            Colors colors3 = (Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f());
            float f7 = 12;
            float f8 = 8;
            Modifier modifierM17150b3 = PainterModifierKt.m17150b(ClipKt.m17131a(PaddingKt.m5395m(PaddingKt.m5393k(SizeKt.m5462h(modifier6, 0.0f, 1, null), C1840Dp.m23553h(16), 0.0f, 2, null), 0.0f, C1840Dp.m23553h(f7), 0.0f, C1840Dp.m23553h(f8), 5, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f8))), VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.bg_feedback_item, composerMo14944y, 6), composerMo14944y, 0), false, null, ContentScale.INSTANCE.m19620b(), 0.0f, null, 54, null);
            Alignment.Companion companion7 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion7.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
            Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM17150b3);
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
            Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion8.m19971c());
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
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            VectorPainter vectorPainterM19039h3 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_close_dark, composerMo14944y, 6), composerMo14944y, 0);
            Modifier.Companion companion9 = Modifier.INSTANCE;
            Modifier modifierM5474t3 = SizeKt.m5474t(PaddingKt.m5391i(companion9, C1840Dp.m23553h(f8)), C1840Dp.m23553h(24));
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c3 = ComposedModifierKt.m16932c(modifierM5474t3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.home_new.FirstDayTrialWidgetKt$FirstDayTrialWidget$lambda$2$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m103572b(Modifier composed, Composer composer3, int i9) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i9, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L = composer3.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickClose;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.home_new.FirstDayTrialWidgetKt$FirstDayTrialWidget$lambda$2$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m103573b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m103573b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer3.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m103572b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            ImageKt.m4091a(vectorPainterM19039h3, null, boxScopeInstance3.mo5089a(modifierM16932c3, companion7.m16922n()), null, null, 0.0f, null, composerMo14944y, VectorPainter.f27333n | 48, 120);
            Modifier modifierM5391i3 = PaddingKt.m5391i(SizeKt.m5462h(companion9, 0.0f, 1, null), C1840Dp.m23553h(f7));
            Arrangement arrangement3 = Arrangement.f7231a;
            MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(arrangement3.m5027h(), companion7.m16919k(), composerMo14944y, 0);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
            Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5391i3);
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
            Updater.m15877e(composerM15873a2, measurePolicyM5098a3, companion8.m19971c());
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
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.f7322a;
            TextKt.m13179c(StringResKt.m109986d(StringRes.first_day_offer, new Object[0], composerMo14944y, 6), PaddingKt.m5395m(companion9, 0.0f, 0.0f, C1840Dp.m23553h(32), 0.0f, 11, null), colors3.getFigmaText(), TextUnitKt.m23667f(18), null, FontWeight.INSTANCE.m22888g(), null, 0L, null, null, TextUnitKt.m23667f(20), 0, false, 0, 0, null, null, composerMo14944y, 199728, 6, 130000);
            SpacersKt.m111133e(4, composerMo14944y, 6);
            int i9 = i5;
            TextKt.m13179c(description, companion9, colors3.getFigmaText(), TextUnitKt.m23667f(14), null, null, null, 0L, null, null, TextUnitKt.m23667f(16), 0, false, 0, 0, null, null, composerMo14944y, (14 & i9) | 3120, 6, 130032);
            composer2 = composerMo14944y;
            SpacersKt.m111133e(8, composer2, 6);
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(arrangement3.m5026g(), companion7.m16917i(), composer2, 48);
            iM14891a3 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d9 = composer2.mo14923d();
            Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composer2, companion9);
            function0M19969a3 = companion8.m19969a();
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composer2.mo14928i();
            if (composer2.getInserting()) {
                composer2.mo14915R(function0M19969a3);
            } else {
                composer2.mo14924e();
            }
            composerM15873a3 = Updater.m15873a(composer2);
            Updater.m15877e(composerM15873a3, measurePolicyM5432b3, companion8.m19971c());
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
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
            ButtonsKt.m111000l(StringResKt.m109986d(StringRes.start, new Object[0], composer2, 6), onClickOpen, null, false, 0L, null, composer2, (i9 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 60);
            SpacersKt.m111131c(16, composer2, 6);
            BlueClickableTextKt.m110987b(StringResKt.m109986d(StringRes.more_details, new Object[0], composer2, 6), null, 0L, onClickMore, composer2, i9 & 7168, 6);
            composer2.mo14926g();
            composer2.mo14926g();
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier6;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.home_new.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FirstDayTrialWidgetKt.m103571c(description, onClickClose, onClickOpen, onClickMore, modifier3, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m103571c(String str, Function0 function0, Function0 function1, Function0 function2, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m103570b(str, function0, function1, function2, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
