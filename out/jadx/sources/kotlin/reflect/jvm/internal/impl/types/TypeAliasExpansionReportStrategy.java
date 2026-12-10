package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

/* JADX INFO: loaded from: classes13.dex */
public interface TypeAliasExpansionReportStrategy {

    /* JADX INFO: loaded from: classes.dex */
    public static final class DO_NOTHING implements TypeAliasExpansionReportStrategy {

        /* JADX INFO: renamed from: a */
        public static final DO_NOTHING f179843a = new DO_NOTHING();

        private DO_NOTHING() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: a */
        public void mo157291a(TypeSubstitutor substitutor, KotlinType unsubstitutedArgument, KotlinType argument, TypeParameterDescriptor typeParameter) {
            Intrinsics.m151744j(substitutor, "substitutor");
            Intrinsics.m151744j(unsubstitutedArgument, "unsubstitutedArgument");
            Intrinsics.m151744j(argument, "argument");
            Intrinsics.m151744j(typeParameter, "typeParameter");
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: b */
        public void mo157292b(TypeAliasDescriptor typeAlias) {
            Intrinsics.m151744j(typeAlias, "typeAlias");
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: c */
        public void mo157293c(AnnotationDescriptor annotation) {
            Intrinsics.m151744j(annotation, "annotation");
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeAliasExpansionReportStrategy
        /* JADX INFO: renamed from: d */
        public void mo157294d(TypeAliasDescriptor typeAlias, TypeParameterDescriptor typeParameterDescriptor, KotlinType substitutedArgument) {
            Intrinsics.m151744j(typeAlias, "typeAlias");
            Intrinsics.m151744j(substitutedArgument, "substitutedArgument");
        }
    }

    /* JADX INFO: renamed from: a */
    void mo157291a(TypeSubstitutor typeSubstitutor, KotlinType kotlinType, KotlinType kotlinType2, TypeParameterDescriptor typeParameterDescriptor);

    /* JADX INFO: renamed from: b */
    void mo157292b(TypeAliasDescriptor typeAliasDescriptor);

    /* JADX INFO: renamed from: c */
    void mo157293c(AnnotationDescriptor annotationDescriptor);

    /* JADX INFO: renamed from: d */
    void mo157294d(TypeAliasDescriptor typeAliasDescriptor, TypeParameterDescriptor typeParameterDescriptor, KotlinType kotlinType);
}
