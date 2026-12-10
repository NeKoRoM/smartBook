package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuDefaults;
import androidx.compose.material3.TextKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class DropDownKt$DropDown$1$3$2 implements Function3<ColumnScope, Composer, Integer, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ List f121262b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function1 f121263c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Colors f121264d;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ Function1 f121265f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableState f121266g;

    DropDownKt$DropDown$1$3$2(List list, Function1 function1, Colors colors, Function1 function2, MutableState mutableState) {
        this.f121262b = list;
        this.f121263c = function1;
        this.f121264d = colors;
        this.f121265f = function2;
        this.f121266g = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m111048f(Function1 function1, Object obj, MutableState mutableState) {
        DropDownKt.m111043g(mutableState, false);
        function1.invoke(obj);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public final void m111049c(ColumnScope DropdownMenu, Composer composer, int i3) {
        Intrinsics.m151744j(DropdownMenu, "$this$DropdownMenu");
        if ((i3 & 17) == 16 && composer.mo14921b()) {
            composer.mo14930k();
            return;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1173005480, i3, -1, "com.kursx.smartbook.ui.DropDown.<anonymous>.<anonymous>.<anonymous> (DropDown.kt:104)");
        }
        for (final Object obj : this.f121262b) {
            final Function1 function1 = this.f121265f;
            final Colors colors = this.f121264d;
            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(500759050, true, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.ui.DropDownKt$DropDown$1$3$2.1
                /* JADX INFO: renamed from: b */
                public final void m111050b(Composer composer2, int i4) {
                    if ((i4 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(500759050, i4, -1, "com.kursx.smartbook.ui.DropDown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DropDown.kt:107)");
                    }
                    TextKt.m13179c((String) function1.invoke(obj), PaddingKt.m5393k(Modifier.INSTANCE, C1840Dp.m23553h(12), 0.0f, 2, null), colors.getFigmaText(), TextUnitKt.m23667f(14), null, null, null, 0L, null, null, TextUnitKt.m23667f(22), 0, false, 0, 0, null, null, composer2, 3120, 6, 130032);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m111050b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composer, 54);
            composer.mo14936q(823571602);
            boolean zMo14935p = composer.mo14935p(this.f121263c) | composer.mo14911N(obj);
            final Function1 function2 = this.f121263c;
            final MutableState mutableState = this.f121266g;
            Object objMo14909L = composer.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function0() { // from class: com.kursx.smartbook.ui.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DropDownKt$DropDown$1$3$2.m111048f(function2, obj, mutableState);
                    }
                };
                composer.mo14902E(objMo14909L);
            }
            composer.mo14933n();
            AndroidMenu_androidKt.m10765d(composableLambdaM16516e, (Function0) objMo14909L, null, null, null, false, MenuDefaults.f18435a.m12037h(this.f121264d.getFigmaText(), 0L, 0L, 0L, 0L, 0L, composer, MenuDefaults.f18439e << 18, 62), null, null, composer, 6, 444);
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m111049c((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
        return Unit.f175455a;
    }
}
