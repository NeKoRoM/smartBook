package com.kursx.smartbook.imports;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.material3.RippleKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.painter.Painter;
import androidx.compose.p005ui.layout.ContentScale;
import androidx.compose.p005ui.layout.FixedScale;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.kursx.smartbook.p225ui.LinesKt;
import com.kursx.smartbook.p225ui.SpacersKt;
import com.unity3d.services.UnityAdsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class BooksImportScreenKt$BooksImportScreen$1 implements Function2<Composer, Integer, Unit> {

    /* JADX INFO: renamed from: A */
    final /* synthetic */ Function0 f110535A;

    /* JADX INFO: renamed from: B */
    final /* synthetic */ Painter f110536B;

    /* JADX INFO: renamed from: C */
    final /* synthetic */ String f110537C;

    /* JADX INFO: renamed from: D */
    final /* synthetic */ Function0 f110538D;

    /* JADX INFO: renamed from: E */
    final /* synthetic */ String f110539E;

    /* JADX INFO: renamed from: F */
    final /* synthetic */ Function0 f110540F;

    /* JADX INFO: renamed from: G */
    final /* synthetic */ Painter f110541G;

    /* JADX INFO: renamed from: H */
    final /* synthetic */ String f110542H;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Painter f110543b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Painter f110544c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ long f110545d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ long f110546f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ long f110547g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f110548h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ String f110549i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ float f110550j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Function1 f110551k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ long f110552l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ String f110553m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f110554n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f110555o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Map f110556p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ long f110557q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ Painter f110558r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f110559s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ long f110560t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ Function0 f110561u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ Painter f110562v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ String f110563w;

    /* JADX INFO: renamed from: x */
    final /* synthetic */ Function0 f110564x;

    /* JADX INFO: renamed from: y */
    final /* synthetic */ String f110565y;

    /* JADX INFO: renamed from: z */
    final /* synthetic */ Painter f110566z;

    BooksImportScreenKt$BooksImportScreen$1(Painter painter, Painter painter2, long j3, long j4, long j5, String str, String str2, float f3, Function1 function1, long j6, String str3, String str4, String str5, Map map, long j7, Painter painter3, String str6, long j8, Function0 function0, Painter painter4, String str7, Function0 function2, String str8, Painter painter5, Function0 function3, Painter painter6, String str9, Function0 function4, String str10, Function0 function5, Painter painter7, String str11) {
        this.f110543b = painter;
        this.f110544c = painter2;
        this.f110545d = j3;
        this.f110546f = j4;
        this.f110547g = j5;
        this.f110548h = str;
        this.f110549i = str2;
        this.f110550j = f3;
        this.f110551k = function1;
        this.f110552l = j6;
        this.f110553m = str3;
        this.f110554n = str4;
        this.f110555o = str5;
        this.f110556p = map;
        this.f110557q = j7;
        this.f110558r = painter3;
        this.f110559s = str6;
        this.f110560t = j8;
        this.f110561u = function0;
        this.f110562v = painter4;
        this.f110563w = str7;
        this.f110564x = function2;
        this.f110565y = str8;
        this.f110566z = painter5;
        this.f110535A = function3;
        this.f110536B = painter6;
        this.f110537C = str9;
        this.f110538D = function4;
        this.f110539E = str10;
        this.f110540F = function5;
        this.f110541G = painter7;
        this.f110542H = str11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m103670f(Map map, final long j3, final long j4, LazyListScope LazyRow) {
        Intrinsics.m151744j(LazyRow, "$this$LazyRow");
        for (Map.Entry entry : map.entrySet()) {
            final String str = (String) entry.getKey();
            final Function0 function0 = (Function0) entry.getValue();
            LazyListScope.CC.m5831a(LazyRow, null, null, ComposableLambdaKt.m16514c(2124206377, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$BooksImportScreen$1$1$2$1$1$1
                /* JADX INFO: renamed from: b */
                public final void m103672b(LazyItemScope item, Composer composer, int i3) {
                    Intrinsics.m151744j(item, "$this$item");
                    if ((i3 & 17) == 16 && composer.mo14921b()) {
                        composer.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(2124206377, i3, -1, "com.kursx.smartbook.imports.BooksImportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BooksImportScreen.kt:185)");
                    }
                    BooksImportScreenKt.m103664q(str, j3, j4, function0, null, composer, 0, 16);
                    SpacersKt.m111131c(4, composer, 6);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m103672b((LazyItemScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }), 3, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m103671c(Composer composer, int i3) {
        if ((i3 & 3) == 2 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1433022306, i3, -1, "com.kursx.smartbook.imports.BooksImportScreen.<anonymous> (BooksImportScreen.kt:102)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        float f3 = 16;
        Modifier modifierM5395m = PaddingKt.m5395m(ScrollKt.m4212f(SizeKt.m5462h(companion, 0.0f, 1, null), ScrollKt.m4209c(0, composer, 0, 1), false, null, false, 14, null), C1840Dp.m23553h(f3), C1840Dp.m23553h(f3), 0.0f, C1840Dp.m23553h(f3), 4, null);
        Painter painter = this.f110543b;
        Painter painter2 = this.f110544c;
        long j3 = this.f110545d;
        final long j4 = this.f110546f;
        long j5 = this.f110547g;
        String str = this.f110548h;
        String str2 = this.f110549i;
        float f4 = this.f110550j;
        Function1 function1 = this.f110551k;
        long j6 = this.f110552l;
        String str3 = this.f110553m;
        String str4 = this.f110554n;
        String str5 = this.f110555o;
        final Map map = this.f110556p;
        final long j7 = this.f110557q;
        Painter painter3 = this.f110558r;
        String str6 = this.f110559s;
        long j8 = this.f110560t;
        Function0 function0 = this.f110561u;
        Painter painter4 = this.f110562v;
        String str7 = this.f110563w;
        Function0 function2 = this.f110564x;
        String str8 = this.f110565y;
        Painter painter5 = this.f110566z;
        Function0 function3 = this.f110535A;
        Painter painter6 = this.f110536B;
        String str9 = this.f110537C;
        Function0 function4 = this.f110538D;
        String str10 = this.f110539E;
        final Function0 function5 = this.f110540F;
        Painter painter7 = this.f110541G;
        String str11 = this.f110542H;
        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
        Alignment.Companion companion2 = Alignment.INSTANCE;
        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer, 0);
        int iM14891a = ComposablesKt.m14891a(composer, 0);
        CompositionLocalMap compositionLocalMapMo14923d = composer.mo14923d();
        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer, modifierM5395m);
        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
        Function0 function0M19969a = companion3.m19969a();
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.m14893c();
        }
        composer.mo14928i();
        if (composer.getInserting()) {
            composer.mo14915R(function0M19969a);
        } else {
            composer.mo14924e();
        }
        Composer composerM15873a = Updater.m15873a(composer);
        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
        Function2 function2M19970b = companion3.m19970b();
        if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
        }
        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
        int iM14891a2 = ComposablesKt.m14891a(composer, 0);
        CompositionLocalMap compositionLocalMapMo14923d2 = composer.mo14923d();
        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer, companion);
        Function0 function0M19969a2 = companion3.m19969a();
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.m14893c();
        }
        composer.mo14928i();
        if (composer.getInserting()) {
            composer.mo14915R(function0M19969a2);
        } else {
            composer.mo14924e();
        }
        Composer composerM15873a2 = Updater.m15873a(composer);
        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
        Function2 function2M19970b2 = companion3.m19970b();
        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
        }
        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
        TextKt.m10467c(str10, boxScopeInstance.mo5089a(SizeKt.m5462h(PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), 0.0f, 1, null), companion2.m16916h()), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j8, TextUnitKt.m23667f(18), new FontWeight(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23667f(24), null, null, null, 0, 0, null, 16646136, null), composer, 0, 0, 65532);
        FixedScale fixedScaleM19624f = ContentScale.INSTANCE.m19624f();
        Modifier modifierM5391i = PaddingKt.m5391i(PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), C1840Dp.m23553h(1));
        composer.mo14936q(2018539114);
        Modifier modifierM16932c = ComposedModifierKt.m16932c(modifierM5391i, null, new Function3<Modifier, Composer, Integer, Modifier>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$BooksImportScreen$1$invoke$lambda$4$lambda$0$$inlined$clickable$1
            /* JADX INFO: renamed from: b */
            public final Modifier m103673b(Modifier composed, Composer composer2, int i4) {
                Intrinsics.m151744j(composed, "$this$composed");
                composer2.mo14936q(-760989790);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-760989790, i4, -1, "com.kursx.smartbook.ui.clickable.<anonymous> (Extensions.kt:25)");
                }
                IndicationNodeFactory indicationNodeFactoryM12529c = RippleKt.m12529c(false, 0.0f, 0L, 7, null);
                composer2.mo14936q(-2104082088);
                Object objMo14909L = composer2.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composer2.mo14902E(objMo14909L);
                }
                composer2.mo14933n();
                final Function0 function6 = function5;
                Modifier modifierM3945a = ClickableKt.m3945a(composed, (MutableInteractionSource) objMo14909L, indicationNodeFactoryM12529c, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, new Function0<Unit>() { // from class: com.kursx.smartbook.imports.BooksImportScreenKt$BooksImportScreen$1$invoke$lambda$4$lambda$0$$inlined$clickable$1.1
                    /* JADX INFO: renamed from: b */
                    public final void m103674b() {
                        function6.invoke();
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m103674b();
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
                return m103673b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        }, 1, null);
        composer.mo14933n();
        ImageKt.m4091a(painter7, str11, boxScopeInstance.mo5089a(modifierM16932c, companion2.m16914f()), null, fixedScaleM19624f, 0.0f, null, composer, 24576, 104);
        composer.mo14926g();
        SpacersKt.m111133e(16, composer, 6);
        BooksImportScreenKt.m103658k(painter, painter2, j3, j4, j5, str, str2, f4, function1, PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), composer, DriveFile.MODE_READ_WRITE, 0);
        SpacersKt.m111133e(16, composer, 6);
        TextKt.m10467c(str3, PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j6, TextUnitKt.m23667f(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23665d(19.6d), null, null, null, 0, 0, null, 16646140, null), composer, 48, 0, 65532);
        SpacersKt.m111133e(4, composer, 6);
        TextKt.m10467c(str4, PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j5, TextUnitKt.m23667f(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23665d(16.8d), null, null, null, 0, 0, null, 16646140, null), composer, 48, 0, 65532);
        SpacersKt.m111133e(12, composer, 6);
        TextKt.m10467c(str5, PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(j6, TextUnitKt.m23667f(14), new FontWeight(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.m23665d(19.6d), null, null, null, 0, 0, null, 16646136, null), composer, 48, 0, 65532);
        SpacersKt.m111133e(8, composer, 6);
        composer.mo14936q(9116277);
        boolean zMo14911N = composer.mo14911N(map) | composer.mo14941v(j4) | composer.mo14941v(j7);
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function1() { // from class: com.kursx.smartbook.imports.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BooksImportScreenKt$BooksImportScreen$1.m103670f(map, j4, j7, (LazyListScope) obj);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        composer.mo14933n();
        LazyDslKt.m5704d(null, null, null, false, null, null, null, false, (Function1) objMo14909L, composer, 0, 255);
        SpacersKt.m111133e(16, composer, 6);
        LinesKt.m111090c(PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), composer, 6, 0);
        SpacersKt.m111133e(8, composer, 6);
        BooksImportScreenKt.m103656i(painter3, str6, j8, j5, function0, PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), null, composer, 196608, 64);
        BooksImportScreenKt.m103656i(painter4, str7, j8, j5, function2, PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), "(txt)", composer, 1769472, 0);
        BooksImportScreenKt.m103656i(painter5, (String) CollectionsKt.m151148u0(StringsKt.m157995O0(str8, new String[]{" ("}, false, 0, 6, null)), j8, j5, function3, PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), "(" + CollectionsKt.m151093G0(StringsKt.m157995O0(str8, new String[]{" ("}, false, 0, 6, null)), composer, 196608, 0);
        BooksImportScreenKt.m103656i(painter6, str9, j8, j5, function4, PaddingKt.m5395m(companion, 0.0f, 0.0f, C1840Dp.m23553h(f3), 0.0f, 11, null), null, composer, 196608, 64);
        composer.mo14926g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        m103671c((Composer) obj, ((Number) obj2).intValue());
        return Unit.f175455a;
    }
}
