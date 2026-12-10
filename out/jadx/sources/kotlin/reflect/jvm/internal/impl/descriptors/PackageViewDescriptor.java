package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: loaded from: classes2.dex */
public interface PackageViewDescriptor extends DeclarationDescriptor {
    /* JADX INFO: renamed from: C0 */
    ModuleDescriptor mo152800C0();

    /* JADX INFO: renamed from: K */
    List mo152801K();

    /* JADX INFO: renamed from: d */
    FqName mo152802d();

    boolean isEmpty();

    /* JADX INFO: renamed from: q */
    MemberScope mo152803q();
}
