package androidx.compose.material3;

import androidx.compose.p005ui.layout.IntrinsicMeasurable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
/* synthetic */ class ListItemMeasurePolicy$minIntrinsicHeight$1 extends FunctionReferenceImpl implements Function2<IntrinsicMeasurable, Integer, Integer> {

    /* JADX INFO: renamed from: b */
    public static final ListItemMeasurePolicy$minIntrinsicHeight$1 f18400b = new ListItemMeasurePolicy$minIntrinsicHeight$1();

    ListItemMeasurePolicy$minIntrinsicHeight$1() {
        super(2, IntrinsicMeasurable.class, "minIntrinsicHeight", "minIntrinsicHeight(I)I", 0);
    }

    /* JADX INFO: renamed from: M */
    public final Integer m11989M(IntrinsicMeasurable intrinsicMeasurable, int i3) {
        return Integer.valueOf(intrinsicMeasurable.mo19634W(i3));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m11989M((IntrinsicMeasurable) obj, ((Number) obj2).intValue());
    }
}
