package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public class JavaAnnotationDescriptor implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ KProperty[] f177449f = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(JavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};

    /* JADX INFO: renamed from: a */
    private final FqName f177450a;

    /* JADX INFO: renamed from: b */
    private final SourceElement f177451b;

    /* JADX INFO: renamed from: c */
    private final NotNullLazyValue f177452c;

    /* JADX INFO: renamed from: d */
    private final JavaAnnotationArgument f177453d;

    /* JADX INFO: renamed from: e */
    private final boolean f177454e;

    public JavaAnnotationDescriptor(final LazyJavaResolverContext c3, JavaAnnotation javaAnnotation, FqName fqName) {
        SourceElement NO_SOURCE;
        Collection collectionMo153229k;
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(fqName, "fqName");
        this.f177450a = fqName;
        if (javaAnnotation == null || (NO_SOURCE = c3.m153622a().m153605t().mo153188a(javaAnnotation)) == null) {
            NO_SOURCE = SourceElement.f176800a;
            Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
        }
        this.f177451b = NO_SOURCE;
        this.f177452c = c3.m153626e().mo157058e(new Function0<SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor$type$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SimpleType invoke() {
                SimpleType simpleTypeMo152678r = c3.m153625d().mo152775o().m152449o(this.mo152850d()).mo152678r();
                Intrinsics.m151743i(simpleTypeMo152678r, "c.module.builtIns.getBui…qName(fqName).defaultType");
                return simpleTypeMo152678r;
            }
        });
        this.f177453d = (javaAnnotation == null || (collectionMo153229k = javaAnnotation.mo153229k()) == null) ? null : (JavaAnnotationArgument) CollectionsKt.m151150v0(collectionMo153229k);
        boolean z2 = false;
        if (javaAnnotation != null && javaAnnotation.mo153228j()) {
            z2 = true;
        }
        this.f177454e = z2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map mo152849a() {
        return MapsKt.m151206k();
    }

    /* JADX INFO: renamed from: b */
    protected final JavaAnnotationArgument m153524b() {
        return this.f177453d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public SimpleType getType() {
        return (SimpleType) StorageKt.m157096a(this.f177452c, this, f177449f[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo152850d() {
        return this.f177450a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: f */
    public SourceElement mo152851f() {
        return this.f177451b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor
    /* JADX INFO: renamed from: j */
    public boolean mo153526j() {
        return this.f177454e;
    }
}
