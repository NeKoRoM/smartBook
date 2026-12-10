package kotlin.reflect.jvm.internal.impl.builtins;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.MutableClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class SuspendFunctionTypesKt {

    /* JADX INFO: renamed from: a */
    private static final MutableClassDescriptor f176587a;

    static {
        EmptyPackageFragmentDescriptor emptyPackageFragmentDescriptor = new EmptyPackageFragmentDescriptor(ErrorUtils.f180078a.m157586i(), StandardNames.f176485n);
        ClassKind classKind = ClassKind.INTERFACE;
        Name nameM155636g = StandardNames.f176488q.m155636g();
        SourceElement sourceElement = SourceElement.f176800a;
        StorageManager storageManager = LockBasedStorageManager.f179697e;
        MutableClassDescriptor mutableClassDescriptor = new MutableClassDescriptor(emptyPackageFragmentDescriptor, classKind, false, false, nameM155636g, sourceElement, storageManager);
        mutableClassDescriptor.m153050I0(Modality.ABSTRACT);
        mutableClassDescriptor.m153052K0(DescriptorVisibilities.f176746e);
        mutableClassDescriptor.m153051J0(CollectionsKt.m151033e(TypeParameterDescriptorImpl.m153137N0(mutableClassDescriptor, Annotations.f176841A8.m152862b(), false, Variance.IN_VARIANCE, Name.m155663g(RequestConfiguration.MAX_AD_CONTENT_RATING_T), 0, storageManager)));
        mutableClassDescriptor.m153048G0();
        f176587a = mutableClassDescriptor;
    }

    /* JADX INFO: renamed from: a */
    public static final SimpleType m152490a(KotlinType suspendFunType) {
        Intrinsics.m151744j(suspendFunType, "suspendFunType");
        FunctionTypesKt.m152372q(suspendFunType);
        KotlinBuiltIns kotlinBuiltInsM157608i = TypeUtilsKt.m157608i(suspendFunType);
        Annotations annotations = suspendFunType.getAnnotations();
        KotlinType kotlinTypeM152365j = FunctionTypesKt.m152365j(suspendFunType);
        List listM152360e = FunctionTypesKt.m152360e(suspendFunType);
        List listM152367l = FunctionTypesKt.m152367l(suspendFunType);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM152367l, 10));
        Iterator it = listM152367l.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        TypeAttributes typeAttributesM157306h = TypeAttributes.f179844c.m157306h();
        TypeConstructor typeConstructorMo152527m = f176587a.mo152527m();
        Intrinsics.m151743i(typeConstructorMo152527m, "FAKE_CONTINUATION_CLASS_DESCRIPTOR.typeConstructor");
        List listU0 = CollectionsKt.m151107U0(arrayList, KotlinTypeFactory.m157229j(typeAttributesM157306h, typeConstructorMo152527m, CollectionsKt.m151033e(TypeUtilsKt.m157600a(FunctionTypesKt.m152366k(suspendFunType))), false, null, 16, null));
        SimpleType simpleTypeM152426I = TypeUtilsKt.m157608i(suspendFunType).m152426I();
        Intrinsics.m151743i(simpleTypeM152426I, "suspendFunType.builtIns.nullableAnyType");
        return FunctionTypesKt.m152357b(kotlinBuiltInsM157608i, annotations, kotlinTypeM152365j, listM152360e, listU0, null, simpleTypeM152426I, (128 & 128) != 0 ? false : false).mo153881N0(suspendFunType.mo153952K0());
    }
}
