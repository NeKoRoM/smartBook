package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes2.dex */
public final class ReflectJavaPrimitiveType extends ReflectJavaType implements JavaPrimitiveType {

    /* JADX INFO: renamed from: b */
    private final Class f177235b;

    /* JADX INFO: renamed from: c */
    private final Collection f177236c;

    /* JADX INFO: renamed from: d */
    private final boolean f177237d;

    public ReflectJavaPrimitiveType(Class reflectType) {
        Intrinsics.m151744j(reflectType, "reflectType");
        this.f177235b = reflectType;
        this.f177236c = CollectionsKt.m151042n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public Class mo153238P() {
        return this.f177235b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public Collection getAnnotations() {
        return this.f177236c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType
    public PrimitiveType getType() {
        if (Intrinsics.m151739e(mo153238P(), Void.TYPE)) {
            return null;
        }
        return JvmPrimitiveType.m156663b(mo153238P().getName()).m156667g();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* JADX INFO: renamed from: w */
    public boolean mo153241w() {
        return this.f177237d;
    }
}
