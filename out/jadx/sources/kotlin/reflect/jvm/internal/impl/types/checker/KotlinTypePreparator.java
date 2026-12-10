package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerValueTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class KotlinTypePreparator extends AbstractTypePreparator {

    /* JADX INFO: loaded from: classes.dex */
    public static final class Default extends KotlinTypePreparator {

        /* JADX INFO: renamed from: a */
        public static final Default f179910a = new Default();

        private Default() {
        }
    }

    /* JADX INFO: renamed from: c */
    private final SimpleType m157494c(SimpleType simpleType) {
        KotlinType type;
        TypeConstructor typeConstructorMo156539J0 = simpleType.mo156539J0();
        IntersectionTypeConstructor intersectionTypeConstructorM157214m = null;
        unwrappedTypeMo157219M0 = null;
        UnwrappedType unwrappedTypeMo157219M0 = null;
        if (typeConstructorMo156539J0 instanceof CapturedTypeConstructorImpl) {
            CapturedTypeConstructorImpl capturedTypeConstructorImpl = (CapturedTypeConstructorImpl) typeConstructorMo156539J0;
            TypeProjection typeProjectionMo156543c = capturedTypeConstructorImpl.mo156543c();
            if (typeProjectionMo156543c.mo157264c() != Variance.IN_VARIANCE) {
                typeProjectionMo156543c = null;
            }
            if (typeProjectionMo156543c != null && (type = typeProjectionMo156543c.getType()) != null) {
                unwrappedTypeMo157219M0 = type.mo157219M0();
            }
            UnwrappedType unwrappedType = unwrappedTypeMo157219M0;
            if (capturedTypeConstructorImpl.m156545g() == null) {
                TypeProjection typeProjectionMo156543c2 = capturedTypeConstructorImpl.mo156543c();
                Collection collectionMo152897i = capturedTypeConstructorImpl.mo152897i();
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collectionMo152897i, 10));
                Iterator it = collectionMo152897i.iterator();
                while (it.hasNext()) {
                    arrayList.add(((KotlinType) it.next()).mo157219M0());
                }
                capturedTypeConstructorImpl.m156547j(new NewCapturedTypeConstructor(typeProjectionMo156543c2, arrayList, null, 4, null));
            }
            CaptureStatus captureStatus = CaptureStatus.FOR_SUBTYPING;
            NewCapturedTypeConstructor newCapturedTypeConstructorM156545g = capturedTypeConstructorImpl.m156545g();
            Intrinsics.m151741g(newCapturedTypeConstructorM156545g);
            return new NewCapturedType(captureStatus, newCapturedTypeConstructorM156545g, unwrappedType, simpleType.mo156538I0(), simpleType.mo153952K0(), false, 32, null);
        }
        boolean z2 = false;
        if (typeConstructorMo156539J0 instanceof IntegerValueTypeConstructor) {
            Collection collectionMo152897i2 = ((IntegerValueTypeConstructor) typeConstructorMo156539J0).mo152897i();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(collectionMo152897i2, 10));
            Iterator it2 = collectionMo152897i2.iterator();
            while (it2.hasNext()) {
                KotlinType kotlinTypeM157401p = TypeUtils.m157401p((KotlinType) it2.next(), simpleType.mo153952K0());
                Intrinsics.m151743i(kotlinTypeM157401p, "makeNullableAsSpecified(it, type.isMarkedNullable)");
                arrayList2.add(kotlinTypeM157401p);
            }
            return KotlinTypeFactory.m157230k(simpleType.mo156538I0(), new IntersectionTypeConstructor(arrayList2), CollectionsKt.m151042n(), false, simpleType.mo153889q());
        }
        if (!(typeConstructorMo156539J0 instanceof IntersectionTypeConstructor) || !simpleType.mo153952K0()) {
            return simpleType;
        }
        IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) typeConstructorMo156539J0;
        Collection collectionMo152897i3 = intersectionTypeConstructor.mo152897i();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(collectionMo152897i3, 10));
        Iterator it3 = collectionMo152897i3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(TypeUtilsKt.m157622w((KotlinType) it3.next()));
            z2 = true;
        }
        if (z2) {
            KotlinType kotlinTypeM157211h = intersectionTypeConstructor.m157211h();
            intersectionTypeConstructorM157214m = new IntersectionTypeConstructor(arrayList3).m157214m(kotlinTypeM157211h != null ? TypeUtilsKt.m157622w(kotlinTypeM157211h) : null);
        }
        if (intersectionTypeConstructorM157214m != null) {
            intersectionTypeConstructor = intersectionTypeConstructorM157214m;
        }
        return intersectionTypeConstructor.m157210g();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnwrappedType mo157159a(KotlinTypeMarker type) {
        UnwrappedType unwrappedTypeM157223d;
        Intrinsics.m151744j(type, "type");
        if (!(type instanceof KotlinType)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        UnwrappedType unwrappedTypeMo157219M0 = ((KotlinType) type).mo157219M0();
        if (unwrappedTypeMo157219M0 instanceof SimpleType) {
            unwrappedTypeM157223d = m157494c((SimpleType) unwrappedTypeMo157219M0);
        } else {
            if (!(unwrappedTypeMo157219M0 instanceof FlexibleType)) {
                throw new NoWhenBranchMatchedException();
            }
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeMo157219M0;
            SimpleType simpleTypeM157494c = m157494c(flexibleType.m157194R0());
            SimpleType simpleTypeM157494c2 = m157494c(flexibleType.m157195S0());
            unwrappedTypeM157223d = (simpleTypeM157494c == flexibleType.m157194R0() && simpleTypeM157494c2 == flexibleType.m157195S0()) ? unwrappedTypeMo157219M0 : KotlinTypeFactory.m157223d(simpleTypeM157494c, simpleTypeM157494c2);
        }
        return TypeWithEnhancementKt.m157413c(unwrappedTypeM157223d, unwrappedTypeMo157219M0, new KotlinTypePreparator$prepareType$1(this));
    }
}
