package com.kursx.smartbook.faq.view;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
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
import androidx.compose.p005ui.graphics.vector.VectorPainter;
import androidx.compose.p005ui.graphics.vector.VectorPainterKt;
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
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.drawables.DrawableRes;
import com.kursx.smartbook.drawables.DrawableResKt;
import com.kursx.smartbook.faq.FaqStore;
import com.kursx.smartbook.p225ui.ButtonsKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.DragHandleKt;
import com.kursx.smartbook.p225ui.LinesKt;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a³\u0001\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/faq/FaqStore$State$Faq;", "state", "Lkotlin/Function0;", "", "onClickAbout", "onClickPolicy", "onClickSupport", "onClickFeedback", "onClickMail", "onClickReddit", "onClickGooglePlay", "onClickTelegram", "onClickX", "Lkotlin/Function1;", "", "onClickUrl", "Landroidx/compose/ui/Modifier;", "modifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/kursx/smartbook/faq/FaqStore$State$Faq;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "text", "onClick", "g", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "faq_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FaqScreenContentKt {
    /* JADX WARN: Code duplicated, block: B:111:0x016b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0171  */
    /* JADX WARN: Code duplicated, block: B:115:0x0176  */
    /* JADX WARN: Code duplicated, block: B:117:0x017c  */
    /* JADX WARN: Code duplicated, block: B:118:0x017e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0182  */
    /* JADX WARN: Code duplicated, block: B:123:0x018a  */
    /* JADX WARN: Code duplicated, block: B:125:0x018f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0195  */
    /* JADX WARN: Code duplicated, block: B:129:0x019b  */
    /* JADX WARN: Code duplicated, block: B:130:0x019e  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:142:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:148:0x020e  */
    /* JADX WARN: Code duplicated, block: B:151:0x021a  */
    /* JADX WARN: Code duplicated, block: B:152:0x021e  */
    /* JADX WARN: Code duplicated, block: B:155:0x023d  */
    /* JADX WARN: Code duplicated, block: B:157:0x024b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0291  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:164:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:167:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:169:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:173:0x0386  */
    /* JADX WARN: Code duplicated, block: B:176:0x0392  */
    /* JADX WARN: Code duplicated, block: B:177:0x0396  */
    /* JADX WARN: Code duplicated, block: B:180:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:182:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:185:0x0565  */
    /* JADX WARN: Code duplicated, block: B:188:0x0571  */
    /* JADX WARN: Code duplicated, block: B:189:0x0575  */
    /* JADX WARN: Code duplicated, block: B:192:0x0594  */
    /* JADX WARN: Code duplicated, block: B:194:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:197:0x063a  */
    /* JADX WARN: Code duplicated, block: B:198:0x067c  */
    /* JADX WARN: Code duplicated, block: B:201:0x070d  */
    /* JADX WARN: Code duplicated, block: B:205:0x0718  */
    /* JADX WARN: Code duplicated, block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m102867d(final FaqStore.State.Faq state, final Function0 onClickAbout, final Function0 onClickPolicy, final Function0 onClickSupport, final Function0 onClickFeedback, final Function0 onClickMail, final Function0 onClickReddit, final Function0 onClickGooglePlay, final Function0 onClickTelegram, final Function0 onClickX, final Function1 onClickUrl, Modifier modifier, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Modifier modifier2;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        Modifier.Companion companion;
        float f3;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        Composer composer2;
        int iM14891a3;
        Function0 function0M19969a3;
        Composer composerM15873a3;
        Function2 function2M19970b3;
        float f4;
        int i14;
        final Modifier modifier3;
        final String str;
        boolean z2;
        boolean zMo14935p;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i15 = 1572864;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(onClickAbout, "onClickAbout");
        Intrinsics.m151744j(onClickPolicy, "onClickPolicy");
        Intrinsics.m151744j(onClickSupport, "onClickSupport");
        Intrinsics.m151744j(onClickFeedback, "onClickFeedback");
        Intrinsics.m151744j(onClickMail, "onClickMail");
        Intrinsics.m151744j(onClickReddit, "onClickReddit");
        Intrinsics.m151744j(onClickGooglePlay, "onClickGooglePlay");
        Intrinsics.m151744j(onClickTelegram, "onClickTelegram");
        Intrinsics.m151744j(onClickX, "onClickX");
        Intrinsics.m151744j(onClickUrl, "onClickUrl");
        Composer composerMo14944y = composer.mo14944y(-1108361635);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (composerMo14944y.mo14911N(state) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(onClickAbout) ? 32 : 16;
        }
        int i16 = i6;
        if ((i5 & 4) != 0) {
            i16 |= 384;
        } else if ((i3 & 384) == 0) {
            i16 |= composerMo14944y.mo14911N(onClickPolicy) ? 256 : 128;
        }
        if ((i5 & 8) != 0) {
            i16 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i16 |= composerMo14944y.mo14911N(onClickSupport) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 16) != 0) {
            i16 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i16 |= composerMo14944y.mo14911N(onClickFeedback) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i5 & 32) != 0) {
            i16 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i16 |= composerMo14944y.mo14911N(onClickMail) ? 131072 : 65536;
        }
        if ((i5 & 64) != 0) {
            i16 |= i15;
        } else if ((i3 & 1572864) == 0) {
            i15 = composerMo14944y.mo14911N(onClickReddit) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
            i16 |= i15;
        }
        if ((128 & i5) != 0) {
            i16 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            i16 |= composerMo14944y.mo14911N(onClickGooglePlay) ? 8388608 : 4194304;
        }
        if ((256 & i5) != 0) {
            i16 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            i16 |= composerMo14944y.mo14911N(onClickTelegram) ? 67108864 : 33554432;
        }
        if ((i5 & 512) == 0) {
            if ((805306368 & i3) == 0) {
                i7 = composerMo14944y.mo14911N(onClickX) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
            }
            i8 = i16;
            if ((1024 & i5) != 0) {
                i9 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(onClickUrl)) {
                    i10 = 4;
                } else {
                    i10 = 2;
                }
                i9 = i4 | i10;
            } else {
                i9 = i4;
            }
            i11 = 2048 & i5;
            if (i11 != 0) {
                i9 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14935p(modifier)) {
                    i12 = 32;
                } else {
                    i12 = 16;
                }
                i9 |= i12;
            }
            i13 = i9;
            if ((i8 & 306783379) != 306783378 && (i13 & 19) == 18 && composerMo14944y.mo14921b()) {
                composerMo14944y.mo14930k();
                composer2 = composerMo14944y;
                modifier3 = modifier;
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1108361635, i8, i13, "com.kursx.smartbook.faq.view.FaqScreenContent (FaqScreenContent.kt:49)");
                }
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16915g(), composerMo14944y, 48);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                Modifier modifier4 = modifier2;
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                function2M19970b = companion2.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                DragHandleKt.m111034b(null, 0.0f, 0.0f, null, 0L, composerMo14944y, 0, 31);
                SpacersKt.m111133e(8, composerMo14944y, 6);
                composerMo14944y.mo14936q(1469694363);
                for (Pair pair : state.getQuestions()) {
                    StringRes stringRes = (StringRes) pair.getFirst();
                    str = (String) pair.getSecond();
                    String strM109986d = StringResKt.m109986d(stringRes, new Object[0], composerMo14944y, 0);
                    composerMo14944y.mo14936q(1469698864);
                    if ((i13 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zMo14935p = z2 | composerMo14944y.mo14935p(str);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function0() { // from class: com.kursx.smartbook.faq.view.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FaqScreenContentKt.m102868e(onClickUrl, str);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    composerMo14944y.mo14933n();
                    m102870g(strM109986d, (Function0) objMo14909L, null, composerMo14944y, 0, 4);
                }
                composerMo14944y.mo14933n();
                SpacersKt.m111133e(32, composerMo14944y, 6);
                String strM109986d2 = StringResKt.m109986d(StringRes.know_how_improve_app, new Object[0], composerMo14944y, 6);
                long strongGrayTextColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                FontWeight fontWeightM22887f = FontWeight.INSTANCE.m22887f();
                long jM23667f = TextUnitKt.m23667f(18);
                companion = Modifier.INSTANCE;
                f3 = 16;
                TextKt.m13179c(strM109986d2, PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null), strongGrayTextColor, jM23667f, null, fontWeightM22887f, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerMo14944y, 199728, 0, 131024);
                SpacersKt.m111133e(8, composerMo14944y, 6);
                Modifier modifierM5393k = PaddingKt.m5393k(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null);
                Arrangement arrangement = Arrangement.f7231a;
                Arrangement.Horizontal horizontalM5026g = arrangement.m5026g();
                Alignment.Companion companion3 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, companion3.m16920l(), composerMo14944y, 0);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k);
                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                function0M19969a2 = companion4.m19969a();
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
                Updater.m15877e(composerM15873a2, measurePolicyM5432b, companion4.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                function2M19970b2 = companion4.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                float f5 = 8;
                PaddingValues paddingValuesM5386d = PaddingKt.m5386d(C1840Dp.m23553h(f5), C1840Dp.m23553h(f5), C1840Dp.m23553h(f5), C1840Dp.m23553h(f5));
                ButtonsKt.m111000l(StringResKt.m109986d(StringRes.write_to_support, new Object[0], composerMo14944y, 6), onClickSupport, AbstractC0724e.m5683a(rowScopeInstance, companion, 1.0f, false, 2, null), false, 0L, paddingValuesM5386d, composerMo14944y, ((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 196608, 24);
                SpacersKt.m111131c(12, composerMo14944y, 6);
                ButtonsKt.m111002n(StringResKt.m109986d(StringRes.suggest_improvement, new Object[0], composerMo14944y, 6), onClickFeedback, AbstractC0724e.m5683a(rowScopeInstance, companion, 1.0f, false, 2, null), false, paddingValuesM5386d, composerMo14944y, ((i8 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 24576, 8);
                composerMo14944y.mo14926g();
                composer2 = composerMo14944y;
                SpacersKt.m111133e(16, composer2, 6);
                LinesKt.m111090c(PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null), composer2, 6, 0);
                SpacersKt.m111133e(16, composer2, 6);
                String strM109986d3 = StringResKt.m109986d(StringRes.about, new Object[0], composer2, 6);
                long grayTextColor = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor();
                long jM23667f2 = TextUnitKt.m23667f(14);
                Modifier modifierM17131a = ClipKt.m17131a(PaddingKt.m5393k(companion, C1840Dp.m23553h(f5), 0.0f, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f5)));
                composer2.mo14936q(2018539114);
                Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM17131a, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m102872b(Modifier composed, Composer composer3, int i17) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L2 = composer3.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L2);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClickAbout;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m102873b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m102873b();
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
                        return m102872b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composer2.mo14933n();
                TextKt.m13179c(strM109986d3, modifierM16932c, grayTextColor, jM23667f2, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 3072, 0, 131056);
                SpacersKt.m111133e(12, composer2, 6);
                String strM109986d4 = StringResKt.m109986d(StringRes.privacy_policy, new Object[0], composer2, 6);
                long grayTextColor2 = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor();
                long jM23667f3 = TextUnitKt.m23667f(14);
                Modifier modifierM17131a2 = ClipKt.m17131a(PaddingKt.m5393k(companion, C1840Dp.m23553h(f5), 0.0f, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f5)));
                composer2.mo14936q(2018539114);
                Modifier modifierM16932c2 = ComposedModifierKt.m16932c(modifierM17131a2, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$2
                    /* JADX INFO: renamed from: b */
                    public final Modifier m102874b(Modifier composed, Composer composer3, int i17) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L2 = composer3.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L2);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClickPolicy;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$2.1
                            /* JADX INFO: renamed from: b */
                            public final void m102875b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m102875b();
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
                        return m102874b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composer2.mo14933n();
                TextKt.m13179c(strM109986d4, modifierM16932c2, grayTextColor2, jM23667f3, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 3072, 0, 131056);
                SpacersKt.m111133e(16, composer2, 6);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b = arrangement.m5021b();
                Modifier modifierM5462h = SizeKt.m5462h(companion, 0.0f, 1, null);
                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(horizontalOrVerticalM5021b, companion3.m16920l(), composer2, 6);
                iM14891a3 = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM5462h);
                function0M19969a3 = companion4.m19969a();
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
                Updater.m15877e(composerM15873a3, measurePolicyM5432b2, companion4.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                function2M19970b3 = companion4.m19970b();
                if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                VectorPainter vectorPainterM19039h = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_gmail, composer2, 6), composer2, 0);
                composer2.mo14936q(2018539114);
                Modifier modifierM16932c3 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m102876b(Modifier composed, Composer composer3, int i17) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L2 = composer3.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L2);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClickMail;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m102877b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m102877b();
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
                        return m102876b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composer2.mo14933n();
                f4 = 32;
                Modifier modifierM5474t = SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c3, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4));
                i14 = VectorPainter.f27333n;
                ImageKt.m4091a(vectorPainterM19039h, null, modifierM5474t, null, null, 0.0f, null, composer2, i14 | 48, 120);
                VectorPainter vectorPainterM19039h2 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_reddit, composer2, 6), composer2, 0);
                composer2.mo14936q(2018539114);
                Modifier modifierM16932c4 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$2
                    /* JADX INFO: renamed from: b */
                    public final Modifier m102878b(Modifier composed, Composer composer3, int i17) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L2 = composer3.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L2);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClickReddit;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$2.1
                            /* JADX INFO: renamed from: b */
                            public final void m102879b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m102879b();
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
                        return m102878b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composer2.mo14933n();
                ImageKt.m4091a(vectorPainterM19039h2, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c4, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
                composer2.mo14936q(662901437);
                if (state.getInstalledFrom() != InstalledFrom.Store.Xiaomi) {
                    VectorPainter vectorPainterM19039h3 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_google_play, composer2, 6), composer2, 0);
                    composer2.mo14936q(2018539114);
                    Modifier modifierM16932c5 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$3
                        /* JADX INFO: renamed from: b */
                        public final Modifier m102880b(Modifier composed, Composer composer3, int i17) {
                            Intrinsics.m151744j(composed, "$this$composed");
                            composer3.mo14936q(-760989790);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                            }
                            IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                            composer3.mo14936q(-2104082088);
                            Object objMo14909L2 = composer3.mo14909L();
                            if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = InteractionSourceKt.m4968a();
                                composer3.mo14902E(objMo14909L2);
                            }
                            composer3.mo14933n();
                            final Function0 function0 = onClickGooglePlay;
                            Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$3.1
                                /* JADX INFO: renamed from: b */
                                public final void m102881b() {
                                    function0.invoke();
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m102881b();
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
                            return m102880b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                        }
                    }, 1, null);
                    composer2.mo14933n();
                    ImageKt.m4091a(vectorPainterM19039h3, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c5, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
                }
                composer2.mo14933n();
                VectorPainter vectorPainterM19039h4 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_telegram, composer2, 6), composer2, 0);
                composer2.mo14936q(2018539114);
                Modifier modifierM16932c6 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$4
                    /* JADX INFO: renamed from: b */
                    public final Modifier m102882b(Modifier composed, Composer composer3, int i17) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L2 = composer3.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L2);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClickTelegram;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$4.1
                            /* JADX INFO: renamed from: b */
                            public final void m102883b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m102883b();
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
                        return m102882b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composer2.mo14933n();
                ImageKt.m4091a(vectorPainterM19039h4, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c6, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
                VectorPainter vectorPainterM19039h5 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_x, composer2, 6), composer2, 0);
                composer2.mo14936q(2018539114);
                Modifier modifierM16932c7 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$5
                    /* JADX INFO: renamed from: b */
                    public final Modifier m102884b(Modifier composed, Composer composer3, int i17) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L2 = composer3.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L2);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClickX;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$5.1
                            /* JADX INFO: renamed from: b */
                            public final void m102885b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m102885b();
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
                        return m102884b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composer2.mo14933n();
                ImageKt.m4091a(vectorPainterM19039h5, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c7, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
                composer2.mo14926g();
                SpacersKt.m111133e(16, composer2, 6);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier4;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.faq.view.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FaqScreenContentKt.m102869f(state, onClickAbout, onClickPolicy, onClickSupport, onClickFeedback, onClickMail, onClickReddit, onClickGooglePlay, onClickTelegram, onClickX, onClickUrl, modifier3, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i7 = DriveFile.MODE_READ_WRITE;
        i16 |= i7;
        i8 = i16;
        if ((1024 & i5) != 0) {
            i9 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(onClickUrl)) {
                i10 = 4;
            } else {
                i10 = 2;
            }
            i9 = i4 | i10;
        } else {
            i9 = i4;
        }
        i11 = 2048 & i5;
        if (i11 != 0) {
            i9 |= 48;
        } else if ((i4 & 48) == 0) {
            if (composerMo14944y.mo14935p(modifier)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i9 |= i12;
        }
        i13 = i9;
        if ((i8 & 306783379) != 306783378) {
            if (i11 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1108361635, i8, i13, "com.kursx.smartbook.faq.view.FaqScreenContent (FaqScreenContent.kt:49)");
            }
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16915g(), composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
            Modifier modifier5 = modifier2;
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a2, companion5.m19971c());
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
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.f7322a;
            DragHandleKt.m111034b(null, 0.0f, 0.0f, null, 0L, composerMo14944y, 0, 31);
            SpacersKt.m111133e(8, composerMo14944y, 6);
            composerMo14944y.mo14936q(1469694363);
            while (r4.hasNext()) {
                StringRes stringRes2 = (StringRes) pair.getFirst();
                str = (String) pair.getSecond();
                String strM109986d5 = StringResKt.m109986d(stringRes2, new Object[0], composerMo14944y, 0);
                composerMo14944y.mo14936q(1469698864);
                if ((i13 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14935p = z2 | composerMo14944y.mo14935p(str);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.faq.view.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FaqScreenContentKt.m102868e(onClickUrl, str);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.faq.view.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FaqScreenContentKt.m102868e(onClickUrl, str);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                m102870g(strM109986d5, (Function0) objMo14909L, null, composerMo14944y, 0, 4);
            }
            composerMo14944y.mo14933n();
            SpacersKt.m111133e(32, composerMo14944y, 6);
            String strM109986d6 = StringResKt.m109986d(StringRes.know_how_improve_app, new Object[0], composerMo14944y, 6);
            long strongGrayTextColor2 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
            FontWeight fontWeightM22887f2 = FontWeight.INSTANCE.m22887f();
            long jM23667f4 = TextUnitKt.m23667f(18);
            companion = Modifier.INSTANCE;
            f3 = 16;
            TextKt.m13179c(strM109986d6, PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null), strongGrayTextColor2, jM23667f4, null, fontWeightM22887f2, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerMo14944y, 199728, 0, 131024);
            SpacersKt.m111133e(8, composerMo14944y, 6);
            Modifier modifierM5393k2 = PaddingKt.m5393k(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null);
            Arrangement arrangement2 = Arrangement.f7231a;
            Arrangement.Horizontal horizontalM5026g2 = arrangement2.m5026g();
            Alignment.Companion companion6 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(horizontalM5026g2, companion6.m16920l(), composerMo14944y, 0);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k2);
            ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
            function0M19969a2 = companion7.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5432b3, companion7.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d5, companion7.m19973e());
            function2M19970b2 = companion7.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e5, companion7.m19972d());
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
            float f6 = 8;
            PaddingValues paddingValuesM5386d2 = PaddingKt.m5386d(C1840Dp.m23553h(f6), C1840Dp.m23553h(f6), C1840Dp.m23553h(f6), C1840Dp.m23553h(f6));
            ButtonsKt.m111000l(StringResKt.m109986d(StringRes.write_to_support, new Object[0], composerMo14944y, 6), onClickSupport, AbstractC0724e.m5683a(rowScopeInstance2, companion, 1.0f, false, 2, null), false, 0L, paddingValuesM5386d2, composerMo14944y, ((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 196608, 24);
            SpacersKt.m111131c(12, composerMo14944y, 6);
            ButtonsKt.m111002n(StringResKt.m109986d(StringRes.suggest_improvement, new Object[0], composerMo14944y, 6), onClickFeedback, AbstractC0724e.m5683a(rowScopeInstance2, companion, 1.0f, false, 2, null), false, paddingValuesM5386d2, composerMo14944y, ((i8 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 24576, 8);
            composerMo14944y.mo14926g();
            composer2 = composerMo14944y;
            SpacersKt.m111133e(16, composer2, 6);
            LinesKt.m111090c(PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null), composer2, 6, 0);
            SpacersKt.m111133e(16, composer2, 6);
            String strM109986d7 = StringResKt.m109986d(StringRes.about, new Object[0], composer2, 6);
            long grayTextColor3 = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor();
            long jM23667f5 = TextUnitKt.m23667f(14);
            Modifier modifierM17131a3 = ClipKt.m17131a(PaddingKt.m5393k(companion, C1840Dp.m23553h(f6), 0.0f, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f6)));
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c8 = ComposedModifierKt.m16932c(modifierM17131a3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m102872b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickAbout;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m102873b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102873b();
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
                    return m102872b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            TextKt.m13179c(strM109986d7, modifierM16932c8, grayTextColor3, jM23667f5, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 3072, 0, 131056);
            SpacersKt.m111133e(12, composer2, 6);
            String strM109986d8 = StringResKt.m109986d(StringRes.privacy_policy, new Object[0], composer2, 6);
            long grayTextColor4 = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor();
            long jM23667f6 = TextUnitKt.m23667f(14);
            Modifier modifierM17131a4 = ClipKt.m17131a(PaddingKt.m5393k(companion, C1840Dp.m23553h(f6), 0.0f, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f6)));
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c9 = ComposedModifierKt.m16932c(modifierM17131a4, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$2
                /* JADX INFO: renamed from: b */
                public final Modifier m102874b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickPolicy;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$2.1
                        /* JADX INFO: renamed from: b */
                        public final void m102875b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102875b();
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
                    return m102874b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            TextKt.m13179c(strM109986d8, modifierM16932c9, grayTextColor4, jM23667f6, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 3072, 0, 131056);
            SpacersKt.m111133e(16, composer2, 6);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b2 = arrangement2.m5021b();
            Modifier modifierM5462h2 = SizeKt.m5462h(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5432b4 = RowKt.m5432b(horizontalOrVerticalM5021b2, companion6.m16920l(), composer2, 6);
            iM14891a3 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, modifierM5462h2);
            function0M19969a3 = companion7.m19969a();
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
            Updater.m15877e(composerM15873a3, measurePolicyM5432b4, companion7.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d6, companion7.m19973e());
            function2M19970b3 = companion7.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e6, companion7.m19972d());
            VectorPainter vectorPainterM19039h6 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_gmail, composer2, 6), composer2, 0);
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c10 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m102876b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickMail;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m102877b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102877b();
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
                    return m102876b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            f4 = 32;
            Modifier modifierM5474t2 = SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c10, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4));
            i14 = VectorPainter.f27333n;
            ImageKt.m4091a(vectorPainterM19039h6, null, modifierM5474t2, null, null, 0.0f, null, composer2, i14 | 48, 120);
            VectorPainter vectorPainterM19039h7 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_reddit, composer2, 6), composer2, 0);
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c11 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$2
                /* JADX INFO: renamed from: b */
                public final Modifier m102878b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickReddit;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$2.1
                        /* JADX INFO: renamed from: b */
                        public final void m102879b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102879b();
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
                    return m102878b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            ImageKt.m4091a(vectorPainterM19039h7, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c11, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
            composer2.mo14936q(662901437);
            if (state.getInstalledFrom() != InstalledFrom.Store.Xiaomi) {
                VectorPainter vectorPainterM19039h8 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_google_play, composer2, 6), composer2, 0);
                composer2.mo14936q(2018539114);
                Modifier modifierM16932c12 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$3
                    /* JADX INFO: renamed from: b */
                    public final Modifier m102880b(Modifier composed, Composer composer3, int i17) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L2 = composer3.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L2);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClickGooglePlay;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$3.1
                            /* JADX INFO: renamed from: b */
                            public final void m102881b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m102881b();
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
                        return m102880b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composer2.mo14933n();
                ImageKt.m4091a(vectorPainterM19039h8, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c12, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
            }
            composer2.mo14933n();
            VectorPainter vectorPainterM19039h9 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_telegram, composer2, 6), composer2, 0);
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c13 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$4
                /* JADX INFO: renamed from: b */
                public final Modifier m102882b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickTelegram;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$4.1
                        /* JADX INFO: renamed from: b */
                        public final void m102883b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102883b();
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
                    return m102882b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            ImageKt.m4091a(vectorPainterM19039h9, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c13, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
            VectorPainter vectorPainterM19039h10 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_x, composer2, 6), composer2, 0);
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c14 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$5
                /* JADX INFO: renamed from: b */
                public final Modifier m102884b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickX;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$5.1
                        /* JADX INFO: renamed from: b */
                        public final void m102885b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102885b();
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
                    return m102884b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            ImageKt.m4091a(vectorPainterM19039h10, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c14, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
            composer2.mo14926g();
            SpacersKt.m111133e(16, composer2, 6);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier5;
        } else {
            if (i11 != 0) {
                modifier2 = Modifier.INSTANCE;
            } else {
                modifier2 = modifier;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1108361635, i8, i13, "com.kursx.smartbook.faq.view.FaqScreenContent (FaqScreenContent.kt:49)");
            }
            MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16915g(), composerMo14944y, 48);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
            Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
            Modifier modifier6 = modifier2;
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a3, companion8.m19971c());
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
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.f7322a;
            DragHandleKt.m111034b(null, 0.0f, 0.0f, null, 0L, composerMo14944y, 0, 31);
            SpacersKt.m111133e(8, composerMo14944y, 6);
            composerMo14944y.mo14936q(1469694363);
            while (r4.hasNext()) {
                StringRes stringRes3 = (StringRes) pair.getFirst();
                str = (String) pair.getSecond();
                String strM109986d9 = StringResKt.m109986d(stringRes3, new Object[0], composerMo14944y, 0);
                composerMo14944y.mo14936q(1469698864);
                if ((i13 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14935p = z2 | composerMo14944y.mo14935p(str);
                objMo14909L = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.faq.view.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FaqScreenContentKt.m102868e(onClickUrl, str);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0() { // from class: com.kursx.smartbook.faq.view.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FaqScreenContentKt.m102868e(onClickUrl, str);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                composerMo14944y.mo14933n();
                m102870g(strM109986d9, (Function0) objMo14909L, null, composerMo14944y, 0, 4);
            }
            composerMo14944y.mo14933n();
            SpacersKt.m111133e(32, composerMo14944y, 6);
            String strM109986d10 = StringResKt.m109986d(StringRes.know_how_improve_app, new Object[0], composerMo14944y, 6);
            long strongGrayTextColor3 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
            FontWeight fontWeightM22887f3 = FontWeight.INSTANCE.m22887f();
            long jM23667f7 = TextUnitKt.m23667f(18);
            companion = Modifier.INSTANCE;
            f3 = 16;
            TextKt.m13179c(strM109986d10, PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null), strongGrayTextColor3, jM23667f7, null, fontWeightM22887f3, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerMo14944y, 199728, 0, 131024);
            SpacersKt.m111133e(8, composerMo14944y, 6);
            Modifier modifierM5393k3 = PaddingKt.m5393k(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h(f3), 0.0f, 2, null);
            Arrangement arrangement3 = Arrangement.f7231a;
            Arrangement.Horizontal horizontalM5026g3 = arrangement3.m5026g();
            Alignment.Companion companion9 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5432b5 = RowKt.m5432b(horizontalM5026g3, companion9.m16920l(), composerMo14944y, 0);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
            Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k3);
            ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
            function0M19969a2 = companion10.m19969a();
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
            Updater.m15877e(composerM15873a2, measurePolicyM5432b5, companion10.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion10.m19973e());
            function2M19970b2 = companion10.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e8, companion10.m19972d());
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
            float f7 = 8;
            PaddingValues paddingValuesM5386d3 = PaddingKt.m5386d(C1840Dp.m23553h(f7), C1840Dp.m23553h(f7), C1840Dp.m23553h(f7), C1840Dp.m23553h(f7));
            ButtonsKt.m111000l(StringResKt.m109986d(StringRes.write_to_support, new Object[0], composerMo14944y, 6), onClickSupport, AbstractC0724e.m5683a(rowScopeInstance3, companion, 1.0f, false, 2, null), false, 0L, paddingValuesM5386d3, composerMo14944y, ((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 196608, 24);
            SpacersKt.m111131c(12, composerMo14944y, 6);
            ButtonsKt.m111002n(StringResKt.m109986d(StringRes.suggest_improvement, new Object[0], composerMo14944y, 6), onClickFeedback, AbstractC0724e.m5683a(rowScopeInstance3, companion, 1.0f, false, 2, null), false, paddingValuesM5386d3, composerMo14944y, ((i8 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 24576, 8);
            composerMo14944y.mo14926g();
            composer2 = composerMo14944y;
            SpacersKt.m111133e(16, composer2, 6);
            LinesKt.m111090c(PaddingKt.m5393k(companion, C1840Dp.m23553h(f3), 0.0f, 2, null), composer2, 6, 0);
            SpacersKt.m111133e(16, composer2, 6);
            String strM109986d11 = StringResKt.m109986d(StringRes.about, new Object[0], composer2, 6);
            long grayTextColor5 = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor();
            long jM23667f8 = TextUnitKt.m23667f(14);
            Modifier modifierM17131a5 = ClipKt.m17131a(PaddingKt.m5393k(companion, C1840Dp.m23553h(f7), 0.0f, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f7)));
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c15 = ComposedModifierKt.m16932c(modifierM17131a5, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m102872b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickAbout;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m102873b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102873b();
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
                    return m102872b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            TextKt.m13179c(strM109986d11, modifierM16932c15, grayTextColor5, jM23667f8, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 3072, 0, 131056);
            SpacersKt.m111133e(12, composer2, 6);
            String strM109986d12 = StringResKt.m109986d(StringRes.privacy_policy, new Object[0], composer2, 6);
            long grayTextColor6 = ((Colors) composer2.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor();
            long jM23667f9 = TextUnitKt.m23667f(14);
            Modifier modifierM17131a6 = ClipKt.m17131a(PaddingKt.m5393k(companion, C1840Dp.m23553h(f7), 0.0f, 2, null), RoundedCornerShapeKt.m6878c(C1840Dp.m23553h(f7)));
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c16 = ComposedModifierKt.m16932c(modifierM17131a6, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$2
                /* JADX INFO: renamed from: b */
                public final Modifier m102874b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickPolicy;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$$inlined$clickable$2.1
                        /* JADX INFO: renamed from: b */
                        public final void m102875b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102875b();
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
                    return m102874b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            TextKt.m13179c(strM109986d12, modifierM16932c16, grayTextColor6, jM23667f9, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 3072, 0, 131056);
            SpacersKt.m111133e(16, composer2, 6);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5021b3 = arrangement3.m5021b();
            Modifier modifierM5462h3 = SizeKt.m5462h(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyM5432b6 = RowKt.m5432b(horizontalOrVerticalM5021b3, companion9.m16920l(), composer2, 6);
            iM14891a3 = ComposablesKt.m14891a(composer2, 0);
            CompositionLocalMap compositionLocalMapMo14923d9 = composer2.mo14923d();
            Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composer2, modifierM5462h3);
            function0M19969a3 = companion10.m19969a();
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
            Updater.m15877e(composerM15873a3, measurePolicyM5432b6, companion10.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d9, companion10.m19973e());
            function2M19970b3 = companion10.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e9, companion10.m19972d());
            VectorPainter vectorPainterM19039h11 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_gmail, composer2, 6), composer2, 0);
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c17 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m102876b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickMail;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m102877b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102877b();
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
                    return m102876b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            f4 = 32;
            Modifier modifierM5474t3 = SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c17, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4));
            i14 = VectorPainter.f27333n;
            ImageKt.m4091a(vectorPainterM19039h11, null, modifierM5474t3, null, null, 0.0f, null, composer2, i14 | 48, 120);
            VectorPainter vectorPainterM19039h12 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_reddit, composer2, 6), composer2, 0);
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c18 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$2
                /* JADX INFO: renamed from: b */
                public final Modifier m102878b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickReddit;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$2.1
                        /* JADX INFO: renamed from: b */
                        public final void m102879b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102879b();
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
                    return m102878b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            ImageKt.m4091a(vectorPainterM19039h12, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c18, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
            composer2.mo14936q(662901437);
            if (state.getInstalledFrom() != InstalledFrom.Store.Xiaomi) {
                VectorPainter vectorPainterM19039h13 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_google_play, composer2, 6), composer2, 0);
                composer2.mo14936q(2018539114);
                Modifier modifierM16932c19 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$3
                    /* JADX INFO: renamed from: b */
                    public final Modifier m102880b(Modifier composed, Composer composer3, int i17) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer3.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer3.mo14936q(-2104082088);
                        Object objMo14909L2 = composer3.mo14909L();
                        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                            objMo14909L2 = InteractionSourceKt.m4968a();
                            composer3.mo14902E(objMo14909L2);
                        }
                        composer3.mo14933n();
                        final Function0 function0 = onClickGooglePlay;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$3.1
                            /* JADX INFO: renamed from: b */
                            public final void m102881b() {
                                function0.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m102881b();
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
                        return m102880b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composer2.mo14933n();
                ImageKt.m4091a(vectorPainterM19039h13, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c19, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
            }
            composer2.mo14933n();
            VectorPainter vectorPainterM19039h14 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_telegram, composer2, 6), composer2, 0);
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c110 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$4
                /* JADX INFO: renamed from: b */
                public final Modifier m102882b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickTelegram;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$4.1
                        /* JADX INFO: renamed from: b */
                        public final void m102883b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102883b();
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
                    return m102882b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            ImageKt.m4091a(vectorPainterM19039h14, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c110, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
            VectorPainter vectorPainterM19039h15 = VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_x, composer2, 6), composer2, 0);
            composer2.mo14936q(2018539114);
            Modifier modifierM16932c111 = ComposedModifierKt.m16932c(companion, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$5
                /* JADX INFO: renamed from: b */
                public final Modifier m102884b(Modifier composed, Composer composer3, int i17) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer3.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i17, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer3.mo14936q(-2104082088);
                    Object objMo14909L2 = composer3.mo14909L();
                    if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
                        objMo14909L2 = InteractionSourceKt.m4968a();
                        composer3.mo14902E(objMo14909L2);
                    }
                    composer3.mo14933n();
                    final Function0 function0 = onClickX;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L2, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$FaqScreenContent$lambda$4$lambda$3$$inlined$clickable$5.1
                        /* JADX INFO: renamed from: b */
                        public final void m102885b() {
                            function0.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102885b();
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
                    return m102884b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composer2.mo14933n();
            ImageKt.m4091a(vectorPainterM19039h15, null, SizeKt.m5474t(PaddingKt.m5393k(modifierM16932c111, C1840Dp.m23553h(f3), 0.0f, 2, null), C1840Dp.m23553h(f4)), null, null, 0.0f, null, composer2, i14 | 48, 120);
            composer2.mo14926g();
            SpacersKt.m111133e(16, composer2, 6);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier6;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.faq.view.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FaqScreenContentKt.m102869f(state, onClickAbout, onClickPolicy, onClickSupport, onClickFeedback, onClickMail, onClickReddit, onClickGooglePlay, onClickTelegram, onClickX, onClickUrl, modifier3, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Unit m102868e(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m102869f(FaqStore.State.Faq faq, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function0 function8, Function1 function9, Modifier modifier, int i3, int i4, int i5, Composer composer, int i6) {
        m102867d(faq, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:55:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    private static final void m102870g(final String str, final Function0 function0, Modifier modifier, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        Modifier modifier3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(327647490);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        int i6 = i4 & 4;
        if (i6 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(327647490, i5, -1, "com.kursx.smartbook.faq.view.Question (FaqScreenContent.kt:173)");
                }
                Arrangement.Horizontal horizontalM5022c = Arrangement.f7231a.m5022c();
                Alignment.Vertical verticalM16917i = Alignment.INSTANCE.m16917i();
                composerMo14944y.mo14936q(2018539114);
                Modifier modifierM16932c = ComposedModifierKt.m16932c(modifier3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$Question$$inlined$clickable$1
                    /* JADX INFO: renamed from: b */
                    public final Modifier m102886b(Modifier composed, Composer composer2, int i7) {
                        Intrinsics.m151744j(composed, "$this$composed");
                        composer2.mo14936q(-760989790);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                        }
                        IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                        composer2.mo14936q(-2104082088);
                        Object objMo14909L = composer2.mo14909L();
                        if (objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = InteractionSourceKt.m4968a();
                            composer2.mo14902E(objMo14909L);
                        }
                        composer2.mo14933n();
                        final Function0 function1 = function0;
                        Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$Question$$inlined$clickable$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m102887b() {
                                function1.invoke();
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m102887b();
                                return Unit.f175455a;
                            }
                        });
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        composer2.mo14933n();
                        return modifierM3945a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        return m102886b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    }
                }, 1, null);
                composerMo14944y.mo14933n();
                Modifier modifierM5395m = PaddingKt.m5395m(PaddingKt.m5393k(modifierM16932c, 0.0f, C1840Dp.m23553h(4), 1, null), C1840Dp.m23553h(16), 0.0f, C1840Dp.m23553h(12), 0.0f, 10, null);
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5022c, verticalM16917i, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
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
                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                long strongGrayTextColor = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
                long jM23667f = TextUnitKt.m23667f(16);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                modifier4 = modifier3;
                TextKt.m13179c("• " + str, AbstractC0724e.m5683a(rowScopeInstance, companion2, 1.0f, false, 2, null), strongGrayTextColor, jM23667f, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerMo14944y, 3072, 0, 131056);
                ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_next, composerMo14944y, 6), composerMo14944y, 0), null, SizeKt.m5474t(companion2, C1840Dp.m23553h(24)), null, null, 0.0f, null, composerMo14944y, VectorPainter.f27333n | 432, 120);
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier4;
                scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.faq.view.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FaqScreenContentKt.m102871h(str, function0, modifier5, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i5 & 147) == 146) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(327647490, i5, -1, "com.kursx.smartbook.faq.view.Question (FaqScreenContent.kt:173)");
            }
            Arrangement.Horizontal horizontalM5022c2 = Arrangement.f7231a.m5022c();
            Alignment.Vertical verticalM16917i2 = Alignment.INSTANCE.m16917i();
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c2 = ComposedModifierKt.m16932c(modifier3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$Question$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m102886b(Modifier composed, Composer composer2, int i7) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer2.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer2.mo14936q(-2104082088);
                    Object objMo14909L = composer2.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer2.mo14902E(objMo14909L);
                    }
                    composer2.mo14933n();
                    final Function0 function1 = function0;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$Question$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m102887b() {
                            function1.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102887b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m102886b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            Modifier modifierM5395m2 = PaddingKt.m5395m(PaddingKt.m5393k(modifierM16932c2, 0.0f, C1840Dp.m23553h(4), 1, null), C1840Dp.m23553h(16), 0.0f, C1840Dp.m23553h(12), 0.0f, 10, null);
            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(horizontalM5022c2, verticalM16917i2, composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m2);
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b2, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion3.m19973e());
            function2M19970b = companion3.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e2, companion3.m19972d());
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
            long strongGrayTextColor2 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
            long jM23667f2 = TextUnitKt.m23667f(16);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            modifier4 = modifier3;
            TextKt.m13179c("• " + str, AbstractC0724e.m5683a(rowScopeInstance2, companion4, 1.0f, false, 2, null), strongGrayTextColor2, jM23667f2, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerMo14944y, 3072, 0, 131056);
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_next, composerMo14944y, 6), composerMo14944y, 0), null, SizeKt.m5474t(companion4, C1840Dp.m23553h(24)), null, null, 0.0f, null, composerMo14944y, VectorPainter.f27333n | 432, 120);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(327647490, i5, -1, "com.kursx.smartbook.faq.view.Question (FaqScreenContent.kt:173)");
            }
            Arrangement.Horizontal horizontalM5022c3 = Arrangement.f7231a.m5022c();
            Alignment.Vertical verticalM16917i3 = Alignment.INSTANCE.m16917i();
            composerMo14944y.mo14936q(2018539114);
            Modifier modifierM16932c3 = ComposedModifierKt.m16932c(modifier3, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$Question$$inlined$clickable$1
                /* JADX INFO: renamed from: b */
                public final Modifier m102886b(Modifier composed, Composer composer2, int i7) {
                    Intrinsics.m151744j(composed, "$this$composed");
                    composer2.mo14936q(-760989790);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-760989790, i7, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                    }
                    IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                    composer2.mo14936q(-2104082088);
                    Object objMo14909L = composer2.mo14909L();
                    if (objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = InteractionSourceKt.m4968a();
                        composer2.mo14902E(objMo14909L);
                    }
                    composer2.mo14933n();
                    final Function0 function1 = function0;
                    Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.faq.view.FaqScreenContentKt$Question$$inlined$clickable$1.1
                        /* JADX INFO: renamed from: b */
                        public final void m102887b() {
                            function1.invoke();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m102887b();
                            return Unit.f175455a;
                        }
                    });
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    composer2.mo14933n();
                    return modifierM3945a;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m102886b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                }
            }, 1, null);
            composerMo14944y.mo14933n();
            Modifier modifierM5395m3 = PaddingKt.m5395m(PaddingKt.m5393k(modifierM16932c3, 0.0f, C1840Dp.m23553h(4), 1, null), C1840Dp.m23553h(16), 0.0f, C1840Dp.m23553h(12), 0.0f, 10, null);
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(horizontalM5022c3, verticalM16917i3, composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m3);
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b3, companion5.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion5.m19973e());
            function2M19970b = companion5.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion5.m19972d());
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
            long strongGrayTextColor3 = ((Colors) composerMo14944y.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor();
            long jM23667f3 = TextUnitKt.m23667f(16);
            Modifier.Companion companion6 = Modifier.INSTANCE;
            modifier4 = modifier3;
            TextKt.m13179c("• " + str, AbstractC0724e.m5683a(rowScopeInstance3, companion6, 1.0f, false, 2, null), strongGrayTextColor3, jM23667f3, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerMo14944y, 3072, 0, 131056);
            ImageKt.m4091a(VectorPainterKt.m19039h(DrawableResKt.m102594b(DrawableRes.ic_next, composerMo14944y, 6), composerMo14944y, 0), null, SizeKt.m5474t(companion6, C1840Dp.m23553h(24)), null, null, 0.0f, null, composerMo14944y, VectorPainter.f27333n | 432, 120);
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier6 = modifier4;
            scopeUpdateScopeMo14898A.mo15409a(new Function2() { // from class: com.kursx.smartbook.faq.view.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FaqScreenContentKt.m102871h(str, function0, modifier6, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Unit m102871h(String str, Function0 function0, Modifier modifier, int i3, int i4, Composer composer, int i5) {
        m102870g(str, function0, modifier, composer, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
        return Unit.f175455a;
    }
}
