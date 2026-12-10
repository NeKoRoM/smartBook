package androidx.compose.p005ui.layout;

import com.applovin.sdk.AppLovinMediationProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
/* synthetic */ class AlignmentLineKt$LastBaseline$1 extends FunctionReferenceImpl implements Function2<Integer, Integer, Integer> {

    /* JADX INFO: renamed from: b */
    public static final AlignmentLineKt$LastBaseline$1 f27989b = new AlignmentLineKt$LastBaseline$1();

    AlignmentLineKt$LastBaseline$1() {
        super(2, MathKt.class, AppLovinMediationProvider.MAX, "max(II)I", 1);
    }

    /* JADX INFO: renamed from: M */
    public final Integer m19576M(int i3, int i4) {
        return Integer.valueOf(Math.max(i3, i4));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m19576M(((Number) obj).intValue(), ((Number) obj2).intValue());
    }
}
