package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.resolve.MemberComparator;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DeserializedMemberScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ KProperty[] f179610f = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(DeserializedMemberScope.class), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(DeserializedMemberScope.class), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b */
    private final DeserializationContext f179611b;

    /* JADX INFO: renamed from: c */
    private final Implementation f179612c;

    /* JADX INFO: renamed from: d */
    private final NotNullLazyValue f179613d;

    /* JADX INFO: renamed from: e */
    private final NullableLazyValue f179614e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes5.dex */
    interface Implementation {
        /* JADX INFO: renamed from: a */
        Set mo156977a();

        /* JADX INFO: renamed from: b */
        Collection mo156978b(Name name, LookupLocation lookupLocation);

        /* JADX INFO: renamed from: c */
        Collection mo156979c(Name name, LookupLocation lookupLocation);

        /* JADX INFO: renamed from: d */
        Set mo156980d();

        /* JADX INFO: renamed from: e */
        void mo156981e(Collection collection, DescriptorKindFilter descriptorKindFilter, Function1 function1, LookupLocation lookupLocation);

        /* JADX INFO: renamed from: f */
        TypeAliasDescriptor mo156982f(Name name);

        /* JADX INFO: renamed from: g */
        Set mo156983g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    @SourceDebugExtension
    final class NoReorderImplementation implements Implementation {

        /* JADX INFO: renamed from: o */
        static final /* synthetic */ KProperty[] f179615o = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "allFunctions", "getAllFunctions()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "allProperties", "getAllProperties()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(NoReorderImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a */
        private final List f179616a;

        /* JADX INFO: renamed from: b */
        private final List f179617b;

        /* JADX INFO: renamed from: c */
        private final List f179618c;

        /* JADX INFO: renamed from: d */
        private final NotNullLazyValue f179619d;

        /* JADX INFO: renamed from: e */
        private final NotNullLazyValue f179620e;

        /* JADX INFO: renamed from: f */
        private final NotNullLazyValue f179621f;

        /* JADX INFO: renamed from: g */
        private final NotNullLazyValue f179622g;

        /* JADX INFO: renamed from: h */
        private final NotNullLazyValue f179623h;

        /* JADX INFO: renamed from: i */
        private final NotNullLazyValue f179624i;

        /* JADX INFO: renamed from: j */
        private final NotNullLazyValue f179625j;

        /* JADX INFO: renamed from: k */
        private final NotNullLazyValue f179626k;

        /* JADX INFO: renamed from: l */
        private final NotNullLazyValue f179627l;

        /* JADX INFO: renamed from: m */
        private final NotNullLazyValue f179628m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ DeserializedMemberScope f179629n;

        public NoReorderImplementation(final DeserializedMemberScope deserializedMemberScope, List functionList, List propertyList, List typeAliasList) {
            Intrinsics.m151744j(functionList, "functionList");
            Intrinsics.m151744j(propertyList, "propertyList");
            Intrinsics.m151744j(typeAliasList, "typeAliasList");
            this.f179629n = deserializedMemberScope;
            this.f179616a = functionList;
            this.f179617b = propertyList;
            this.f179618c = deserializedMemberScope.m156974p().m156815c().m156790g().mo156811f() ? typeAliasList : CollectionsKt.m151042n();
            this.f179619d = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<List<? extends SimpleFunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$declaredFunctions$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return this.f179633g.m157006v();
                }
            });
            this.f179620e = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<List<? extends PropertyDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$declaredProperties$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return this.f179634g.m157009y();
                }
            });
            this.f179621f = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<List<? extends TypeAliasDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$allTypeAliases$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return this.f179632g.m157010z();
                }
            });
            this.f179622g = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<List<? extends SimpleFunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$allFunctions$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return CollectionsKt.m151106T0(this.f179630g.m156987D(), this.f179630g.m157004t());
                }
            });
            this.f179623h = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<List<? extends PropertyDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$allProperties$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return CollectionsKt.m151106T0(this.f179631g.m156988E(), this.f179631g.m157005u());
                }
            });
            this.f179624i = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<Map<Name, ? extends TypeAliasDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$typeAliasesByName$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Map invoke() {
                    List listM156986C = this.f179639g.m156986C();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(listM156986C, 10)), 16));
                    for (Object obj : listM156986C) {
                        Name name = ((TypeAliasDescriptor) obj).getName();
                        Intrinsics.m151743i(name, "it.name");
                        linkedHashMap.put(name, obj);
                    }
                    return linkedHashMap;
                }
            });
            this.f179625j = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<Map<Name, ? extends List<? extends SimpleFunctionDescriptor>>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$functionsByName$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Map invoke() {
                    List listM156984A = this.f179637g.m156984A();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj : listM156984A) {
                        Name name = ((SimpleFunctionDescriptor) obj).getName();
                        Intrinsics.m151743i(name, "it.name");
                        Object arrayList = linkedHashMap.get(name);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(name, arrayList);
                        }
                        ((List) arrayList).add(obj);
                    }
                    return linkedHashMap;
                }
            });
            this.f179626k = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<Map<Name, ? extends List<? extends PropertyDescriptor>>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$propertiesByName$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Map invoke() {
                    List listM156985B = this.f179638g.m156985B();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj : listM156985B) {
                        Name name = ((PropertyDescriptor) obj).getName();
                        Intrinsics.m151743i(name, "it.name");
                        Object arrayList = linkedHashMap.get(name);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(name, arrayList);
                        }
                        ((List) arrayList).add(obj);
                    }
                    return linkedHashMap;
                }
            });
            this.f179627l = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$functionNames$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Set invoke() {
                    DeserializedMemberScope.NoReorderImplementation noReorderImplementation = this.f179635g;
                    List list = noReorderImplementation.f179616a;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    DeserializedMemberScope deserializedMemberScope2 = noReorderImplementation.f179629n;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(NameResolverUtilKt.m156853b(deserializedMemberScope2.m156974p().m156819g(), ((ProtoBuf.Function) ((MessageLite) it.next())).m154735a0()));
                    }
                    return SetsKt.m151249l(linkedHashSet, deserializedMemberScope.mo156945t());
                }
            });
            this.f179628m = deserializedMemberScope.m156974p().m156820h().mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$NoReorderImplementation$variableNames$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Set invoke() {
                    DeserializedMemberScope.NoReorderImplementation noReorderImplementation = this.f179640g;
                    List list = noReorderImplementation.f179617b;
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    DeserializedMemberScope deserializedMemberScope2 = noReorderImplementation.f179629n;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(NameResolverUtilKt.m156853b(deserializedMemberScope2.m156974p().m156819g(), ((ProtoBuf.Property) ((MessageLite) it.next())).m154899Z()));
                    }
                    return SetsKt.m151249l(linkedHashSet, deserializedMemberScope.mo156946u());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A */
        public final List m156984A() {
            return (List) StorageKt.m157096a(this.f179622g, this, f179615o[3]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: B */
        public final List m156985B() {
            return (List) StorageKt.m157096a(this.f179623h, this, f179615o[4]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C */
        public final List m156986C() {
            return (List) StorageKt.m157096a(this.f179621f, this, f179615o[2]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D */
        public final List m156987D() {
            return (List) StorageKt.m157096a(this.f179619d, this, f179615o[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E */
        public final List m156988E() {
            return (List) StorageKt.m157096a(this.f179620e, this, f179615o[1]);
        }

        /* JADX INFO: renamed from: F */
        private final Map m156989F() {
            return (Map) StorageKt.m157096a(this.f179625j, this, f179615o[6]);
        }

        /* JADX INFO: renamed from: G */
        private final Map m156990G() {
            return (Map) StorageKt.m157096a(this.f179626k, this, f179615o[7]);
        }

        /* JADX INFO: renamed from: H */
        private final Map m156991H() {
            return (Map) StorageKt.m157096a(this.f179624i, this, f179615o[5]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public final List m157004t() {
            Set setMo156945t = this.f179629n.mo156945t();
            ArrayList arrayList = new ArrayList();
            Iterator it = setMo156945t.iterator();
            while (it.hasNext()) {
                CollectionsKt.m151060E(arrayList, m157007w((Name) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public final List m157005u() {
            Set setMo156946u = this.f179629n.mo156946u();
            ArrayList arrayList = new ArrayList();
            Iterator it = setMo156946u.iterator();
            while (it.hasNext()) {
                CollectionsKt.m151060E(arrayList, m157008x((Name) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public final List m157006v() {
            List list = this.f179616a;
            DeserializedMemberScope deserializedMemberScope = this.f179629n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM156845j = deserializedMemberScope.m156974p().m156818f().m156845j((ProtoBuf.Function) ((MessageLite) it.next()));
                if (!deserializedMemberScope.mo156947x(simpleFunctionDescriptorM156845j)) {
                    simpleFunctionDescriptorM156845j = null;
                }
                if (simpleFunctionDescriptorM156845j != null) {
                    arrayList.add(simpleFunctionDescriptorM156845j);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: w */
        private final List m157007w(Name name) {
            List listM156987D = m156987D();
            DeserializedMemberScope deserializedMemberScope = this.f179629n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM156987D) {
                if (Intrinsics.m151739e(((DeclarationDescriptor) obj).getName(), name)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo156941k(name, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* JADX INFO: renamed from: x */
        private final List m157008x(Name name) {
            List listM156988E = m156988E();
            DeserializedMemberScope deserializedMemberScope = this.f179629n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM156988E) {
                if (Intrinsics.m151739e(((DeclarationDescriptor) obj).getName(), name)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            deserializedMemberScope.mo156942l(name, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y */
        public final List m157009y() {
            List list = this.f179617b;
            DeserializedMemberScope deserializedMemberScope = this.f179629n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PropertyDescriptor propertyDescriptorM156846l = deserializedMemberScope.m156974p().m156818f().m156846l((ProtoBuf.Property) ((MessageLite) it.next()));
                if (propertyDescriptorM156846l != null) {
                    arrayList.add(propertyDescriptorM156846l);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public final List m157010z() {
            List list = this.f179618c;
            DeserializedMemberScope deserializedMemberScope = this.f179629n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                TypeAliasDescriptor typeAliasDescriptorM156847m = deserializedMemberScope.m156974p().m156818f().m156847m((ProtoBuf.TypeAlias) ((MessageLite) it.next()));
                if (typeAliasDescriptorM156847m != null) {
                    arrayList.add(typeAliasDescriptorM156847m);
                }
            }
            return arrayList;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: a */
        public Set mo156977a() {
            return (Set) StorageKt.m157096a(this.f179627l, this, f179615o[8]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: b */
        public Collection mo156978b(Name name, LookupLocation location) {
            Collection collection;
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(location, "location");
            return (mo156977a().contains(name) && (collection = (Collection) m156989F().get(name)) != null) ? collection : CollectionsKt.m151042n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: c */
        public Collection mo156979c(Name name, LookupLocation location) {
            Collection collection;
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(location, "location");
            return (mo156980d().contains(name) && (collection = (Collection) m156990G().get(name)) != null) ? collection : CollectionsKt.m151042n();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: d */
        public Set mo156980d() {
            return (Set) StorageKt.m157096a(this.f179628m, this, f179615o[9]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: e */
        public void mo156981e(Collection result, DescriptorKindFilter kindFilter, Function1 nameFilter, LookupLocation location) {
            Intrinsics.m151744j(result, "result");
            Intrinsics.m151744j(kindFilter, "kindFilter");
            Intrinsics.m151744j(nameFilter, "nameFilter");
            Intrinsics.m151744j(location, "location");
            if (kindFilter.m156686a(DescriptorKindFilter.f179309c.m156699i())) {
                for (Object obj : m156985B()) {
                    Name name = ((PropertyDescriptor) obj).getName();
                    Intrinsics.m151743i(name, "it.name");
                    if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                        result.add(obj);
                    }
                }
            }
            if (kindFilter.m156686a(DescriptorKindFilter.f179309c.m156694d())) {
                for (Object obj2 : m156984A()) {
                    Name name2 = ((SimpleFunctionDescriptor) obj2).getName();
                    Intrinsics.m151743i(name2, "it.name");
                    if (((Boolean) nameFilter.invoke(name2)).booleanValue()) {
                        result.add(obj2);
                    }
                }
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: f */
        public TypeAliasDescriptor mo156982f(Name name) {
            Intrinsics.m151744j(name, "name");
            return (TypeAliasDescriptor) m156991H().get(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: g */
        public Set mo156983g() {
            List list = this.f179618c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            DeserializedMemberScope deserializedMemberScope = this.f179629n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(NameResolverUtilKt.m156853b(deserializedMemberScope.m156974p().m156819g(), ((ProtoBuf.TypeAlias) ((MessageLite) it.next())).m155151T()));
            }
            return linkedHashSet;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    final class OptimizedImplementation implements Implementation {

        /* JADX INFO: renamed from: j */
        static final /* synthetic */ KProperty[] f179642j = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(OptimizedImplementation.class), "functionNames", "getFunctionNames()Ljava/util/Set;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(OptimizedImplementation.class), "variableNames", "getVariableNames()Ljava/util/Set;"))};

        /* JADX INFO: renamed from: a */
        private final Map f179643a;

        /* JADX INFO: renamed from: b */
        private final Map f179644b;

        /* JADX INFO: renamed from: c */
        private final Map f179645c;

        /* JADX INFO: renamed from: d */
        private final MemoizedFunctionToNotNull f179646d;

        /* JADX INFO: renamed from: e */
        private final MemoizedFunctionToNotNull f179647e;

        /* JADX INFO: renamed from: f */
        private final MemoizedFunctionToNullable f179648f;

        /* JADX INFO: renamed from: g */
        private final NotNullLazyValue f179649g;

        /* JADX INFO: renamed from: h */
        private final NotNullLazyValue f179650h;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ DeserializedMemberScope f179651i;

        public OptimizedImplementation(DeserializedMemberScope deserializedMemberScope, List functionList, List propertyList, List typeAliasList) throws IOException {
            Map mapK;
            Intrinsics.m151744j(functionList, "functionList");
            Intrinsics.m151744j(propertyList, "propertyList");
            Intrinsics.m151744j(typeAliasList, "typeAliasList");
            this.f179651i = deserializedMemberScope;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                Name nameM156853b = NameResolverUtilKt.m156853b(deserializedMemberScope.m156974p().m156819g(), ((ProtoBuf.Function) ((MessageLite) obj)).m154735a0());
                Object arrayList = linkedHashMap.get(nameM156853b);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(nameM156853b, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f179643a = m157024p(linkedHashMap);
            DeserializedMemberScope deserializedMemberScope2 = this.f179651i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                Name nameM156853b2 = NameResolverUtilKt.m156853b(deserializedMemberScope2.m156974p().m156819g(), ((ProtoBuf.Property) ((MessageLite) obj2)).m154899Z());
                Object arrayList2 = linkedHashMap2.get(nameM156853b2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(nameM156853b2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f179644b = m157024p(linkedHashMap2);
            if (this.f179651i.m156974p().m156815c().m156790g().mo156811f()) {
                DeserializedMemberScope deserializedMemberScope3 = this.f179651i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : typeAliasList) {
                    Name nameM156853b3 = NameResolverUtilKt.m156853b(deserializedMemberScope3.m156974p().m156819g(), ((ProtoBuf.TypeAlias) ((MessageLite) obj3)).m155151T());
                    Object arrayList3 = linkedHashMap3.get(nameM156853b3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(nameM156853b3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapK = m157024p(linkedHashMap3);
            } else {
                mapK = MapsKt.m151206k();
            }
            this.f179645c = mapK;
            this.f179646d = this.f179651i.m156974p().m156820h().mo157062i(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$functions$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Collection invoke(Name it) {
                    Intrinsics.m151744j(it, "it");
                    return this.f179657g.m157021m(it);
                }
            });
            this.f179647e = this.f179651i.m156974p().m156820h().mo157062i(new Function1<Name, Collection<? extends PropertyDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$properties$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Collection invoke(Name it) {
                    Intrinsics.m151744j(it, "it");
                    return this.f179658g.m157022n(it);
                }
            });
            this.f179648f = this.f179651i.m156974p().m156820h().mo157056c(new Function1<Name, TypeAliasDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$typeAliasByName$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final TypeAliasDescriptor invoke(Name it) {
                    Intrinsics.m151744j(it, "it");
                    return this.f179659g.m157023o(it);
                }
            });
            StorageManager storageManagerM156820h = this.f179651i.m156974p().m156820h();
            final DeserializedMemberScope deserializedMemberScope4 = this.f179651i;
            this.f179649g = storageManagerM156820h.mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$functionNames$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Set invoke() {
                    return SetsKt.m151249l(this.f179655g.f179643a.keySet(), deserializedMemberScope4.mo156945t());
                }
            });
            StorageManager storageManagerM156820h2 = this.f179651i.m156974p().m156820h();
            final DeserializedMemberScope deserializedMemberScope5 = this.f179651i;
            this.f179650h = storageManagerM156820h2.mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$OptimizedImplementation$variableNames$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Set invoke() {
                    return SetsKt.m151249l(this.f179660g.f179644b.keySet(), deserializedMemberScope5.mo156946u());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x002c  */
        /* JADX INFO: renamed from: m */
        public final Collection m157021m(Name name) {
            List<ProtoBuf.Function> listN;
            Map map = this.f179643a;
            Parser PARSER = ProtoBuf.Function.f178218y;
            Intrinsics.m151743i(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f179651i;
            byte[] bArr = (byte[]) map.get(name);
            if (bArr != null) {
                List listO = SequencesKt.m157807O(SequencesKt.m157786j(new C25081xb5e458c1(PARSER, new ByteArrayInputStream(bArr), this.f179651i)));
                if (listO != null) {
                    listN = listO;
                } else {
                    listN = CollectionsKt.m151042n();
                }
            } else {
                listN = CollectionsKt.m151042n();
            }
            ArrayList arrayList = new ArrayList(listN.size());
            for (ProtoBuf.Function it : listN) {
                MemberDeserializer memberDeserializerM156818f = deserializedMemberScope.m156974p().m156818f();
                Intrinsics.m151743i(it, "it");
                SimpleFunctionDescriptor simpleFunctionDescriptorM156845j = memberDeserializerM156818f.m156845j(it);
                if (!deserializedMemberScope.mo156947x(simpleFunctionDescriptorM156845j)) {
                    simpleFunctionDescriptorM156845j = null;
                }
                if (simpleFunctionDescriptorM156845j != null) {
                    arrayList.add(simpleFunctionDescriptorM156845j);
                }
            }
            deserializedMemberScope.mo156941k(name, arrayList);
            return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157697c(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x002c  */
        /* JADX INFO: renamed from: n */
        public final Collection m157022n(Name name) {
            List<ProtoBuf.Property> listN;
            Map map = this.f179644b;
            Parser PARSER = ProtoBuf.Property.f178300y;
            Intrinsics.m151743i(PARSER, "PARSER");
            DeserializedMemberScope deserializedMemberScope = this.f179651i;
            byte[] bArr = (byte[]) map.get(name);
            if (bArr != null) {
                List listO = SequencesKt.m157807O(SequencesKt.m157786j(new C25081xb5e458c1(PARSER, new ByteArrayInputStream(bArr), this.f179651i)));
                if (listO != null) {
                    listN = listO;
                } else {
                    listN = CollectionsKt.m151042n();
                }
            } else {
                listN = CollectionsKt.m151042n();
            }
            ArrayList arrayList = new ArrayList(listN.size());
            for (ProtoBuf.Property it : listN) {
                MemberDeserializer memberDeserializerM156818f = deserializedMemberScope.m156974p().m156818f();
                Intrinsics.m151743i(it, "it");
                PropertyDescriptor propertyDescriptorM156846l = memberDeserializerM156818f.m156846l(it);
                if (propertyDescriptorM156846l != null) {
                    arrayList.add(propertyDescriptorM156846l);
                }
            }
            deserializedMemberScope.mo156942l(name, arrayList);
            return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157697c(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public final TypeAliasDescriptor m157023o(Name name) {
            ProtoBuf.TypeAlias typeAliasM155140l0;
            byte[] bArr = (byte[]) this.f179645c.get(name);
            if (bArr == null || (typeAliasM155140l0 = ProtoBuf.TypeAlias.m155140l0(new ByteArrayInputStream(bArr), this.f179651i.m156974p().m156815c().m156793j())) == null) {
                return null;
            }
            return this.f179651i.m156974p().m156818f().m156847m(typeAliasM155140l0);
        }

        /* JADX INFO: renamed from: p */
        private final Map m157024p(Map map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((AbstractMessageLite) it.next()).m155716c(byteArrayOutputStream);
                    arrayList.add(Unit.f175455a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: a */
        public Set mo156977a() {
            return (Set) StorageKt.m157096a(this.f179649g, this, f179642j[0]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: b */
        public Collection mo156978b(Name name, LookupLocation location) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(location, "location");
            return !mo156977a().contains(name) ? CollectionsKt.m151042n() : (Collection) this.f179646d.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: c */
        public Collection mo156979c(Name name, LookupLocation location) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(location, "location");
            return !mo156980d().contains(name) ? CollectionsKt.m151042n() : (Collection) this.f179647e.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: d */
        public Set mo156980d() {
            return (Set) StorageKt.m157096a(this.f179650h, this, f179642j[1]);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: e */
        public void mo156981e(Collection result, DescriptorKindFilter kindFilter, Function1 nameFilter, LookupLocation location) {
            Intrinsics.m151744j(result, "result");
            Intrinsics.m151744j(kindFilter, "kindFilter");
            Intrinsics.m151744j(nameFilter, "nameFilter");
            Intrinsics.m151744j(location, "location");
            if (kindFilter.m156686a(DescriptorKindFilter.f179309c.m156699i())) {
                Set<Name> setMo156980d = mo156980d();
                ArrayList arrayList = new ArrayList();
                for (Name name : setMo156980d) {
                    if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                        arrayList.addAll(mo156979c(name, location));
                    }
                }
                MemberComparator.NameAndTypeMemberComparator INSTANCE = MemberComparator.NameAndTypeMemberComparator.f179196b;
                Intrinsics.m151743i(INSTANCE, "INSTANCE");
                CollectionsKt.m151059D(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            if (kindFilter.m156686a(DescriptorKindFilter.f179309c.m156694d())) {
                Set<Name> setMo156977a = mo156977a();
                ArrayList arrayList2 = new ArrayList();
                for (Name name2 : setMo156977a) {
                    if (((Boolean) nameFilter.invoke(name2)).booleanValue()) {
                        arrayList2.addAll(mo156978b(name2, location));
                    }
                }
                MemberComparator.NameAndTypeMemberComparator INSTANCE2 = MemberComparator.NameAndTypeMemberComparator.f179196b;
                Intrinsics.m151743i(INSTANCE2, "INSTANCE");
                CollectionsKt.m151059D(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: f */
        public TypeAliasDescriptor mo156982f(Name name) {
            Intrinsics.m151744j(name, "name");
            return (TypeAliasDescriptor) this.f179648f.invoke(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope.Implementation
        /* JADX INFO: renamed from: g */
        public Set mo156983g() {
            return this.f179645c.keySet();
        }
    }

    protected DeserializedMemberScope(DeserializationContext c3, List functionList, List propertyList, List typeAliasList, final Function0 classNames) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(functionList, "functionList");
        Intrinsics.m151744j(propertyList, "propertyList");
        Intrinsics.m151744j(typeAliasList, "typeAliasList");
        Intrinsics.m151744j(classNames, "classNames");
        this.f179611b = c3;
        this.f179612c = m156969n(functionList, propertyList, typeAliasList);
        this.f179613d = c3.m156820h().mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$classNames$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Set invoke() {
                return CollectionsKt.m151147t1((Iterable) classNames.invoke());
            }
        });
        this.f179614e = c3.m156820h().mo157060g(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope$classifierNamesLazy$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Set invoke() {
                Set setMo156944s = this.f179663g.mo156944s();
                if (setMo156944s == null) {
                    return null;
                }
                return SetsKt.m151249l(SetsKt.m151249l(this.f179663g.m156975q(), this.f179663g.f179612c.mo156983g()), setMo156944s);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    private final Implementation m156969n(List list, List list2, List list3) {
        return this.f179611b.m156815c().m156790g().mo156809d() ? new NoReorderImplementation(this, list, list2, list3) : new OptimizedImplementation(this, list, list2, list3);
    }

    /* JADX INFO: renamed from: o */
    private final ClassDescriptor m156970o(Name name) {
        return this.f179611b.m156815c().m156785b(mo156943m(name));
    }

    /* JADX INFO: renamed from: r */
    private final Set m156971r() {
        return (Set) StorageKt.m157097b(this.f179614e, this, f179610f[1]);
    }

    /* JADX INFO: renamed from: v */
    private final TypeAliasDescriptor m156972v(Name name) {
        return this.f179612c.mo156982f(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: a */
    public Set mo152942a() {
        return this.f179612c.mo156977a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: b */
    public Collection mo152943b(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return this.f179612c.mo156978b(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: c */
    public Collection mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return this.f179612c.mo156979c(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: d */
    public Set mo152945d() {
        return this.f179612c.mo156980d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: e */
    public Set mo152946e() {
        return m156971r();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        if (mo156976w(name)) {
            return m156970o(name);
        }
        if (this.f179612c.mo156983g().contains(name)) {
            return m156972v(name);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    protected abstract void mo156940i(Collection collection, Function1 function1);

    /* JADX INFO: renamed from: j */
    protected final Collection m156973j(DescriptorKindFilter kindFilter, Function1 nameFilter, LookupLocation location) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        Intrinsics.m151744j(location, "location");
        ArrayList arrayList = new ArrayList(0);
        DescriptorKindFilter.Companion companion = DescriptorKindFilter.f179309c;
        if (kindFilter.m156686a(companion.m156697g())) {
            mo156940i(arrayList, nameFilter);
        }
        this.f179612c.mo156981e(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.m156686a(companion.m156693c())) {
            for (Name name : m156975q()) {
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(arrayList, m156970o(name));
                }
            }
        }
        if (kindFilter.m156686a(DescriptorKindFilter.f179309c.m156698h())) {
            for (Name name2 : this.f179612c.mo156983g()) {
                if (((Boolean) nameFilter.invoke(name2)).booleanValue()) {
                    kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(arrayList, this.f179612c.mo156982f(name2));
                }
            }
        }
        return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157697c(arrayList);
    }

    /* JADX INFO: renamed from: k */
    protected void mo156941k(Name name, List functions) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(functions, "functions");
    }

    /* JADX INFO: renamed from: l */
    protected void mo156942l(Name name, List descriptors) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(descriptors, "descriptors");
    }

    /* JADX INFO: renamed from: m */
    protected abstract ClassId mo156943m(Name name);

    /* JADX INFO: renamed from: p */
    protected final DeserializationContext m156974p() {
        return this.f179611b;
    }

    /* JADX INFO: renamed from: q */
    public final Set m156975q() {
        return (Set) StorageKt.m157096a(this.f179613d, this, f179610f[0]);
    }

    /* JADX INFO: renamed from: s */
    protected abstract Set mo156944s();

    /* JADX INFO: renamed from: t */
    protected abstract Set mo156945t();

    /* JADX INFO: renamed from: u */
    protected abstract Set mo156946u();

    /* JADX INFO: renamed from: w */
    protected boolean mo156976w(Name name) {
        Intrinsics.m151744j(name, "name");
        return m156975q().contains(name);
    }

    /* JADX INFO: renamed from: x */
    protected boolean mo156947x(SimpleFunctionDescriptor function) {
        Intrinsics.m151744j(function, "function");
        return true;
    }
}
