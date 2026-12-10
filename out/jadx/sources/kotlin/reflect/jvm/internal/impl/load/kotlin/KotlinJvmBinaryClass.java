package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;

/* JADX INFO: loaded from: classes8.dex */
public interface KotlinJvmBinaryClass {

    /* JADX INFO: loaded from: classes5.dex */
    public interface AnnotationArgumentVisitor {
        /* JADX INFO: renamed from: a */
        void mo154105a();

        /* JADX INFO: renamed from: b */
        void mo154098b(Name name, ClassId classId, Name name2);

        /* JADX INFO: renamed from: c */
        AnnotationArgumentVisitor mo154099c(Name name, ClassId classId);

        /* JADX INFO: renamed from: d */
        void mo154100d(Name name, ClassLiteralValue classLiteralValue);

        /* JADX INFO: renamed from: e */
        void mo154101e(Name name, Object obj);

        /* JADX INFO: renamed from: f */
        AnnotationArrayArgumentVisitor mo154102f(Name name);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public interface AnnotationArrayArgumentVisitor {
        /* JADX INFO: renamed from: a */
        void mo154107a();

        /* JADX INFO: renamed from: b */
        void mo154108b(Object obj);

        /* JADX INFO: renamed from: c */
        AnnotationArgumentVisitor mo154109c(ClassId classId);

        /* JADX INFO: renamed from: d */
        void mo154110d(ClassId classId, Name name);

        /* JADX INFO: renamed from: e */
        void mo154111e(ClassLiteralValue classLiteralValue);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface AnnotationVisitor {
        /* JADX INFO: renamed from: a */
        void mo152346a();

        /* JADX INFO: renamed from: c */
        AnnotationArgumentVisitor mo152347c(ClassId classId, SourceElement sourceElement);
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface MemberVisitor {
        /* JADX INFO: renamed from: a */
        MethodAnnotationVisitor mo154058a(Name name, String str);

        /* JADX INFO: renamed from: b */
        AnnotationVisitor mo154059b(Name name, String str, Object obj);
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface MethodAnnotationVisitor extends AnnotationVisitor {
        /* JADX INFO: renamed from: b */
        AnnotationArgumentVisitor mo154060b(int i3, ClassId classId, SourceElement sourceElement);
    }

    /* JADX INFO: renamed from: a */
    void mo153169a(MemberVisitor memberVisitor, byte[] bArr);

    /* JADX INFO: renamed from: b */
    KotlinClassHeader mo153170b();

    /* JADX INFO: renamed from: c */
    void mo153171c(AnnotationVisitor annotationVisitor, byte[] bArr);

    /* JADX INFO: renamed from: e */
    ClassId mo153173e();

    String getLocation();
}
