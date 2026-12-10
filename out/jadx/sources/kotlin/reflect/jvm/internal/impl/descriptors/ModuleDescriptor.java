package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes11.dex */
public interface ModuleDescriptor extends DeclarationDescriptor {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static Object m152777a(ModuleDescriptor moduleDescriptor, DeclarationDescriptorVisitor visitor, Object obj) {
            Intrinsics.m151744j(visitor, "visitor");
            return visitor.mo152701m(moduleDescriptor, obj);
        }

        /* JADX INFO: renamed from: b */
        public static DeclarationDescriptor m152778b(ModuleDescriptor moduleDescriptor) {
            return null;
        }
    }

    /* JADX INFO: renamed from: A */
    boolean mo152771A(ModuleDescriptor moduleDescriptor);

    /* JADX INFO: renamed from: L */
    PackageViewDescriptor mo152772L(FqName fqName);

    /* JADX INFO: renamed from: O */
    List mo152773O();

    /* JADX INFO: renamed from: T */
    Object mo152774T(ModuleCapability moduleCapability);

    /* JADX INFO: renamed from: o */
    KotlinBuiltIns mo152775o();

    /* JADX INFO: renamed from: p */
    Collection mo152776p(FqName fqName, Function1 function1);
}
