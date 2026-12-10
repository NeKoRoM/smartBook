package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;

/* JADX INFO: loaded from: classes5.dex */
public final class KotlinJvmBinarySourceElement implements DeserializedContainerSource {

    /* JADX INFO: renamed from: b */
    private final KotlinJvmBinaryClass f177925b;

    /* JADX INFO: renamed from: c */
    private final IncompatibleVersionErrorData f177926c;

    /* JADX INFO: renamed from: d */
    private final boolean f177927d;

    /* JADX INFO: renamed from: e */
    private final DeserializedContainerAbiStability f177928e;

    public KotlinJvmBinarySourceElement(KotlinJvmBinaryClass binaryClass, IncompatibleVersionErrorData incompatibleVersionErrorData, boolean z2, DeserializedContainerAbiStability abiStability) {
        Intrinsics.m151744j(binaryClass, "binaryClass");
        Intrinsics.m151744j(abiStability, "abiStability");
        this.f177925b = binaryClass;
        this.f177926c = incompatibleVersionErrorData;
        this.f177927d = z2;
        this.f177928e = abiStability;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource
    /* JADX INFO: renamed from: a */
    public String mo154148a() {
        return "Class '" + this.f177925b.mo153173e().m155620b().m155631b() + '\'';
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
    /* JADX INFO: renamed from: b */
    public SourceFile mo152819b() {
        SourceFile NO_SOURCE_FILE = SourceFile.f176801a;
        Intrinsics.m151743i(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    /* JADX INFO: renamed from: d */
    public final KotlinJvmBinaryClass m154190d() {
        return this.f177925b;
    }

    public String toString() {
        return KotlinJvmBinarySourceElement.class.getSimpleName() + ": " + this.f177925b;
    }
}
