package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.IndexedParametersSubstitution;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.Variance;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class CapturedTypeConstructorKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final TypeProjection m156549b(final TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null || typeProjection.mo157264c() == Variance.INVARIANT) {
            return typeProjection;
        }
        if (typeParameterDescriptor.mo152677j() != typeProjection.mo157264c()) {
            return new TypeProjectionImpl(m156550c(typeProjection));
        }
        if (!typeProjection.mo157263b()) {
            return new TypeProjectionImpl(typeProjection.getType());
        }
        StorageManager NO_LOCKS = LockBasedStorageManager.f179697e;
        Intrinsics.m151743i(NO_LOCKS, "NO_LOCKS");
        return new TypeProjectionImpl(new LazyWrappedType(NO_LOCKS, new Function0<KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt$createCapturedIfNeeded$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KotlinType invoke() {
                KotlinType type = typeProjection.getType();
                Intrinsics.m151743i(type, "this@createCapturedIfNeeded.type");
                return type;
            }
        }));
    }

    /* JADX INFO: renamed from: c */
    public static final KotlinType m156550c(TypeProjection typeProjection) {
        Intrinsics.m151744j(typeProjection, "typeProjection");
        return new CapturedType(typeProjection, null, false, null, 14, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m156551d(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return kotlinType.mo156539J0() instanceof CapturedTypeConstructor;
    }

    /* JADX INFO: renamed from: e */
    public static final TypeSubstitution m156552e(final TypeSubstitution typeSubstitution, final boolean z2) {
        Intrinsics.m151744j(typeSubstitution, "<this>");
        if (!(typeSubstitution instanceof IndexedParametersSubstitution)) {
            return new DelegatedTypeSubstitution(typeSubstitution) { // from class: kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt$wrapWithCapturingSubstitution$2
                @Override // kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution, kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                /* JADX INFO: renamed from: b */
                public boolean mo156555b() {
                    return z2;
                }

                @Override // kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution, kotlin.reflect.jvm.internal.impl.types.TypeSubstitution
                /* JADX INFO: renamed from: e */
                public TypeProjection mo153873e(KotlinType key) {
                    Intrinsics.m151744j(key, "key");
                    TypeProjection typeProjectionMo153873e = super.mo153873e(key);
                    if (typeProjectionMo153873e == null) {
                        return null;
                    }
                    ClassifierDescriptor classifierDescriptorMo152538d = key.mo156539J0().mo152538d();
                    return CapturedTypeConstructorKt.m156549b(typeProjectionMo153873e, classifierDescriptorMo152538d instanceof TypeParameterDescriptor ? (TypeParameterDescriptor) classifierDescriptorMo152538d : null);
                }
            };
        }
        IndexedParametersSubstitution indexedParametersSubstitution = (IndexedParametersSubstitution) typeSubstitution;
        TypeParameterDescriptor[] typeParameterDescriptorArrM157207j = indexedParametersSubstitution.m157207j();
        List<Pair> listM1 = ArraysKt.m150947M1(indexedParametersSubstitution.m157206i(), indexedParametersSubstitution.m157207j());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM1, 10));
        for (Pair pair : listM1) {
            arrayList.add(m156549b((TypeProjection) pair.m150681e(), (TypeParameterDescriptor) pair.m150682f()));
        }
        return new IndexedParametersSubstitution(typeParameterDescriptorArrM157207j, (TypeProjection[]) arrayList.toArray(new TypeProjection[0]), z2);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ TypeSubstitution m156553f(TypeSubstitution typeSubstitution, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        return m156552e(typeSubstitution, z2);
    }
}
