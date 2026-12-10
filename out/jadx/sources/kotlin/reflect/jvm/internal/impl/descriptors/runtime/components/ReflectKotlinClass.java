package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.ReadKotlinClassHeaderAnnotationVisitor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
public final class ReflectKotlinClass implements KotlinJvmBinaryClass {

    /* JADX INFO: renamed from: c */
    public static final Factory f177175c = new Factory(null);

    /* JADX INFO: renamed from: a */
    private final Class f177176a;

    /* JADX INFO: renamed from: b */
    private final KotlinClassHeader f177177b;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class Factory {
        private Factory() {
        }

        public /* synthetic */ Factory(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ReflectKotlinClass m153174a(Class klass) {
            Intrinsics.m151744j(klass, "klass");
            ReadKotlinClassHeaderAnnotationVisitor readKotlinClassHeaderAnnotationVisitor = new ReadKotlinClassHeaderAnnotationVisitor();
            ReflectClassStructure.f177173a.m153163b(klass, readKotlinClassHeaderAnnotationVisitor);
            KotlinClassHeader kotlinClassHeaderM154260n = readKotlinClassHeaderAnnotationVisitor.m154260n();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (kotlinClassHeaderM154260n == null) {
                return null;
            }
            return new ReflectKotlinClass(klass, kotlinClassHeaderM154260n, defaultConstructorMarker);
        }
    }

    private ReflectKotlinClass(Class cls, KotlinClassHeader kotlinClassHeader) {
        this.f177176a = cls;
        this.f177177b = kotlinClassHeader;
    }

    public /* synthetic */ ReflectKotlinClass(Class cls, KotlinClassHeader kotlinClassHeader, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, kotlinClassHeader);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: a */
    public void mo153169a(KotlinJvmBinaryClass.MemberVisitor visitor, byte[] bArr) throws InvocationTargetException {
        Intrinsics.m151744j(visitor, "visitor");
        ReflectClassStructure.f177173a.m153164i(this.f177176a, visitor);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: b */
    public KotlinClassHeader mo153170b() {
        return this.f177177b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: c */
    public void mo153171c(KotlinJvmBinaryClass.AnnotationVisitor visitor, byte[] bArr) throws InvocationTargetException {
        Intrinsics.m151744j(visitor, "visitor");
        ReflectClassStructure.f177173a.m153163b(this.f177176a, visitor);
    }

    /* JADX INFO: renamed from: d */
    public final Class m153172d() {
        return this.f177176a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    /* JADX INFO: renamed from: e */
    public ClassId mo153173e() {
        return ReflectClassUtilKt.m153214a(this.f177176a);
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectKotlinClass) && Intrinsics.m151739e(this.f177176a, ((ReflectKotlinClass) obj).f177176a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass
    public String getLocation() {
        StringBuilder sb = new StringBuilder();
        String name = this.f177176a.getName();
        Intrinsics.m151743i(name, "klass.name");
        sb.append(StringsKt.m157962I(name, '.', '/', false, 4, null));
        sb.append(".class");
        return sb.toString();
    }

    public int hashCode() {
        return this.f177176a.hashCode();
    }

    public String toString() {
        return ReflectKotlinClass.class.getName() + ": " + this.f177176a;
    }
}
