package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl$AbstractAnnotationArgumentVisitor$visitArray$1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24975x4262547b implements KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor {

    /* JADX INFO: renamed from: a */
    private final ArrayList f177868a = new ArrayList();

    /* JADX INFO: renamed from: b */
    final /* synthetic */ BinaryClassAnnotationAndConstantLoaderImpl f177869b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Name f177870c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ BinaryClassAnnotationAndConstantLoaderImpl.AbstractAnnotationArgumentVisitor f177871d;

    C24975x4262547b(BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl, Name name, BinaryClassAnnotationAndConstantLoaderImpl.AbstractAnnotationArgumentVisitor abstractAnnotationArgumentVisitor) {
        this.f177869b = binaryClassAnnotationAndConstantLoaderImpl;
        this.f177870c = name;
        this.f177871d = abstractAnnotationArgumentVisitor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* JADX INFO: renamed from: a */
    public void mo154107a() {
        this.f177871d.mo154103g(this.f177870c, this.f177868a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* JADX INFO: renamed from: b */
    public void mo154108b(Object obj) {
        this.f177868a.add(this.f177869b.m154092J(this.f177870c, obj));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* JADX INFO: renamed from: c */
    public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154109c(ClassId classId) {
        Intrinsics.m151744j(classId, "classId");
        final ArrayList arrayList = new ArrayList();
        BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = this.f177869b;
        SourceElement NO_SOURCE = SourceElement.f176800a;
        Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
        final KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo154085w = binaryClassAnnotationAndConstantLoaderImpl.mo154085w(classId, NO_SOURCE, arrayList);
        Intrinsics.m151741g(annotationArgumentVisitorMo154085w);
        return new KotlinJvmBinaryClass.AnnotationArgumentVisitor(this, arrayList) { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl$AbstractAnnotationArgumentVisitor$visitArray$1$visitAnnotation$1

            /* JADX INFO: renamed from: a */
            private final /* synthetic */ KotlinJvmBinaryClass.AnnotationArgumentVisitor f177872a;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C24975x4262547b f177874c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ ArrayList f177875d;

            {
                this.f177874c = this;
                this.f177875d = arrayList;
                this.f177872a = this.f177873b;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* JADX INFO: renamed from: a */
            public void mo154105a() {
                this.f177873b.mo154105a();
                this.f177874c.f177868a.add(new AnnotationValue((AnnotationDescriptor) CollectionsKt.m151111Y0(this.f177875d)));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* JADX INFO: renamed from: b */
            public void mo154098b(Name name, ClassId enumClassId, Name enumEntryName) {
                Intrinsics.m151744j(enumClassId, "enumClassId");
                Intrinsics.m151744j(enumEntryName, "enumEntryName");
                this.f177872a.mo154098b(name, enumClassId, enumEntryName);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* JADX INFO: renamed from: c */
            public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154099c(Name name, ClassId classId2) {
                Intrinsics.m151744j(classId2, "classId");
                return this.f177872a.mo154099c(name, classId2);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* JADX INFO: renamed from: d */
            public void mo154100d(Name name, ClassLiteralValue value) {
                Intrinsics.m151744j(value, "value");
                this.f177872a.mo154100d(name, value);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* JADX INFO: renamed from: e */
            public void mo154101e(Name name, Object obj) {
                this.f177872a.mo154101e(name, obj);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* JADX INFO: renamed from: f */
            public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo154102f(Name name) {
                return this.f177872a.mo154102f(name);
            }
        };
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* JADX INFO: renamed from: d */
    public void mo154110d(ClassId enumClassId, Name enumEntryName) {
        Intrinsics.m151744j(enumClassId, "enumClassId");
        Intrinsics.m151744j(enumEntryName, "enumEntryName");
        this.f177868a.add(new EnumValue(enumClassId, enumEntryName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor
    /* JADX INFO: renamed from: e */
    public void mo154111e(ClassLiteralValue value) {
        Intrinsics.m151744j(value, "value");
        this.f177868a.add(new KClassValue(value));
    }
}
