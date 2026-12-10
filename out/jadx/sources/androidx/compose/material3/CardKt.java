package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001aa\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0085\u0001\u0010\u0018\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aU\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001ay\u0010\u001c\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a_\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u0011\u001a\u0083\u0001\u0010\u001f\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001f\u0010\u0019¨\u0006 "}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/material3/CardColors;", "colors", "Landroidx/compose/material3/CardElevation;", "elevation", "Landroidx/compose/foundation/BorderStroke;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/CardColors;Landroidx/compose/material3/CardElevation;Landroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "onClick", "", "enabled", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/CardColors;Landroidx/compose/material3/CardElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/CardColors;Landroidx/compose/material3/CardElevation;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/CardColors;Landroidx/compose/material3/CardElevation;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "e", "f", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CardKt {
    /* JADX INFO: renamed from: a */
    public static final void m11013a(Modifier modifier, Shape shape, CardColors cardColors, CardElevation cardElevation, BorderStroke borderStroke, final Function3 function3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        Shape shape2;
        CardColors cardColors2;
        CardElevation cardElevation2;
        BorderStroke borderStroke2;
        Modifier modifier3;
        Shape shapeM11002j;
        CardColors cardColorsM10993a;
        CardElevation cardElevationM10994b;
        BorderStroke borderStroke3;
        int i6;
        CardElevation cardElevation3;
        final CardElevation cardElevation4;
        final BorderStroke borderStroke4;
        Composer composerMo14944y = composer.mo14944y(1179621553);
        int i7 = i4 & 1;
        if (i7 != 0) {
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
            if ((i4 & 2) == 0) {
                shape2 = shape;
                int i8 = composerMo14944y.mo14935p(shape2) ? 32 : 16;
                i5 |= i8;
            } else {
                shape2 = shape;
            }
            i5 |= i8;
        } else {
            shape2 = shape;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                cardColors2 = cardColors;
                int i9 = composerMo14944y.mo14935p(cardColors2) ? 256 : 128;
                i5 |= i9;
            } else {
                cardColors2 = cardColors;
            }
            i5 |= i9;
        } else {
            cardColors2 = cardColors;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                cardElevation2 = cardElevation;
                int i10 = composerMo14944y.mo14935p(cardElevation2) ? C13781a.f101803n : 1024;
                i5 |= i10;
            } else {
                cardElevation2 = cardElevation;
            }
            i5 |= i10;
        } else {
            cardElevation2 = cardElevation;
        }
        int i11 = i4 & 16;
        if (i11 != 0) {
            i5 |= 24576;
            borderStroke2 = borderStroke;
        } else {
            borderStroke2 = borderStroke;
            if ((i3 & 24576) == 0) {
                i5 |= composerMo14944y.mo14935p(borderStroke2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
            }
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 131072 : 65536;
        }
        if ((74899 & i5) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            modifier3 = modifier2;
            shapeM11002j = shape2;
            cardElevation4 = cardElevation2;
            borderStroke4 = borderStroke2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                modifier3 = i7 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i4 & 2) != 0) {
                    shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                    i5 &= -113;
                } else {
                    shapeM11002j = shape2;
                }
                if ((i4 & 4) != 0) {
                    cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                    i5 &= -897;
                } else {
                    cardColorsM10993a = cardColors2;
                }
                if ((i4 & 8) != 0) {
                    cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    i5 &= -7169;
                } else {
                    cardElevationM10994b = cardElevation2;
                }
                borderStroke3 = i11 != 0 ? null : borderStroke;
                CardElevation cardElevation5 = cardElevationM10994b;
                i6 = i5;
                cardElevation3 = cardElevation5;
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                }
                modifier3 = modifier2;
                shapeM11002j = shape2;
                cardColorsM10993a = cardColors2;
                borderStroke3 = borderStroke2;
                i6 = i5;
                cardElevation3 = cardElevation2;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1179621553, i6, -1, "androidx.compose.material3.Card (Card.kt:87)");
            }
            CardElevation cardElevation6 = cardElevation3;
            SurfaceKt.m12940a(modifier3, shapeM11002j, cardColorsM10993a.m10991a(true), cardColorsM10993a.m10992b(true), 0.0f, ((C1840Dp) cardElevation3.m11011f(true, null, composerMo14944y, ((i6 >> 3) & 896) | 54).getValue()).getValue(), borderStroke3, ComposableLambdaKt.m16516e(664103990, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$1
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11019b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(664103990, i12, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:96)");
                    }
                    Function3 function4 = function3;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11019b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i6 & 14) | 12582912 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (3670016 & (i6 << 6)), 16);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            cardColors2 = cardColorsM10993a;
            cardElevation4 = cardElevation6;
            borderStroke4 = borderStroke3;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier4 = modifier3;
            final Shape shape3 = shapeM11002j;
            final CardColors cardColors3 = cardColors2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11020b(Composer composer2, int i12) {
                    CardKt.m11013a(modifier4, shape3, cardColors3, cardElevation4, borderStroke4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11020b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0110  */
    /* JADX WARN: Code duplicated, block: B:104:0x0124  */
    /* JADX WARN: Code duplicated, block: B:106:0x0135  */
    /* JADX WARN: Code duplicated, block: B:120:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x015c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0161  */
    /* JADX WARN: Code duplicated, block: B:126:0x0166  */
    /* JADX WARN: Code duplicated, block: B:129:0x0173  */
    /* JADX WARN: Code duplicated, block: B:130:0x017c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    /* JADX WARN: Code duplicated, block: B:134:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:140:0x01af  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:149:0x01de  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:154:0x0241  */
    /* JADX WARN: Code duplicated, block: B:158:0x0251  */
    /* JADX WARN: Code duplicated, block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0101  */
    /* JADX WARN: Code duplicated, block: B:96:0x0104  */
    /* JADX INFO: renamed from: b */
    public static final void m11014b(final Function0 function0, Modifier modifier, boolean z2, Shape shape, CardColors cardColors, CardElevation cardElevation, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        Shape shapeM11002j;
        CardColors cardColors2;
        CardElevation cardElevation2;
        int i8;
        BorderStroke borderStroke2;
        int i9;
        int i10;
        int i11;
        int i12;
        CardColors cardColorsM10993a;
        final CardElevation cardElevationM10994b;
        BorderStroke borderStroke3;
        BorderStroke borderStroke4;
        MutableInteractionSource mutableInteractionSource2;
        int i13;
        MutableInteractionSource mutableInteractionSource3;
        final Shape shape2;
        final MutableInteractionSource mutableInteractionSource4;
        final boolean z4;
        final BorderStroke borderStroke5;
        final Modifier modifier3;
        final CardColors cardColors3;
        Object objMo14909L;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i14;
        Composer composerMo14944y = composer.mo14944y(-2024281376);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i15 = i4 & 2;
        if (i15 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        shapeM11002j = shape;
                        int i16 = composerMo14944y.mo14935p(shapeM11002j) ? C13781a.f101803n : 1024;
                        i5 |= i16;
                    } else {
                        shapeM11002j = shape;
                    }
                    i5 |= i16;
                } else {
                    shapeM11002j = shape;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        cardColors2 = cardColors;
                        if (composerMo14944y.mo14935p(cardColors2)) {
                            i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i14;
                    } else {
                        cardColors2 = cardColors;
                    }
                    i14 = Segment.SIZE;
                    i5 |= i14;
                } else {
                    cardColors2 = cardColors;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        cardElevation2 = cardElevation;
                        int i17 = composerMo14944y.mo14935p(cardElevation2) ? 131072 : 65536;
                        i5 |= i17;
                    } else {
                        cardElevation2 = cardElevation;
                    }
                    i5 |= i17;
                } else {
                    cardElevation2 = cardElevation;
                }
                i8 = i4 & 64;
                if (i8 != 0) {
                    i5 |= 1572864;
                    borderStroke2 = borderStroke;
                } else {
                    borderStroke2 = borderStroke;
                    if ((1572864 & i3) == 0) {
                        if (composerMo14944y.mo14935p(borderStroke2)) {
                            i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i9 = 524288;
                        }
                        i5 |= i9;
                    }
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                if ((i4 & 256) != 0) {
                    i5 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i5 |= i12;
                }
                if ((38347923 & i5) == 38347922 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i15 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            cardColorsM10993a = cardColors2;
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 = (-458753) & i5;
                        } else {
                            cardElevationM10994b = cardElevation2;
                        }
                        if (i8 != 0) {
                            borderStroke3 = null;
                        } else {
                            borderStroke3 = borderStroke;
                        }
                        if (i10 != 0) {
                            int i18 = i5;
                            mutableInteractionSource2 = null;
                            borderStroke4 = borderStroke3;
                            i13 = i18;
                        } else {
                            borderStroke4 = borderStroke3;
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2024281376, i13, -1, "androidx.compose.material3.Card (Card.kt:147)");
                        }
                        composerMo14944y.mo14936q(1976524431);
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
                        CardColors cardColors4 = cardColorsM10993a;
                        SurfaceKt.m12943d(function0, modifier2, z3, shapeM11002j, cardColorsM10993a.m10991a(z3), cardColorsM10993a.m10992b(z3), 0.0f, ((C1840Dp) cardElevationM10994b.m11011f(z3, mutableInteractionSource3, composerMo14944y, ((i13 >> 6) & 14) | ((i13 >> 9) & 896)).getValue()).getValue(), borderStroke4, mutableInteractionSource3, ComposableLambdaKt.m16516e(776921067, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$3
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11021b(Composer composer2, int i19) {
                                if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(776921067, i19, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:161)");
                                }
                                Function3 function4 = function3;
                                Modifier.Companion companion = Modifier.INSTANCE;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion2.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b = companion2.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                                function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11021b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, (i13 & 8190) | (234881024 & (i13 << 6)), 6, 64);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        shape2 = shapeM11002j;
                        mutableInteractionSource4 = mutableInteractionSource2;
                        z4 = z3;
                        borderStroke5 = borderStroke4;
                        modifier3 = modifier2;
                        cardColors3 = cardColors4;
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
                        borderStroke4 = borderStroke;
                        cardColorsM10993a = cardColors2;
                        cardElevationM10994b = cardElevation2;
                    }
                    i13 = i5;
                    mutableInteractionSource2 = mutableInteractionSource;
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2024281376, i13, -1, "androidx.compose.material3.Card (Card.kt:147)");
                    }
                    composerMo14944y.mo14936q(1976524431);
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
                    CardColors cardColors5 = cardColorsM10993a;
                    SurfaceKt.m12943d(function0, modifier2, z3, shapeM11002j, cardColorsM10993a.m10991a(z3), cardColorsM10993a.m10992b(z3), 0.0f, ((C1840Dp) cardElevationM10994b.m11011f(z3, mutableInteractionSource3, composerMo14944y, ((i13 >> 6) & 14) | ((i13 >> 9) & 896)).getValue()).getValue(), borderStroke4, mutableInteractionSource3, ComposableLambdaKt.m16516e(776921067, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$3
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11021b(Composer composer2, int i19) {
                            if ((i19 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(776921067, i19, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:161)");
                            }
                            Function3 function4 = function3;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion2.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                            Function2 function2M19970b = companion2.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                            function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11021b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i13 & 8190) | (234881024 & (i13 << 6)), 6, 64);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    shape2 = shapeM11002j;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    z4 = z3;
                    borderStroke5 = borderStroke4;
                    modifier3 = modifier2;
                    cardColors3 = cardColors5;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier2;
                    z4 = z3;
                    shape2 = shapeM11002j;
                    cardColors3 = cardColors2;
                    cardElevationM10994b = cardElevation2;
                    borderStroke5 = borderStroke2;
                    mutableInteractionSource4 = mutableInteractionSource;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11022b(Composer composer2, int i19) {
                            CardKt.m11014b(function0, modifier3, z4, shape2, cardColors3, cardElevationM10994b, borderStroke5, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11022b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    shapeM11002j = shape;
                    if (composerMo14944y.mo14935p(shapeM11002j)) {
                    }
                    i5 |= i16;
                } else {
                    shapeM11002j = shape;
                }
                i5 |= i16;
            } else {
                shapeM11002j = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    cardColors2 = cardColors;
                    if (composerMo14944y.mo14935p(cardColors2)) {
                        i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i14;
                } else {
                    cardColors2 = cardColors;
                }
                i14 = Segment.SIZE;
                i5 |= i14;
            } else {
                cardColors2 = cardColors;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    cardElevation2 = cardElevation;
                    if (composerMo14944y.mo14935p(cardElevation2)) {
                    }
                    i5 |= i17;
                } else {
                    cardElevation2 = cardElevation;
                }
                i5 |= i17;
            } else {
                cardElevation2 = cardElevation;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((1572864 & i3) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((i4 & 256) != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i5 |= i12;
            }
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10993a = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 = (-458753) & i5;
                    } else {
                        cardElevationM10994b = cardElevation2;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i10 != 0) {
                        int i19 = i5;
                        mutableInteractionSource2 = null;
                        borderStroke4 = borderStroke3;
                        i13 = i19;
                    } else {
                        borderStroke4 = borderStroke3;
                        i13 = i5;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10993a = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 = (-458753) & i5;
                    } else {
                        cardElevationM10994b = cardElevation2;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i10 != 0) {
                        int i110 = i5;
                        mutableInteractionSource2 = null;
                        borderStroke4 = borderStroke3;
                        i13 = i110;
                    } else {
                        borderStroke4 = borderStroke3;
                        i13 = i5;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2024281376, i13, -1, "androidx.compose.material3.Card (Card.kt:147)");
                }
                composerMo14944y.mo14936q(1976524431);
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
                CardColors cardColors6 = cardColorsM10993a;
                SurfaceKt.m12943d(function0, modifier2, z3, shapeM11002j, cardColorsM10993a.m10991a(z3), cardColorsM10993a.m10992b(z3), 0.0f, ((C1840Dp) cardElevationM10994b.m11011f(z3, mutableInteractionSource3, composerMo14944y, ((i13 >> 6) & 14) | ((i13 >> 9) & 896)).getValue()).getValue(), borderStroke4, mutableInteractionSource3, ComposableLambdaKt.m16516e(776921067, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11021b(Composer composer2, int i111) {
                        if ((i111 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(776921067, i111, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:161)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11021b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i13 & 8190) | (234881024 & (i13 << 6)), 6, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape2 = shapeM11002j;
                mutableInteractionSource4 = mutableInteractionSource2;
                z4 = z3;
                borderStroke5 = borderStroke4;
                modifier3 = modifier2;
                cardColors3 = cardColors6;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10993a = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 = (-458753) & i5;
                    } else {
                        cardElevationM10994b = cardElevation2;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i10 != 0) {
                        int i111 = i5;
                        mutableInteractionSource2 = null;
                        borderStroke4 = borderStroke3;
                        i13 = i111;
                    } else {
                        borderStroke4 = borderStroke3;
                        i13 = i5;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10993a = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 = (-458753) & i5;
                    } else {
                        cardElevationM10994b = cardElevation2;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i10 != 0) {
                        int i112 = i5;
                        mutableInteractionSource2 = null;
                        borderStroke4 = borderStroke3;
                        i13 = i112;
                    } else {
                        borderStroke4 = borderStroke3;
                        i13 = i5;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2024281376, i13, -1, "androidx.compose.material3.Card (Card.kt:147)");
                }
                composerMo14944y.mo14936q(1976524431);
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
                CardColors cardColors7 = cardColorsM10993a;
                SurfaceKt.m12943d(function0, modifier2, z3, shapeM11002j, cardColorsM10993a.m10991a(z3), cardColorsM10993a.m10992b(z3), 0.0f, ((C1840Dp) cardElevationM10994b.m11011f(z3, mutableInteractionSource3, composerMo14944y, ((i13 >> 6) & 14) | ((i13 >> 9) & 896)).getValue()).getValue(), borderStroke4, mutableInteractionSource3, ComposableLambdaKt.m16516e(776921067, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11021b(Composer composer2, int i113) {
                        if ((i113 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(776921067, i113, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:161)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11021b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i13 & 8190) | (234881024 & (i13 << 6)), 6, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape2 = shapeM11002j;
                mutableInteractionSource4 = mutableInteractionSource2;
                z4 = z3;
                borderStroke5 = borderStroke4;
                modifier3 = modifier2;
                cardColors3 = cardColors7;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11022b(Composer composer2, int i113) {
                        CardKt.m11014b(function0, modifier3, z4, shape2, cardColors3, cardElevationM10994b, borderStroke5, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11022b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    shapeM11002j = shape;
                    if (composerMo14944y.mo14935p(shapeM11002j)) {
                    }
                    i5 |= i16;
                } else {
                    shapeM11002j = shape;
                }
                i5 |= i16;
            } else {
                shapeM11002j = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    cardColors2 = cardColors;
                    if (composerMo14944y.mo14935p(cardColors2)) {
                        i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i14;
                } else {
                    cardColors2 = cardColors;
                }
                i14 = Segment.SIZE;
                i5 |= i14;
            } else {
                cardColors2 = cardColors;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    cardElevation2 = cardElevation;
                    if (composerMo14944y.mo14935p(cardElevation2)) {
                    }
                    i5 |= i17;
                } else {
                    cardElevation2 = cardElevation;
                }
                i5 |= i17;
            } else {
                cardElevation2 = cardElevation;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((1572864 & i3) == 0) {
                    if (composerMo14944y.mo14935p(borderStroke2)) {
                        i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            if ((i4 & 256) != 0) {
                i5 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i5 |= i12;
            }
            if ((38347923 & i5) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10993a = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 = (-458753) & i5;
                    } else {
                        cardElevationM10994b = cardElevation2;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i10 != 0) {
                        int i113 = i5;
                        mutableInteractionSource2 = null;
                        borderStroke4 = borderStroke3;
                        i13 = i113;
                    } else {
                        borderStroke4 = borderStroke3;
                        i13 = i5;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10993a = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 = (-458753) & i5;
                    } else {
                        cardElevationM10994b = cardElevation2;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i10 != 0) {
                        int i114 = i5;
                        mutableInteractionSource2 = null;
                        borderStroke4 = borderStroke3;
                        i13 = i114;
                    } else {
                        borderStroke4 = borderStroke3;
                        i13 = i5;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2024281376, i13, -1, "androidx.compose.material3.Card (Card.kt:147)");
                }
                composerMo14944y.mo14936q(1976524431);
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
                CardColors cardColors8 = cardColorsM10993a;
                SurfaceKt.m12943d(function0, modifier2, z3, shapeM11002j, cardColorsM10993a.m10991a(z3), cardColorsM10993a.m10992b(z3), 0.0f, ((C1840Dp) cardElevationM10994b.m11011f(z3, mutableInteractionSource3, composerMo14944y, ((i13 >> 6) & 14) | ((i13 >> 9) & 896)).getValue()).getValue(), borderStroke4, mutableInteractionSource3, ComposableLambdaKt.m16516e(776921067, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11021b(Composer composer2, int i115) {
                        if ((i115 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(776921067, i115, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:161)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11021b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i13 & 8190) | (234881024 & (i13 << 6)), 6, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape2 = shapeM11002j;
                mutableInteractionSource4 = mutableInteractionSource2;
                z4 = z3;
                borderStroke5 = borderStroke4;
                modifier3 = modifier2;
                cardColors3 = cardColors8;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10993a = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 = (-458753) & i5;
                    } else {
                        cardElevationM10994b = cardElevation2;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i10 != 0) {
                        int i115 = i5;
                        mutableInteractionSource2 = null;
                        borderStroke4 = borderStroke3;
                        i13 = i115;
                    } else {
                        borderStroke4 = borderStroke3;
                        i13 = i5;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i15 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10993a = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 = (-458753) & i5;
                    } else {
                        cardElevationM10994b = cardElevation2;
                    }
                    if (i8 != 0) {
                        borderStroke3 = null;
                    } else {
                        borderStroke3 = borderStroke;
                    }
                    if (i10 != 0) {
                        int i116 = i5;
                        mutableInteractionSource2 = null;
                        borderStroke4 = borderStroke3;
                        i13 = i116;
                    } else {
                        borderStroke4 = borderStroke3;
                        i13 = i5;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2024281376, i13, -1, "androidx.compose.material3.Card (Card.kt:147)");
                }
                composerMo14944y.mo14936q(1976524431);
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
                CardColors cardColors9 = cardColorsM10993a;
                SurfaceKt.m12943d(function0, modifier2, z3, shapeM11002j, cardColorsM10993a.m10991a(z3), cardColorsM10993a.m10992b(z3), 0.0f, ((C1840Dp) cardElevationM10994b.m11011f(z3, mutableInteractionSource3, composerMo14944y, ((i13 >> 6) & 14) | ((i13 >> 9) & 896)).getValue()).getValue(), borderStroke4, mutableInteractionSource3, ComposableLambdaKt.m16516e(776921067, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$3
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11021b(Composer composer2, int i117) {
                        if ((i117 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(776921067, i117, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:161)");
                        }
                        Function3 function4 = function3;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion2.m19969a();
                        if (!(composer2.mo14945z() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.mo14943x()) {
                            composer2.mo14915R(function0M19969a);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                        Function2 function2M19970b = companion2.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                        function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11021b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i13 & 8190) | (234881024 & (i13 << 6)), 6, 64);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                shape2 = shapeM11002j;
                mutableInteractionSource4 = mutableInteractionSource2;
                z4 = z3;
                borderStroke5 = borderStroke4;
                modifier3 = modifier2;
                cardColors3 = cardColors9;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11022b(Composer composer2, int i117) {
                        CardKt.m11014b(function0, modifier3, z4, shape2, cardColors3, cardElevationM10994b, borderStroke5, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11022b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                shapeM11002j = shape;
                if (composerMo14944y.mo14935p(shapeM11002j)) {
                }
                i5 |= i16;
            } else {
                shapeM11002j = shape;
            }
            i5 |= i16;
        } else {
            shapeM11002j = shape;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                cardColors2 = cardColors;
                if (composerMo14944y.mo14935p(cardColors2)) {
                    i14 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i14;
            } else {
                cardColors2 = cardColors;
            }
            i14 = Segment.SIZE;
            i5 |= i14;
        } else {
            cardColors2 = cardColors;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                cardElevation2 = cardElevation;
                if (composerMo14944y.mo14935p(cardElevation2)) {
                }
                i5 |= i17;
            } else {
                cardElevation2 = cardElevation;
            }
            i5 |= i17;
        } else {
            cardElevation2 = cardElevation;
        }
        i8 = i4 & 64;
        if (i8 != 0) {
            i5 |= 1572864;
            borderStroke2 = borderStroke;
        } else {
            borderStroke2 = borderStroke;
            if ((1572864 & i3) == 0) {
                if (composerMo14944y.mo14935p(borderStroke2)) {
                    i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
        }
        i10 = i4 & 128;
        if (i10 != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14935p(mutableInteractionSource)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        if ((i4 & 256) != 0) {
            i5 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i5 |= i12;
        }
        if ((38347923 & i5) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    cardColorsM10993a = cardColors2;
                }
                if ((i4 & 32) != 0) {
                    cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    i5 = (-458753) & i5;
                } else {
                    cardElevationM10994b = cardElevation2;
                }
                if (i8 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if (i10 != 0) {
                    int i117 = i5;
                    mutableInteractionSource2 = null;
                    borderStroke4 = borderStroke3;
                    i13 = i117;
                } else {
                    borderStroke4 = borderStroke3;
                    i13 = i5;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    cardColorsM10993a = cardColors2;
                }
                if ((i4 & 32) != 0) {
                    cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    i5 = (-458753) & i5;
                } else {
                    cardElevationM10994b = cardElevation2;
                }
                if (i8 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if (i10 != 0) {
                    int i118 = i5;
                    mutableInteractionSource2 = null;
                    borderStroke4 = borderStroke3;
                    i13 = i118;
                } else {
                    borderStroke4 = borderStroke3;
                    i13 = i5;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2024281376, i13, -1, "androidx.compose.material3.Card (Card.kt:147)");
            }
            composerMo14944y.mo14936q(1976524431);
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
            CardColors cardColors10 = cardColorsM10993a;
            SurfaceKt.m12943d(function0, modifier2, z3, shapeM11002j, cardColorsM10993a.m10991a(z3), cardColorsM10993a.m10992b(z3), 0.0f, ((C1840Dp) cardElevationM10994b.m11011f(z3, mutableInteractionSource3, composerMo14944y, ((i13 >> 6) & 14) | ((i13 >> 9) & 896)).getValue()).getValue(), borderStroke4, mutableInteractionSource3, ComposableLambdaKt.m16516e(776921067, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$3
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11021b(Composer composer2, int i119) {
                    if ((i119 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(776921067, i119, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:161)");
                    }
                    Function3 function4 = function3;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11021b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i13 & 8190) | (234881024 & (i13 << 6)), 6, 64);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shape2 = shapeM11002j;
            mutableInteractionSource4 = mutableInteractionSource2;
            z4 = z3;
            borderStroke5 = borderStroke4;
            modifier3 = modifier2;
            cardColors3 = cardColors10;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    cardColorsM10993a = cardColors2;
                }
                if ((i4 & 32) != 0) {
                    cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    i5 = (-458753) & i5;
                } else {
                    cardElevationM10994b = cardElevation2;
                }
                if (i8 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if (i10 != 0) {
                    int i119 = i5;
                    mutableInteractionSource2 = null;
                    borderStroke4 = borderStroke3;
                    i13 = i119;
                } else {
                    borderStroke4 = borderStroke3;
                    i13 = i5;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i15 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11002j = CardDefaults.f16459a.m11002j(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    cardColorsM10993a = CardDefaults.f16459a.m10993a(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    cardColorsM10993a = cardColors2;
                }
                if ((i4 & 32) != 0) {
                    cardElevationM10994b = CardDefaults.f16459a.m10994b(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    i5 = (-458753) & i5;
                } else {
                    cardElevationM10994b = cardElevation2;
                }
                if (i8 != 0) {
                    borderStroke3 = null;
                } else {
                    borderStroke3 = borderStroke;
                }
                if (i10 != 0) {
                    int i1110 = i5;
                    mutableInteractionSource2 = null;
                    borderStroke4 = borderStroke3;
                    i13 = i1110;
                } else {
                    borderStroke4 = borderStroke3;
                    i13 = i5;
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2024281376, i13, -1, "androidx.compose.material3.Card (Card.kt:147)");
            }
            composerMo14944y.mo14936q(1976524431);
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
            CardColors cardColors11 = cardColorsM10993a;
            SurfaceKt.m12943d(function0, modifier2, z3, shapeM11002j, cardColorsM10993a.m10991a(z3), cardColorsM10993a.m10992b(z3), 0.0f, ((C1840Dp) cardElevationM10994b.m11011f(z3, mutableInteractionSource3, composerMo14944y, ((i13 >> 6) & 14) | ((i13 >> 9) & 896)).getValue()).getValue(), borderStroke4, mutableInteractionSource3, ComposableLambdaKt.m16516e(776921067, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$3
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11021b(Composer composer2, int i1111) {
                    if ((i1111 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(776921067, i1111, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:161)");
                    }
                    Function3 function4 = function3;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, companion);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion2.m19969a();
                    if (!(composer2.mo14945z() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composer2.mo14928i();
                    if (composer2.mo14943x()) {
                        composer2.mo14915R(function0M19969a);
                    } else {
                        composer2.mo14924e();
                    }
                    Composer composerM15873a = Updater.m15873a(composer2);
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion2.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                    Function2 function2M19970b = companion2.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                    function4.invoke(ColumnScopeInstance.f7322a, composer2, 6);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11021b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i13 & 8190) | (234881024 & (i13 << 6)), 6, 64);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shape2 = shapeM11002j;
            mutableInteractionSource4 = mutableInteractionSource2;
            z4 = z3;
            borderStroke5 = borderStroke4;
            modifier3 = modifier2;
            cardColors3 = cardColors11;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$Card$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11022b(Composer composer2, int i1111) {
                    CardKt.m11014b(function0, modifier3, z4, shape2, cardColors3, cardElevationM10994b, borderStroke5, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11022b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    /* JADX WARN: Code duplicated, block: B:97:0x014c  */
    /* JADX INFO: renamed from: c */
    public static final void m11015c(Modifier modifier, Shape shape, CardColors cardColors, CardElevation cardElevation, final Function3 function3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        Shape shape2;
        CardColors cardColors2;
        CardElevation cardElevation2;
        Modifier modifier3;
        Shape shapeM11000h;
        CardColors cardColorsM10995c;
        int i6;
        final CardElevation cardElevationM10996d;
        Composer composerMo14944y = composer.mo14944y(895940201);
        int i7 = i4 & 1;
        if (i7 != 0) {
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
            if ((i4 & 2) == 0) {
                shape2 = shape;
                int i8 = composerMo14944y.mo14935p(shape2) ? 32 : 16;
                i5 |= i8;
            } else {
                shape2 = shape;
            }
            i5 |= i8;
        } else {
            shape2 = shape;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                cardColors2 = cardColors;
                int i9 = composerMo14944y.mo14935p(cardColors2) ? 256 : 128;
                i5 |= i9;
            } else {
                cardColors2 = cardColors;
            }
            i5 |= i9;
        } else {
            cardColors2 = cardColors;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                cardElevation2 = cardElevation;
                int i10 = composerMo14944y.mo14935p(cardElevation2) ? C13781a.f101803n : 1024;
                i5 |= i10;
            } else {
                cardElevation2 = cardElevation;
            }
            i5 |= i10;
        } else {
            cardElevation2 = cardElevation;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i5 & 9363) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            modifier3 = modifier2;
            shapeM11000h = shape2;
            cardColorsM10995c = cardColors2;
            cardElevationM10996d = cardElevation2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                modifier3 = i7 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i4 & 2) != 0) {
                    shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                    i5 &= -113;
                } else {
                    shapeM11000h = shape2;
                }
                if ((i4 & 4) != 0) {
                    cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                    i5 &= -897;
                } else {
                    cardColorsM10995c = cardColors2;
                }
                if ((i4 & 8) != 0) {
                    i6 = i5 & (-7169);
                    cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(895940201, i6, -1, "androidx.compose.material3.ElevatedCard (Card.kt:200)");
                }
                m11013a(modifier3, shapeM11000h, cardColorsM10995c, cardElevationM10996d, null, function3, composerMo14944y, (i6 & 14) | 24576 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | ((i6 << 3) & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                }
                modifier3 = modifier2;
                shapeM11000h = shape2;
                cardColorsM10995c = cardColors2;
            }
            i6 = i5;
            cardElevationM10996d = cardElevation2;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(895940201, i6, -1, "androidx.compose.material3.ElevatedCard (Card.kt:200)");
            }
            m11013a(modifier3, shapeM11000h, cardColorsM10995c, cardElevationM10996d, null, function3, composerMo14944y, (i6 & 14) | 24576 | (i6 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 896) | (i6 & 7168) | ((i6 << 3) & 458752), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier4 = modifier3;
            final Shape shape3 = shapeM11000h;
            final CardColors cardColors3 = cardColorsM10995c;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$ElevatedCard$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11023b(Composer composer2, int i11) {
                    CardKt.m11015c(modifier4, shape3, cardColors3, cardElevationM10996d, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11023b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x0134  */
    /* JADX WARN: Code duplicated, block: B:112:0x0139  */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:118:0x014d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0155  */
    /* JADX WARN: Code duplicated, block: B:122:0x015a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0175  */
    /* JADX WARN: Code duplicated, block: B:126:0x0179  */
    /* JADX WARN: Code duplicated, block: B:129:0x0185  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00da  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:94:0x0105  */
    /* JADX WARN: Code duplicated, block: B:96:0x0112  */
    /* JADX INFO: renamed from: d */
    public static final void m11016d(final Function0 function0, Modifier modifier, boolean z2, Shape shape, CardColors cardColors, CardElevation cardElevation, MutableInteractionSource mutableInteractionSource, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        Shape shapeM11000h;
        CardColors cardColors2;
        CardElevation cardElevationM10996d;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        int i10;
        CardColors cardColorsM10995c;
        MutableInteractionSource mutableInteractionSource3;
        int i11;
        CardElevation cardElevation2;
        final CardElevation cardElevation3;
        final boolean z4;
        final MutableInteractionSource mutableInteractionSource4;
        final Shape shape2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i12;
        Composer composerMo14944y = composer.mo14944y(-1850977784);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        shapeM11000h = shape;
                        int i14 = composerMo14944y.mo14935p(shapeM11000h) ? C13781a.f101803n : 1024;
                        i5 |= i14;
                    } else {
                        shapeM11000h = shape;
                    }
                    i5 |= i14;
                } else {
                    shapeM11000h = shape;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        cardColors2 = cardColors;
                        if (composerMo14944y.mo14935p(cardColors2)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i12;
                    } else {
                        cardColors2 = cardColors;
                    }
                    i12 = Segment.SIZE;
                    i5 |= i12;
                } else {
                    cardColors2 = cardColors;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        cardElevationM10996d = cardElevation;
                        int i15 = composerMo14944y.mo14935p(cardElevationM10996d) ? 131072 : 65536;
                        i5 |= i15;
                    } else {
                        cardElevationM10996d = cardElevation;
                    }
                    i5 |= i15;
                } else {
                    cardElevationM10996d = cardElevation;
                }
                i8 = i4 & 64;
                if (i8 != 0) {
                    i5 |= 1572864;
                    mutableInteractionSource2 = mutableInteractionSource;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i9 = 524288;
                        }
                        i5 |= i9;
                    }
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i5 |= i10;
                }
                if ((4793491 & i5) == 4793490 || !composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                            i5 &= -57345;
                        } else {
                            cardColorsM10995c = cardColors2;
                        }
                        if ((i4 & 32) != 0) {
                            i5 &= -458753;
                            cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        i11 = i5;
                        cardElevation2 = cardElevationM10996d;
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
                        i11 = i5;
                        cardColorsM10995c = cardColors2;
                        cardElevation2 = cardElevationM10996d;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1850977784, i11, -1, "androidx.compose.material3.ElevatedCard (Card.kt:254)");
                    }
                    int i16 = (i11 & 14) | 1572864 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11);
                    int i17 = i11 << 3;
                    m11014b(function0, modifier2, z3, shapeM11000h, cardColorsM10995c, cardElevation2, null, mutableInteractionSource3, function3, composerMo14944y, i16 | (29360128 & i17) | (i17 & 234881024), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    cardColors2 = cardColorsM10995c;
                    cardElevation3 = cardElevation2;
                    z4 = z3;
                    mutableInteractionSource4 = mutableInteractionSource3;
                    shape2 = shapeM11000h;
                } else {
                    composerMo14944y.mo14930k();
                    z4 = z3;
                    shape2 = shapeM11000h;
                    cardElevation3 = cardElevationM10996d;
                    mutableInteractionSource4 = mutableInteractionSource2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier3 = modifier2;
                    final CardColors cardColors3 = cardColors2;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$ElevatedCard$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11024b(Composer composer2, int i18) {
                            CardKt.m11016d(function0, modifier3, z4, shape2, cardColors3, cardElevation3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11024b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    shapeM11000h = shape;
                    if (composerMo14944y.mo14935p(shapeM11000h)) {
                    }
                    i5 |= i14;
                } else {
                    shapeM11000h = shape;
                }
                i5 |= i14;
            } else {
                shapeM11000h = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    cardColors2 = cardColors;
                    if (composerMo14944y.mo14935p(cardColors2)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    cardColors2 = cardColors;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                cardColors2 = cardColors;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    cardElevationM10996d = cardElevation;
                    if (composerMo14944y.mo14935p(cardElevationM10996d)) {
                    }
                    i5 |= i15;
                } else {
                    cardElevationM10996d = cardElevation;
                }
                i5 |= i15;
            } else {
                cardElevationM10996d = cardElevation;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
                mutableInteractionSource2 = mutableInteractionSource;
            } else {
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i5 |= i10;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10995c = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    i11 = i5;
                    cardElevation2 = cardElevationM10996d;
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10995c = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    i11 = i5;
                    cardElevation2 = cardElevationM10996d;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1850977784, i11, -1, "androidx.compose.material3.ElevatedCard (Card.kt:254)");
                }
                int i18 = (i11 & 14) | 1572864 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11);
                int i19 = i11 << 3;
                m11014b(function0, modifier2, z3, shapeM11000h, cardColorsM10995c, cardElevation2, null, mutableInteractionSource3, function3, composerMo14944y, i18 | (29360128 & i19) | (i19 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                cardColors2 = cardColorsM10995c;
                cardElevation3 = cardElevation2;
                z4 = z3;
                mutableInteractionSource4 = mutableInteractionSource3;
                shape2 = shapeM11000h;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10995c = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    i11 = i5;
                    cardElevation2 = cardElevationM10996d;
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10995c = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    i11 = i5;
                    cardElevation2 = cardElevationM10996d;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1850977784, i11, -1, "androidx.compose.material3.ElevatedCard (Card.kt:254)");
                }
                int i110 = (i11 & 14) | 1572864 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11);
                int i111 = i11 << 3;
                m11014b(function0, modifier2, z3, shapeM11000h, cardColorsM10995c, cardElevation2, null, mutableInteractionSource3, function3, composerMo14944y, i110 | (29360128 & i111) | (i111 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                cardColors2 = cardColorsM10995c;
                cardElevation3 = cardElevation2;
                z4 = z3;
                mutableInteractionSource4 = mutableInteractionSource3;
                shape2 = shapeM11000h;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier2;
                final CardColors cardColors4 = cardColors2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$ElevatedCard$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11024b(Composer composer2, int i112) {
                        CardKt.m11016d(function0, modifier4, z4, shape2, cardColors4, cardElevation3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11024b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    shapeM11000h = shape;
                    if (composerMo14944y.mo14935p(shapeM11000h)) {
                    }
                    i5 |= i14;
                } else {
                    shapeM11000h = shape;
                }
                i5 |= i14;
            } else {
                shapeM11000h = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    cardColors2 = cardColors;
                    if (composerMo14944y.mo14935p(cardColors2)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    cardColors2 = cardColors;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                cardColors2 = cardColors;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    cardElevationM10996d = cardElevation;
                    if (composerMo14944y.mo14935p(cardElevationM10996d)) {
                    }
                    i5 |= i15;
                } else {
                    cardElevationM10996d = cardElevation;
                }
                i5 |= i15;
            } else {
                cardElevationM10996d = cardElevation;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                i5 |= 1572864;
                mutableInteractionSource2 = mutableInteractionSource;
            } else {
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
            }
            if ((i4 & 128) != 0) {
                i5 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i5 |= i10;
            }
            if ((4793491 & i5) == 4793490) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10995c = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    i11 = i5;
                    cardElevation2 = cardElevationM10996d;
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10995c = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    i11 = i5;
                    cardElevation2 = cardElevationM10996d;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1850977784, i11, -1, "androidx.compose.material3.ElevatedCard (Card.kt:254)");
                }
                int i112 = (i11 & 14) | 1572864 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11);
                int i113 = i11 << 3;
                m11014b(function0, modifier2, z3, shapeM11000h, cardColorsM10995c, cardElevation2, null, mutableInteractionSource3, function3, composerMo14944y, i112 | (29360128 & i113) | (i113 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                cardColors2 = cardColorsM10995c;
                cardElevation3 = cardElevation2;
                z4 = z3;
                mutableInteractionSource4 = mutableInteractionSource3;
                shape2 = shapeM11000h;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10995c = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    i11 = i5;
                    cardElevation2 = cardElevationM10996d;
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                        i5 &= -57345;
                    } else {
                        cardColorsM10995c = cardColors2;
                    }
                    if ((i4 & 32) != 0) {
                        i5 &= -458753;
                        cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    i11 = i5;
                    cardElevation2 = cardElevationM10996d;
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1850977784, i11, -1, "androidx.compose.material3.ElevatedCard (Card.kt:254)");
                }
                int i114 = (i11 & 14) | 1572864 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11);
                int i115 = i11 << 3;
                m11014b(function0, modifier2, z3, shapeM11000h, cardColorsM10995c, cardElevation2, null, mutableInteractionSource3, function3, composerMo14944y, i114 | (29360128 & i115) | (i115 & 234881024), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                cardColors2 = cardColorsM10995c;
                cardElevation3 = cardElevation2;
                z4 = z3;
                mutableInteractionSource4 = mutableInteractionSource3;
                shape2 = shapeM11000h;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier2;
                final CardColors cardColors5 = cardColors2;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$ElevatedCard$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11024b(Composer composer2, int i116) {
                        CardKt.m11016d(function0, modifier5, z4, shape2, cardColors5, cardElevation3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11024b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                shapeM11000h = shape;
                if (composerMo14944y.mo14935p(shapeM11000h)) {
                }
                i5 |= i14;
            } else {
                shapeM11000h = shape;
            }
            i5 |= i14;
        } else {
            shapeM11000h = shape;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                cardColors2 = cardColors;
                if (composerMo14944y.mo14935p(cardColors2)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i12;
            } else {
                cardColors2 = cardColors;
            }
            i12 = Segment.SIZE;
            i5 |= i12;
        } else {
            cardColors2 = cardColors;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                cardElevationM10996d = cardElevation;
                if (composerMo14944y.mo14935p(cardElevationM10996d)) {
                }
                i5 |= i15;
            } else {
                cardElevationM10996d = cardElevation;
            }
            i5 |= i15;
        } else {
            cardElevationM10996d = cardElevation;
        }
        i8 = i4 & 64;
        if (i8 != 0) {
            i5 |= 1572864;
            mutableInteractionSource2 = mutableInteractionSource;
        } else {
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i9 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i5 |= i10;
        }
        if ((4793491 & i5) == 4793490) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    cardColorsM10995c = cardColors2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                i11 = i5;
                cardElevation2 = cardElevationM10996d;
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    cardColorsM10995c = cardColors2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                i11 = i5;
                cardElevation2 = cardElevationM10996d;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1850977784, i11, -1, "androidx.compose.material3.ElevatedCard (Card.kt:254)");
            }
            int i116 = (i11 & 14) | 1572864 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11);
            int i117 = i11 << 3;
            m11014b(function0, modifier2, z3, shapeM11000h, cardColorsM10995c, cardElevation2, null, mutableInteractionSource3, function3, composerMo14944y, i116 | (29360128 & i117) | (i117 & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            cardColors2 = cardColorsM10995c;
            cardElevation3 = cardElevation2;
            z4 = z3;
            mutableInteractionSource4 = mutableInteractionSource3;
            shape2 = shapeM11000h;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    cardColorsM10995c = cardColors2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                i11 = i5;
                cardElevation2 = cardElevationM10996d;
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11000h = CardDefaults.f16459a.m11000h(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    cardColorsM10995c = CardDefaults.f16459a.m10995c(composerMo14944y, 6);
                    i5 &= -57345;
                } else {
                    cardColorsM10995c = cardColors2;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                    cardElevationM10996d = CardDefaults.f16459a.m10996d(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                i11 = i5;
                cardElevation2 = cardElevationM10996d;
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1850977784, i11, -1, "androidx.compose.material3.ElevatedCard (Card.kt:254)");
            }
            int i118 = (i11 & 14) | 1572864 | (i11 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11);
            int i119 = i11 << 3;
            m11014b(function0, modifier2, z3, shapeM11000h, cardColorsM10995c, cardElevation2, null, mutableInteractionSource3, function3, composerMo14944y, i118 | (29360128 & i119) | (i119 & 234881024), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            cardColors2 = cardColorsM10995c;
            cardElevation3 = cardElevation2;
            z4 = z3;
            mutableInteractionSource4 = mutableInteractionSource3;
            shape2 = shapeM11000h;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier6 = modifier2;
            final CardColors cardColors6 = cardColors2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$ElevatedCard$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11024b(Composer composer2, int i1110) {
                    CardKt.m11016d(function0, modifier6, z4, shape2, cardColors6, cardElevation3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11024b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m11017e(Modifier modifier, Shape shape, CardColors cardColors, CardElevation cardElevation, BorderStroke borderStroke, final Function3 function3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        Shape shape2;
        CardColors cardColors2;
        CardElevation cardElevationM11005m;
        BorderStroke borderStroke2;
        Modifier modifier3;
        Shape shapeM11001i;
        CardColors cardColorsM11004l;
        BorderStroke borderStrokeM11003k;
        final CardElevation cardElevation2;
        Composer composerMo14944y = composer.mo14944y(740336179);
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
            if ((i4 & 2) == 0) {
                shape2 = shape;
                int i7 = composerMo14944y.mo14935p(shape2) ? 32 : 16;
                i5 |= i7;
            } else {
                shape2 = shape;
            }
            i5 |= i7;
        } else {
            shape2 = shape;
        }
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                cardColors2 = cardColors;
                int i8 = composerMo14944y.mo14935p(cardColors2) ? 256 : 128;
                i5 |= i8;
            } else {
                cardColors2 = cardColors;
            }
            i5 |= i8;
        } else {
            cardColors2 = cardColors;
        }
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                cardElevationM11005m = cardElevation;
                int i9 = composerMo14944y.mo14935p(cardElevationM11005m) ? C13781a.f101803n : 1024;
                i5 |= i9;
            } else {
                cardElevationM11005m = cardElevation;
            }
            i5 |= i9;
        } else {
            cardElevationM11005m = cardElevation;
        }
        if ((i3 & 24576) == 0) {
            borderStroke2 = borderStroke;
            i5 |= ((i4 & 16) == 0 && composerMo14944y.mo14935p(borderStroke2)) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            borderStroke2 = borderStroke;
        }
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 131072 : 65536;
        }
        if ((74899 & i5) == 74898 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            modifier3 = modifier2;
            shapeM11001i = shape2;
            cardColorsM11004l = cardColors2;
            cardElevation2 = cardElevationM11005m;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                modifier3 = i6 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i4 & 2) != 0) {
                    shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    i5 &= -113;
                } else {
                    shapeM11001i = shape2;
                }
                if ((i4 & 4) != 0) {
                    cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    i5 &= -897;
                } else {
                    cardColorsM11004l = cardColors2;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                }
                if ((i4 & 16) != 0) {
                    borderStrokeM11003k = CardDefaults.f16459a.m11003k(false, composerMo14944y, 48, 1);
                    i5 &= -57345;
                } else {
                    borderStrokeM11003k = borderStroke;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 2) != 0) {
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                }
                modifier3 = modifier2;
                shapeM11001i = shape2;
                cardColorsM11004l = cardColors2;
                borderStrokeM11003k = borderStroke2;
            }
            CardElevation cardElevation3 = cardElevationM11005m;
            int i10 = i5;
            cardElevation2 = cardElevation3;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(740336179, i10, -1, "androidx.compose.material3.OutlinedCard (Card.kt:303)");
            }
            m11013a(modifier3, shapeM11001i, cardColorsM11004l, cardElevation2, borderStrokeM11003k, function3, composerMo14944y, i10 & 524286, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            borderStroke2 = borderStrokeM11003k;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier4 = modifier3;
            final Shape shape3 = shapeM11001i;
            final CardColors cardColors3 = cardColorsM11004l;
            final BorderStroke borderStroke3 = borderStroke2;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11025b(Composer composer2, int i11) {
                    CardKt.m11017e(modifier4, shape3, cardColors3, cardElevation2, borderStroke3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11025b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0111  */
    /* JADX WARN: Code duplicated, block: B:106:0x0124  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:124:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x015c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0161  */
    /* JADX WARN: Code duplicated, block: B:130:0x0168  */
    /* JADX WARN: Code duplicated, block: B:133:0x0175  */
    /* JADX WARN: Code duplicated, block: B:136:0x0182  */
    /* JADX WARN: Code duplicated, block: B:137:0x019e  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00da  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:95:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:97:0x0100  */
    /* JADX WARN: Code duplicated, block: B:98:0x0103  */
    /* JADX INFO: renamed from: f */
    public static final void m11018f(final Function0 function0, Modifier modifier, boolean z2, Shape shape, CardColors cardColors, CardElevation cardElevation, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        boolean z3;
        int i7;
        Shape shapeM11001i;
        CardColors cardColorsM11004l;
        CardElevation cardElevation2;
        BorderStroke borderStroke2;
        int i8;
        MutableInteractionSource mutableInteractionSource2;
        int i9;
        int i10;
        CardElevation cardElevationM11005m;
        BorderStroke borderStrokeM11003k;
        MutableInteractionSource mutableInteractionSource3;
        final Modifier modifier3;
        final boolean z4;
        final CardColors cardColors2;
        final BorderStroke borderStroke3;
        final CardElevation cardElevation3;
        final Shape shape2;
        final MutableInteractionSource mutableInteractionSource4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        int i11;
        int i12;
        Composer composerMo14944y = composer.mo14944y(-727137250);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i13 = i4 & 2;
        if (i13 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    z3 = z2;
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i3 & 3072) == 0) {
                    if ((i4 & 8) == 0) {
                        shapeM11001i = shape;
                        int i14 = composerMo14944y.mo14935p(shapeM11001i) ? C13781a.f101803n : 1024;
                        i5 |= i14;
                    } else {
                        shapeM11001i = shape;
                    }
                    i5 |= i14;
                } else {
                    shapeM11001i = shape;
                }
                if ((i3 & 24576) == 0) {
                    if ((i4 & 16) == 0) {
                        cardColorsM11004l = cardColors;
                        if (composerMo14944y.mo14935p(cardColorsM11004l)) {
                            i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i5 |= i12;
                    } else {
                        cardColorsM11004l = cardColors;
                    }
                    i12 = Segment.SIZE;
                    i5 |= i12;
                } else {
                    cardColorsM11004l = cardColors;
                }
                if ((196608 & i3) == 0) {
                    if ((i4 & 32) == 0) {
                        cardElevation2 = cardElevation;
                        int i15 = composerMo14944y.mo14935p(cardElevation2) ? 131072 : 65536;
                        i5 |= i15;
                    } else {
                        cardElevation2 = cardElevation;
                    }
                    i5 |= i15;
                } else {
                    cardElevation2 = cardElevation;
                }
                if ((1572864 & i3) == 0) {
                    borderStroke2 = borderStroke;
                    if ((i4 & 64) == 0 || !composerMo14944y.mo14935p(borderStroke2)) {
                        i11 = 524288;
                    } else {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    }
                    i5 |= i11;
                } else {
                    borderStroke2 = borderStroke;
                }
                i8 = i4 & 128;
                if (i8 != 0) {
                    if ((12582912 & i3) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 256) != 0) {
                        if ((i3 & 100663296) == 0) {
                            if (composerMo14944y.mo14911N(function3)) {
                                i10 = 67108864;
                            } else {
                                i10 = 33554432;
                            }
                            i5 |= i10;
                        }
                        if ((i5 & 38347923) == 38347922 || !composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i13 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i6 != 0) {
                                    z3 = true;
                                }
                                if ((i4 & 8) != 0) {
                                    i5 &= -7169;
                                    shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                                }
                                if ((i4 & 16) != 0) {
                                    i5 &= -57345;
                                    cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                                }
                                if ((i4 & 32) != 0) {
                                    cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                    i5 &= -458753;
                                } else {
                                    cardElevationM11005m = cardElevation2;
                                }
                                if ((i4 & 64) != 0) {
                                    borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                    i5 = (-3670017) & i5;
                                } else {
                                    borderStrokeM11003k = borderStroke;
                                }
                                if (i8 != 0) {
                                    mutableInteractionSource3 = null;
                                } else {
                                    mutableInteractionSource3 = mutableInteractionSource;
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
                                cardElevationM11005m = cardElevation2;
                                mutableInteractionSource3 = mutableInteractionSource2;
                                borderStrokeM11003k = borderStroke2;
                            }
                            composerMo14944y.mo14903F();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                            }
                            m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            modifier3 = modifier2;
                            z4 = z3;
                            cardColors2 = cardColorsM11004l;
                            borderStroke3 = borderStrokeM11003k;
                            cardElevation3 = cardElevationM11005m;
                            shape2 = shapeM11001i;
                            mutableInteractionSource4 = mutableInteractionSource3;
                        } else {
                            composerMo14944y.mo14930k();
                            modifier3 = modifier2;
                            z4 = z3;
                            shape2 = shapeM11001i;
                            cardColors2 = cardColorsM11004l;
                            cardElevation3 = cardElevation2;
                            mutableInteractionSource4 = mutableInteractionSource2;
                            borderStroke3 = borderStroke2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m11026b(Composer composer2, int i16) {
                                    CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m11026b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 100663296;
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                        }
                        m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z4 = z3;
                        cardColors2 = cardColorsM11004l;
                        borderStroke3 = borderStrokeM11003k;
                        cardElevation3 = cardElevationM11005m;
                        shape2 = shapeM11001i;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                        }
                        m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z4 = z3;
                        cardColors2 = cardColorsM11004l;
                        borderStroke3 = borderStrokeM11003k;
                        cardElevation3 = cardElevationM11005m;
                        shape2 = shapeM11001i;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11026b(Composer composer2, int i16) {
                                CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11026b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 12582912;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = 67108864;
                        } else {
                            i10 = 33554432;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                        }
                        m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z4 = z3;
                        cardColors2 = cardColorsM11004l;
                        borderStroke3 = borderStrokeM11003k;
                        cardElevation3 = cardElevationM11005m;
                        shape2 = shapeM11001i;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                        }
                        m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z4 = z3;
                        cardColors2 = cardColorsM11004l;
                        borderStroke3 = borderStrokeM11003k;
                        cardElevation3 = cardElevationM11005m;
                        shape2 = shapeM11001i;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11026b(Composer composer2, int i16) {
                                CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11026b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11026b(Composer composer2, int i16) {
                            CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11026b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            z3 = z2;
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    shapeM11001i = shape;
                    if (composerMo14944y.mo14935p(shapeM11001i)) {
                    }
                    i5 |= i14;
                } else {
                    shapeM11001i = shape;
                }
                i5 |= i14;
            } else {
                shapeM11001i = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    cardColorsM11004l = cardColors;
                    if (composerMo14944y.mo14935p(cardColorsM11004l)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    cardColorsM11004l = cardColors;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                cardColorsM11004l = cardColors;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    cardElevation2 = cardElevation;
                    if (composerMo14944y.mo14935p(cardElevation2)) {
                    }
                    i5 |= i15;
                } else {
                    cardElevation2 = cardElevation;
                }
                i5 |= i15;
            } else {
                cardElevation2 = cardElevation;
            }
            if ((1572864 & i3) == 0) {
                borderStroke2 = borderStroke;
                if ((i4 & 64) == 0) {
                    i11 = 524288;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            } else {
                borderStroke2 = borderStroke;
            }
            i8 = i4 & 128;
            if (i8 != 0) {
                if ((12582912 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i5 |= i9;
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = 67108864;
                        } else {
                            i10 = 33554432;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                        }
                        m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z4 = z3;
                        cardColors2 = cardColorsM11004l;
                        borderStroke3 = borderStrokeM11003k;
                        cardElevation3 = cardElevationM11005m;
                        shape2 = shapeM11001i;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                        }
                        m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z4 = z3;
                        cardColors2 = cardColorsM11004l;
                        borderStroke3 = borderStrokeM11003k;
                        cardElevation3 = cardElevationM11005m;
                        shape2 = shapeM11001i;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11026b(Composer composer2, int i16) {
                                CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11026b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11026b(Composer composer2, int i16) {
                            CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11026b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i5 |= i10;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11026b(Composer composer2, int i16) {
                            CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11026b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                }
                m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                cardColors2 = cardColorsM11004l;
                borderStroke3 = borderStrokeM11003k;
                cardElevation3 = cardElevationM11005m;
                shape2 = shapeM11001i;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                }
                m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                cardColors2 = cardColorsM11004l;
                borderStroke3 = borderStrokeM11003k;
                cardElevation3 = cardElevationM11005m;
                shape2 = shapeM11001i;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11026b(Composer composer2, int i16) {
                        CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11026b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                z3 = z2;
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i3 & 3072) == 0) {
                if ((i4 & 8) == 0) {
                    shapeM11001i = shape;
                    if (composerMo14944y.mo14935p(shapeM11001i)) {
                    }
                    i5 |= i14;
                } else {
                    shapeM11001i = shape;
                }
                i5 |= i14;
            } else {
                shapeM11001i = shape;
            }
            if ((i3 & 24576) == 0) {
                if ((i4 & 16) == 0) {
                    cardColorsM11004l = cardColors;
                    if (composerMo14944y.mo14935p(cardColorsM11004l)) {
                        i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i5 |= i12;
                } else {
                    cardColorsM11004l = cardColors;
                }
                i12 = Segment.SIZE;
                i5 |= i12;
            } else {
                cardColorsM11004l = cardColors;
            }
            if ((196608 & i3) == 0) {
                if ((i4 & 32) == 0) {
                    cardElevation2 = cardElevation;
                    if (composerMo14944y.mo14935p(cardElevation2)) {
                    }
                    i5 |= i15;
                } else {
                    cardElevation2 = cardElevation;
                }
                i5 |= i15;
            } else {
                cardElevation2 = cardElevation;
            }
            if ((1572864 & i3) == 0) {
                borderStroke2 = borderStroke;
                if ((i4 & 64) == 0) {
                    i11 = 524288;
                } else {
                    i11 = 524288;
                }
                i5 |= i11;
            } else {
                borderStroke2 = borderStroke;
            }
            i8 = i4 & 128;
            if (i8 != 0) {
                if ((12582912 & i3) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i5 |= i9;
                }
                if ((i4 & 256) != 0) {
                    if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function3)) {
                            i10 = 67108864;
                        } else {
                            i10 = 33554432;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 38347923) == 38347922) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                        }
                        m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z4 = z3;
                        cardColors2 = cardColorsM11004l;
                        borderStroke3 = borderStrokeM11003k;
                        cardElevation3 = cardElevationM11005m;
                        shape2 = shapeM11001i;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        } else {
                            if (i13 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                z3 = true;
                            }
                            if ((i4 & 8) != 0) {
                                i5 &= -7169;
                                shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                            }
                            if ((i4 & 16) != 0) {
                                i5 &= -57345;
                                cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                            }
                            if ((i4 & 32) != 0) {
                                cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                                i5 &= -458753;
                            } else {
                                cardElevationM11005m = cardElevation2;
                            }
                            if ((i4 & 64) != 0) {
                                borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                                i5 = (-3670017) & i5;
                            } else {
                                borderStrokeM11003k = borderStroke;
                            }
                            if (i8 != 0) {
                                mutableInteractionSource3 = null;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                        }
                        composerMo14944y.mo14903F();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                        }
                        m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier3 = modifier2;
                        z4 = z3;
                        cardColors2 = cardColorsM11004l;
                        borderStroke3 = borderStrokeM11003k;
                        cardElevation3 = cardElevationM11005m;
                        shape2 = shapeM11001i;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m11026b(Composer composer2, int i16) {
                                CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m11026b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 100663296;
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11026b(Composer composer2, int i16) {
                            CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11026b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 12582912;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i5 |= i10;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11026b(Composer composer2, int i16) {
                            CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11026b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                }
                m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                cardColors2 = cardColorsM11004l;
                borderStroke3 = borderStrokeM11003k;
                cardElevation3 = cardElevationM11005m;
                shape2 = shapeM11001i;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                }
                m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                cardColors2 = cardColorsM11004l;
                borderStroke3 = borderStrokeM11003k;
                cardElevation3 = cardElevationM11005m;
                shape2 = shapeM11001i;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11026b(Composer composer2, int i16) {
                        CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11026b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        z3 = z2;
        if ((i3 & 3072) == 0) {
            if ((i4 & 8) == 0) {
                shapeM11001i = shape;
                if (composerMo14944y.mo14935p(shapeM11001i)) {
                }
                i5 |= i14;
            } else {
                shapeM11001i = shape;
            }
            i5 |= i14;
        } else {
            shapeM11001i = shape;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                cardColorsM11004l = cardColors;
                if (composerMo14944y.mo14935p(cardColorsM11004l)) {
                    i12 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i12;
            } else {
                cardColorsM11004l = cardColors;
            }
            i12 = Segment.SIZE;
            i5 |= i12;
        } else {
            cardColorsM11004l = cardColors;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                cardElevation2 = cardElevation;
                if (composerMo14944y.mo14935p(cardElevation2)) {
                }
                i5 |= i15;
            } else {
                cardElevation2 = cardElevation;
            }
            i5 |= i15;
        } else {
            cardElevation2 = cardElevation;
        }
        if ((1572864 & i3) == 0) {
            borderStroke2 = borderStroke;
            if ((i4 & 64) == 0) {
                i11 = 524288;
            } else {
                i11 = 524288;
            }
            i5 |= i11;
        } else {
            borderStroke2 = borderStroke;
        }
        i8 = i4 & 128;
        if (i8 != 0) {
            if ((12582912 & i3) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerMo14944y.mo14935p(mutableInteractionSource2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i5 |= i9;
            }
            if ((i4 & 256) != 0) {
                if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i5 |= i10;
                }
                if ((i5 & 38347923) == 38347922) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    } else {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            z3 = true;
                        }
                        if ((i4 & 8) != 0) {
                            i5 &= -7169;
                            shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                        }
                        if ((i4 & 16) != 0) {
                            i5 &= -57345;
                            cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                        }
                        if ((i4 & 32) != 0) {
                            cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                            i5 &= -458753;
                        } else {
                            cardElevationM11005m = cardElevation2;
                        }
                        if ((i4 & 64) != 0) {
                            borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                            i5 = (-3670017) & i5;
                        } else {
                            borderStrokeM11003k = borderStroke;
                        }
                        if (i8 != 0) {
                            mutableInteractionSource3 = null;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                    }
                    m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier3 = modifier2;
                    z4 = z3;
                    cardColors2 = cardColorsM11004l;
                    borderStroke3 = borderStrokeM11003k;
                    cardElevation3 = cardElevationM11005m;
                    shape2 = shapeM11001i;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m11026b(Composer composer2, int i16) {
                            CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m11026b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 100663296;
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                }
                m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                cardColors2 = cardColorsM11004l;
                borderStroke3 = borderStrokeM11003k;
                cardElevation3 = cardElevationM11005m;
                shape2 = shapeM11001i;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                }
                m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                cardColors2 = cardColorsM11004l;
                borderStroke3 = borderStrokeM11003k;
                cardElevation3 = cardElevationM11005m;
                shape2 = shapeM11001i;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11026b(Composer composer2, int i16) {
                        CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11026b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 12582912;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((i4 & 256) != 0) {
            if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i5 |= i10;
            }
            if ((i5 & 38347923) == 38347922) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                }
                m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                cardColors2 = cardColorsM11004l;
                borderStroke3 = borderStrokeM11003k;
                cardElevation3 = cardElevationM11005m;
                shape2 = shapeM11001i;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        z3 = true;
                    }
                    if ((i4 & 8) != 0) {
                        i5 &= -7169;
                        shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                    }
                    if ((i4 & 16) != 0) {
                        i5 &= -57345;
                        cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                    }
                    if ((i4 & 32) != 0) {
                        cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                        i5 &= -458753;
                    } else {
                        cardElevationM11005m = cardElevation2;
                    }
                    if ((i4 & 64) != 0) {
                        borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                        i5 = (-3670017) & i5;
                    } else {
                        borderStrokeM11003k = borderStroke;
                    }
                    if (i8 != 0) {
                        mutableInteractionSource3 = null;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
                }
                m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier3 = modifier2;
                z4 = z3;
                cardColors2 = cardColorsM11004l;
                borderStroke3 = borderStrokeM11003k;
                cardElevation3 = cardElevationM11005m;
                shape2 = shapeM11001i;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m11026b(Composer composer2, int i16) {
                        CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m11026b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 100663296;
        if ((i5 & 38347923) == 38347922) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                }
                if ((i4 & 32) != 0) {
                    cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    i5 &= -458753;
                } else {
                    cardElevationM11005m = cardElevation2;
                }
                if ((i4 & 64) != 0) {
                    borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                    i5 = (-3670017) & i5;
                } else {
                    borderStrokeM11003k = borderStroke;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                }
                if ((i4 & 32) != 0) {
                    cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    i5 &= -458753;
                } else {
                    cardElevationM11005m = cardElevation2;
                }
                if ((i4 & 64) != 0) {
                    borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                    i5 = (-3670017) & i5;
                } else {
                    borderStrokeM11003k = borderStroke;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
            }
            m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            z4 = z3;
            cardColors2 = cardColorsM11004l;
            borderStroke3 = borderStrokeM11003k;
            cardElevation3 = cardElevationM11005m;
            shape2 = shapeM11001i;
            mutableInteractionSource4 = mutableInteractionSource3;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                }
                if ((i4 & 32) != 0) {
                    cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    i5 &= -458753;
                } else {
                    cardElevationM11005m = cardElevation2;
                }
                if ((i4 & 64) != 0) {
                    borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                    i5 = (-3670017) & i5;
                } else {
                    borderStrokeM11003k = borderStroke;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    z3 = true;
                }
                if ((i4 & 8) != 0) {
                    i5 &= -7169;
                    shapeM11001i = CardDefaults.f16459a.m11001i(composerMo14944y, 6);
                }
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                    cardColorsM11004l = CardDefaults.f16459a.m11004l(composerMo14944y, 6);
                }
                if ((i4 & 32) != 0) {
                    cardElevationM11005m = CardDefaults.f16459a.m11005m(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerMo14944y, 1572864, 63);
                    i5 &= -458753;
                } else {
                    cardElevationM11005m = cardElevation2;
                }
                if ((i4 & 64) != 0) {
                    borderStrokeM11003k = CardDefaults.f16459a.m11003k(z3, composerMo14944y, ((i5 >> 6) & 14) | 48, 0);
                    i5 = (-3670017) & i5;
                } else {
                    borderStrokeM11003k = borderStroke;
                }
                if (i8 != 0) {
                    mutableInteractionSource3 = null;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-727137250, i5, -1, "androidx.compose.material3.OutlinedCard (Card.kt:359)");
            }
            m11014b(function0, modifier2, z3, shapeM11001i, cardColorsM11004l, cardElevationM11005m, borderStrokeM11003k, mutableInteractionSource3, function3, composerMo14944y, i5 & 268435454, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier2;
            z4 = z3;
            cardColors2 = cardColorsM11004l;
            borderStroke3 = borderStrokeM11003k;
            cardElevation3 = cardElevationM11005m;
            shape2 = shapeM11001i;
            mutableInteractionSource4 = mutableInteractionSource3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.CardKt$OutlinedCard$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m11026b(Composer composer2, int i16) {
                    CardKt.m11018f(function0, modifier3, z4, shape2, cardColors2, cardElevation3, borderStroke3, mutableInteractionSource4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m11026b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
