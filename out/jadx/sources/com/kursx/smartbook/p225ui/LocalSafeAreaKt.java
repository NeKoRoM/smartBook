package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/foundation/layout/PaddingValues;", "a", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalSafeArea", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalSafeArea", "ui_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LocalSafeAreaKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f121307a = CompositionLocalKt.m15172e(null, new Function0() { // from class: com.kursx.smartbook.ui.w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LocalSafeAreaKt.m111095b();
        }
    }, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final PaddingValues m111095b() {
        return PaddingKt.m5383a(C1840Dp.m23553h(0));
    }
}
