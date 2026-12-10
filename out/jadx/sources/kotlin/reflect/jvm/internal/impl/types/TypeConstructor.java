package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public interface TypeConstructor extends TypeConstructorMarker {
    /* JADX INFO: renamed from: a */
    TypeConstructor mo152895a(KotlinTypeRefiner kotlinTypeRefiner);

    /* JADX INFO: renamed from: d */
    ClassifierDescriptor mo152538d();

    /* JADX INFO: renamed from: e */
    boolean mo152539e();

    List getParameters();

    /* JADX INFO: renamed from: i */
    Collection mo152897i();

    /* JADX INFO: renamed from: o */
    KotlinBuiltIns mo152898o();
}
