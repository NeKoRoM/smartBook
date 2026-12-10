package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes14.dex */
public interface TypeAttributeTranslator {

    /* JADX INFO: loaded from: classes8.dex */
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ TypeAttributes m157295a(TypeAttributeTranslator typeAttributeTranslator, Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
            }
            if ((i3 & 2) != 0) {
                typeConstructor = null;
            }
            if ((i3 & 4) != 0) {
                declarationDescriptor = null;
            }
            return typeAttributeTranslator.mo157172a(annotations, typeConstructor, declarationDescriptor);
        }
    }

    /* JADX INFO: renamed from: a */
    TypeAttributes mo157172a(Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor);
}
