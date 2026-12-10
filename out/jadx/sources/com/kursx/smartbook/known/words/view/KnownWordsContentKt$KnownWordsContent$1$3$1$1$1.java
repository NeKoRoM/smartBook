package com.kursx.smartbook.known.words.view;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.ExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class KnownWordsContentKt$KnownWordsContent$1$3$1$1$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Colors f110909b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ boolean f110910c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function1 f110911d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ String f110912f;

    KnownWordsContentKt$KnownWordsContent$1$3$1$1$1(Colors colors, boolean z2, Function1 function1, String str) {
        this.f110909b = colors;
        this.f110910c = z2;
        this.f110911d = function1;
        this.f110912f = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m103909f(boolean z2, Function1 function1, String str) {
        if (!z2) {
            function1.invoke(str);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m103910c(LazyItemScope item, Composer composer, int i3) {
        Intrinsics.m151744j(item, "$this$item");
        if ((i3 & 17) == 16 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1837721824, i3, -1, "com.kursx.smartbook.known.words.view.KnownWordsContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (KnownWordsContent.kt:90)");
        }
        long jM23667f = TextUnitKt.m23667f(14);
        long jM23667f2 = TextUnitKt.m23667f(16);
        long strongGrayTextColor = this.f110909b.getStrongGrayTextColor();
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM5462h = SizeKt.m5462h(companion, 0.0f, 1, null);
        composer.mo14936q(-1489475803);
        boolean zMo14938s = composer.mo14938s(this.f110910c) | composer.mo14935p(this.f110911d) | composer.mo14935p(this.f110912f);
        final boolean z2 = this.f110910c;
        final Function1 function1 = this.f110911d;
        final String str = this.f110912f;
        Object objMo14909L = composer.mo14909L();
        if (zMo14938s || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0() { // from class: com.kursx.smartbook.known.words.view.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return KnownWordsContentKt$KnownWordsContent$1$3$1$1$1.m103909f(z2, function1, str);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        composer.mo14933n();
        TextKt.m13179c(this.f110912f, PaddingKt.m5392j(ExtensionsKt.m111051a(modifierM5462h, (Function0) objMo14909L, composer, 6), C1840Dp.m23553h(4), C1840Dp.m23553h(16)), strongGrayTextColor, jM23667f, null, null, null, 0L, null, null, jM23667f2, 0, false, 0, 0, null, null, composer, 3072, 6, 130032);
        BoxKt.m5073a(BackgroundKt.m3852b(SizeKt.m5463i(SizeKt.m5462h(companion, 0.0f, 1, null), C1840Dp.m23553h((float) 0.5d)), this.f110909b.getLine(), null, 2, null), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m103910c((LazyItemScope) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
