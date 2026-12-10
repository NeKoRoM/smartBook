package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractClassTypeConstructor extends AbstractTypeConstructor implements TypeConstructor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractClassTypeConstructor(StorageManager storageManager) {
        super(storageManager);
        if (storageManager == null) {
            m157104v(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX INFO: renamed from: v */
    private static /* synthetic */ void m157104v(int i3) {
        String str = (i3 == 1 || i3 == 3 || i3 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 1 || i3 == 3 || i3 == 4) ? 2 : 3];
        if (i3 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i3 == 2) {
            objArr[0] = "classifier";
        } else if (i3 == 3 || i3 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i3 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i3 == 3 || i3 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i3 != 1) {
            if (i3 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i3 != 3 && i3 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 3 && i3 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor
    /* JADX INFO: renamed from: h */
    protected boolean mo152907h(ClassifierDescriptor classifierDescriptor) {
        if (classifierDescriptor == null) {
            m157104v(2);
        }
        return (classifierDescriptor instanceof ClassDescriptor) && m157171f(mo152538d(), classifierDescriptor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    /* JADX INFO: renamed from: m */
    protected KotlinType mo152908m() {
        if (KotlinBuiltIns.m152412u0(mo152538d())) {
            return null;
        }
        return mo152898o().m152443i();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    /* JADX INFO: renamed from: n */
    protected Collection mo157105n(boolean z2) {
        DeclarationDescriptor declarationDescriptorMo152520b = mo152538d().mo152520b();
        if (!(declarationDescriptorMo152520b instanceof ClassDescriptor)) {
            List listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                m157104v(3);
            }
            return listEmptyList;
        }
        SmartList smartList = new SmartList();
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptorMo152520b;
        smartList.add(classDescriptor.mo152678r());
        ClassDescriptor classDescriptorMo152534s0 = classDescriptor.mo152534s0();
        if (z2 && classDescriptorMo152534s0 != null) {
            smartList.add(classDescriptorMo152534s0.mo152678r());
        }
        return smartList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo152898o() {
        KotlinBuiltIns kotlinBuiltInsM156621j = DescriptorUtilsKt.m156621j(mo152538d());
        if (kotlinBuiltInsM156621j == null) {
            m157104v(1);
        }
        return kotlinBuiltInsM156621j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public abstract ClassDescriptor mo152538d();
}
