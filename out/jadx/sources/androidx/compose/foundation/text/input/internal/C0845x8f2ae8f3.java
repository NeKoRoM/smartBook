package androidx.compose.foundation.text.input.internal;

import androidx.compose.p005ui.graphics.Matrix;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
/* synthetic */ class C0845x8f2ae8f3 extends FunctionReferenceImpl implements Function1<Matrix, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode f10637b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0845x8f2ae8f3(LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode legacyPlatformTextInputNode) {
        super(1, Intrinsics.Kotlin.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.f10637b = legacyPlatformTextInputNode;
    }

    /* JADX INFO: renamed from: M */
    public final void m7568M(float[] fArr) {
        AndroidLegacyPlatformTextInputServiceAdapter.m7556r(this.f10637b, fArr);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m7568M(((Matrix) obj).getValues());
        return Unit.f175455a;
    }
}
