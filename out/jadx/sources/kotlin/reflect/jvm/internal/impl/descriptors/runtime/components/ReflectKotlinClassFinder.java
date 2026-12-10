package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInSerializerProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsResourceLoader;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class ReflectKotlinClassFinder implements KotlinClassFinder {

    /* JADX INFO: renamed from: a */
    private final ClassLoader f177178a;

    /* JADX INFO: renamed from: b */
    private final BuiltInsResourceLoader f177179b;

    public ReflectKotlinClassFinder(ClassLoader classLoader) {
        Intrinsics.m151744j(classLoader, "classLoader");
        this.f177178a = classLoader;
        this.f177179b = new BuiltInsResourceLoader();
    }

    /* JADX INFO: renamed from: d */
    private final KotlinClassFinder.Result m153175d(String str) {
        ReflectKotlinClass reflectKotlinClassM153174a;
        Class clsM153168a = ReflectJavaClassFinderKt.m153168a(this.f177178a, str);
        if (clsM153168a == null || (reflectKotlinClassM153174a = ReflectKotlinClass.f177175c.m153174a(clsM153168a)) == null) {
            return null;
        }
        return new KotlinClassFinder.Result.KotlinClass(reflectKotlinClassM153174a, null, 2, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder
    /* JADX INFO: renamed from: a */
    public KotlinClassFinder.Result mo153176a(ClassId classId, JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m151744j(classId, "classId");
        Intrinsics.m151744j(jvmMetadataVersion, "jvmMetadataVersion");
        return m153175d(ReflectKotlinClassFinderKt.m153180b(classId));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder
    /* JADX INFO: renamed from: b */
    public KotlinClassFinder.Result mo153177b(JavaClass javaClass, JvmMetadataVersion jvmMetadataVersion) {
        String strM155631b;
        Intrinsics.m151744j(javaClass, "javaClass");
        Intrinsics.m151744j(jvmMetadataVersion, "jvmMetadataVersion");
        FqName fqNameMo153257d = javaClass.mo153257d();
        if (fqNameMo153257d == null || (strM155631b = fqNameMo153257d.m155631b()) == null) {
            return null;
        }
        return m153175d(strM155631b);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder
    /* JADX INFO: renamed from: c */
    public InputStream mo153178c(FqName packageFqName) {
        Intrinsics.m151744j(packageFqName, "packageFqName");
        if (packageFqName.m155638i(StandardNames.f176492u)) {
            return this.f177179b.m156903a(BuiltInSerializerProtocol.f179549r.m156899r(packageFqName));
        }
        return null;
    }
}
