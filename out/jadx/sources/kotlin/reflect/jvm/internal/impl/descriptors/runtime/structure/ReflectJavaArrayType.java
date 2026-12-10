package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;

/* JADX INFO: loaded from: classes4.dex */
public final class ReflectJavaArrayType extends ReflectJavaType implements JavaArrayType {

    /* JADX INFO: renamed from: b */
    private final Type f177213b;

    /* JADX INFO: renamed from: c */
    private final ReflectJavaType f177214c;

    /* JADX INFO: renamed from: d */
    private final Collection f177215d;

    /* JADX INFO: renamed from: e */
    private final boolean f177216e;

    public ReflectJavaArrayType(Type reflectType) {
        ReflectJavaType reflectJavaTypeM153302a;
        Intrinsics.m151744j(reflectType, "reflectType");
        this.f177213b = reflectType;
        Type typeMo153238P = mo153238P();
        if (!(typeMo153238P instanceof GenericArrayType)) {
            if (typeMo153238P instanceof Class) {
                Class cls = (Class) typeMo153238P;
                if (cls.isArray()) {
                    ReflectJavaType.Factory factory = ReflectJavaType.f177239a;
                    Class<?> componentType = cls.getComponentType();
                    Intrinsics.m151743i(componentType, "getComponentType()");
                    reflectJavaTypeM153302a = factory.m153302a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + mo153238P().getClass() + "): " + mo153238P());
        }
        ReflectJavaType.Factory factory2 = ReflectJavaType.f177239a;
        Type genericComponentType = ((GenericArrayType) typeMo153238P).getGenericComponentType();
        Intrinsics.m151743i(genericComponentType, "genericComponentType");
        reflectJavaTypeM153302a = factory2.m153302a(genericComponentType);
        this.f177214c = reflectJavaTypeM153302a;
        this.f177215d = CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    /* JADX INFO: renamed from: P */
    protected Type mo153238P() {
        return this.f177213b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType mo153240n() {
        return this.f177214c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public Collection getAnnotations() {
        return this.f177215d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: w */
    public boolean mo153241w() {
        return this.f177216e;
    }
}
