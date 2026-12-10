package kotlin.reflect.jvm.internal.impl.types;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes8.dex */
public final class DefaultTypeAttributeTranslator implements TypeAttributeTranslator {

    /* JADX INFO: renamed from: a */
    public static final DefaultTypeAttributeTranslator f179769a = new DefaultTypeAttributeTranslator();

    private DefaultTypeAttributeTranslator() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator
    /* JADX INFO: renamed from: a */
    public TypeAttributes mo157172a(Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(annotations, "annotations");
        return annotations.isEmpty() ? TypeAttributes.f179844c.m157306h() : TypeAttributes.f179844c.m157305g(CollectionsKt.m151033e(new AnnotationsTypeAttribute(annotations)));
    }
}
