package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.util.NullableArrayMapAccessor;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class AnnotationsTypeAttributeKt {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ KProperty[] f179763a = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151769d(AnnotationsTypeAttributeKt.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;"))};

    /* JADX INFO: renamed from: b */
    private static final ReadOnlyProperty f179764b;

    static {
        NullableArrayMapAccessor nullableArrayMapAccessorM157683c = TypeAttributes.f179844c.m157683c(Reflection.m151767b(AnnotationsTypeAttribute.class));
        Intrinsics.m151742h(nullableArrayMapAccessorM157683c, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f179764b = nullableArrayMapAccessorM157683c;
    }

    /* JADX INFO: renamed from: a */
    public static final Annotations m157167a(TypeAttributes typeAttributes) {
        Annotations annotationsM157165e;
        Intrinsics.m151744j(typeAttributes, "<this>");
        AnnotationsTypeAttribute annotationsTypeAttributeM157168b = m157168b(typeAttributes);
        return (annotationsTypeAttributeM157168b == null || (annotationsM157165e = annotationsTypeAttributeM157168b.m157165e()) == null) ? Annotations.f176841A8.m152862b() : annotationsM157165e;
    }

    /* JADX INFO: renamed from: b */
    public static final AnnotationsTypeAttribute m157168b(TypeAttributes typeAttributes) {
        Intrinsics.m151744j(typeAttributes, "<this>");
        return (AnnotationsTypeAttribute) f179764b.getValue(typeAttributes, f179763a[0]);
    }
}
