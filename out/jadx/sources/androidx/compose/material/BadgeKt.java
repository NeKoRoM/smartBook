package androidx.compose.material;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AlignmentLineKt;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutIdKt;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001aU\u0010\t\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001aR\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2 \b\u0002\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u0017\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014\"\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u001a\u0010\u001e\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014\"\u001a\u0010 \u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014\"\u001a\u0010!\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m150671d2 = {"Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "badge", "Landroidx/compose/ui/Modifier;", "modifier", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/Color;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "contentColor", "Landroidx/compose/foundation/layout/RowScope;", "a", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", "F", "e", "()F", "BadgeRadius", "getBadgeWithContentRadius", "BadgeWithContentRadius", "Landroidx/compose/ui/unit/TextUnit;", "c", "J", "BadgeContentFontSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getBadgeWithContentHorizontalPadding", "BadgeWithContentHorizontalPadding", "f", "BadgeWithContentHorizontalOffset", "BadgeHorizontalOffset", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BadgeKt {

    /* JADX INFO: renamed from: a */
    private static final float f12377a;

    /* JADX INFO: renamed from: d */
    private static final float f12380d;

    /* JADX INFO: renamed from: f */
    private static final float f12382f;

    /* JADX INFO: renamed from: b */
    private static final float f12378b = C1840Dp.m23553h(8);

    /* JADX INFO: renamed from: c */
    private static final long f12379c = TextUnitKt.m23667f(10);

    /* JADX INFO: renamed from: e */
    private static final float f12381e = C1840Dp.m23553h(-C1840Dp.m23553h(6));

    static {
        float f3 = 4;
        f12377a = C1840Dp.m23553h(f3);
        f12380d = C1840Dp.m23553h(f3);
        f12382f = C1840Dp.m23553h(-C1840Dp.m23553h(f3));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00de  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x013a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0146  */
    /* JADX WARN: Code duplicated, block: B:86:0x014a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0169  */
    /* JADX WARN: Code duplicated, block: B:91:0x0177  */
    /* JADX WARN: Code duplicated, block: B:94:0x0190  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cc  */
    /* JADX INFO: renamed from: a */
    public static final void m9224a(Modifier modifier, long j3, long j4, Function3 function3, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        long jM9410d;
        long jM9434b;
        final Function3 function4;
        Modifier modifier3;
        float f3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final RowScopeInstance rowScopeInstance;
        final long j5;
        final Function3 function5;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1133484502);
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
            jM9410d = j3;
            i5 |= ((i4 & 2) == 0 && composerMo14944y.mo14941v(jM9410d)) ? 32 : 16;
        } else {
            jM9410d = j3;
        }
        if ((i3 & 384) == 0) {
            jM9434b = j4;
            i5 |= ((i4 & 4) == 0 && composerMo14944y.mo14941v(jM9434b)) ? 256 : 128;
        } else {
            jM9434b = j4;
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
                        jM9410d = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9410d();
                        i5 &= -113;
                    }
                    if ((i4 & 4) != 0) {
                        jM9434b = ColorsKt.m9434b(jM9410d, composerMo14944y, (i5 >> 3) & 14);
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
                    ComposerKt.m15078S(1133484502, i5, -1, "androidx.compose.material.Badge (Badge.kt:135)");
                }
                if (function4 != null) {
                    f3 = f12378b;
                } else {
                    f3 = f12377a;
                }
                RoundedCornerShape roundedCornerShapeM6878c = RoundedCornerShapeKt.m6878c(f3);
                float f4 = f3 * 2;
                Modifier modifierM5393k = PaddingKt.m5393k(ClipKt.m17131a(BackgroundKt.m3851a(SizeKt.m5455a(modifier3, C1840Dp.m23553h(f4), C1840Dp.m23553h(f4)), jM9410d, roundedCornerShapeM6878c), roundedCornerShapeM6878c), f12380d, 0.0f, 2, null);
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(Arrangement.f7231a.m5021b(), Alignment.INSTANCE.m16917i(), composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k);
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
                if (function4 != null) {
                    composerMo14944y.mo14936q(1448079226);
                    CompositionLocalKt.m15169b(ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ComposableLambdaKt.m16516e(1784526485, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$Badge$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m9230b(Composer composer2, int i8) {
                            if ((i8 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1784526485, i8, -1, "androidx.compose.material.Badge.<anonymous>.<anonymous> (Badge.kt:158)");
                            }
                            TextStyle button = MaterialTheme.f13391a.m9758c(composer2, 6).getButton();
                            TextStyle textStyleM22422b = button.m22422b((15695871 & 1) != 0 ? button.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? button.spanStyle.getFontSize() : BadgeKt.f12379c, (15695871 & 4) != 0 ? button.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? button.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? button.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? button.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? button.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? button.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? button.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? button.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? button.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? button.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? button.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? button.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? button.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? button.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? button.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? button.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? button.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? button.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? button.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? button.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? button.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? button.paragraphStyle.getTextMotion() : null);
                            final Function3 function6 = function4;
                            final RowScope rowScope = rowScopeInstance;
                            TextKt.m10465a(textStyleM22422b, ComposableLambdaKt.m16516e(915155142, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$Badge$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m9231b(Composer composer3, int i9) {
                                    if ((i9 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(915155142, i9, -1, "androidx.compose.material.Badge.<anonymous>.<anonymous>.<anonymous> (Badge.kt:161)");
                                    }
                                    function6.invoke(rowScope, composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m9231b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 48);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m9230b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1448429030);
                    composerMo14944y.mo14933n();
                }
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            j5 = jM9434b;
            function5 = function4;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                final long j6 = jM9410d;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$Badge$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9232b(Composer composer2, int i8) {
                        BadgeKt.m9224a(modifier4, j6, j5, function5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9232b((Composer) obj, ((Number) obj2).intValue());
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
                    jM9410d = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9410d();
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9410d, composerMo14944y, (i5 >> 3) & 14);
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
                    jM9410d = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9410d();
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9410d, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i7 != 0) {
                    function4 = null;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1133484502, i5, -1, "androidx.compose.material.Badge (Badge.kt:135)");
            }
            if (function4 != null) {
                f3 = f12378b;
            } else {
                f3 = f12377a;
            }
            RoundedCornerShape roundedCornerShapeM6878c2 = RoundedCornerShapeKt.m6878c(f3);
            float f5 = f3 * 2;
            Modifier modifierM5393k2 = PaddingKt.m5393k(ClipKt.m17131a(BackgroundKt.m3851a(SizeKt.m5455a(modifier3, C1840Dp.m23553h(f5), C1840Dp.m23553h(f5)), jM9410d, roundedCornerShapeM6878c2), roundedCornerShapeM6878c2), f12380d, 0.0f, 2, null);
            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(Arrangement.f7231a.m5021b(), Alignment.INSTANCE.m16917i(), composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k2);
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
            if (function4 != null) {
                composerMo14944y.mo14936q(1448079226);
                CompositionLocalKt.m15169b(ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ComposableLambdaKt.m16516e(1784526485, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$Badge$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9230b(Composer composer2, int i8) {
                        if ((i8 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1784526485, i8, -1, "androidx.compose.material.Badge.<anonymous>.<anonymous> (Badge.kt:158)");
                        }
                        TextStyle button = MaterialTheme.f13391a.m9758c(composer2, 6).getButton();
                        TextStyle textStyleM22422b = button.m22422b((15695871 & 1) != 0 ? button.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? button.spanStyle.getFontSize() : BadgeKt.f12379c, (15695871 & 4) != 0 ? button.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? button.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? button.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? button.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? button.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? button.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? button.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? button.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? button.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? button.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? button.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? button.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? button.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? button.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? button.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? button.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? button.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? button.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? button.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? button.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? button.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? button.paragraphStyle.getTextMotion() : null);
                        final Function3 function6 = function4;
                        final RowScope rowScope = rowScopeInstance;
                        TextKt.m10465a(textStyleM22422b, ComposableLambdaKt.m16516e(915155142, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$Badge$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9231b(Composer composer3, int i9) {
                                if ((i9 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(915155142, i9, -1, "androidx.compose.material.Badge.<anonymous>.<anonymous>.<anonymous> (Badge.kt:161)");
                                }
                                function6.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9231b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9230b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1448429030);
                composerMo14944y.mo14933n();
            }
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
                    jM9410d = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9410d();
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9410d, composerMo14944y, (i5 >> 3) & 14);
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
                    jM9410d = MaterialTheme.f13391a.m9756a(composerMo14944y, 6).m9410d();
                    i5 &= -113;
                }
                if ((i4 & 4) != 0) {
                    jM9434b = ColorsKt.m9434b(jM9410d, composerMo14944y, (i5 >> 3) & 14);
                    i5 &= -897;
                }
                if (i7 != 0) {
                    function4 = null;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1133484502, i5, -1, "androidx.compose.material.Badge (Badge.kt:135)");
            }
            if (function4 != null) {
                f3 = f12378b;
            } else {
                f3 = f12377a;
            }
            RoundedCornerShape roundedCornerShapeM6878c3 = RoundedCornerShapeKt.m6878c(f3);
            float f6 = f3 * 2;
            Modifier modifierM5393k3 = PaddingKt.m5393k(ClipKt.m17131a(BackgroundKt.m3851a(SizeKt.m5455a(modifier3, C1840Dp.m23553h(f6), C1840Dp.m23553h(f6)), jM9410d, roundedCornerShapeM6878c3), roundedCornerShapeM6878c3), f12380d, 0.0f, 2, null);
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(Arrangement.f7231a.m5021b(), Alignment.INSTANCE.m16917i(), composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k3);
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
            if (function4 != null) {
                composerMo14944y.mo14936q(1448079226);
                CompositionLocalKt.m15169b(ContentColorKt.m9483a().m15383d(Color.m17822h(jM9434b)), ComposableLambdaKt.m16516e(1784526485, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$Badge$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9230b(Composer composer2, int i8) {
                        if ((i8 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1784526485, i8, -1, "androidx.compose.material.Badge.<anonymous>.<anonymous> (Badge.kt:158)");
                        }
                        TextStyle button = MaterialTheme.f13391a.m9758c(composer2, 6).getButton();
                        TextStyle textStyleM22422b = button.m22422b((15695871 & 1) != 0 ? button.spanStyle.m22277g() : 0L, (15695871 & 2) != 0 ? button.spanStyle.getFontSize() : BadgeKt.f12379c, (15695871 & 4) != 0 ? button.spanStyle.getFontWeight() : null, (15695871 & 8) != 0 ? button.spanStyle.getFontStyle() : null, (15695871 & 16) != 0 ? button.spanStyle.getFontSynthesis() : null, (15695871 & 32) != 0 ? button.spanStyle.getFontFamily() : null, (15695871 & 64) != 0 ? button.spanStyle.getFontFeatureSettings() : null, (15695871 & 128) != 0 ? button.spanStyle.getLetterSpacing() : 0L, (15695871 & 256) != 0 ? button.spanStyle.getBaselineShift() : null, (15695871 & 512) != 0 ? button.spanStyle.getTextGeometricTransform() : null, (15695871 & 1024) != 0 ? button.spanStyle.getLocaleList() : null, (15695871 & C13781a.f101803n) != 0 ? button.spanStyle.getBackground() : 0L, (15695871 & 4096) != 0 ? button.spanStyle.getTextDecoration() : null, (15695871 & Segment.SIZE) != 0 ? button.spanStyle.getShadow() : null, (15695871 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? button.spanStyle.getDrawStyle() : null, (15695871 & 32768) != 0 ? button.paragraphStyle.getTextAlign() : 0, (15695871 & 65536) != 0 ? button.paragraphStyle.getTextDirection() : 0, (15695871 & 131072) != 0 ? button.paragraphStyle.getLineHeight() : 0L, (15695871 & 262144) != 0 ? button.paragraphStyle.getTextIndent() : null, (15695871 & 524288) != 0 ? button.platformStyle : null, (15695871 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? button.paragraphStyle.getLineHeightStyle() : null, (15695871 & 2097152) != 0 ? button.paragraphStyle.getLineBreak() : 0, (15695871 & 4194304) != 0 ? button.paragraphStyle.getHyphens() : 0, (15695871 & 8388608) != 0 ? button.paragraphStyle.getTextMotion() : null);
                        final Function3 function6 = function4;
                        final RowScope rowScope = rowScopeInstance;
                        TextKt.m10465a(textStyleM22422b, ComposableLambdaKt.m16516e(915155142, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$Badge$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m9231b(Composer composer3, int i9) {
                                if ((i9 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(915155142, i9, -1, "androidx.compose.material.Badge.<anonymous>.<anonymous>.<anonymous> (Badge.kt:161)");
                                }
                                function6.invoke(rowScope, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m9231b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 48);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9230b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ProvidedValue.f24868i | 48);
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1448429030);
                composerMo14944y.mo14933n();
            }
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        j5 = jM9434b;
        function5 = function4;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            final long j7 = jM9410d;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$Badge$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9232b(Composer composer2, int i8) {
                    BadgeKt.m9224a(modifier5, j7, j5, function5, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9232b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x009a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:60:0x011c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:64:0x012c  */
    /* JADX WARN: Code duplicated, block: B:67:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0159  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:79:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x0218  */
    /* JADX WARN: Code duplicated, block: B:87:0x0221  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m9225b(final Function3 function3, Modifier modifier, final Function3 function4, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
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
        Composer composerMo14944y = composer.mo14944y(859805272);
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
                    ComposerKt.m15078S(859805272, i5, -1, "androidx.compose.material.BadgedBox (Badge.kt:63)");
                }
                BadgeKt$BadgedBox$2 badgeKt$BadgedBox$2 = new MeasurePolicy() { // from class: androidx.compose.material.BadgeKt$BadgedBox$2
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
                                        return measureScope.mo6278o1(placeableMo19637f1.getWidth(), placeableMo19637f1.getHeight(), MapsKt.m151210o(TuplesKt.m150704a(AlignmentLineKt.m19572a(), Integer.valueOf(placeableMo19637f1.mo19640g0(AlignmentLineKt.m19572a()))), TuplesKt.m150704a(AlignmentLineKt.m19573b(), Integer.valueOf(placeableMo19637f1.mo19640g0(AlignmentLineKt.m19573b())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BadgeKt$BadgedBox$2.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m9233b(Placeable.PlacementScope placementScope) {
                                                float fM9229f = placeableMo19637f0.getWidth() > measureScope.mo4391b1(BadgeKt.m9228e()) * 2 ? BadgeKt.m9229f() : BadgeKt.m9227d();
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f1, 0, 0, 0.0f, 4, null);
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, placeableMo19637f1.getWidth() + measureScope.mo4391b1(fM9229f), (-placeableMo19637f0.getHeight()) / 2, 0.0f, 4, null);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                                m9233b((Placeable.PlacementScope) obj);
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
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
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
                Updater.m15877e(composerM15873a, badgeKt$BadgedBox$2, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                function2M19970b = companion.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM19667b = LayoutIdKt.m19667b(companion2, "anchor");
                Alignment.Companion companion3 = Alignment.INSTANCE;
                int i8 = ((i5 << 3) & 7168) | 54;
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion3.m16913e(), false);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b);
                function0M19969a2 = companion.m19969a();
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
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion.m19973e());
                function2M19970b2 = companion.m19970b();
                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e2, companion.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                function4.invoke(boxScopeInstance, composerMo14944y, Integer.valueOf(((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                Modifier modifierM19667b2 = LayoutIdKt.m19667b(companion2, "badge");
                int i9 = ((i5 << 9) & 7168) | 6;
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion3.m16923o(), false);
                iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b2);
                function0M19969a3 = companion.m19969a();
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
                Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion.m19971c());
                Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion.m19973e());
                function2M19970b3 = companion.m19970b();
                if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                    composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                    composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                }
                Updater.m15877e(composerM15873a3, modifierM16934e3, companion.m19972d());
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
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$BadgedBox$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m9234b(Composer composer2, int i10) {
                        BadgeKt.m9225b(function3, modifier4, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m9234b((Composer) obj, ((Number) obj2).intValue());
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
                ComposerKt.m15078S(859805272, i5, -1, "androidx.compose.material.BadgedBox (Badge.kt:63)");
            }
            BadgeKt$BadgedBox$2 badgeKt$BadgedBox$3 = new MeasurePolicy() { // from class: androidx.compose.material.BadgeKt$BadgedBox$2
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
                                    return measureScope.mo6278o1(placeableMo19637f1.getWidth(), placeableMo19637f1.getHeight(), MapsKt.m151210o(TuplesKt.m150704a(AlignmentLineKt.m19572a(), Integer.valueOf(placeableMo19637f1.mo19640g0(AlignmentLineKt.m19572a()))), TuplesKt.m150704a(AlignmentLineKt.m19573b(), Integer.valueOf(placeableMo19637f1.mo19640g0(AlignmentLineKt.m19573b())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BadgeKt$BadgedBox$2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9233b(Placeable.PlacementScope placementScope) {
                                            float fM9229f = placeableMo19637f0.getWidth() > measureScope.mo4391b1(BadgeKt.m9228e()) * 2 ? BadgeKt.m9229f() : BadgeKt.m9227d();
                                            Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f1, 0, 0, 0.0f, 4, null);
                                            Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, placeableMo19637f1.getWidth() + measureScope.mo4391b1(fM9229f), (-placeableMo19637f0.getHeight()) / 2, 0.0f, 4, null);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9233b((Placeable.PlacementScope) obj);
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
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            function0M19969a = companion4.m19969a();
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
            Updater.m15877e(composerM15873a, badgeKt$BadgedBox$3, companion4.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion4.m19973e());
            function2M19970b = companion4.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e4, companion4.m19972d());
            Modifier.Companion companion5 = Modifier.INSTANCE;
            Modifier modifierM19667b3 = LayoutIdKt.m19667b(companion5, "anchor");
            Alignment.Companion companion6 = Alignment.INSTANCE;
            int i10 = ((i5 << 3) & 7168) | 54;
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion6.m16913e(), false);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b3);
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
            Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion4.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d5, companion4.m19973e());
            function2M19970b2 = companion4.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e5, companion4.m19972d());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            function4.invoke(boxScopeInstance2, composerMo14944y, Integer.valueOf(((i10 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            Modifier modifierM19667b4 = LayoutIdKt.m19667b(companion5, "badge");
            int i11 = ((i5 << 9) & 7168) | 6;
            MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(companion6.m16923o(), false);
            iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b4);
            function0M19969a3 = companion4.m19969a();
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
            Updater.m15877e(composerM15873a3, measurePolicyM5080h4, companion4.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d6, companion4.m19973e());
            function2M19970b3 = companion4.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e6, companion4.m19972d());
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
                ComposerKt.m15078S(859805272, i5, -1, "androidx.compose.material.BadgedBox (Badge.kt:63)");
            }
            BadgeKt$BadgedBox$2 badgeKt$BadgedBox$4 = new MeasurePolicy() { // from class: androidx.compose.material.BadgeKt$BadgedBox$2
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
                                    return measureScope.mo6278o1(placeableMo19637f1.getWidth(), placeableMo19637f1.getHeight(), MapsKt.m151210o(TuplesKt.m150704a(AlignmentLineKt.m19572a(), Integer.valueOf(placeableMo19637f1.mo19640g0(AlignmentLineKt.m19572a()))), TuplesKt.m150704a(AlignmentLineKt.m19573b(), Integer.valueOf(placeableMo19637f1.mo19640g0(AlignmentLineKt.m19573b())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BadgeKt$BadgedBox$2.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m9233b(Placeable.PlacementScope placementScope) {
                                            float fM9229f = placeableMo19637f0.getWidth() > measureScope.mo4391b1(BadgeKt.m9228e()) * 2 ? BadgeKt.m9229f() : BadgeKt.m9227d();
                                            Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f1, 0, 0, 0.0f, 4, null);
                                            Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, placeableMo19637f1.getWidth() + measureScope.mo4391b1(fM9229f), (-placeableMo19637f0.getHeight()) / 2, 0.0f, 4, null);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m9233b((Placeable.PlacementScope) obj);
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
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
            Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifier3);
            ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
            function0M19969a = companion7.m19969a();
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
            Updater.m15877e(composerM15873a, badgeKt$BadgedBox$4, companion7.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion7.m19973e());
            function2M19970b = companion7.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e7, companion7.m19972d());
            Modifier.Companion companion8 = Modifier.INSTANCE;
            Modifier modifierM19667b5 = LayoutIdKt.m19667b(companion8, "anchor");
            Alignment.Companion companion9 = Alignment.INSTANCE;
            int i12 = ((i5 << 3) & 7168) | 54;
            MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(companion9.m16913e(), false);
            iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
            Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b5);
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
            Updater.m15877e(composerM15873a2, measurePolicyM5080h5, companion7.m19971c());
            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion7.m19973e());
            function2M19970b2 = companion7.m19970b();
            if (composerM15873a2.getInserting()) {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            } else {
                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
            }
            Updater.m15877e(composerM15873a2, modifierM16934e8, companion7.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            function4.invoke(boxScopeInstance3, composerMo14944y, Integer.valueOf(((i12 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            Modifier modifierM19667b6 = LayoutIdKt.m19667b(companion8, "badge");
            int i13 = ((i5 << 9) & 7168) | 6;
            MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(companion9.m16923o(), false);
            iM14891a3 = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
            Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19667b6);
            function0M19969a3 = companion7.m19969a();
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
            Updater.m15877e(composerM15873a3, measurePolicyM5080h6, companion7.m19971c());
            Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d9, companion7.m19973e());
            function2M19970b3 = companion7.m19970b();
            if (composerM15873a3.getInserting()) {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            } else {
                composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
            }
            Updater.m15877e(composerM15873a3, modifierM16934e9, companion7.m19972d());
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
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BadgeKt$BadgedBox$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m9234b(Composer composer2, int i14) {
                    BadgeKt.m9225b(function3, modifier5, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m9234b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static final float m9227d() {
        return f12382f;
    }

    /* JADX INFO: renamed from: e */
    public static final float m9228e() {
        return f12377a;
    }

    /* JADX INFO: renamed from: f */
    public static final float m9229f() {
        return f12381e;
    }
}
