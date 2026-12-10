package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;

/* JADX INFO: loaded from: classes2.dex */
public final class AnnotationsTypeAttribute extends TypeAttribute<AnnotationsTypeAttribute> {

    /* JADX INFO: renamed from: a */
    private final Annotations f179762a;

    public AnnotationsTypeAttribute(Annotations annotations) {
        Intrinsics.m151744j(annotations, "annotations");
        this.f179762a = annotations;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeAttribute
    /* JADX INFO: renamed from: b */
    public KClass mo157162b() {
        return Reflection.m151767b(AnnotationsTypeAttribute.class);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeAttribute
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AnnotationsTypeAttribute mo157161a(AnnotationsTypeAttribute annotationsTypeAttribute) {
        return annotationsTypeAttribute == null ? this : new AnnotationsTypeAttribute(AnnotationsKt.m152866a(this.f179762a, annotationsTypeAttribute.f179762a));
    }

    /* JADX INFO: renamed from: e */
    public final Annotations m157165e() {
        return this.f179762a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AnnotationsTypeAttribute) {
            return Intrinsics.m151739e(((AnnotationsTypeAttribute) obj).f179762a, this.f179762a);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeAttribute
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AnnotationsTypeAttribute mo157163c(AnnotationsTypeAttribute annotationsTypeAttribute) {
        if (Intrinsics.m151739e(annotationsTypeAttribute, this)) {
            return this;
        }
        return null;
    }

    public int hashCode() {
        return this.f179762a.hashCode();
    }
}
