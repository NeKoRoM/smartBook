package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;

/* JADX INFO: loaded from: classes14.dex */
public interface ClassifierNamePolicy {

    /* JADX INFO: loaded from: classes6.dex */
    public static final class FULLY_QUALIFIED implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a */
        public static final FULLY_QUALIFIED f179044a = new FULLY_QUALIFIED();

        private FULLY_QUALIFIED() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy
        /* JADX INFO: renamed from: a */
        public String mo156043a(ClassifierDescriptor classifier, DescriptorRenderer renderer) {
            Intrinsics.m151744j(classifier, "classifier");
            Intrinsics.m151744j(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                Name name = ((TypeParameterDescriptor) classifier).getName();
                Intrinsics.m151743i(name, "classifier.name");
                return renderer.mo156051v(name, false);
            }
            FqNameUnsafe fqNameUnsafeM156365m = DescriptorUtils.m156365m(classifier);
            Intrinsics.m151743i(fqNameUnsafeM156365m, "getFqName(classifier)");
            return renderer.mo156050u(fqNameUnsafeM156365m);
        }
    }

    public static final class SHORT implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a */
        public static final SHORT f179045a = new SHORT();

        private SHORT() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor] */
        /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Named] */
        /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor] */
        @Override // kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy
        /* JADX INFO: renamed from: a */
        public String mo156043a(ClassifierDescriptor classifier, DescriptorRenderer renderer) {
            Intrinsics.m151744j(classifier, "classifier");
            Intrinsics.m151744j(renderer, "renderer");
            if (classifier instanceof TypeParameterDescriptor) {
                Name name = ((TypeParameterDescriptor) classifier).getName();
                Intrinsics.m151743i(name, "classifier.name");
                return renderer.mo156051v(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(classifier.getName());
                classifier = classifier.mo152520b();
            } while (classifier instanceof ClassDescriptor);
            return RenderingUtilsKt.m156300c(CollectionsKt.m151079X(arrayList));
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class SOURCE_CODE_QUALIFIED implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a */
        public static final SOURCE_CODE_QUALIFIED f179046a = new SOURCE_CODE_QUALIFIED();

        private SOURCE_CODE_QUALIFIED() {
        }

        /* JADX INFO: renamed from: b */
        private final String m156044b(ClassifierDescriptor classifierDescriptor) {
            Name name = classifierDescriptor.getName();
            Intrinsics.m151743i(name, "descriptor.name");
            String strM156299b = RenderingUtilsKt.m156299b(name);
            if (classifierDescriptor instanceof TypeParameterDescriptor) {
                return strM156299b;
            }
            DeclarationDescriptor declarationDescriptorMo152520b = classifierDescriptor.mo152520b();
            Intrinsics.m151743i(declarationDescriptorMo152520b, "descriptor.containingDeclaration");
            String strM156045c = m156045c(declarationDescriptorMo152520b);
            if (strM156045c == null || Intrinsics.m151739e(strM156045c, "")) {
                return strM156299b;
            }
            return strM156045c + '.' + strM156299b;
        }

        /* JADX INFO: renamed from: c */
        private final String m156045c(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor instanceof ClassDescriptor) {
                return m156044b((ClassifierDescriptor) declarationDescriptor);
            }
            if (!(declarationDescriptor instanceof PackageFragmentDescriptor)) {
                return null;
            }
            FqNameUnsafe fqNameUnsafeM155639j = ((PackageFragmentDescriptor) declarationDescriptor).mo152790d().m155639j();
            Intrinsics.m151743i(fqNameUnsafeM155639j, "descriptor.fqName.toUnsafe()");
            return RenderingUtilsKt.m156298a(fqNameUnsafeM155639j);
        }

        @Override // kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy
        /* JADX INFO: renamed from: a */
        public String mo156043a(ClassifierDescriptor classifier, DescriptorRenderer renderer) {
            Intrinsics.m151744j(classifier, "classifier");
            Intrinsics.m151744j(renderer, "renderer");
            return m156044b(classifier);
        }
    }

    /* JADX INFO: renamed from: a */
    String mo156043a(ClassifierDescriptor classifierDescriptor, DescriptorRenderer descriptorRenderer);
}
