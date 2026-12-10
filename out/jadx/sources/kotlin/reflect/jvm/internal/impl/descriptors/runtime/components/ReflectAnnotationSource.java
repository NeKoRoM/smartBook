package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;

/* JADX INFO: loaded from: classes11.dex */
public final class ReflectAnnotationSource implements SourceElement {

    /* JADX INFO: renamed from: b */
    private final Annotation f177172b;

    public ReflectAnnotationSource(Annotation annotation) {
        Intrinsics.m151744j(annotation, "annotation");
        this.f177172b = annotation;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
    /* JADX INFO: renamed from: b */
    public SourceFile mo152819b() {
        SourceFile NO_SOURCE_FILE = SourceFile.f176801a;
        Intrinsics.m151743i(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    /* JADX INFO: renamed from: d */
    public final Annotation m153155d() {
        return this.f177172b;
    }
}
