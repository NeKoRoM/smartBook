package kotlin.reflect.jvm.internal.impl.load.kotlin;

import com.json.C14170v8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class JvmPackagePartSource implements DeserializedContainerSource {

    /* JADX INFO: renamed from: b */
    private final JvmClassName f177900b;

    /* JADX INFO: renamed from: c */
    private final JvmClassName f177901c;

    /* JADX INFO: renamed from: d */
    private final IncompatibleVersionErrorData f177902d;

    /* JADX INFO: renamed from: e */
    private final boolean f177903e;

    /* JADX INFO: renamed from: f */
    private final DeserializedContainerAbiStability f177904f;

    /* JADX INFO: renamed from: g */
    private final KotlinJvmBinaryClass f177905g;

    /* JADX INFO: renamed from: h */
    private final String f177906h;

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmPackagePartSource(KotlinJvmBinaryClass kotlinClass, ProtoBuf.Package packageProto, NameResolver nameResolver, IncompatibleVersionErrorData incompatibleVersionErrorData, boolean z2, DeserializedContainerAbiStability abiStability) {
        Intrinsics.m151744j(kotlinClass, "kotlinClass");
        Intrinsics.m151744j(packageProto, "packageProto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(abiStability, "abiStability");
        JvmClassName jvmClassNameM156656b = JvmClassName.m156656b(kotlinClass.mo153173e());
        Intrinsics.m151743i(jvmClassNameM156656b, "byClassId(kotlinClass.classId)");
        String strM154239e = kotlinClass.mo153170b().m154239e();
        JvmClassName jvmClassNameM156658d = null;
        if (strM154239e != null && strM154239e.length() > 0) {
            jvmClassNameM156658d = JvmClassName.m156658d(strM154239e);
        }
        this(jvmClassNameM156656b, jvmClassNameM156658d, packageProto, nameResolver, incompatibleVersionErrorData, z2, abiStability, kotlinClass);
    }

    public JvmPackagePartSource(JvmClassName className, JvmClassName jvmClassName, ProtoBuf.Package packageProto, NameResolver nameResolver, IncompatibleVersionErrorData incompatibleVersionErrorData, boolean z2, DeserializedContainerAbiStability abiStability, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        String string;
        Intrinsics.m151744j(className, "className");
        Intrinsics.m151744j(packageProto, "packageProto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(abiStability, "abiStability");
        this.f177900b = className;
        this.f177901c = jvmClassName;
        this.f177902d = incompatibleVersionErrorData;
        this.f177903e = z2;
        this.f177904f = abiStability;
        this.f177905g = kotlinJvmBinaryClass;
        GeneratedMessageLite.GeneratedExtension packageModuleName = JvmProtoBuf.f178638m;
        Intrinsics.m151743i(packageModuleName, "packageModuleName");
        Integer num = (Integer) ProtoBufUtilKt.m155394a(packageProto, packageModuleName);
        this.f177906h = (num == null || (string = nameResolver.getString(num.intValue())) == null) ? C14170v8.h.f104162Z : string;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource
    /* JADX INFO: renamed from: a */
    public String mo154148a() {
        return "Class '" + m154149d().m155620b().m155631b() + '\'';
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
    /* JADX INFO: renamed from: b */
    public SourceFile mo152819b() {
        SourceFile NO_SOURCE_FILE = SourceFile.f176801a;
        Intrinsics.m151743i(NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return NO_SOURCE_FILE;
    }

    /* JADX INFO: renamed from: d */
    public final ClassId m154149d() {
        return new ClassId(m154150e().m156661g(), m154153h());
    }

    /* JADX INFO: renamed from: e */
    public JvmClassName m154150e() {
        return this.f177900b;
    }

    /* JADX INFO: renamed from: f */
    public JvmClassName m154151f() {
        return this.f177901c;
    }

    /* JADX INFO: renamed from: g */
    public final KotlinJvmBinaryClass m154152g() {
        return this.f177905g;
    }

    /* JADX INFO: renamed from: h */
    public final Name m154153h() {
        String strM156660f = m154150e().m156660f();
        Intrinsics.m151743i(strM156660f, "className.internalName");
        Name nameM155663g = Name.m155663g(StringsKt.m158022d1(strM156660f, '/', null, 2, null));
        Intrinsics.m151743i(nameM155663g, "identifier(className.int….substringAfterLast('/'))");
        return nameM155663g;
    }

    public String toString() {
        return JvmPackagePartSource.class.getSimpleName() + ": " + m154150e();
    }
}
