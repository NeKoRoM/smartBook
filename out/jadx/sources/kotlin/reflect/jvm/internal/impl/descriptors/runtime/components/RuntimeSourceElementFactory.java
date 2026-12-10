package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;

/* JADX INFO: loaded from: classes2.dex */
public final class RuntimeSourceElementFactory implements JavaSourceElementFactory {

    /* JADX INFO: renamed from: a */
    public static final RuntimeSourceElementFactory f177185a = new RuntimeSourceElementFactory();

    /* JADX INFO: loaded from: classes4.dex */
    public static final class RuntimeSourceElement implements JavaSourceElement {

        /* JADX INFO: renamed from: b */
        private final ReflectJavaElement f177186b;

        public RuntimeSourceElement(ReflectJavaElement javaElement) {
            Intrinsics.m151744j(javaElement, "javaElement");
            this.f177186b = javaElement;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
        /* JADX INFO: renamed from: b */
        public SourceFile mo152819b() {
            SourceFile NO_SOURCE_FILE = SourceFile.f176801a;
            Intrinsics.m151743i(NO_SOURCE_FILE, "NO_SOURCE_FILE");
            return NO_SOURCE_FILE;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ReflectJavaElement mo153189c() {
            return this.f177186b;
        }

        public String toString() {
            return RuntimeSourceElement.class.getName() + ": " + mo153189c();
        }
    }

    private RuntimeSourceElementFactory() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory
    /* JADX INFO: renamed from: a */
    public JavaSourceElement mo153188a(JavaElement javaElement) {
        Intrinsics.m151744j(javaElement, "javaElement");
        return new RuntimeSourceElement((ReflectJavaElement) javaElement);
    }
}
