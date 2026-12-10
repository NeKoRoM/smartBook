package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes12.dex */
public interface JavaResolverCache {

    /* JADX INFO: renamed from: a */
    public static final JavaResolverCache f177470a = new JavaResolverCache() { // from class: kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache.1
        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m153545f(int i3) {
            Object[] objArr = new Object[3];
            switch (i3) {
                case 1:
                    objArr[0] = "member";
                    break;
                case 2:
                case 4:
                case 6:
                case 8:
                    objArr[0] = "descriptor";
                    break;
                case 3:
                    objArr[0] = "element";
                    break;
                case 5:
                    objArr[0] = "field";
                    break;
                case 7:
                    objArr[0] = "javaClass";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
            switch (i3) {
                case 1:
                case 2:
                    objArr[2] = "recordMethod";
                    break;
                case 3:
                case 4:
                    objArr[2] = "recordConstructor";
                    break;
                case 5:
                case 6:
                    objArr[2] = "recordField";
                    break;
                case 7:
                case 8:
                    objArr[2] = "recordClass";
                    break;
                default:
                    objArr[2] = "getClassResolvedFromSource";
                    break;
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* JADX INFO: renamed from: a */
        public void mo153540a(JavaElement javaElement, ConstructorDescriptor constructorDescriptor) {
            if (javaElement == null) {
                m153545f(3);
            }
            if (constructorDescriptor == null) {
                m153545f(4);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* JADX INFO: renamed from: b */
        public void mo153541b(JavaMember javaMember, SimpleFunctionDescriptor simpleFunctionDescriptor) {
            if (javaMember == null) {
                m153545f(1);
            }
            if (simpleFunctionDescriptor == null) {
                m153545f(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* JADX INFO: renamed from: c */
        public void mo153542c(JavaClass javaClass, ClassDescriptor classDescriptor) {
            if (javaClass == null) {
                m153545f(7);
            }
            if (classDescriptor == null) {
                m153545f(8);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* JADX INFO: renamed from: d */
        public void mo153543d(JavaField javaField, PropertyDescriptor propertyDescriptor) {
            if (javaField == null) {
                m153545f(5);
            }
            if (propertyDescriptor == null) {
                m153545f(6);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache
        /* JADX INFO: renamed from: e */
        public ClassDescriptor mo153544e(FqName fqName) {
            if (fqName != null) {
                return null;
            }
            m153545f(0);
            return null;
        }
    };

    /* JADX INFO: renamed from: a */
    void mo153540a(JavaElement javaElement, ConstructorDescriptor constructorDescriptor);

    /* JADX INFO: renamed from: b */
    void mo153541b(JavaMember javaMember, SimpleFunctionDescriptor simpleFunctionDescriptor);

    /* JADX INFO: renamed from: c */
    void mo153542c(JavaClass javaClass, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: d */
    void mo153543d(JavaField javaField, PropertyDescriptor propertyDescriptor);

    /* JADX INFO: renamed from: e */
    ClassDescriptor mo153544e(FqName fqName);
}
