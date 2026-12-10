package androidx.compose.p005ui.layout;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.layout.e */
/* JADX INFO: loaded from: classes13.dex */
public abstract /* synthetic */ class AbstractC1627e {
    /* JADX INFO: renamed from: a */
    public static MeasureResult m19871a(MeasureScope measureScope, int i3, int i4, Map map, Function1 function1) {
        return measureScope.mo6276I1(i3, i4, map, null, function1);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ MeasureResult m19872b(MeasureScope measureScope, int i3, int i4, Map map, Function1 function1, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i5 & 4) != 0) {
            map = MapsKt.m151206k();
        }
        return measureScope.mo6278o1(i3, i4, map, function1);
    }
}
