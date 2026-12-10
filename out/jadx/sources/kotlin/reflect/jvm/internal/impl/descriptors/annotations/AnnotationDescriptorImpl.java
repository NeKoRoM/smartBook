package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes4.dex */
public class AnnotationDescriptorImpl implements AnnotationDescriptor {

    /* JADX INFO: renamed from: a */
    private final KotlinType f176821a;

    /* JADX INFO: renamed from: b */
    private final Map f176822b;

    /* JADX INFO: renamed from: c */
    private final SourceElement f176823c;

    public AnnotationDescriptorImpl(KotlinType kotlinType, Map map, SourceElement sourceElement) {
        if (kotlinType == null) {
            m152853b(0);
        }
        if (map == null) {
            m152853b(1);
        }
        if (sourceElement == null) {
            m152853b(2);
        }
        this.f176821a = kotlinType;
        this.f176822b = map;
        this.f176823c = sourceElement;
    }

    /* JADX INFO: renamed from: b */
    private static /* synthetic */ void m152853b(int i3) {
        String str = (i3 == 3 || i3 == 4 || i3 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i3 == 3 || i3 == 4 || i3 == 5) ? 2 : 3];
        if (i3 == 1) {
            objArr[0] = "valueArguments";
        } else if (i3 == 2) {
            objArr[0] = "source";
        } else if (i3 == 3 || i3 == 4 || i3 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i3 == 3) {
            objArr[1] = "getType";
        } else if (i3 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i3 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i3 != 3 && i3 != 4 && i3 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i3 != 3 && i3 != 4 && i3 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map mo152849a() {
        Map map = this.f176822b;
        if (map == null) {
            m152853b(4);
        }
        return map;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo152850d() {
        return AnnotationDescriptor.DefaultImpls.m152852a(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    /* JADX INFO: renamed from: f */
    public SourceElement mo152851f() {
        SourceElement sourceElement = this.f176823c;
        if (sourceElement == null) {
            m152853b(5);
        }
        return sourceElement;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor
    public KotlinType getType() {
        KotlinType kotlinType = this.f176821a;
        if (kotlinType == null) {
            m152853b(3);
        }
        return kotlinType;
    }

    public String toString() {
        return DescriptorRenderer.f179053g.mo156048r(this, null);
    }
}
