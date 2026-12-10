package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ClassDescriptorBase extends AbstractClassDescriptor {

    /* JADX INFO: renamed from: h */
    private final DeclarationDescriptor f176957h;

    /* JADX INFO: renamed from: i */
    private final SourceElement f176958i;

    /* JADX INFO: renamed from: j */
    private final boolean f176959j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected ClassDescriptorBase(StorageManager storageManager, DeclarationDescriptor declarationDescriptor, Name name, SourceElement sourceElement, boolean z2) {
        super(storageManager, name);
        if (storageManager == null) {
            m152921p0(0);
        }
        if (declarationDescriptor == null) {
            m152921p0(1);
        }
        if (name == null) {
            m152921p0(2);
        }
        if (sourceElement == null) {
            m152921p0(3);
        }
        this.f176957h = declarationDescriptor;
        this.f176958i = sourceElement;
        this.f176959j = z2;
    }

    /* JADX INFO: renamed from: p0 */
    private static /* synthetic */ void m152921p0(int i3) {
        String str = (i3 == 4 || i3 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 4 || i3 == 5) ? 2 : 3];
        if (i3 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i3 == 2) {
            objArr[0] = "name";
        } else if (i3 == 3) {
            objArr[0] = "source";
        } else if (i3 == 4 || i3 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i3 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i3 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i3 != 4 && i3 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 4 && i3 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo152520b() {
        DeclarationDescriptor declarationDescriptor = this.f176957h;
        if (declarationDescriptor == null) {
            m152921p0(4);
        }
        return declarationDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    /* JADX INFO: renamed from: f */
    public SourceElement mo152521f() {
        SourceElement sourceElement = this.f176958i;
        if (sourceElement == null) {
            m152921p0(5);
        }
        return sourceElement;
    }

    public boolean isExternal() {
        return this.f176959j;
    }
}
