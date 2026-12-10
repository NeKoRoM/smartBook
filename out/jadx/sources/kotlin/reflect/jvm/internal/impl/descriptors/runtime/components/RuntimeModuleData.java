package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJava;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;

/* JADX INFO: loaded from: classes11.dex */
public final class RuntimeModuleData {

    /* JADX INFO: renamed from: c */
    public static final Companion f177182c = new Companion(null);

    /* JADX INFO: renamed from: a */
    private final DeserializationComponents f177183a;

    /* JADX INFO: renamed from: b */
    private final PackagePartScopeCache f177184b;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final RuntimeModuleData m153187a(ClassLoader classLoader) {
            Intrinsics.m151744j(classLoader, "classLoader");
            ReflectKotlinClassFinder reflectKotlinClassFinder = new ReflectKotlinClassFinder(classLoader);
            DeserializationComponentsForJava.Companion companion = DeserializationComponentsForJava.f177882b;
            ClassLoader classLoader2 = Unit.class.getClassLoader();
            Intrinsics.m151743i(classLoader2, "Unit::class.java.classLoader");
            DeserializationComponentsForJava.Companion.ModuleData moduleDataM154119a = companion.m154119a(reflectKotlinClassFinder, new ReflectKotlinClassFinder(classLoader2), new ReflectJavaClassFinder(classLoader), "runtime module for " + classLoader, RuntimeErrorReporter.f177181b, RuntimeSourceElementFactory.f177185a);
            return new RuntimeModuleData(moduleDataM154119a.m154120a().m154118a(), new PackagePartScopeCache(moduleDataM154119a.m154121b(), reflectKotlinClassFinder), null);
        }
    }

    private RuntimeModuleData(DeserializationComponents deserializationComponents, PackagePartScopeCache packagePartScopeCache) {
        this.f177183a = deserializationComponents;
        this.f177184b = packagePartScopeCache;
    }

    public /* synthetic */ RuntimeModuleData(DeserializationComponents deserializationComponents, PackagePartScopeCache packagePartScopeCache, DefaultConstructorMarker defaultConstructorMarker) {
        this(deserializationComponents, packagePartScopeCache);
    }

    /* JADX INFO: renamed from: a */
    public final DeserializationComponents m153184a() {
        return this.f177183a;
    }

    /* JADX INFO: renamed from: b */
    public final ModuleDescriptor m153185b() {
        return this.f177183a.m156799p();
    }

    /* JADX INFO: renamed from: c */
    public final PackagePartScopeCache m153186c() {
        return this.f177184b;
    }
}
