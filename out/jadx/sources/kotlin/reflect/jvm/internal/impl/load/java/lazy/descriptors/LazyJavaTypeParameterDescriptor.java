package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class LazyJavaTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* JADX INFO: renamed from: m */
    private final LazyJavaResolverContext f177699m;

    /* JADX INFO: renamed from: n */
    private final JavaTypeParameter f177700n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaTypeParameterDescriptor(LazyJavaResolverContext c3, JavaTypeParameter javaTypeParameter, int i3, DeclarationDescriptor containingDeclaration) {
        super(c3.m153626e(), containingDeclaration, new LazyJavaAnnotations(c3, javaTypeParameter, false, 4, null), javaTypeParameter.getName(), Variance.INVARIANT, false, i3, SourceElement.f176800a, c3.m153622a().m153607v());
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(javaTypeParameter, "javaTypeParameter");
        Intrinsics.m151744j(containingDeclaration, "containingDeclaration");
        this.f177699m = c3;
        this.f177700n = javaTypeParameter;
    }

    /* JADX INFO: renamed from: I0 */
    private final List m153833I0() {
        Collection upperBounds = this.f177700n.getUpperBounds();
        if (upperBounds.isEmpty()) {
            SimpleType simpleTypeM152443i = this.f177699m.m153625d().mo152775o().m152443i();
            Intrinsics.m151743i(simpleTypeM152443i, "c.module.builtIns.anyType");
            SimpleType simpleTypeM152426I = this.f177699m.m153625d().mo152775o().m152426I();
            Intrinsics.m151743i(simpleTypeM152426I, "c.module.builtIns.nullableAnyType");
            return CollectionsKt.m151033e(KotlinTypeFactory.m157223d(simpleTypeM152443i, simpleTypeM152426I));
        }
        Collection collection = upperBounds;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f177699m.m153628g().m153865o((JavaClassifierType) it.next(), JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, false, false, this, 3, null)));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: E0 */
    protected List mo152900E0(List bounds) {
        Intrinsics.m151744j(bounds, "bounds");
        return this.f177699m.m153622a().m153603r().m154009i(this, bounds, this.f177699m);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: G0 */
    protected void mo152901G0(KotlinType type) {
        Intrinsics.m151744j(type, "type");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: H0 */
    protected List mo152902H0() {
        return m153833I0();
    }
}
