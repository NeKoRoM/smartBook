package kotlin.reflect.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.KPackageImpl.Data;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u00013B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR*\u0010%\u001a\u0018\u0012\u0014\u0012\u0012 \"*\b\u0018\u00010!R\u00020\u00000!R\u00020\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0006\u0012\u0002\b\u00030\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u001fR\u001e\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030(0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010*R\u0014\u00102\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00064"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KPackageImpl;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "name", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "H", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "B", "", "index", "D", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "f", "Ljava/lang/Class;", "a", "()Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "Lkotlin/reflect/jvm/internal/KPackageImpl$Data;", "kotlin.jvm.PlatformType", "g", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "data", "F", "methodOwner", "Lkotlin/reflect/KCallable;", "o", "()Ljava/util/Collection;", "members", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "z", "constructorDescriptors", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope", "Data", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KPackageImpl extends KDeclarationContainerImpl {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Class jClass;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ReflectProperties.LazyVal data;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001d\u0010\n\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\u000eR!\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R/\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\f\u0010\u001aR%\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u0006\u0010\u001f¨\u0006!"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KPackageImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/KPackageImpl;)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/ReflectKotlinClass;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getKotlinClass", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", "kotlinClass", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "e", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "scope", "Ljava/lang/Class;", "f", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "()Ljava/lang/Class;", "multifileFacade", "Lkotlin/Triple;", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmNameResolver;", "Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Package;", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMetadataVersion;", "g", "()Lkotlin/Triple;", TtmlNode.TAG_METADATA, "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "h", "()Ljava/util/Collection;", "members", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    final class Data extends KDeclarationContainerImpl.Data {

        /* JADX INFO: renamed from: j */
        static final /* synthetic */ KProperty[] f176268j = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "multifileFacade", "getMultifileFacade()Ljava/lang/Class;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), TtmlNode.TAG_METADATA, "getMetadata()Lkotlin/Triple;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "members", "getMembers()Ljava/util/Collection;"))};

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal kotlinClass;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal scope;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final ReflectProperties.LazyVal multifileFacade;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final ReflectProperties.LazyVal metadata;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal members;

        public Data() {
            super();
            this.kotlinClass = ReflectProperties.m152251d(new Function0<ReflectKotlinClass>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$kotlinClass$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ReflectKotlinClass invoke() {
                    return ReflectKotlinClass.f177175c.m153174a(kPackageImpl.getJClass());
                }
            });
            this.scope = ReflectProperties.m152251d(new Function0<MemberScope>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$scope$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final MemberScope invoke() {
                    ReflectKotlinClass reflectKotlinClassM152187c = this.f176281g.m152187c();
                    return reflectKotlinClassM152187c != null ? this.f176281g.m152147a().m153186c().m153154a(reflectKotlinClassM152187c) : MemberScope.Empty.f179350b;
                }
            });
            this.multifileFacade = ReflectProperties.m152249b(new Function0<Class<?>>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$multifileFacade$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Class invoke() {
                    KotlinClassHeader kotlinClassHeaderMo153170b;
                    ReflectKotlinClass reflectKotlinClassM152187c = this.f176279g.m152187c();
                    String strM154239e = (reflectKotlinClassM152187c == null || (kotlinClassHeaderMo153170b = reflectKotlinClassM152187c.mo153170b()) == null) ? null : kotlinClassHeaderMo153170b.m154239e();
                    if (strM154239e == null || strM154239e.length() <= 0) {
                        return null;
                    }
                    return kPackageImpl.getJClass().getClassLoader().loadClass(StringsKt.m157962I(strM154239e, '/', '.', false, 4, null));
                }
            });
            this.metadata = ReflectProperties.m152249b(new Function0<Triple<? extends JvmNameResolver, ? extends ProtoBuf.Package, ? extends JvmMetadataVersion>>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$metadata$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Triple invoke() {
                    KotlinClassHeader kotlinClassHeaderMo153170b;
                    ReflectKotlinClass reflectKotlinClassM152187c = this.f176278g.m152187c();
                    if (reflectKotlinClassM152187c == null || (kotlinClassHeaderMo153170b = reflectKotlinClassM152187c.mo153170b()) == null) {
                        return null;
                    }
                    String[] strArrM154235a = kotlinClassHeaderMo153170b.m154235a();
                    String[] strArrM154241g = kotlinClassHeaderMo153170b.m154241g();
                    if (strArrM154235a == null || strArrM154241g == null) {
                        return null;
                    }
                    Pair pairM155610m = JvmProtoBufUtil.m155610m(strArrM154235a, strArrM154241g);
                    return new Triple((JvmNameResolver) pairM155610m.getFirst(), (ProtoBuf.Package) pairM155610m.getSecond(), kotlinClassHeaderMo153170b.m154238d());
                }
            });
            this.members = ReflectProperties.m152251d(new Function0<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$Data$members$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Collection invoke() {
                    return kPackageImpl.m152138E(this.m152191g(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final ReflectKotlinClass m152187c() {
            return (ReflectKotlinClass) this.kotlinClass.m152255c(this, f176268j[0]);
        }

        /* JADX INFO: renamed from: d */
        public final Collection m152188d() {
            Object objM152255c = this.members.m152255c(this, f176268j[4]);
            Intrinsics.m151743i(objM152255c, "<get-members>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: renamed from: e */
        public final Triple m152189e() {
            return (Triple) this.metadata.m152255c(this, f176268j[3]);
        }

        /* JADX INFO: renamed from: f */
        public final Class m152190f() {
            return (Class) this.multifileFacade.m152255c(this, f176268j[2]);
        }

        /* JADX INFO: renamed from: g */
        public final MemberScope m152191g() {
            Object objM152255c = this.scope.m152255c(this, f176268j[1]);
            Intrinsics.m151743i(objM152255c, "<get-scope>(...)");
            return (MemberScope) objM152255c;
        }
    }

    public KPackageImpl(Class jClass) {
        Intrinsics.m151744j(jClass, "jClass");
        this.jClass = jClass;
        ReflectProperties.LazyVal lazyValM152249b = ReflectProperties.m152249b(new Function0<Data>() { // from class: kotlin.reflect.jvm.internal.KPackageImpl$data$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KPackageImpl.Data invoke() {
                return this.f176282g.new Data();
            }
        });
        Intrinsics.m151743i(lazyValM152249b, "lazy { Data() }");
        this.data = lazyValM152249b;
    }

    /* JADX INFO: renamed from: Q */
    private final MemberScope m152185Q() {
        return ((Data) this.data.invoke()).m152191g();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* JADX INFO: renamed from: B */
    public Collection mo152019B(Name name) {
        Intrinsics.m151744j(name, "name");
        return m152185Q().mo152943b(name, NoLookupLocation.FROM_REFLECTION);
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* JADX INFO: renamed from: D */
    public PropertyDescriptor mo152020D(int index) {
        Triple tripleM152189e = ((Data) this.data.invoke()).m152189e();
        if (tripleM152189e == null) {
            return null;
        }
        JvmNameResolver jvmNameResolver = (JvmNameResolver) tripleM152189e.getFirst();
        ProtoBuf.Package r2 = (ProtoBuf.Package) tripleM152189e.getSecond();
        JvmMetadataVersion jvmMetadataVersion = (JvmMetadataVersion) tripleM152189e.getThird();
        GeneratedMessageLite.GeneratedExtension packageLocalVariable = JvmProtoBuf.f178639n;
        Intrinsics.m151743i(packageLocalVariable, "packageLocalVariable");
        ProtoBuf.Property property = (ProtoBuf.Property) ProtoBufUtilKt.m155395b(r2, packageLocalVariable, index);
        if (property == null) {
            return null;
        }
        Class jClass = getJClass();
        ProtoBuf.TypeTable typeTableM154810S = r2.m154810S();
        Intrinsics.m151743i(typeTableM154810S, "packageProto.typeTable");
        return (PropertyDescriptor) UtilKt.m152286h(jClass, property, jvmNameResolver, new TypeTable(typeTableM154810S), jvmMetadataVersion, KPackageImpl$getLocalProperty$1$1$1.f176283b);
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* JADX INFO: renamed from: F */
    protected Class mo152139F() {
        Class clsM152190f = ((Data) this.data.invoke()).m152190f();
        return clsM152190f == null ? getJClass() : clsM152190f;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* JADX INFO: renamed from: H */
    public Collection mo152021H(Name name) {
        Intrinsics.m151744j(name, "name");
        return m152185Q().mo152944c(name, NoLookupLocation.FROM_REFLECTION);
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: a, reason: from getter */
    public Class getJClass() {
        return this.jClass;
    }

    public boolean equals(Object other) {
        return (other instanceof KPackageImpl) && Intrinsics.m151739e(getJClass(), ((KPackageImpl) other).getJClass());
    }

    public int hashCode() {
        return getJClass().hashCode();
    }

    @Override // kotlin.reflect.KDeclarationContainer
    /* JADX INFO: renamed from: o */
    public Collection mo151718o() {
        return ((Data) this.data.invoke()).m152188d();
    }

    public String toString() {
        return "file class " + ReflectClassUtilKt.m153214a(getJClass()).m155620b();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* JADX INFO: renamed from: z */
    public Collection mo152022z() {
        return CollectionsKt.m151042n();
    }
}
