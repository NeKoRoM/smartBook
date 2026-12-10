package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinderKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class PackagePartScopeCache {

    /* JADX INFO: renamed from: a */
    private final DeserializedDescriptorResolver f177169a;

    /* JADX INFO: renamed from: b */
    private final ReflectKotlinClassFinder f177170b;

    /* JADX INFO: renamed from: c */
    private final ConcurrentHashMap f177171c;

    public PackagePartScopeCache(DeserializedDescriptorResolver resolver, ReflectKotlinClassFinder kotlinClassFinder) {
        Intrinsics.m151744j(resolver, "resolver");
        Intrinsics.m151744j(kotlinClassFinder, "kotlinClassFinder");
        this.f177169a = resolver;
        this.f177170b = kotlinClassFinder;
        this.f177171c = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final MemberScope m153154a(ReflectKotlinClass fileClass) {
        Collection collectionE;
        Intrinsics.m151744j(fileClass, "fileClass");
        ConcurrentHashMap concurrentHashMap = this.f177171c;
        ClassId classIdMo153173e = fileClass.mo153173e();
        Object obj = concurrentHashMap.get(classIdMo153173e);
        if (obj == null) {
            FqName fqNameM155624h = fileClass.mo153173e().m155624h();
            Intrinsics.m151743i(fqNameM155624h, "fileClass.classId.packageFqName");
            if (fileClass.mo153170b().m154237c() == KotlinClassHeader.Kind.MULTIFILE_CLASS) {
                List listM154240f = fileClass.mo153170b().m154240f();
                collectionE = new ArrayList();
                Iterator it = listM154240f.iterator();
                while (it.hasNext()) {
                    ClassId classIdM155619m = ClassId.m155619m(JvmClassName.m156658d((String) it.next()).m156659e());
                    Intrinsics.m151743i(classIdM155619m, "topLevel(JvmClassName.by…velClassMaybeWithDollars)");
                    KotlinJvmBinaryClass kotlinJvmBinaryClassM154189b = KotlinClassFinderKt.m154189b(this.f177170b, classIdM155619m, DeserializationHelpersKt.m157712a(this.f177169a.m154134d().m156790g()));
                    if (kotlinJvmBinaryClassM154189b != null) {
                        collectionE.add(kotlinJvmBinaryClassM154189b);
                    }
                }
            } else {
                collectionE = CollectionsKt.m151033e(fileClass);
            }
            EmptyPackageFragmentDescriptor emptyPackageFragmentDescriptor = new EmptyPackageFragmentDescriptor(this.f177169a.m154134d().m156799p(), fqNameM155624h);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collectionE.iterator();
            while (it2.hasNext()) {
                MemberScope memberScopeM154133b = this.f177169a.m154133b(emptyPackageFragmentDescriptor, (KotlinJvmBinaryClass) it2.next());
                if (memberScopeM154133b != null) {
                    arrayList.add(memberScopeM154133b);
                }
            }
            List listO1 = CollectionsKt.m151137o1(arrayList);
            MemberScope memberScopeM156673a = ChainedMemberScope.f179303d.m156673a("package " + fqNameM155624h + " (" + fileClass + ')', listO1);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(classIdMo153173e, memberScopeM156673a);
            obj = objPutIfAbsent == null ? memberScopeM156673a : objPutIfAbsent;
        }
        Intrinsics.m151743i(obj, "cache.getOrPut(fileClass…ileClass)\", scopes)\n    }");
        return (MemberScope) obj;
    }
}
