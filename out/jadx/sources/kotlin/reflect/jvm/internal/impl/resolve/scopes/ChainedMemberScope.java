package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class ChainedMemberScope implements MemberScope {

    /* JADX INFO: renamed from: d */
    public static final Companion f179303d = new Companion(null);

    /* JADX INFO: renamed from: b */
    private final String f179304b;

    /* JADX INFO: renamed from: c */
    private final MemberScope[] f179305c;

    /* JADX INFO: loaded from: classes9.dex */
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final MemberScope m156673a(String debugName, Iterable scopes) {
            Intrinsics.m151744j(debugName, "debugName");
            Intrinsics.m151744j(scopes, "scopes");
            SmartList smartList = new SmartList();
            Iterator it = scopes.iterator();
            while (it.hasNext()) {
                MemberScope memberScope = (MemberScope) it.next();
                if (memberScope != MemberScope.Empty.f179350b) {
                    if (memberScope instanceof ChainedMemberScope) {
                        CollectionsKt.m151062G(smartList, ((ChainedMemberScope) memberScope).f179305c);
                    } else {
                        smartList.add(memberScope);
                    }
                }
            }
            return m156674b(debugName, smartList);
        }

        /* JADX INFO: renamed from: b */
        public final MemberScope m156674b(String debugName, List scopes) {
            Intrinsics.m151744j(debugName, "debugName");
            Intrinsics.m151744j(scopes, "scopes");
            int size = scopes.size();
            if (size != 0) {
                return size != 1 ? new ChainedMemberScope(debugName, (MemberScope[]) scopes.toArray(new MemberScope[0]), null) : (MemberScope) scopes.get(0);
            }
            return MemberScope.Empty.f179350b;
        }
    }

    private ChainedMemberScope(String str, MemberScope[] memberScopeArr) {
        this.f179304b = str;
        this.f179305c = memberScopeArr;
    }

    public /* synthetic */ ChainedMemberScope(String str, MemberScope[] memberScopeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, memberScopeArr);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: a */
    public Set mo152942a() {
        MemberScope[] memberScopeArr = this.f179305c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArr) {
            CollectionsKt.m151060E(linkedHashSet, memberScope.mo152942a());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: b */
    public Collection mo152943b(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        MemberScope[] memberScopeArr = this.f179305c;
        int length = memberScopeArr.length;
        if (length == 0) {
            return CollectionsKt.m151042n();
        }
        if (length == 1) {
            return memberScopeArr[0].mo152943b(name, location);
        }
        Collection collectionM157693a = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionM157693a = ScopeUtilsKt.m157693a(collectionM157693a, memberScope.mo152943b(name, location));
        }
        return collectionM157693a == null ? SetsKt.m151242e() : collectionM157693a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: c */
    public Collection mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        MemberScope[] memberScopeArr = this.f179305c;
        int length = memberScopeArr.length;
        if (length == 0) {
            return CollectionsKt.m151042n();
        }
        if (length == 1) {
            return memberScopeArr[0].mo152944c(name, location);
        }
        Collection collectionM157693a = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionM157693a = ScopeUtilsKt.m157693a(collectionM157693a, memberScope.mo152944c(name, location));
        }
        return collectionM157693a == null ? SetsKt.m151242e() : collectionM157693a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: d */
    public Set mo152945d() {
        MemberScope[] memberScopeArr = this.f179305c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArr) {
            CollectionsKt.m151060E(linkedHashSet, memberScope.mo152945d());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: e */
    public Set mo152946e() {
        return MemberScopeKt.m156710a(ArraysKt.m150966b0(this.f179305c));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope memberScope : this.f179305c) {
            ClassifierDescriptor classifierDescriptorMo153651f = memberScope.mo153651f(name, location);
            if (classifierDescriptorMo153651f != null) {
                if (!(classifierDescriptorMo153651f instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters) classifierDescriptorMo153651f).mo152531q0()) {
                    return classifierDescriptorMo153651f;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorMo153651f;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        MemberScope[] memberScopeArr = this.f179305c;
        int length = memberScopeArr.length;
        if (length == 0) {
            return CollectionsKt.m151042n();
        }
        if (length == 1) {
            return memberScopeArr[0].mo152947g(kindFilter, nameFilter);
        }
        Collection collectionM157693a = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionM157693a = ScopeUtilsKt.m157693a(collectionM157693a, memberScope.mo152947g(kindFilter, nameFilter));
        }
        return collectionM157693a == null ? SetsKt.m151242e() : collectionM157693a;
    }

    public String toString() {
        return this.f179304b;
    }
}
