package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.AnnotationArgumentsRenderingPolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererModifier;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes3.dex */
public class MemberComparator implements Comparator<DeclarationDescriptor> {

    /* JADX INFO: renamed from: b */
    public static final MemberComparator f179194b = new MemberComparator();

    /* JADX INFO: renamed from: c */
    private static final DescriptorRenderer f179195c = DescriptorRenderer.f179047a.m156056b(new Function1<DescriptorRendererOptions, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.MemberComparator.1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Unit invoke(DescriptorRendererOptions descriptorRendererOptions) {
            descriptorRendererOptions.mo156192j(false);
            descriptorRendererOptions.mo156186g(true);
            descriptorRendererOptions.mo156200n(AnnotationArgumentsRenderingPolicy.UNLESS_EMPTY);
            descriptorRendererOptions.mo156184f(DescriptorRendererModifier.f179085f);
            return Unit.f175455a;
        }
    });

    /* JADX INFO: loaded from: classes4.dex */
    public static class NameAndTypeMemberComparator implements Comparator<DeclarationDescriptor> {

        /* JADX INFO: renamed from: b */
        public static final NameAndTypeMemberComparator f179196b = new NameAndTypeMemberComparator();

        private NameAndTypeMemberComparator() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static Integer m156389c(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            int iM156390d = m156390d(declarationDescriptor2) - m156390d(declarationDescriptor);
            if (iM156390d != 0) {
                return Integer.valueOf(iM156390d);
            }
            if (DescriptorUtils.m156341B(declarationDescriptor) && DescriptorUtils.m156341B(declarationDescriptor2)) {
                return 0;
            }
            int iCompareTo = declarationDescriptor.getName().compareTo(declarationDescriptor2.getName());
            if (iCompareTo != 0) {
                return Integer.valueOf(iCompareTo);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        private static int m156390d(DeclarationDescriptor declarationDescriptor) {
            if (DescriptorUtils.m156341B(declarationDescriptor)) {
                return 8;
            }
            if (declarationDescriptor instanceof ConstructorDescriptor) {
                return 7;
            }
            if (declarationDescriptor instanceof PropertyDescriptor) {
                return ((PropertyDescriptor) declarationDescriptor).mo152668e0() == null ? 6 : 5;
            }
            if (declarationDescriptor instanceof FunctionDescriptor) {
                return ((FunctionDescriptor) declarationDescriptor).mo152668e0() == null ? 4 : 3;
            }
            if (declarationDescriptor instanceof ClassDescriptor) {
                return 2;
            }
            return declarationDescriptor instanceof TypeAliasDescriptor ? 1 : 0;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
            Integer numM156389c = m156389c(declarationDescriptor, declarationDescriptor2);
            if (numM156389c != null) {
                return numM156389c.intValue();
            }
            return 0;
        }
    }

    private MemberComparator() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        int iOrdinal;
        Integer numM156389c = NameAndTypeMemberComparator.m156389c(declarationDescriptor, declarationDescriptor2);
        if (numM156389c != null) {
            return numM156389c.intValue();
        }
        if ((declarationDescriptor instanceof TypeAliasDescriptor) && (declarationDescriptor2 instanceof TypeAliasDescriptor)) {
            DescriptorRenderer descriptorRenderer = f179195c;
            int iCompareTo = descriptorRenderer.mo156052w(((TypeAliasDescriptor) declarationDescriptor).mo152824y0()).compareTo(descriptorRenderer.mo156052w(((TypeAliasDescriptor) declarationDescriptor2).mo152824y0()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        } else if ((declarationDescriptor instanceof CallableDescriptor) && (declarationDescriptor2 instanceof CallableDescriptor)) {
            CallableDescriptor callableDescriptor = (CallableDescriptor) declarationDescriptor;
            CallableDescriptor callableDescriptor2 = (CallableDescriptor) declarationDescriptor2;
            ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = callableDescriptor.mo152668e0();
            ReceiverParameterDescriptor receiverParameterDescriptorMo152668e1 = callableDescriptor2.mo152668e0();
            if (receiverParameterDescriptorMo152668e0 != null) {
                DescriptorRenderer descriptorRenderer2 = f179195c;
                int iCompareTo2 = descriptorRenderer2.mo156052w(receiverParameterDescriptorMo152668e0.getType()).compareTo(descriptorRenderer2.mo156052w(receiverParameterDescriptorMo152668e1.getType()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
            }
            List listMo152669h = callableDescriptor.mo152669h();
            List listMo152669h2 = callableDescriptor2.mo152669h();
            for (int i3 = 0; i3 < Math.min(listMo152669h.size(), listMo152669h2.size()); i3++) {
                DescriptorRenderer descriptorRenderer3 = f179195c;
                int iCompareTo3 = descriptorRenderer3.mo156052w(((ValueParameterDescriptor) listMo152669h.get(i3)).getType()).compareTo(descriptorRenderer3.mo156052w(((ValueParameterDescriptor) listMo152669h2.get(i3)).getType()));
                if (iCompareTo3 != 0) {
                    return iCompareTo3;
                }
            }
            int size = listMo152669h.size() - listMo152669h2.size();
            if (size != 0) {
                return size;
            }
            List typeParameters = callableDescriptor.getTypeParameters();
            List typeParameters2 = callableDescriptor2.getTypeParameters();
            for (int i4 = 0; i4 < Math.min(typeParameters.size(), typeParameters2.size()); i4++) {
                List upperBounds = ((TypeParameterDescriptor) typeParameters.get(i4)).getUpperBounds();
                List upperBounds2 = ((TypeParameterDescriptor) typeParameters2.get(i4)).getUpperBounds();
                int size2 = upperBounds.size() - upperBounds2.size();
                if (size2 != 0) {
                    return size2;
                }
                for (int i5 = 0; i5 < upperBounds.size(); i5++) {
                    DescriptorRenderer descriptorRenderer4 = f179195c;
                    int iCompareTo4 = descriptorRenderer4.mo156052w((KotlinType) upperBounds.get(i5)).compareTo(descriptorRenderer4.mo156052w((KotlinType) upperBounds2.get(i5)));
                    if (iCompareTo4 != 0) {
                        return iCompareTo4;
                    }
                }
            }
            int size3 = typeParameters.size() - typeParameters2.size();
            if (size3 != 0) {
                return size3;
            }
            if ((callableDescriptor instanceof CallableMemberDescriptor) && (callableDescriptor2 instanceof CallableMemberDescriptor) && (iOrdinal = ((CallableMemberDescriptor) callableDescriptor).getKind().ordinal() - ((CallableMemberDescriptor) callableDescriptor2).getKind().ordinal()) != 0) {
                return iOrdinal;
            }
        } else {
            if (!(declarationDescriptor instanceof ClassDescriptor) || !(declarationDescriptor2 instanceof ClassDescriptor)) {
                throw new AssertionError(String.format("Unsupported pair of descriptors:\n'%s' Class: %s\n%s' Class: %s", declarationDescriptor, declarationDescriptor.getClass(), declarationDescriptor2, declarationDescriptor2.getClass()));
            }
            ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptor;
            ClassDescriptor classDescriptor2 = (ClassDescriptor) declarationDescriptor2;
            if (classDescriptor.getKind().ordinal() != classDescriptor2.getKind().ordinal()) {
                return classDescriptor.getKind().ordinal() - classDescriptor2.getKind().ordinal();
            }
            if (classDescriptor.mo152526k0() != classDescriptor2.mo152526k0()) {
                return classDescriptor.mo152526k0() ? 1 : -1;
            }
        }
        DescriptorRenderer descriptorRenderer5 = f179195c;
        int iCompareTo5 = descriptorRenderer5.mo156047q(declarationDescriptor).compareTo(descriptorRenderer5.mo156047q(declarationDescriptor2));
        return iCompareTo5 != 0 ? iCompareTo5 : DescriptorUtils.m156359g(declarationDescriptor).getName().compareTo(DescriptorUtils.m156359g(declarationDescriptor2).getName());
    }
}
