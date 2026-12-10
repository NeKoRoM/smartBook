package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class ReflectJavaWildcardType extends ReflectJavaType implements JavaWildcardType {

    /* JADX INFO: renamed from: b */
    private final WildcardType f177245b;

    /* JADX INFO: renamed from: c */
    private final Collection f177246c;

    /* JADX INFO: renamed from: d */
    private final boolean f177247d;

    public ReflectJavaWildcardType(WildcardType reflectType) {
        Intrinsics.m151744j(reflectType, "reflectType");
        this.f177245b = reflectType;
        this.f177246c = CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType
    /* JADX INFO: renamed from: N */
    public boolean mo153306N() {
        Type[] upperBounds = mo153238P().getUpperBounds();
        Intrinsics.m151743i(upperBounds, "reflectType.upperBounds");
        return !Intrinsics.m151739e(ArraysKt.m150996q0(upperBounds), Object.class);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType mo153309r() {
        Type[] upperBounds = mo153238P().getUpperBounds();
        Type[] lowerBounds = mo153238P().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + mo153238P());
        }
        if (lowerBounds.length == 1) {
            ReflectJavaType.Factory factory = ReflectJavaType.f177239a;
            Intrinsics.m151743i(lowerBounds, "lowerBounds");
            Object objF1 = ArraysKt.m150975f1(lowerBounds);
            Intrinsics.m151743i(objF1, "lowerBounds.single()");
            return factory.m153302a((Type) objF1);
        }
        if (upperBounds.length == 1) {
            Intrinsics.m151743i(upperBounds, "upperBounds");
            Type ub = (Type) ArraysKt.m150975f1(upperBounds);
            if (!Intrinsics.m151739e(ub, Object.class)) {
                ReflectJavaType.Factory factory2 = ReflectJavaType.f177239a;
                Intrinsics.m151743i(ub, "ub");
                return factory2.m153302a(ub);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public WildcardType mo153238P() {
        return this.f177245b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public Collection getAnnotations() {
        return this.f177246c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: w */
    public boolean mo153241w() {
        return this.f177247d;
    }
}
