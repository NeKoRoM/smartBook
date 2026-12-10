package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class PossiblyInnerType {

    /* JADX INFO: renamed from: a */
    private final ClassifierDescriptorWithTypeParameters f176788a;

    /* JADX INFO: renamed from: b */
    private final List f176789b;

    /* JADX INFO: renamed from: c */
    private final PossiblyInnerType f176790c;

    public PossiblyInnerType(ClassifierDescriptorWithTypeParameters classifierDescriptor, List arguments, PossiblyInnerType possiblyInnerType) {
        Intrinsics.m151744j(classifierDescriptor, "classifierDescriptor");
        Intrinsics.m151744j(arguments, "arguments");
        this.f176788a = classifierDescriptor;
        this.f176789b = arguments;
        this.f176790c = possiblyInnerType;
    }

    /* JADX INFO: renamed from: a */
    public final List m152804a() {
        return this.f176789b;
    }

    /* JADX INFO: renamed from: b */
    public final ClassifierDescriptorWithTypeParameters m152805b() {
        return this.f176788a;
    }

    /* JADX INFO: renamed from: c */
    public final PossiblyInnerType m152806c() {
        return this.f176790c;
    }
}
