package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDeclarationsFromSupertypeConflictDataKey;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.CliSealedClassInheritorsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextClassReceiver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlagsUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ValueClassUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class DeserializedClassDescriptor extends AbstractClassDescriptor implements DeserializedDescriptor {

    /* JADX INFO: renamed from: A */
    private final Annotations f179560A;

    /* JADX INFO: renamed from: h */
    private final ProtoBuf.Class f179561h;

    /* JADX INFO: renamed from: i */
    private final BinaryVersion f179562i;

    /* JADX INFO: renamed from: j */
    private final SourceElement f179563j;

    /* JADX INFO: renamed from: k */
    private final ClassId f179564k;

    /* JADX INFO: renamed from: l */
    private final Modality f179565l;

    /* JADX INFO: renamed from: m */
    private final DescriptorVisibility f179566m;

    /* JADX INFO: renamed from: n */
    private final ClassKind f179567n;

    /* JADX INFO: renamed from: o */
    private final DeserializationContext f179568o;

    /* JADX INFO: renamed from: p */
    private final MemberScopeImpl f179569p;

    /* JADX INFO: renamed from: q */
    private final DeserializedClassTypeConstructor f179570q;

    /* JADX INFO: renamed from: r */
    private final ScopesHolderForClass f179571r;

    /* JADX INFO: renamed from: s */
    private final EnumEntryClassDescriptors f179572s;

    /* JADX INFO: renamed from: t */
    private final DeclarationDescriptor f179573t;

    /* JADX INFO: renamed from: u */
    private final NullableLazyValue f179574u;

    /* JADX INFO: renamed from: v */
    private final NotNullLazyValue f179575v;

    /* JADX INFO: renamed from: w */
    private final NullableLazyValue f179576w;

    /* JADX INFO: renamed from: x */
    private final NotNullLazyValue f179577x;

    /* JADX INFO: renamed from: y */
    private final NullableLazyValue f179578y;

    /* JADX INFO: renamed from: z */
    private final ProtoContainer.Class f179579z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes9.dex */
    @SourceDebugExtension
    final class DeserializedClassMemberScope extends DeserializedMemberScope {

        /* JADX INFO: renamed from: g */
        private final KotlinTypeRefiner f179580g;

        /* JADX INFO: renamed from: h */
        private final NotNullLazyValue f179581h;

        /* JADX INFO: renamed from: i */
        private final NotNullLazyValue f179582i;

        /* JADX INFO: renamed from: j */
        final /* synthetic */ DeserializedClassDescriptor f179583j;

        public DeserializedClassMemberScope(DeserializedClassDescriptor deserializedClassDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f179583j = deserializedClassDescriptor;
            DeserializationContext deserializationContextM156929V0 = deserializedClassDescriptor.m156929V0();
            List listM154452F0 = deserializedClassDescriptor.m156930W0().m154452F0();
            Intrinsics.m151743i(listM154452F0, "classProto.functionList");
            List listM154466T0 = deserializedClassDescriptor.m156930W0().m154466T0();
            Intrinsics.m151743i(listM154466T0, "classProto.propertyList");
            List listM154474b1 = deserializedClassDescriptor.m156930W0().m154474b1();
            Intrinsics.m151743i(listM154474b1, "classProto.typeAliasList");
            List listM154463Q0 = deserializedClassDescriptor.m156930W0().m154463Q0();
            Intrinsics.m151743i(listM154463Q0, "classProto.nestedClassNameList");
            List list = listM154463Q0;
            NameResolver nameResolverM156819g = deserializedClassDescriptor.m156929V0().m156819g();
            final ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(NameResolverUtilKt.m156853b(nameResolverM156819g, ((Number) it.next()).intValue()));
            }
            super(deserializationContextM156929V0, listM154452F0, listM154466T0, listM154474b1, new Function0<List<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return arrayList;
                }
            });
            this.f179580g = kotlinTypeRefiner;
            this.f179581h = m156974p().m156820h().mo157058e(new Function0<Collection<? extends DeclarationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$allDescriptors$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Collection invoke() {
                    return this.f179585g.m156973j(DescriptorKindFilter.f179321o, MemberScope.f179346a.m156708a(), NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                }
            });
            this.f179582i = m156974p().m156820h().mo157058e(new Function0<Collection<? extends KotlinType>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$refinedSupertypes$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Collection invoke() {
                    return this.f179587g.f179580g.mo157502g(this.f179587g.m156936B());
                }
            });
        }

        /* JADX INFO: renamed from: A */
        private final void m156935A(Name name, Collection collection, final List list) {
            m156974p().m156815c().m156796m().mo157521b().m156431v(name, collection, new ArrayList(list), m156936B(), new NonReportingOverrideStrategy() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$generateFakeOverrides$1
                @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
                /* JADX INFO: renamed from: a */
                public void mo152952a(CallableMemberDescriptor fakeOverride) {
                    Intrinsics.m151744j(fakeOverride, "fakeOverride");
                    OverridingUtil.m156401K(fakeOverride, null);
                    list.add(fakeOverride);
                }

                @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
                /* JADX INFO: renamed from: e */
                protected void mo152953e(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                    Intrinsics.m151744j(fromSuper, "fromSuper");
                    Intrinsics.m151744j(fromCurrent, "fromCurrent");
                    if (fromCurrent instanceof FunctionDescriptorImpl) {
                        ((FunctionDescriptorImpl) fromCurrent).m152966Q0(DeserializedDeclarationsFromSupertypeConflictDataKey.f176759a, fromSuper);
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: B */
        public final DeserializedClassDescriptor m156936B() {
            return this.f179583j;
        }

        /* JADX INFO: renamed from: C */
        public void m156939C(Name name, LookupLocation location) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(location, "location");
            UtilsKt.m153310a(m156974p().m156815c().m156798o(), location, m156936B(), name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        /* JADX INFO: renamed from: b */
        public Collection mo152943b(Name name, LookupLocation location) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(location, "location");
            m156939C(name, location);
            return super.mo152943b(name, location);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        /* JADX INFO: renamed from: c */
        public Collection mo152944c(Name name, LookupLocation location) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(location, "location");
            m156939C(name, location);
            return super.mo152944c(name, location);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
        /* JADX INFO: renamed from: f */
        public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
            ClassDescriptor classDescriptorM156956f;
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(location, "location");
            m156939C(name, location);
            EnumEntryClassDescriptors enumEntryClassDescriptors = m156936B().f179572s;
            return (enumEntryClassDescriptors == null || (classDescriptorM156956f = enumEntryClassDescriptors.m156956f(name)) == null) ? super.mo153651f(name, location) : classDescriptorM156956f;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
        /* JADX INFO: renamed from: g */
        public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
            Intrinsics.m151744j(kindFilter, "kindFilter");
            Intrinsics.m151744j(nameFilter, "nameFilter");
            return (Collection) this.f179581h.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* JADX INFO: renamed from: i */
        protected void mo156940i(Collection result, Function1 nameFilter) {
            Intrinsics.m151744j(result, "result");
            Intrinsics.m151744j(nameFilter, "nameFilter");
            EnumEntryClassDescriptors enumEntryClassDescriptors = m156936B().f179572s;
            List listM156955d = enumEntryClassDescriptors != null ? enumEntryClassDescriptors.m156955d() : null;
            if (listM156955d == null) {
                listM156955d = CollectionsKt.m151042n();
            }
            result.addAll(listM156955d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* JADX INFO: renamed from: k */
        protected void mo156941k(Name name, List functions) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f179582i.invoke()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((KotlinType) it.next()).mo153889q().mo152943b(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            functions.addAll(m156974p().m156815c().m156786c().mo152636d(name, this.f179583j));
            m156935A(name, arrayList, functions);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* JADX INFO: renamed from: l */
        protected void mo156942l(Name name, List descriptors) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f179582i.invoke()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((KotlinType) it.next()).mo153889q().mo152944c(name, NoLookupLocation.FOR_ALREADY_TRACKED));
            }
            m156935A(name, arrayList, descriptors);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* JADX INFO: renamed from: m */
        protected ClassId mo156943m(Name name) {
            Intrinsics.m151744j(name, "name");
            ClassId classIdM155622d = this.f179583j.f179564k.m155622d(name);
            Intrinsics.m151743i(classIdM155622d, "classId.createNestedClassId(name)");
            return classIdM155622d;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* JADX INFO: renamed from: s */
        protected Set mo156944s() {
            List listMo152897i = m156936B().f179570q.mo152897i();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listMo152897i.iterator();
            while (it.hasNext()) {
                Set setMo152946e = ((KotlinType) it.next()).mo153889q().mo152946e();
                if (setMo152946e == null) {
                    return null;
                }
                CollectionsKt.m151060E(linkedHashSet, setMo152946e);
            }
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* JADX INFO: renamed from: t */
        protected Set mo156945t() {
            List listMo152897i = m156936B().f179570q.mo152897i();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listMo152897i.iterator();
            while (it.hasNext()) {
                CollectionsKt.m151060E(linkedHashSet, ((KotlinType) it.next()).mo153889q().mo152942a());
            }
            linkedHashSet.addAll(m156974p().m156815c().m156786c().mo152637e(this.f179583j));
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* JADX INFO: renamed from: u */
        protected Set mo156946u() {
            List listMo152897i = m156936B().f179570q.mo152897i();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listMo152897i.iterator();
            while (it.hasNext()) {
                CollectionsKt.m151060E(linkedHashSet, ((KotlinType) it.next()).mo153889q().mo152945d());
            }
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* JADX INFO: renamed from: x */
        protected boolean mo156947x(SimpleFunctionDescriptor function) {
            Intrinsics.m151744j(function, "function");
            return m156974p().m156815c().m156802s().mo152633a(this.f179583j, function);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @SourceDebugExtension
    private final class DeserializedClassTypeConstructor extends AbstractClassTypeConstructor {

        /* JADX INFO: renamed from: d */
        private final NotNullLazyValue f179588d;

        public DeserializedClassTypeConstructor() {
            super(DeserializedClassDescriptor.this.m156929V0().m156820h());
            this.f179588d = DeserializedClassDescriptor.this.m156929V0().m156820h().mo157058e(new Function0<List<? extends TypeParameterDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassTypeConstructor$parameters$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return TypeParameterUtilsKt.m152828d(deserializedClassDescriptor);
                }
            });
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: e */
        public boolean mo152539e() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List getParameters() {
            return (List) this.f179588d.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        /* JADX INFO: renamed from: l */
        protected Collection mo152540l() {
            String strM155666b;
            FqName fqNameM155620b;
            List listM155410o = ProtoTypeTableUtilKt.m155410o(DeserializedClassDescriptor.this.m156930W0(), DeserializedClassDescriptor.this.m156929V0().m156822j());
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM155410o, 10));
            Iterator it = listM155410o.iterator();
            while (it.hasNext()) {
                arrayList.add(deserializedClassDescriptor.m156929V0().m156821i().m156889q((ProtoBuf.Type) it.next()));
            }
            List listT0 = CollectionsKt.m151106T0(arrayList, DeserializedClassDescriptor.this.m156929V0().m156815c().m156786c().mo152635c(DeserializedClassDescriptor.this));
            ArrayList<NotFoundClasses.MockClassDescriptor> arrayList2 = new ArrayList();
            Iterator it2 = listT0.iterator();
            while (it2.hasNext()) {
                ClassifierDescriptor classifierDescriptorMo152538d = ((KotlinType) it2.next()).mo156539J0().mo152538d();
                NotFoundClasses.MockClassDescriptor mockClassDescriptor = classifierDescriptorMo152538d instanceof NotFoundClasses.MockClassDescriptor ? (NotFoundClasses.MockClassDescriptor) classifierDescriptorMo152538d : null;
                if (mockClassDescriptor != null) {
                    arrayList2.add(mockClassDescriptor);
                }
            }
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterM156792i = DeserializedClassDescriptor.this.m156929V0().m156815c().m156792i();
                DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
                for (NotFoundClasses.MockClassDescriptor mockClassDescriptor2 : arrayList2) {
                    ClassId classIdM156622k = DescriptorUtilsKt.m156622k(mockClassDescriptor2);
                    if (classIdM156622k == null || (fqNameM155620b = classIdM156622k.m155620b()) == null || (strM155666b = fqNameM155620b.m155631b()) == null) {
                        strM155666b = mockClassDescriptor2.getName().m155666b();
                    }
                    arrayList3.add(strM155666b);
                }
                errorReporterM156792i.mo153183b(deserializedClassDescriptor2, arrayList3);
            }
            return CollectionsKt.m151137o1(listT0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        /* JADX INFO: renamed from: q */
        protected SupertypeLoopChecker mo152541q() {
            return SupertypeLoopChecker.EMPTY.f176802a;
        }

        public String toString() {
            String string = DeserializedClassDescriptor.this.getName().toString();
            Intrinsics.m151743i(string, "name.toString()");
            return string;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public DeserializedClassDescriptor mo152538d() {
            return DeserializedClassDescriptor.this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes8.dex */
    @SourceDebugExtension
    final class EnumEntryClassDescriptors {

        /* JADX INFO: renamed from: a */
        private final Map f179591a;

        /* JADX INFO: renamed from: b */
        private final MemoizedFunctionToNullable f179592b;

        /* JADX INFO: renamed from: c */
        private final NotNullLazyValue f179593c;

        public EnumEntryClassDescriptors() {
            List listM154447A0 = DeserializedClassDescriptor.this.m156930W0().m154447A0();
            Intrinsics.m151743i(listM154447A0, "classProto.enumEntryList");
            List list = listM154447A0;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(NameResolverUtilKt.m156853b(DeserializedClassDescriptor.this.m156929V0().m156819g(), ((ProtoBuf.EnumEntry) obj).m154637C()), obj);
            }
            this.f179591a = linkedHashMap;
            StorageManager storageManagerM156820h = DeserializedClassDescriptor.this.m156929V0().m156820h();
            final DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            this.f179592b = storageManagerM156820h.mo157056c(new Function1<Name, ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ClassDescriptor invoke(Name name) {
                    Intrinsics.m151744j(name, "name");
                    final ProtoBuf.EnumEntry enumEntry = (ProtoBuf.EnumEntry) this.f179595g.f179591a.get(name);
                    if (enumEntry == null) {
                        return null;
                    }
                    final DeserializedClassDescriptor deserializedClassDescriptor2 = deserializedClassDescriptor;
                    return EnumEntrySyntheticClassDescriptor.m152931H0(deserializedClassDescriptor2.m156929V0().m156820h(), deserializedClassDescriptor2, name, this.f179595g.f179593c, new DeserializedAnnotations(deserializedClassDescriptor2.m156929V0().m156820h(), new Function0<List<? extends AnnotationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$EnumEntryClassDescriptors$enumEntryByName$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final List invoke() {
                            return CollectionsKt.m151137o1(deserializedClassDescriptor2.m156929V0().m156815c().m156787d().mo154072c(deserializedClassDescriptor2.m156933a1(), enumEntry));
                        }
                    }), SourceElement.f176800a);
                }
            });
            this.f179593c = DeserializedClassDescriptor.this.m156929V0().m156820h().mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$EnumEntryClassDescriptors$enumMemberNames$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Set invoke() {
                    return this.f179599g.m156954e();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final Set m156954e() {
            HashSet hashSet = new HashSet();
            Iterator it = DeserializedClassDescriptor.this.mo152527m().mo152897i().iterator();
            while (it.hasNext()) {
                for (DeclarationDescriptor declarationDescriptor : ResolutionScope.DefaultImpls.m156711a(((KotlinType) it.next()).mo153889q(), null, null, 3, null)) {
                    if ((declarationDescriptor instanceof SimpleFunctionDescriptor) || (declarationDescriptor instanceof PropertyDescriptor)) {
                        hashSet.add(declarationDescriptor.getName());
                    }
                }
            }
            List listM154452F0 = DeserializedClassDescriptor.this.m156930W0().m154452F0();
            Intrinsics.m151743i(listM154452F0, "classProto.functionList");
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            Iterator it2 = listM154452F0.iterator();
            while (it2.hasNext()) {
                hashSet.add(NameResolverUtilKt.m156853b(deserializedClassDescriptor.m156929V0().m156819g(), ((ProtoBuf.Function) it2.next()).m154735a0()));
            }
            List listM154466T0 = DeserializedClassDescriptor.this.m156930W0().m154466T0();
            Intrinsics.m151743i(listM154466T0, "classProto.propertyList");
            DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
            Iterator it3 = listM154466T0.iterator();
            while (it3.hasNext()) {
                hashSet.add(NameResolverUtilKt.m156853b(deserializedClassDescriptor2.m156929V0().m156819g(), ((ProtoBuf.Property) it3.next()).m154899Z()));
            }
            return SetsKt.m151249l(hashSet, hashSet);
        }

        /* JADX INFO: renamed from: d */
        public final Collection m156955d() {
            Set setKeySet = this.f179591a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                ClassDescriptor classDescriptorM156956f = m156956f((Name) it.next());
                if (classDescriptorM156956f != null) {
                    arrayList.add(classDescriptorM156956f);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: f */
        public final ClassDescriptor m156956f(Name name) {
            Intrinsics.m151744j(name, "name");
            return (ClassDescriptor) this.f179592b.invoke(name);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedClassDescriptor(DeserializationContext outerContext, ProtoBuf.Class classProto, NameResolver nameResolver, BinaryVersion metadataVersion, SourceElement sourceElement) {
        super(outerContext.m156820h(), NameResolverUtilKt.m156852a(nameResolver, classProto.m154449C0()).m155626j());
        Intrinsics.m151744j(outerContext, "outerContext");
        Intrinsics.m151744j(classProto, "classProto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(metadataVersion, "metadataVersion");
        Intrinsics.m151744j(sourceElement, "sourceElement");
        this.f179561h = classProto;
        this.f179562i = metadataVersion;
        this.f179563j = sourceElement;
        this.f179564k = NameResolverUtilKt.m156852a(nameResolver, classProto.m154449C0());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f179520a;
        this.f179565l = protoEnumFlags.m156865b((ProtoBuf.Modality) Flags.f178594e.mo155380d(classProto.m154448B0()));
        this.f179566m = ProtoEnumFlagsUtilsKt.m156868a(protoEnumFlags, (ProtoBuf.Visibility) Flags.f178593d.mo155380d(classProto.m154448B0()));
        ClassKind classKindM156864a = protoEnumFlags.m156864a((ProtoBuf.Class.Kind) Flags.f178595f.mo155380d(classProto.m154448B0()));
        this.f179567n = classKindM156864a;
        List listM154477e1 = classProto.m154477e1();
        Intrinsics.m151743i(listM154477e1, "classProto.typeParameterList");
        ProtoBuf.TypeTable typeTableM154478f1 = classProto.m154478f1();
        Intrinsics.m151743i(typeTableM154478f1, "classProto.typeTable");
        TypeTable typeTable = new TypeTable(typeTableM154478f1);
        VersionRequirementTable.Companion companion = VersionRequirementTable.f178623b;
        ProtoBuf.VersionRequirementTable versionRequirementTableM154480h1 = classProto.m154480h1();
        Intrinsics.m151743i(versionRequirementTableM154480h1, "classProto.versionRequirementTable");
        DeserializationContext deserializationContextM156814a = outerContext.m156814a(this, listM154477e1, nameResolver, typeTable, companion.m155418a(versionRequirementTableM154480h1), metadataVersion);
        this.f179568o = deserializationContextM156814a;
        ClassKind classKind = ClassKind.ENUM_CLASS;
        this.f179569p = classKindM156864a == classKind ? new StaticScopeForKotlinEnum(deserializationContextM156814a.m156820h(), this) : MemberScope.Empty.f179350b;
        this.f179570q = new DeserializedClassTypeConstructor();
        this.f179571r = ScopesHolderForClass.f176791e.m152816a(this, deserializationContextM156814a.m156820h(), deserializationContextM156814a.m156815c().m156796m().mo157522c(), new DeserializedClassDescriptor$memberScopeHolder$1(this));
        this.f179572s = classKindM156864a == classKind ? new EnumEntryClassDescriptors() : null;
        DeclarationDescriptor declarationDescriptorM156817e = outerContext.m156817e();
        this.f179573t = declarationDescriptorM156817e;
        this.f179574u = deserializationContextM156814a.m156820h().mo157060g(new Function0<ClassConstructorDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$primaryConstructor$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClassConstructorDescriptor invoke() {
                return this.f179603g.m156923R0();
            }
        });
        this.f179575v = deserializationContextM156814a.m156820h().mo157058e(new Function0<Collection<? extends ClassConstructorDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$constructors$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke() {
                return this.f179602g.m156922Q0();
            }
        });
        this.f179576w = deserializationContextM156814a.m156820h().mo157060g(new Function0<ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$companionObjectDescriptor$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke() {
                return this.f179601g.m156921P0();
            }
        });
        this.f179577x = deserializationContextM156814a.m156820h().mo157058e(new Function0<Collection<? extends ClassDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$sealedSubclasses$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke() {
                return this.f179604g.m156925T0();
            }
        });
        this.f179578y = deserializationContextM156814a.m156820h().mo157060g(new Function0<ValueClassRepresentation<SimpleType>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$valueClassRepresentation$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ValueClassRepresentation invoke() {
                return this.f179605g.m156926U0();
            }
        });
        NameResolver nameResolverM156819g = deserializationContextM156814a.m156819g();
        TypeTable typeTableM156822j = deserializationContextM156814a.m156822j();
        DeserializedClassDescriptor deserializedClassDescriptor = declarationDescriptorM156817e instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) declarationDescriptorM156817e : null;
        this.f179579z = new ProtoContainer.Class(classProto, nameResolverM156819g, typeTableM156822j, sourceElement, deserializedClassDescriptor != null ? deserializedClassDescriptor.f179579z : null);
        this.f179560A = !Flags.f178592c.mo155380d(classProto.m154448B0()).booleanValue() ? Annotations.f176841A8.m152862b() : new NonEmptyDeserializedAnnotations(deserializationContextM156814a.m156820h(), new Function0<List<? extends AnnotationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$annotations$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return CollectionsKt.m151137o1(this.f179600g.m156929V0().m156815c().m156787d().mo154071b(this.f179600g.m156933a1()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public final ClassDescriptor m156921P0() {
        if (!this.f179561h.m154481i1()) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo153651f = m156927X0().mo153651f(NameResolverUtilKt.m156853b(this.f179568o.m156819g(), this.f179561h.m154487o0()), NoLookupLocation.FROM_DESERIALIZATION);
        if (classifierDescriptorMo153651f instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo153651f;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public final Collection m156922Q0() {
        return CollectionsKt.m151106T0(CollectionsKt.m151106T0(m156924S0(), CollectionsKt.m151046r(mo152537y())), this.f179568o.m156815c().m156786c().mo152634b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public final ClassConstructorDescriptor m156923R0() {
        Object next;
        if (this.f179567n.m152687b()) {
            ClassConstructorDescriptorImpl classConstructorDescriptorImplM156333l = DescriptorFactory.m156333l(this, SourceElement.f176800a);
            classConstructorDescriptorImplM156333l.m152975c1(mo152678r());
            return classConstructorDescriptorImplM156333l;
        }
        List listM154492r0 = this.f179561h.m154492r0();
        Intrinsics.m151743i(listM154492r0, "classProto.constructorList");
        Iterator it = listM154492r0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (Flags.f178602m.mo155380d(((ProtoBuf.Constructor) next).m154550G()).booleanValue());
        ProtoBuf.Constructor constructor = (ProtoBuf.Constructor) next;
        if (constructor != null) {
            return this.f179568o.m156818f().m156844i(constructor, true);
        }
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    private final List m156924S0() {
        List listM154492r0 = this.f179561h.m154492r0();
        Intrinsics.m151743i(listM154492r0, "classProto.constructorList");
        ArrayList<ProtoBuf.Constructor> arrayList = new ArrayList();
        for (Object obj : listM154492r0) {
            Boolean boolMo155380d = Flags.f178602m.mo155380d(((ProtoBuf.Constructor) obj).m154550G());
            Intrinsics.m151743i(boolMo155380d, "IS_SECONDARY.get(it.flags)");
            if (boolMo155380d.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (ProtoBuf.Constructor it : arrayList) {
            MemberDeserializer memberDeserializerM156818f = this.f179568o.m156818f();
            Intrinsics.m151743i(it, "it");
            arrayList2.add(memberDeserializerM156818f.m156844i(it, false));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public final Collection m156925T0() {
        if (this.f179565l != Modality.SEALED) {
            return CollectionsKt.m151042n();
        }
        List<Integer> fqNames = this.f179561h.m154467U0();
        Intrinsics.m151743i(fqNames, "fqNames");
        if (fqNames.isEmpty()) {
            return CliSealedClassInheritorsProvider.f179173a.m156305a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer index : fqNames) {
            DeserializationComponents deserializationComponentsM156815c = this.f179568o.m156815c();
            NameResolver nameResolverM156819g = this.f179568o.m156819g();
            Intrinsics.m151743i(index, "index");
            ClassDescriptor classDescriptorM156785b = deserializationComponentsM156815c.m156785b(NameResolverUtilKt.m156852a(nameResolverM156819g, index.intValue()));
            if (classDescriptorM156785b != null) {
                arrayList.add(classDescriptorM156785b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public final ValueClassRepresentation m156926U0() {
        if (!isInline() && !mo152535t()) {
            return null;
        }
        ValueClassRepresentation valueClassRepresentationM156896a = ValueClassUtilKt.m156896a(this.f179561h, this.f179568o.m156819g(), this.f179568o.m156822j(), new DeserializedClassDescriptor$computeValueClassRepresentation$1(this.f179568o.m156821i()), new DeserializedClassDescriptor$computeValueClassRepresentation$2(this));
        if (valueClassRepresentationM156896a != null) {
            return valueClassRepresentationM156896a;
        }
        if (this.f179562i.m155373c(1, 5, 1)) {
            return null;
        }
        ClassConstructorDescriptor classConstructorDescriptorMo152537y = mo152537y();
        if (classConstructorDescriptorMo152537y == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List listMo152669h = classConstructorDescriptorMo152537y.mo152669h();
        Intrinsics.m151743i(listMo152669h, "constructor.valueParameters");
        Name name = ((ValueParameterDescriptor) CollectionsKt.m151148u0(listMo152669h)).getName();
        Intrinsics.m151743i(name, "constructor.valueParameters.first().name");
        SimpleType simpleTypeM156928b1 = m156928b1(name);
        if (simpleTypeM156928b1 != null) {
            return new InlineClassRepresentation(name, simpleTypeM156928b1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    /* JADX INFO: renamed from: X0 */
    private final DeserializedClassMemberScope m156927X0() {
        return (DeserializedClassMemberScope) this.f179571r.m152815c(this.f179568o.m156815c().m156796m().mo157522c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public final SimpleType m156928b1(Name name) {
        Iterator it = m156927X0().mo152944c(name, NoLookupLocation.FROM_DESERIALIZATION).iterator();
        boolean z2 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z2) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((PropertyDescriptor) next).mo152668e0() == null) {
                if (!z2) {
                    z2 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        PropertyDescriptor propertyDescriptor = (PropertyDescriptor) obj;
        return (SimpleType) (propertyDescriptor != null ? propertyDescriptor.getType() : null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: F0 */
    public boolean mo152510F0() {
        Boolean boolMo155380d = Flags.f178597h.mo155380d(this.f179561h.m154448B0());
        Intrinsics.m151743i(boolMo155380d, "IS_DATA.get(classProto.flags)");
        return boolMo155380d.booleanValue();
    }

    /* JADX INFO: renamed from: V0 */
    public final DeserializationContext m156929V0() {
        return this.f179568o;
    }

    /* JADX INFO: renamed from: W0 */
    public final ProtoBuf.Class m156930W0() {
        return this.f179561h;
    }

    /* JADX INFO: renamed from: Y0 */
    public final BinaryVersion m156931Y0() {
        return this.f179562i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public MemberScopeImpl mo152532r0() {
        return this.f179569p;
    }

    /* JADX INFO: renamed from: a1 */
    public final ProtoContainer.Class m156933a1() {
        return this.f179579z;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo152520b() {
        return this.f179573t;
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m156934c1(Name name) {
        Intrinsics.m151744j(name, "name");
        return m156927X0().m156975q().contains(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    /* JADX INFO: renamed from: f */
    public SourceElement mo152521f() {
        return this.f179563j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: f0 */
    public ValueClassRepresentation mo152522f0() {
        return (ValueClassRepresentation) this.f179578y.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: g */
    public Collection mo152523g() {
        return (Collection) this.f179575v.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return this.f179560A;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassKind getKind() {
        return this.f179567n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public DescriptorVisibility getVisibility() {
        return this.f179566m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: h0 */
    public boolean mo152524h0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: i */
    public Modality mo152525i() {
        return this.f179565l;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: i0 */
    public List mo152684i0() {
        List listM155397b = ProtoTypeTableUtilKt.m155397b(this.f179561h, this.f179568o.m156822j());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM155397b, 10));
        Iterator it = listM155397b.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReceiverParameterDescriptorImpl(mo152683U(), new ContextClassReceiver(this, this.f179568o.m156821i().m156889q((ProtoBuf.Type) it.next()), null, null), Annotations.f176841A8.m152862b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        Boolean boolMo155380d = Flags.f178598i.mo155380d(this.f179561h.m154448B0());
        Intrinsics.m151743i(boolMo155380d, "IS_EXTERNAL_CLASS.get(classProto.flags)");
        return boolMo155380d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        Boolean boolMo155380d = Flags.f178600k.mo155380d(this.f179561h.m154448B0());
        Intrinsics.m151743i(boolMo155380d, "IS_VALUE_CLASS.get(classProto.flags)");
        return boolMo155380d.booleanValue() && this.f179562i.m155375e(1, 4, 1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: k0 */
    public boolean mo152526k0() {
        return Flags.f178595f.mo155380d(this.f179561h.m154448B0()) == ProtoBuf.Class.Kind.COMPANION_OBJECT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: m */
    public TypeConstructor mo152527m() {
        return this.f179570q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: m0 */
    public boolean mo152528m0() {
        Boolean boolMo155380d = Flags.f178601l.mo155380d(this.f179561h.m154448B0());
        Intrinsics.m151743i(boolMo155380d, "IS_FUN_INTERFACE.get(classProto.flags)");
        return boolMo155380d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: n */
    public Collection mo152529n() {
        return (Collection) this.f179577x.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: o0 */
    protected MemberScope mo152530o0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m151744j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f179571r.m152815c(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* JADX INFO: renamed from: q0 */
    public boolean mo152531q0() {
        Boolean boolMo155380d = Flags.f178599j.mo155380d(this.f179561h.m154448B0());
        Intrinsics.m151743i(boolMo155380d, "IS_EXPECT_CLASS.get(classProto.flags)");
        return boolMo155380d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: s */
    public List mo152533s() {
        return this.f179568o.m156821i().m156887j();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: s0 */
    public ClassDescriptor mo152534s0() {
        return (ClassDescriptor) this.f179576w.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: t */
    public boolean mo152535t() {
        Boolean boolMo155380d = Flags.f178600k.mo155380d(this.f179561h.m154448B0());
        Intrinsics.m151743i(boolMo155380d, "IS_VALUE_CLASS.get(classProto.flags)");
        return boolMo155380d.booleanValue() && this.f179562i.m155373c(1, 4, 2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("deserialized ");
        sb.append(mo152531q0() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* JADX INFO: renamed from: w */
    public boolean mo152536w() {
        Boolean boolMo155380d = Flags.f178596g.mo155380d(this.f179561h.m154448B0());
        Intrinsics.m151743i(boolMo155380d, "IS_INNER.get(classProto.flags)");
        return boolMo155380d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: y */
    public ClassConstructorDescriptor mo152537y() {
        return (ClassConstructorDescriptor) this.f179574u.invoke();
    }
}
