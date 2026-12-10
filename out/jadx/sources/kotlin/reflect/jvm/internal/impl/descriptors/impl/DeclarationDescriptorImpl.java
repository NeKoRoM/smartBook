package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.json.C14170v8;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;

/* JADX INFO: loaded from: classes.dex */
public abstract class DeclarationDescriptorImpl extends AnnotatedImpl implements DeclarationDescriptor {

    /* JADX INFO: renamed from: c */
    private final Name f176968c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeclarationDescriptorImpl(Annotations annotations, Name name) {
        super(annotations);
        if (annotations == null) {
            m152924S(0);
        }
        if (name == null) {
            m152924S(1);
        }
        this.f176968c = name;
    }

    /* JADX INFO: renamed from: S */
    private static /* synthetic */ void m152924S(int i3) {
        String str = (i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 2 || i3 == 3 || i3 == 5 || i3 == 6) ? 2 : 3];
        switch (i3) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i3 == 2) {
            objArr[1] = "getName";
        } else if (i3 == 3) {
            objArr[1] = "getOriginal";
        } else if (i3 == 5 || i3 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i3 != 2 && i3 != 3) {
            if (i3 == 4) {
                objArr[2] = "toString";
            } else if (i3 != 5 && i3 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 3 && i3 != 5 && i3 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: o0 */
    public static String m152925o0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m152924S(4);
        }
        try {
            String str = DescriptorRenderer.f179056j.mo156047q(declarationDescriptor) + C14170v8.i.f104246d + declarationDescriptor.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(declarationDescriptor)) + C14170v8.i.f104248e;
            if (str == null) {
                m152924S(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = declarationDescriptor.getClass().getSimpleName() + " " + declarationDescriptor.getName();
            if (str2 == null) {
                m152924S(6);
            }
            return str2;
        }
    }

    /* JADX INFO: renamed from: a */
    public DeclarationDescriptor mo152665a() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Named
    public Name getName() {
        Name name = this.f176968c;
        if (name == null) {
            m152924S(2);
        }
        return name;
    }

    public String toString() {
        return m152925o0(this);
    }
}
