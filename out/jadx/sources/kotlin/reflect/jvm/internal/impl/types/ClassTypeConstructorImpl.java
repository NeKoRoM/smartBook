package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes7.dex */
public class ClassTypeConstructorImpl extends AbstractClassTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: d */
    private final ClassDescriptor f179765d;

    /* JADX INFO: renamed from: e */
    private final List f179766e;

    /* JADX INFO: renamed from: f */
    private final Collection f179767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassTypeConstructorImpl(ClassDescriptor classDescriptor, List list, Collection collection, StorageManager storageManager) {
        super(storageManager);
        if (classDescriptor == null) {
            m157169v(0);
        }
        if (list == null) {
            m157169v(1);
        }
        if (collection == null) {
            m157169v(2);
        }
        if (storageManager == null) {
            m157169v(3);
        }
        this.f179765d = classDescriptor;
        this.f179766e = Collections.unmodifiableList(new ArrayList(list));
        this.f179767f = Collections.unmodifiableCollection(collection);
    }

    /* JADX INFO: renamed from: v */
    private static /* synthetic */ void m157169v(int i3) {
        String str = (i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i3 == 4) {
            objArr[1] = "getParameters";
        } else if (i3 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i3 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i3 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i3 != 4 && i3 != 5 && i3 != 6 && i3 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 4 && i3 != 5 && i3 != 6 && i3 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: e */
    public boolean mo152539e() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public List getParameters() {
        List list = this.f179766e;
        if (list == null) {
            m157169v(4);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    /* JADX INFO: renamed from: l */
    protected Collection mo152540l() {
        Collection collection = this.f179767f;
        if (collection == null) {
            m157169v(6);
        }
        return collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    /* JADX INFO: renamed from: q */
    protected SupertypeLoopChecker mo152541q() {
        SupertypeLoopChecker.EMPTY empty = SupertypeLoopChecker.EMPTY.f176802a;
        if (empty == null) {
            m157169v(7);
        }
        return empty;
    }

    public String toString() {
        return DescriptorUtils.m156365m(this.f179765d).m155643b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: w */
    public ClassDescriptor mo152538d() {
        ClassDescriptor classDescriptor = this.f179765d;
        if (classDescriptor == null) {
            m157169v(5);
        }
        return classDescriptor;
    }
}
