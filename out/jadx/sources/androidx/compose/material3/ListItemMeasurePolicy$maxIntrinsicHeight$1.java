package androidx.compose.material3;

import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
/* synthetic */ class ListItemMeasurePolicy$maxIntrinsicHeight$1 extends FunctionReferenceImpl implements Function2<IntrinsicMeasurable, Integer, Integer> {

    /* JADX INFO: renamed from: b */
    public static final ListItemMeasurePolicy$maxIntrinsicHeight$1 f18398b = new ListItemMeasurePolicy$maxIntrinsicHeight$1();

    ListItemMeasurePolicy$maxIntrinsicHeight$1() {
        super(2, IntrinsicMeasurable.class, "maxIntrinsicHeight", "maxIntrinsicHeight(I)I", 0);
    }

    /* JADX INFO: renamed from: M */
    public final Integer m11987M(IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return Integer.valueOf(intrinsicMeasurable.mo19633I(i3));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m11987M((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
    }
}
