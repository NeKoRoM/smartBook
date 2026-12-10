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
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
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
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001e\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0080\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b2\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0013\u0010\f\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\b2\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0017\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u001a\u0010\u001b\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u001a\u0010\u001d\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012R\u001a\u0010\u001f\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001e\u0010\u0012R\u001a\u0010!\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b \u0010\u0012R\u001a\u0010#\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\"\u0010\u0012R\u001a\u0010%\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010\u0012R\u001a\u0010'\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010\u0012R\u001a\u0010)\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b(\u0010\u0012R\u001a\u0010+\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b*\u0010\u0012R\u001a\u0010-\u001a\u00020\u00108\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b,\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006."}, m150671d2 = {"Landroidx/compose/material/TwoLine;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "icon", "text", "secondaryText", "overlineText", "trailing", "a", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "MinHeight", "c", "MinHeightWithIcon", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "IconMinPaddedWidth", "e", "IconLeftPadding", "f", "IconVerticalPadding", "g", "ContentLeftPadding", "h", "ContentRightPadding", "i", "OverlineBaselineOffset", "j", "OverlineToPrimaryBaselineOffset", CampaignEx.JSON_KEY_AD_K, "PrimaryBaselineOffsetNoIcon", "l", "PrimaryBaselineOffsetWithIcon", "m", "PrimaryToSecondaryBaselineOffsetNoIcon", C13832nb.f102296q, "PrimaryToSecondaryBaselineOffsetWithIcon", "o", "TrailingRightPadding", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class TwoLine {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float IconLeftPadding;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final float IconVerticalPadding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final float ContentLeftPadding;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final float ContentRightPadding;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final float OverlineToPrimaryBaselineOffset;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final float PrimaryToSecondaryBaselineOffsetNoIcon;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final float PrimaryToSecondaryBaselineOffsetWithIcon;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final float TrailingRightPadding;

    /* JADX INFO: renamed from: a */
    public static final TwoLine f15394a = new TwoLine();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float MinHeight = C1840Dp.m23553h(64);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float MinHeightWithIcon = C1840Dp.m23553h(72);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float IconMinPaddedWidth = C1840Dp.m23553h(40);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final float OverlineBaselineOffset = C1840Dp.m23553h(24);

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final float PrimaryBaselineOffsetNoIcon = C1840Dp.m23553h(28);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final float PrimaryBaselineOffsetWithIcon = C1840Dp.m23553h(32);

    static {
        float f3 = 16;
        IconLeftPadding = C1840Dp.m23553h(f3);
        IconVerticalPadding = C1840Dp.m23553h(f3);
        ContentLeftPadding = C1840Dp.m23553h(f3);
        ContentRightPadding = C1840Dp.m23553h(f3);
        float f4 = 20;
        OverlineToPrimaryBaselineOffset = C1840Dp.m23553h(f4);
        PrimaryToSecondaryBaselineOffsetNoIcon = C1840Dp.m23553h(f4);
        PrimaryToSecondaryBaselineOffsetWithIcon = C1840Dp.m23553h(f4);
        TrailingRightPadding = C1840Dp.m23553h(f3);
    }

    private TwoLine() {
    }

    /* JADX INFO: renamed from: a */
    public final void m10484a(Modifier modifier, final Function2 function2, final Function2 function3, final Function2 function4, final Function2 function5, final Function2 function6, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        Composer composer2;
        boolean z2;
        final Modifier modifier3;
        Composer composerMo14944y = composer.mo14944y(-1340612993);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = i3 | (composerMo14944y.mo14935p(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i5 = i3;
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
        if ((i4 & 64) != 0) {
            i7 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            i7 |= composerMo14944y.mo14935p(this) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((599187 & i7) == 599186 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            modifier3 = modifier2;
            composer2 = composerMo14944y;
        } else {
            Modifier modifier4 = i6 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1340612993, i7, -1, "androidx.compose.material.TwoLine.ListItem (ListItem.kt:206)");
            }
            final float f3 = function2 == null ? MinHeight : MinHeightWithIcon;
            Modifier modifierM5465k = SizeKt.m5465k(modifier4, f3, 0.0f, 2, null);
            Arrangement.Horizontal horizontalM5026g = Arrangement.f7231a.m5026g();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalM5026g, companion.m16920l(), composerMo14944y, 0);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5465k);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Modifier modifier5 = modifier4;
            Function0 function0M19969a = companion2.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierM5395m = PaddingKt.m5395m(AbstractC0724e.m5683a(rowScopeInstance, companion3, 1.0f, false, 2, null), ContentLeftPadding, 0.0f, ContentRightPadding, 0.0f, 10, null);
            if (function2 != null) {
                composerMo14944y.mo14936q(-1767094742);
                float f4 = IconLeftPadding;
                Modifier modifierM5478x = SizeKt.m5478x(companion3, C1840Dp.m23553h(IconMinPaddedWidth + f4), f3, 0.0f, 0.0f, 12, null);
                float f5 = IconVerticalPadding;
                Modifier modifierM5395m2 = PaddingKt.m5395m(modifierM5478x, f4, f5, 0.0f, f5, 4, null);
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion.m16923o(), false);
                int iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5395m2);
                Function0 function0M19969a2 = companion2.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                Composer composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion2.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                Function2 function2M19970b2 = companion2.m19970b();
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
                composerMo14944y.mo14936q(-1766552738);
                composerMo14944y.mo14933n();
            }
            if (function5 != null) {
                composerMo14944y.mo14936q(-1766504564);
                z2 = true;
                composer2 = composerMo14944y;
                ListItemKt.m9737a(CollectionsKt.m151045q(C1840Dp.m23551d(OverlineBaselineOffset), C1840Dp.m23551d(OverlineToPrimaryBaselineOffset)), modifierM5395m, ComposableLambdaKt.m16516e(-1675021441, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TwoLine$ListItem$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10485b(Composer composer3, int i8) {
                        if ((i8 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1675021441, i8, -1, "androidx.compose.material.TwoLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:233)");
                        }
                        function5.invoke(composer3, 0);
                        function3.invoke(composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10485b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 390, 0);
                composer2.mo14933n();
            } else {
                composer2 = composerMo14944y;
                z2 = true;
                composer2.mo14936q(-1766213598);
                ListItemKt.m9737a(CollectionsKt.m151045q(C1840Dp.m23551d(function2 != null ? PrimaryBaselineOffsetWithIcon : PrimaryBaselineOffsetNoIcon), C1840Dp.m23551d(function2 != null ? PrimaryToSecondaryBaselineOffsetWithIcon : PrimaryToSecondaryBaselineOffsetNoIcon)), modifierM5395m, ComposableLambdaKt.m16516e(993836488, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TwoLine$ListItem$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10486b(Composer composer3, int i8) {
                        if ((i8 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(993836488, i8, -1, "androidx.compose.material.TwoLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:252)");
                        }
                        function3.invoke(composer3, 0);
                        Function2 function7 = function4;
                        Intrinsics.m151741g(function7);
                        function7.invoke(composer3, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10486b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composer2, 54), composer2, 384, 0);
                composer2.mo14933n();
            }
            if (function6 != null) {
                composer2.mo14936q(-1765486555);
                ListItemKt.m9739c(function2 != null ? PrimaryBaselineOffsetWithIcon : PrimaryBaselineOffsetNoIcon, null, ComposableLambdaKt.m16516e(-1696992176, z2, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TwoLine$ListItem$1$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10487b(Composer composer3, int i8) {
                        if ((i8 & 3) == 2 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1696992176, i8, -1, "androidx.compose.material.TwoLine.ListItem.<anonymous>.<anonymous> (ListItem.kt:264)");
                        }
                        Modifier modifierM5395m3 = PaddingKt.m5395m(SizeKt.m5465k(Modifier.INSTANCE, f3, 0.0f, 2, null), 0.0f, 0.0f, TwoLine.TrailingRightPadding, 0.0f, 11, null);
                        Alignment alignmentM16913e = Alignment.INSTANCE.m16913e();
                        Function2 function7 = function6;
                        MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(alignmentM16913e, false);
                        int iM14891a3 = ComposablesKt.m14891a(composer3, 0);
                        CompositionLocalMap compositionLocalMapMo14923d3 = composer3.mo14923d();
                        Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer3, modifierM5395m3);
                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a3 = companion4.m19969a();
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer3.mo14928i();
                        if (composer3.getInserting()) {
                            composer3.mo14915R(function0M19969a3);
                        } else {
                            composer3.mo14924e();
                        }
                        Composer composerM15873a3 = Updater.m15873a(composer3);
                        Updater.m15877e(composerM15873a3, measurePolicyM5080h2, companion4.m19971c());
                        Updater.m15877e(composerM15873a3, compositionLocalMapMo14923d3, companion4.m19973e());
                        Function2 function2M19970b3 = companion4.m19970b();
                        if (composerM15873a3.getInserting() || !Intrinsics.m151739e(composerM15873a3.mo14909L(), Integer.valueOf(iM14891a3))) {
                            composerM15873a3.mo14902E(Integer.valueOf(iM14891a3));
                            composerM15873a3.mo14922c(Integer.valueOf(iM14891a3), function2M19970b3);
                        }
                        Updater.m15877e(composerM15873a3, modifierM16934e3, companion4.m19972d());
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                        function7.invoke(composer3, 0);
                        composer3.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10487b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composer2, 54), composer2, 384, 2);
                composer2.mo14933n();
            } else {
                composer2.mo14936q(-1764878242);
                composer2.mo14933n();
            }
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier3 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TwoLine$ListItem$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10488b(Composer composer3, int i8) {
                    this.f15415g.m10484a(modifier3, function2, function3, function4, function5, function6, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10488b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
