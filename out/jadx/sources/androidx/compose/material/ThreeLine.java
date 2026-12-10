package androidx.compose.material;

import androidx.compose.foundation.layout.AbstractC0724e;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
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
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0018\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J~\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u001a\u0010\u001d\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012R\u001a\u0010\u001f\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010\u0012R\u001a\u0010!\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u0012R\u001a\u0010#\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010\u0012R\u001a\u0010%\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010\u0012R\u001a\u0010'\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, m150671d2 = {"Landroidx/compose/material/ThreeLine;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "icon", "text", "secondaryText", "overlineText", "trailing", "a", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "MinHeight", "c", "IconMinPaddedWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "IconLeftPadding", "e", "IconThreeLineVerticalPadding", "f", "ContentLeftPadding", "g", "ContentRightPadding", "h", "ThreeLineBaselineFirstOffset", "i", "ThreeLineBaselineSecondOffset", "j", "ThreeLineBaselineThirdOffset", CampaignEx.JSON_KEY_AD_K, "ThreeLineTrailingTopPadding", "l", "TrailingRightPadding", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class ThreeLine {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float IconLeftPadding;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float IconThreeLineVerticalPadding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float ContentLeftPadding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final float ContentRightPadding;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float ThreeLineBaselineSecondOffset;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final float ThreeLineBaselineThirdOffset;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final float ThreeLineTrailingTopPadding;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final float TrailingRightPadding;

    /* JADX INFO: renamed from: a */
    public static final ThreeLine f15370a = new ThreeLine();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float MinHeight = C1840Dp.m23553h(88);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float IconMinPaddedWidth = C1840Dp.m23553h(40);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final float ThreeLineBaselineFirstOffset = C1840Dp.m23553h(28);

    static {
        float f3 = 16;
        IconLeftPadding = C1840Dp.m23553h(f3);
        IconThreeLineVerticalPadding = C1840Dp.m23553h(f3);
        ContentLeftPadding = C1840Dp.m23553h(f3);
        ContentRightPadding = C1840Dp.m23553h(f3);
        float f4 = 20;
        ThreeLineBaselineSecondOffset = C1840Dp.m23553h(f4);
        ThreeLineBaselineThirdOffset = C1840Dp.m23553h(f4);
        ThreeLineTrailingTopPadding = C1840Dp.m23553h(f3);
        TrailingRightPadding = C1840Dp.m23553h(f3);
    }

    private ThreeLine() {
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0182  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:110:0x0200  */
    /* JADX WARN: Code duplicated, block: B:112:0x020e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0238  */
    /* JADX WARN: Code duplicated, block: B:117:0x029d  */
    /* JADX WARN: Code duplicated, block: B:118:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:89:0x012c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0138  */
    /* JADX WARN: Code duplicated, block: B:93:0x013c  */
    /* JADX WARN: Code duplicated, block: B:96:0x015b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0169  */
    /* JADX INFO: renamed from: a */
    public final void m10480a(Modifier modifier, final Function2 function2, final Function2 function3, final Function2 function4, final Function2 function5, final Function2 function6, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        final Modifier modifier3;
        Alignment.Companion companion;
        int iM14891a;
        ComposeUiNode.Companion companion2;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        float f3;
        Modifier.Companion companion3;
        Composer composer2;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1749738797);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i3 & 6) == 0) {
                i5 = i3 | (composerMo14944y.mo14935p(modifier2) ? 4 : 2);
            } else {
                i5 = i3;
            }
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        int i7 = i5;
        if ((i4 & 4) != 0) {
            i7 |= 384;
        } else if ((i3 & 384) == 0) {
            i7 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i7 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i7 |= composerMo14944y.mo14911N(function4) ? C13781a.f101803n : 1024;
        }
        if ((i4 & 16) != 0) {
            i7 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i7 |= composerMo14944y.mo14911N(function5) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i4 & 32) != 0) {
            i7 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i7 |= composerMo14944y.mo14911N(function6) ? 131072 : 65536;
        }
        if ((i4 & 64) == 0) {
            if ((i3 & 1572864) == 0) {
                i7 |= composerMo14944y.mo14935p(this) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
            }
            if ((599187 & i7) == 599186 || !composerMo14944y.mo14921b()) {
                if (i6 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1749738797, i7, -1, "androidx.compose.material.ThreeLine.ListItem (ListItem.kt:304)");
                }
                Modifier modifierM5465k = SizeKt.m5465k(modifier3, MinHeight, 0.0f, 2, null);
                Arrangement.Horizontal horizontalM5026g = Arrangement.f7231a.m5026g();
                companion = Alignment.INSTANCE;
                MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, companion.m16920l(), composerMo14944y, 0);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5465k);
                companion2 = ComposeUiNode.INSTANCE;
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
                function2M19970b = companion2.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
                RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                if (function2 != null) {
                    composerMo14944y.mo14936q(1135402069);
                    float f4 = IconLeftPadding;
                    float fM23553h = C1840Dp.m23553h(f4 + IconMinPaddedWidth);
                    Modifier modifierM5478x = SizeKt.m5478x(Modifier.INSTANCE, fM23553h, fM23553h, 0.0f, 0.0f, 12, null);
                    float f5 = IconThreeLineVerticalPadding;
                    Modifier modifierM5395m = PaddingKt.m5395m(modifierM5478x, f4, f5, 0.0f, f5, 4, null);
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16916h(), false);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m);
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
                    function2.invoke(composerMo14944y, Integer.valueOf((i7 >> 3) & 14));
                    composerMo14944y.mo14926g();
                    composerMo14944y.mo14933n();
                } else {
                    composerMo14944y.mo14936q(1135920048);
                    composerMo14944y.mo14933n();
                }
                f3 = ThreeLineBaselineFirstOffset;
                List listQ = CollectionsKt.m151045q(C1840Dp.m23551d(f3), C1840Dp.m23551d(ThreeLineBaselineSecondOffset), C1840Dp.m23551d(ThreeLineBaselineThirdOffset));
                companion3 = Modifier.INSTANCE;
                ListItemKt.m9737a(listQ, PaddingKt.m5395m(AbstractC0724e.m5683a(rowScopeInstance, companion3, 1.0f, false, 2, null), ContentLeftPadding, 0.0f, ContentRightPadding, 0.0f, 10, null), ComposableLambdaKt.m16516e(-318094245, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ThreeLine$ListItem$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10481b(Composer composer3, int i8) {
                        if ((i8 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-318094245, i8, -1, "androidx.compose.material.ThreeLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:328)");
                        }
                        if (function5 != null) {
                            composer3.mo14936q(-1959307137);
                            function5.invoke(composer3, 0);
                        } else {
                            composer3.mo14936q(-608965647);
                        }
                        composer3.mo14933n();
                        function3.invoke(composer3, 0);
                        function4.invoke(composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10481b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 390, 0);
                if (function6 != null) {
                    composerMo14944y.mo14936q(1136449683);
                    float f6 = ThreeLineTrailingTopPadding;
                    int i8 = ((i7 >> 9) & 896) | 54;
                    composer2 = composerMo14944y;
                    ListItemKt.m9739c(C1840Dp.m23553h(f3 - f6), PaddingKt.m5395m(companion3, 0.0f, f6, TrailingRightPadding, 0.0f, 9, null), function6, composerMo14944y, i8, 0);
                    composer2.mo14933n();
                } else {
                    composer2 = composerMo14944y;
                    composer2.mo14936q(1136723568);
                    composer2.mo14933n();
                }
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
                composer2 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ThreeLine$ListItem$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10482b(Composer composer3, int i9) {
                        this.f15385g.m10480a(modifier3, function2, function3, function4, function5, function6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10482b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 1572864;
        if ((599187 & i7) == 599186) {
            if (i6 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1749738797, i7, -1, "androidx.compose.material.ThreeLine.ListItem (ListItem.kt:304)");
            }
            Modifier modifierM5465k2 = SizeKt.m5465k(modifier3, MinHeight, 0.0f, 2, null);
            Arrangement.Horizontal horizontalM5026g2 = Arrangement.f7231a.m5026g();
            companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(horizontalM5026g2, companion.m16920l(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5465k2);
            companion2 = ComposeUiNode.INSTANCE;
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
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion2.m19973e());
            function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion2.m19972d());
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
            if (function2 != null) {
                composerMo14944y.mo14936q(1135402069);
                float f7 = IconLeftPadding;
                float fM23553h2 = C1840Dp.m23553h(f7 + IconMinPaddedWidth);
                Modifier modifierM5478x2 = SizeKt.m5478x(Modifier.INSTANCE, fM23553h2, fM23553h2, 0.0f, 0.0f, 12, null);
                float f8 = IconThreeLineVerticalPadding;
                Modifier modifierM5395m2 = PaddingKt.m5395m(modifierM5478x2, f7, f8, 0.0f, f8, 4, null);
                MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(companion.m16916h(), false);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m2);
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
                Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion2.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion2.m19973e());
                function2M19970b2 = companion2.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e4, companion2.m19972d());
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                function2.invoke(composerMo14944y, Integer.valueOf((i7 >> 3) & 14));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1135920048);
                composerMo14944y.mo14933n();
            }
            f3 = ThreeLineBaselineFirstOffset;
            List listQ2 = CollectionsKt.m151045q(C1840Dp.m23551d(f3), C1840Dp.m23551d(ThreeLineBaselineSecondOffset), C1840Dp.m23551d(ThreeLineBaselineThirdOffset));
            companion3 = Modifier.INSTANCE;
            ListItemKt.m9737a(listQ2, PaddingKt.m5395m(AbstractC0724e.m5683a(rowScopeInstance2, companion3, 1.0f, false, 2, null), ContentLeftPadding, 0.0f, ContentRightPadding, 0.0f, 10, null), ComposableLambdaKt.m16516e(-318094245, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ThreeLine$ListItem$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10481b(Composer composer3, int i9) {
                    if ((i9 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-318094245, i9, -1, "androidx.compose.material.ThreeLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:328)");
                    }
                    if (function5 != null) {
                        composer3.mo14936q(-1959307137);
                        function5.invoke(composer3, 0);
                    } else {
                        composer3.mo14936q(-608965647);
                    }
                    composer3.mo14933n();
                    function3.invoke(composer3, 0);
                    function4.invoke(composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10481b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 390, 0);
            if (function6 != null) {
                composerMo14944y.mo14936q(1136449683);
                float f9 = ThreeLineTrailingTopPadding;
                int i9 = ((i7 >> 9) & 896) | 54;
                composer2 = composerMo14944y;
                ListItemKt.m9739c(C1840Dp.m23553h(f3 - f9), PaddingKt.m5395m(companion3, 0.0f, f9, TrailingRightPadding, 0.0f, 9, null), function6, composerMo14944y, i9, 0);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                composer2.mo14936q(1136723568);
                composer2.mo14933n();
            }
            composer2.mo14926g();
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
                ComposerKt.m15078S(1749738797, i7, -1, "androidx.compose.material.ThreeLine.ListItem (ListItem.kt:304)");
            }
            Modifier modifierM5465k3 = SizeKt.m5465k(modifier3, MinHeight, 0.0f, 2, null);
            Arrangement.Horizontal horizontalM5026g3 = Arrangement.f7231a.m5026g();
            companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(horizontalM5026g3, companion.m16920l(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5465k3);
            companion2 = ComposeUiNode.INSTANCE;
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b3, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion2.m19973e());
            function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e5, companion2.m19972d());
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
            if (function2 != null) {
                composerMo14944y.mo14936q(1135402069);
                float f10 = IconLeftPadding;
                float fM23553h3 = C1840Dp.m23553h(f10 + IconMinPaddedWidth);
                Modifier modifierM5478x3 = SizeKt.m5478x(Modifier.INSTANCE, fM23553h3, fM23553h3, 0.0f, 0.0f, 12, null);
                float f11 = IconThreeLineVerticalPadding;
                Modifier modifierM5395m3 = PaddingKt.m5395m(modifierM5478x3, f10, f11, 0.0f, f11, 4, null);
                MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(companion.m16916h(), false);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m3);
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
                Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion2.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion2.m19973e());
                function2M19970b2 = companion2.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e6, companion2.m19972d());
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                function2.invoke(composerMo14944y, Integer.valueOf((i7 >> 3) & 14));
                composerMo14944y.mo14926g();
                composerMo14944y.mo14933n();
            } else {
                composerMo14944y.mo14936q(1135920048);
                composerMo14944y.mo14933n();
            }
            f3 = ThreeLineBaselineFirstOffset;
            List listQ3 = CollectionsKt.m151045q(C1840Dp.m23551d(f3), C1840Dp.m23551d(ThreeLineBaselineSecondOffset), C1840Dp.m23551d(ThreeLineBaselineThirdOffset));
            companion3 = Modifier.INSTANCE;
            ListItemKt.m9737a(listQ3, PaddingKt.m5395m(AbstractC0724e.m5683a(rowScopeInstance3, companion3, 1.0f, false, 2, null), ContentLeftPadding, 0.0f, ContentRightPadding, 0.0f, 10, null), ComposableLambdaKt.m16516e(-318094245, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ThreeLine$ListItem$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10481b(Composer composer3, int i10) {
                    if ((i10 & 3) == 2 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-318094245, i10, -1, "androidx.compose.material.ThreeLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:328)");
                    }
                    if (function5 != null) {
                        composer3.mo14936q(-1959307137);
                        function5.invoke(composer3, 0);
                    } else {
                        composer3.mo14936q(-608965647);
                    }
                    composer3.mo14933n();
                    function3.invoke(composer3, 0);
                    function4.invoke(composer3, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10481b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, 390, 0);
            if (function6 != null) {
                composerMo14944y.mo14936q(1136449683);
                float f12 = ThreeLineTrailingTopPadding;
                int i10 = ((i7 >> 9) & 896) | 54;
                composer2 = composerMo14944y;
                ListItemKt.m9739c(C1840Dp.m23553h(f3 - f12), PaddingKt.m5395m(companion3, 0.0f, f12, TrailingRightPadding, 0.0f, 9, null), function6, composerMo14944y, i10, 0);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                composer2.mo14936q(1136723568);
                composer2.mo14933n();
            }
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ThreeLine$ListItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10482b(Composer composer3, int i11) {
                    this.f15385g.m10480a(modifier3, function2, function3, function4, function5, function6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10482b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
