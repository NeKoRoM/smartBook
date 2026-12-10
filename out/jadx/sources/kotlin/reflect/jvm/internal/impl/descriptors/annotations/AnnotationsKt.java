package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class AnnotationsKt {
    /* JADX INFO: renamed from: a */
    public static final Annotations m152866a(Annotations first, Annotations second) {
        Intrinsics.m151744j(first, "first");
        Intrinsics.m151744j(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new CompositeAnnotations(first, second);
    }
}
