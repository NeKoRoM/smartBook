package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class ValueClassRepresentation<Type extends SimpleTypeMarker> {
    private ValueClassRepresentation() {
    }

    public /* synthetic */ ValueClassRepresentation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract List mo152763a();

    /* JADX INFO: renamed from: b */
    public final ValueClassRepresentation m152832b(Function1 transform) {
        Intrinsics.m151744j(transform, "transform");
        if (this instanceof InlineClassRepresentation) {
            InlineClassRepresentation inlineClassRepresentation = (InlineClassRepresentation) this;
            return new InlineClassRepresentation(inlineClassRepresentation.m152764c(), (SimpleTypeMarker) transform.invoke(inlineClassRepresentation.m152765d()));
        }
        if (!(this instanceof MultiFieldValueClassRepresentation)) {
            throw new NoWhenBranchMatchedException();
        }
        List<Pair> listMo152763a = mo152763a();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listMo152763a, 10));
        for (Pair pair : listMo152763a) {
            arrayList.add(TuplesKt.m150704a((Name) pair.getFirst(), transform.invoke((SimpleTypeMarker) pair.getSecond())));
        }
        return new MultiFieldValueClassRepresentation(arrayList);
    }
}
