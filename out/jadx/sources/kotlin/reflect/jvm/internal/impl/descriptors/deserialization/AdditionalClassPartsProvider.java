package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes8.dex */
public interface AdditionalClassPartsProvider {

    /* JADX INFO: loaded from: classes11.dex */
    public static final class None implements AdditionalClassPartsProvider {

        /* JADX INFO: renamed from: a */
        public static final None f176923a = new None();

        private None() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: b */
        public Collection mo152634b(ClassDescriptor classDescriptor) {
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
            return CollectionsKt.m151042n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: c */
        public Collection mo152635c(ClassDescriptor classDescriptor) {
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
            return CollectionsKt.m151042n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: d */
        public Collection mo152636d(Name name, ClassDescriptor classDescriptor) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
            return CollectionsKt.m151042n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
        /* JADX INFO: renamed from: e */
        public Collection mo152637e(ClassDescriptor classDescriptor) {
            Intrinsics.m151744j(classDescriptor, "classDescriptor");
            return CollectionsKt.m151042n();
        }
    }

    /* JADX INFO: renamed from: b */
    Collection mo152634b(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: c */
    Collection mo152635c(ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: d */
    Collection mo152636d(Name name, ClassDescriptor classDescriptor);

    /* JADX INFO: renamed from: e */
    Collection mo152637e(ClassDescriptor classDescriptor);
}
