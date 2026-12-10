package androidx.work;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/work/OverwritingInputMerger;", "Landroidx/work/InputMerger;", "<init>", "()V", "", "Landroidx/work/Data;", "inputs", "a", "(Ljava/util/List;)Landroidx/work/Data;", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class OverwritingInputMerger extends InputMerger {
    @Override // androidx.work.InputMerger
    /* JADX INFO: renamed from: a */
    public Data mo41816a(List inputs) throws Throwable {
        Intrinsics.m151744j(inputs, "inputs");
        Data.Builder builder = new Data.Builder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = inputs.iterator();
        while (it.hasNext()) {
            Map mapM41877j = ((Data) it.next()).m41877j();
            Intrinsics.m151743i(mapM41877j, "input.keyValueMap");
            linkedHashMap.putAll(mapM41877j);
        }
        builder.m41883d(linkedHashMap);
        Data dataM41880a = builder.m41880a();
        Intrinsics.m151743i(dataM41880a, "output.build()");
        return dataM41880a;
    }
}
