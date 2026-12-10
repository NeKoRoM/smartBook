package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class GivenFunctionsMemberScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: d */
    static final /* synthetic */ KProperty[] f179337d = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b */
    private final ClassDescriptor f179338b;

    /* JADX INFO: renamed from: c */
    private final NotNullLazyValue f179339c;

    public GivenFunctionsMemberScope(StorageManager storageManager, ClassDescriptor containingClass) {
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(containingClass, "containingClass");
        this.f179338b = containingClass;
        this.f179339c = storageManager.mo157058e(new Function0<List<? extends DeclarationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope$allDescriptors$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                List listMo152555i = this.f179340g.mo152555i();
                return CollectionsKt.m151106T0(listMo152555i, this.f179340g.m156703j(listMo152555i));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final List m156703j(List list) {
        Collection collectionN;
        final ArrayList arrayList = new ArrayList(3);
        Collection collectionMo152897i = this.f179338b.mo152527m().mo152897i();
        Intrinsics.m151743i(collectionMo152897i, "containingClass.typeConstructor.supertypes");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionMo152897i.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList2, ResolutionScope.DefaultImpls.m156711a(((KotlinType) it.next()).mo153889q(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof CallableMemberDescriptor) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            Name name = ((CallableMemberDescriptor) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Name name2 = (Name) entry.getKey();
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((CallableMemberDescriptor) obj3) instanceof FunctionDescriptor);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                OverridingUtil overridingUtil = OverridingUtil.f179198f;
                List list4 = list3;
                if (zBooleanValue) {
                    collectionN = new ArrayList();
                    for (Object obj4 : list) {
                        if (Intrinsics.m151739e(((FunctionDescriptor) obj4).getName(), name2)) {
                            collectionN.add(obj4);
                        }
                    }
                } else {
                    collectionN = CollectionsKt.m151042n();
                }
                overridingUtil.m156431v(name2, list4, collectionN, this.f179338b, new NonReportingOverrideStrategy() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope$createFakeOverrides$4
                    @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
                    /* JADX INFO: renamed from: a */
                    public void mo152952a(CallableMemberDescriptor fakeOverride) {
                        Intrinsics.m151744j(fakeOverride, "fakeOverride");
                        OverridingUtil.m156401K(fakeOverride, null);
                        arrayList.add(fakeOverride);
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
                    /* JADX INFO: renamed from: e */
                    protected void mo152953e(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                        Intrinsics.m151744j(fromSuper, "fromSuper");
                        Intrinsics.m151744j(fromCurrent, "fromCurrent");
                        throw new IllegalStateException(("Conflict in scope of " + this.m156705l() + ": " + fromSuper + " vs " + fromCurrent).toString());
                    }
                });
            }
        }
        return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157697c(arrayList);
    }

    /* JADX INFO: renamed from: k */
    private final List m156704k() {
        return (List) StorageKt.m157096a(this.f179339c, this, f179337d[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: b */
    public Collection mo152943b(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        List listM156704k = m156704k();
        SmartList smartList = new SmartList();
        for (Object obj : listM156704k) {
            if ((obj instanceof SimpleFunctionDescriptor) && Intrinsics.m151739e(((SimpleFunctionDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: c */
    public Collection mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        List listM156704k = m156704k();
        SmartList smartList = new SmartList();
        for (Object obj : listM156704k) {
            if ((obj instanceof PropertyDescriptor) && Intrinsics.m151739e(((PropertyDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        return !kindFilter.m156686a(DescriptorKindFilter.f179322p.m156688m()) ? CollectionsKt.m151042n() : m156704k();
    }

    /* JADX INFO: renamed from: i */
    protected abstract List mo152555i();

    /* JADX INFO: renamed from: l */
    protected final ClassDescriptor m156705l() {
        return this.f179338b;
    }
}
