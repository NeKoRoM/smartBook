package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* JADX INFO: loaded from: classes10.dex */
public class ErrorScope implements MemberScope {

    /* JADX INFO: renamed from: b */
    private final ErrorScopeKind f179967b;

    /* JADX INFO: renamed from: c */
    private final String f179968c;

    public ErrorScope(ErrorScopeKind kind, String... formatParams) {
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(formatParams, "formatParams");
        this.f179967b = kind;
        String strM157565b = kind.m157565b();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(strM157565b, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.m151743i(str, "format(this, *args)");
        this.f179968c = str;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: a */
    public Set mo152942a() {
        return SetsKt.m151242e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: d */
    public Set mo152945d() {
        return SetsKt.m151242e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: e */
    public Set mo152946e() {
        return SetsKt.m151242e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        String str = String.format(ErrorEntity.ERROR_CLASS.m157558b(), Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.m151743i(str, "format(this, *args)");
        Name nameM155665j = Name.m155665j(str);
        Intrinsics.m151743i(nameM155665j, "special(ErrorEntity.ERRO…S.debugText.format(name))");
        return new ErrorClassDescriptor(nameM155665j);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set mo152943b(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return SetsKt.m151241d(new ErrorFunctionDescriptor(ErrorUtils.f180078a.m157585h()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return ErrorUtils.f180078a.m157587j();
    }

    /* JADX INFO: renamed from: j */
    protected final String m157563j() {
        return this.f179968c;
    }

    public String toString() {
        return "ErrorScope{" + this.f179968c + '}';
    }
}
