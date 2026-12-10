package kotlin.reflect.jvm.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u0001aB\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R9\u0010/\u001a$\u0012 \u0012\u001e +*\u000e\u0018\u00010*R\b\u0012\u0004\u0012\u00028\u00000\u00000*R\b\u0012\u0004\u0012\u00028\u00000\u00000)8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b\u0002\u0010.R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000201008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001e\u00108\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003050\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u0002090\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00107R\u0016\u0010=\u001a\u0004\u0018\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010$R\u0016\u0010?\u001a\u0004\u0018\u00010\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010$R \u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000@0\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u00107R\u001e\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u00107R\u0016\u0010F\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020G008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u00103R\"\u0010K\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u00103R\u0014\u0010N\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u001a\u0010R\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\f\u0012\u0004\bP\u0010Q\u001a\u0004\bO\u0010MR\u0014\u0010V\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0014\u0010`\u001a\u00020[8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b_\u0010]¨\u0006b"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/jvm/internal/KClassifierImpl;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "", "X", "()Ljava/lang/Void;", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "name", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "H", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "B", "", "index", "D", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "value", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/Object;)Z", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "f", "Ljava/lang/Class;", "a", "()Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "kotlin.jvm.PlatformType", "g", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "()Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "data", "", "", "getAnnotations", "()Ljava/util/List;", "annotations", "Lkotlin/reflect/KCallable;", "o", "()Ljava/util/Collection;", "members", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "z", "constructorDescriptors", "I", "simpleName", "u", "qualifiedName", "Lkotlin/reflect/KFunction;", "constructors", "x", "nestedClasses", "A", "()Ljava/lang/Object;", "objectInstance", "Lkotlin/reflect/KType;", "i", "supertypes", C13832nb.f102296q, "sealedSubclasses", "C", "()Z", "isCompanion", "t", "isValue$annotations", "()V", "isValue", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "classId", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "Data", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class KClassImpl<T> extends KDeclarationContainerImpl implements KClass<T>, KClassifierImpl, KTypeParameterOwnerImpl {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Class jClass;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ReflectProperties.LazyVal data;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u0017R-\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001c8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R%\u0010'\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\f\u001a\u0004\b&\u0010 R#\u0010,\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010(\u0012\u0004\b+\u0010\"\u001a\u0004\b)\u0010*R!\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b.\u0010\u0014R!\u00103\u001a\b\u0012\u0004\u0012\u0002000\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b2\u0010\u0014R)\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000$0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b5\u0010\u0014R%\u00109\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003070\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\f\u001a\u0004\b4\u0010 R%\u0010;\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003070\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\f\u001a\u0004\b8\u0010 R%\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003070\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\f\u001a\u0004\b<\u0010 R%\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003070\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\f\u001a\u0004\b>\u0010 R%\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003070\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b\u001e\u0010 R%\u0010A\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003070\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b%\u0010 R%\u0010B\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003070\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b1\u0010 R%\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003070\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\f\u001a\u0004\b\u0019\u0010 ¨\u0006D"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/KClassImpl;)V", "Ljava/lang/Class;", "jClass", "", "f", "(Ljava/lang/Class;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "", "", "e", "j", "()Ljava/util/List;", "annotations", "v", "()Ljava/lang/String;", "simpleName", "g", "t", "qualifiedName", "", "Lkotlin/reflect/KFunction;", "h", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/Collection;", "getConstructors$annotations", "()V", "constructors", "Lkotlin/reflect/KClass;", "i", "r", "nestedClasses", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazyVal;", "s", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters", "Lkotlin/reflect/KType;", "l", "w", "supertypes", "m", "u", "sealedSubclasses", "Lkotlin/reflect/jvm/internal/KCallableImpl;", C13832nb.f102296q, "declaredNonStaticMembers", "o", "declaredStaticMembers", TtmlNode.TAG_P, "inheritedNonStaticMembers", CampaignEx.JSON_KEY_AD_Q, "inheritedStaticMembers", "allNonStaticMembers", "allStaticMembers", "declaredMembers", "allMembers", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public final class Data extends KDeclarationContainerImpl.Data {

        /* JADX INFO: renamed from: w */
        static final /* synthetic */ KProperty[] f176183w = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "annotations", "getAnnotations()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "simpleName", "getSimpleName()Ljava/lang/String;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "constructors", "getConstructors()Ljava/util/Collection;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "objectInstance", "getObjectInstance()Ljava/lang/Object;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "supertypes", "getSupertypes()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(Data.class), "allMembers", "getAllMembers()Ljava/util/Collection;"))};

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal descriptor;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal annotations;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal simpleName;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal qualifiedName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal constructors;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal nestedClasses;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final ReflectProperties.LazyVal objectInstance;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal typeParameters;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal supertypes;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal sealedSubclasses;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal declaredNonStaticMembers;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal declaredStaticMembers;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal inheritedNonStaticMembers;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal inheritedStaticMembers;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal allNonStaticMembers;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal allStaticMembers;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal declaredMembers;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        private final ReflectProperties.LazySoftVal allMembers;

        public Data() {
            super();
            this.descriptor = ReflectProperties.m152251d(new Function0<ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$descriptor$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ClassDescriptor invoke() {
                    ClassId classIdM152089S = kClassImpl.m152089S();
                    RuntimeModuleData runtimeModuleDataM152147a = ((KClassImpl.Data) kClassImpl.getData().invoke()).m152147a();
                    ClassDescriptor classDescriptorM156785b = classIdM152089S.m155627k() ? runtimeModuleDataM152147a.m153184a().m156785b(classIdM152089S) : FindClassInModuleKt.m152733a(runtimeModuleDataM152147a.m153185b(), classIdM152089S);
                    if (classDescriptorM156785b != null) {
                        return classDescriptorM156785b;
                    }
                    kClassImpl.m152090X();
                    throw null;
                }
            });
            this.annotations = ReflectProperties.m152251d(new Function0<List<? extends Annotation>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$annotations$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return UtilKt.m152283e(this.f176206g.m152110o());
                }
            });
            this.simpleName = ReflectProperties.m152251d(new Function0<String>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$simpleName$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    if (kClassImpl.getJClass().isAnonymousClass()) {
                        return null;
                    }
                    ClassId classIdM152089S = kClassImpl.m152089S();
                    if (classIdM152089S.m155627k()) {
                        return this.m152099f(kClassImpl.getJClass());
                    }
                    String strM155666b = classIdM152089S.m155626j().m155666b();
                    Intrinsics.m151743i(strM155666b, "classId.shortClassName.asString()");
                    return strM155666b;
                }
            });
            this.qualifiedName = ReflectProperties.m152251d(new Function0<String>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$qualifiedName$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    if (kClassImpl.getJClass().isAnonymousClass()) {
                        return null;
                    }
                    ClassId classIdM152089S = kClassImpl.m152089S();
                    if (classIdM152089S.m155627k()) {
                        return null;
                    }
                    return classIdM152089S.m155620b().m155631b();
                }
            });
            this.constructors = ReflectProperties.m152251d(new Function0<List<? extends KFunction<? extends T>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$constructors$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    Collection collectionMo152022z = kClassImpl.mo152022z();
                    KClassImpl kClassImpl = kClassImpl;
                    ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collectionMo152022z, 10));
                    Iterator<T> it = collectionMo152022z.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new KFunctionImpl(kClassImpl, (ConstructorDescriptor) it.next()));
                    }
                    return arrayList;
                }
            });
            this.nestedClasses = ReflectProperties.m152251d(new Function0<List<? extends KClassImpl<? extends Object>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$nestedClasses$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    MemberScope memberScopeMo152681F = this.f176214g.m152110o().mo152681F();
                    Intrinsics.m151743i(memberScopeMo152681F, "descriptor.unsubstitutedInnerClassesScope");
                    Collection collectionM156711a = ResolutionScope.DefaultImpls.m156711a(memberScopeMo152681F, null, null, 3, null);
                    ArrayList<DeclarationDescriptor> arrayList = new ArrayList();
                    for (Object obj : collectionM156711a) {
                        if (!DescriptorUtils.m156341B((DeclarationDescriptor) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (DeclarationDescriptor declarationDescriptor : arrayList) {
                        ClassDescriptor classDescriptor = declarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptor : null;
                        Class clsM152294p = classDescriptor != null ? UtilKt.m152294p(classDescriptor) : null;
                        KClassImpl kClassImpl = clsM152294p != null ? new KClassImpl(clsM152294p) : null;
                        if (kClassImpl != null) {
                            arrayList2.add(kClassImpl);
                        }
                    }
                    return arrayList2;
                }
            });
            this.objectInstance = ReflectProperties.m152249b(new Function0<T>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$objectInstance$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws IllegalAccessException {
                    ClassDescriptor classDescriptorM152110o = this.f176215g.m152110o();
                    if (classDescriptorM152110o.getKind() != ClassKind.OBJECT) {
                        return null;
                    }
                    Object obj = ((!classDescriptorM152110o.mo152526k0() || CompanionObjectMappingUtilsKt.m152353a(CompanionObjectMapping.f176419a, classDescriptorM152110o)) ? kClassImpl.getJClass().getDeclaredField("INSTANCE") : kClassImpl.getJClass().getEnclosingClass().getDeclaredField(classDescriptorM152110o.getName().m155666b())).get(null);
                    Intrinsics.m151742h(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                    return obj;
                }
            });
            this.typeParameters = ReflectProperties.m152251d(new Function0<List<? extends KTypeParameterImpl>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$typeParameters$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    List listMo152533s = this.f176227g.m152110o().mo152533s();
                    Intrinsics.m151743i(listMo152533s, "descriptor.declaredTypeParameters");
                    List<TypeParameterDescriptor> list = listMo152533s;
                    KClassImpl kClassImpl = kClassImpl;
                    ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                    for (TypeParameterDescriptor descriptor : list) {
                        Intrinsics.m151743i(descriptor, "descriptor");
                        arrayList.add(new KTypeParameterImpl(kClassImpl, descriptor));
                    }
                    return arrayList;
                }
            });
            this.supertypes = ReflectProperties.m152251d(new Function0<List<? extends KTypeImpl>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$supertypes$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    Collection<KotlinType> collectionMo152897i = this.f176221g.m152110o().mo152527m().mo152897i();
                    Intrinsics.m151743i(collectionMo152897i, "descriptor.typeConstructor.supertypes");
                    ArrayList arrayList = new ArrayList(collectionMo152897i.size());
                    final KClassImpl.Data data = this.f176221g;
                    final KClassImpl kClassImpl = kClassImpl;
                    for (final KotlinType kotlinType : collectionMo152897i) {
                        Intrinsics.m151743i(kotlinType, "kotlinType");
                        arrayList.add(new KTypeImpl(kotlinType, new Function0<Type>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$supertypes$2$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Type invoke() {
                                ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
                                if (!(classifierDescriptorMo152538d instanceof ClassDescriptor)) {
                                    throw new KotlinReflectionInternalError("Supertype not a class: " + classifierDescriptorMo152538d);
                                }
                                Class clsM152294p = UtilKt.m152294p((ClassDescriptor) classifierDescriptorMo152538d);
                                if (clsM152294p == null) {
                                    throw new KotlinReflectionInternalError("Unsupported superclass of " + data + ": " + classifierDescriptorMo152538d);
                                }
                                if (Intrinsics.m151739e(kClassImpl.getJClass().getSuperclass(), clsM152294p)) {
                                    Type genericSuperclass = kClassImpl.getJClass().getGenericSuperclass();
                                    Intrinsics.m151743i(genericSuperclass, "{\n                      …ass\n                    }");
                                    return genericSuperclass;
                                }
                                Class<?>[] interfaces = kClassImpl.getJClass().getInterfaces();
                                Intrinsics.m151743i(interfaces, "jClass.interfaces");
                                int iD0 = ArraysKt.m150928D0(interfaces, clsM152294p);
                                if (iD0 >= 0) {
                                    Type type = kClassImpl.getJClass().getGenericInterfaces()[iD0];
                                    Intrinsics.m151743i(type, "{\n                      …ex]\n                    }");
                                    return type;
                                }
                                throw new KotlinReflectionInternalError("No superclass of " + data + " in Java reflection for " + classifierDescriptorMo152538d);
                            }
                        }));
                    }
                    if (!KotlinBuiltIns.m152412u0(this.f176221g.m152110o())) {
                        if (arrayList.isEmpty()) {
                            SimpleType simpleTypeM152443i = DescriptorUtilsKt.m156621j(this.f176221g.m152110o()).m152443i();
                            Intrinsics.m151743i(simpleTypeM152443i, "descriptor.builtIns.anyType");
                            arrayList.add(new KTypeImpl(simpleTypeM152443i, new Function0<Type>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$supertypes$2.3
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Type invoke() {
                                    return Object.class;
                                }
                            }));
                        } else {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ClassKind kind = DescriptorUtils.m156357e(((KTypeImpl) it.next()).getType()).getKind();
                                Intrinsics.m151743i(kind, "getClassDescriptorForType(it.type).kind");
                                if (kind == ClassKind.INTERFACE || kind == ClassKind.ANNOTATION_CLASS) {
                                }
                            }
                            SimpleType simpleTypeM152443i2 = DescriptorUtilsKt.m156621j(this.f176221g.m152110o()).m152443i();
                            Intrinsics.m151743i(simpleTypeM152443i2, "descriptor.builtIns.anyType");
                            arrayList.add(new KTypeImpl(simpleTypeM152443i2, new Function0<Type>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$supertypes$2.3
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Type invoke() {
                                    return Object.class;
                                }
                            }));
                        }
                    }
                    return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157697c(arrayList);
                }
            });
            this.sealedSubclasses = ReflectProperties.m152251d(new Function0<List<? extends KClassImpl<? extends T>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$sealedSubclasses$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    Collection<ClassDescriptor> collectionMo152529n = this.f176218g.m152110o().mo152529n();
                    Intrinsics.m151743i(collectionMo152529n, "descriptor.sealedSubclasses");
                    ArrayList arrayList = new ArrayList();
                    for (ClassDescriptor classDescriptor : collectionMo152529n) {
                        Intrinsics.m151742h(classDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        Class clsM152294p = UtilKt.m152294p(classDescriptor);
                        KClassImpl kClassImpl = clsM152294p != null ? new KClassImpl(clsM152294p) : null;
                        if (kClassImpl != null) {
                            arrayList.add(kClassImpl);
                        }
                    }
                    return arrayList;
                }
            });
            this.declaredNonStaticMembers = ReflectProperties.m152251d(new Function0<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$declaredNonStaticMembers$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Collection invoke() {
                    KClassImpl kClassImpl = kClassImpl;
                    return kClassImpl.m152138E(kClassImpl.m152093V(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
                }
            });
            this.declaredStaticMembers = ReflectProperties.m152251d(new Function0<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$declaredStaticMembers$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Collection invoke() {
                    KClassImpl kClassImpl = kClassImpl;
                    return kClassImpl.m152138E(kClassImpl.m152094W(), KDeclarationContainerImpl.MemberBelonginess.DECLARED);
                }
            });
            this.inheritedNonStaticMembers = ReflectProperties.m152251d(new Function0<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$inheritedNonStaticMembers$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Collection invoke() {
                    KClassImpl kClassImpl = kClassImpl;
                    return kClassImpl.m152138E(kClassImpl.m152093V(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
                }
            });
            this.inheritedStaticMembers = ReflectProperties.m152251d(new Function0<Collection<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$inheritedStaticMembers$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Collection invoke() {
                    KClassImpl kClassImpl = kClassImpl;
                    return kClassImpl.m152138E(kClassImpl.m152094W(), KDeclarationContainerImpl.MemberBelonginess.INHERITED);
                }
            });
            this.allNonStaticMembers = ReflectProperties.m152251d(new Function0<List<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$allNonStaticMembers$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return CollectionsKt.m151106T0(this.f176204g.m152109m(), this.f176204g.m152101p());
                }
            });
            this.allStaticMembers = ReflectProperties.m152251d(new Function0<List<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$allStaticMembers$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return CollectionsKt.m151106T0(this.f176205g.m152100n(), this.f176205g.m152102q());
                }
            });
            this.declaredMembers = ReflectProperties.m152251d(new Function0<List<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$declaredMembers$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return CollectionsKt.m151106T0(this.f176208g.m152109m(), this.f176208g.m152100n());
                }
            });
            this.allMembers = ReflectProperties.m152251d(new Function0<List<? extends KCallableImpl<?>>>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$Data$allMembers$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final List invoke() {
                    return CollectionsKt.m151106T0(this.f176203g.m152104h(), this.f176203g.m152105i());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public final String m152099f(Class jClass) {
            String name = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                Intrinsics.m151743i(name, "name");
                return StringsKt.m158016a1(name, enclosingMethod.getName() + '$', null, 2, null);
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                Intrinsics.m151743i(name, "name");
                return StringsKt.m158014Z0(name, '$', null, 2, null);
            }
            Intrinsics.m151743i(name, "name");
            return StringsKt.m158016a1(name, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public final Collection m152100n() {
            Object objM152255c = this.declaredStaticMembers.m152255c(this, f176183w[11]);
            Intrinsics.m151743i(objM152255c, "<get-declaredStaticMembers>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public final Collection m152101p() {
            Object objM152255c = this.inheritedNonStaticMembers.m152255c(this, f176183w[12]);
            Intrinsics.m151743i(objM152255c, "<get-inheritedNonStaticMembers>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public final Collection m152102q() {
            Object objM152255c = this.inheritedStaticMembers.m152255c(this, f176183w[13]);
            Intrinsics.m151743i(objM152255c, "<get-inheritedStaticMembers>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: renamed from: g */
        public final Collection m152103g() {
            Object objM152255c = this.allMembers.m152255c(this, f176183w[17]);
            Intrinsics.m151743i(objM152255c, "<get-allMembers>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: renamed from: h */
        public final Collection m152104h() {
            Object objM152255c = this.allNonStaticMembers.m152255c(this, f176183w[14]);
            Intrinsics.m151743i(objM152255c, "<get-allNonStaticMembers>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: renamed from: i */
        public final Collection m152105i() {
            Object objM152255c = this.allStaticMembers.m152255c(this, f176183w[15]);
            Intrinsics.m151743i(objM152255c, "<get-allStaticMembers>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: renamed from: j */
        public final List m152106j() {
            Object objM152255c = this.annotations.m152255c(this, f176183w[1]);
            Intrinsics.m151743i(objM152255c, "<get-annotations>(...)");
            return (List) objM152255c;
        }

        /* JADX INFO: renamed from: k */
        public final Collection m152107k() {
            Object objM152255c = this.constructors.m152255c(this, f176183w[4]);
            Intrinsics.m151743i(objM152255c, "<get-constructors>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: renamed from: l */
        public final Collection m152108l() {
            Object objM152255c = this.declaredMembers.m152255c(this, f176183w[16]);
            Intrinsics.m151743i(objM152255c, "<get-declaredMembers>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: renamed from: m */
        public final Collection m152109m() {
            Object objM152255c = this.declaredNonStaticMembers.m152255c(this, f176183w[10]);
            Intrinsics.m151743i(objM152255c, "<get-declaredNonStaticMembers>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: renamed from: o */
        public final ClassDescriptor m152110o() {
            Object objM152255c = this.descriptor.m152255c(this, f176183w[0]);
            Intrinsics.m151743i(objM152255c, "<get-descriptor>(...)");
            return (ClassDescriptor) objM152255c;
        }

        /* JADX INFO: renamed from: r */
        public final Collection m152111r() {
            Object objM152255c = this.nestedClasses.m152255c(this, f176183w[5]);
            Intrinsics.m151743i(objM152255c, "<get-nestedClasses>(...)");
            return (Collection) objM152255c;
        }

        /* JADX INFO: renamed from: s */
        public final Object m152112s() {
            return this.objectInstance.m152255c(this, f176183w[6]);
        }

        /* JADX INFO: renamed from: t */
        public final String m152113t() {
            return (String) this.qualifiedName.m152255c(this, f176183w[3]);
        }

        /* JADX INFO: renamed from: u */
        public final List m152114u() {
            Object objM152255c = this.sealedSubclasses.m152255c(this, f176183w[9]);
            Intrinsics.m151743i(objM152255c, "<get-sealedSubclasses>(...)");
            return (List) objM152255c;
        }

        /* JADX INFO: renamed from: v */
        public final String m152115v() {
            return (String) this.simpleName.m152255c(this, f176183w[2]);
        }

        /* JADX INFO: renamed from: w */
        public final List m152116w() {
            Object objM152255c = this.supertypes.m152255c(this, f176183w[8]);
            Intrinsics.m151743i(objM152255c, "<get-supertypes>(...)");
            return (List) objM152255c;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f176229a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KotlinClassHeader.Kind.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KotlinClassHeader.Kind.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KotlinClassHeader.Kind.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f176229a = iArr;
        }
    }

    public KClassImpl(Class jClass) {
        Intrinsics.m151744j(jClass, "jClass");
        this.jClass = jClass;
        ReflectProperties.LazyVal lazyValM152249b = ReflectProperties.m152249b(new Function0<KClassImpl<T>.Data>() { // from class: kotlin.reflect.jvm.internal.KClassImpl$data$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KClassImpl.Data invoke() {
                return new KClassImpl.Data();
            }
        });
        Intrinsics.m151743i(lazyValM152249b, "lazy { Data() }");
        this.data = lazyValM152249b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final ClassId m152089S() {
        return RuntimeTypeMapper.f176357a.m152272c(getJClass());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final Void m152090X() {
        KotlinClassHeader kotlinClassHeaderMo153170b;
        ReflectKotlinClass reflectKotlinClassM153174a = ReflectKotlinClass.f177175c.m153174a(getJClass());
        KotlinClassHeader.Kind kindM154237c = (reflectKotlinClassM153174a == null || (kotlinClassHeaderMo153170b = reflectKotlinClassM153174a.mo153170b()) == null) ? null : kotlinClassHeaderMo153170b.m154237c();
        switch (kindM154237c == null ? -1 : WhenMappings.f176229a[kindM154237c.ordinal()]) {
            case -1:
            case 6:
                throw new KotlinReflectionInternalError("Unresolved class: " + getJClass());
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
                throw new UnsupportedOperationException("Packages and file facades are not yet supported in Kotlin reflection. Meanwhile please use Java reflection to inspect this class: " + getJClass());
            case 4:
                throw new UnsupportedOperationException("This class is an internal synthetic class generated by the Kotlin compiler, such as an anonymous class for a lambda, a SAM wrapper, a callable reference, etc. It's not a Kotlin class or interface, so the reflection library has no idea what declarations it has. Please use Java reflection to inspect this class: " + getJClass());
            case 5:
                throw new KotlinReflectionInternalError("Unknown class: " + getJClass() + " (kind = " + kindM154237c + ')');
        }
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: A */
    public Object mo151711A() {
        return ((Data) this.data.invoke()).m152112s();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* JADX INFO: renamed from: B */
    public Collection mo152019B(Name name) {
        Intrinsics.m151744j(name, "name");
        MemberScope memberScopeM152093V = m152093V();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return CollectionsKt.m151106T0(memberScopeM152093V.mo152943b(name, noLookupLocation), m152094W().mo152943b(name, noLookupLocation));
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: C */
    public boolean mo151712C() {
        return getDescriptor().mo152526k0();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* JADX INFO: renamed from: D */
    public PropertyDescriptor mo152020D(int index) {
        Class<?> declaringClass;
        if (Intrinsics.m151739e(getJClass().getSimpleName(), "DefaultImpls") && (declaringClass = getJClass().getDeclaringClass()) != null && declaringClass.isInterface()) {
            KClass kClassM151693e = JvmClassMappingKt.m151693e(declaringClass);
            Intrinsics.m151742h(kClassM151693e, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((KClassImpl) kClassM151693e).mo152020D(index);
        }
        ClassDescriptor descriptor = getDescriptor();
        DeserializedClassDescriptor deserializedClassDescriptor = descriptor instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) descriptor : null;
        if (deserializedClassDescriptor == null) {
            return null;
        }
        ProtoBuf.Class classM156930W0 = deserializedClassDescriptor.m156930W0();
        GeneratedMessageLite.GeneratedExtension classLocalVariable = JvmProtoBuf.f178635j;
        Intrinsics.m151743i(classLocalVariable, "classLocalVariable");
        ProtoBuf.Property property = (ProtoBuf.Property) ProtoBufUtilKt.m155395b(classM156930W0, classLocalVariable, index);
        if (property != null) {
            return (PropertyDescriptor) UtilKt.m152286h(getJClass(), property, deserializedClassDescriptor.m156929V0().m156819g(), deserializedClassDescriptor.m156929V0().m156822j(), deserializedClassDescriptor.m156931Y0(), KClassImpl$getLocalProperty$2$1$1.f176231b);
        }
        return null;
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: G */
    public boolean mo151713G(Object value) {
        Integer numM153216c = ReflectClassUtilKt.m153216c(getJClass());
        if (numM153216c != null) {
            return TypeIntrinsics.m151809m(value, numM153216c.intValue());
        }
        Class clsM153220g = ReflectClassUtilKt.m153220g(getJClass());
        if (clsM153220g == null) {
            clsM153220g = getJClass();
        }
        return clsM153220g.isInstance(value);
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* JADX INFO: renamed from: H */
    public Collection mo152021H(Name name) {
        Intrinsics.m151744j(name, "name");
        MemberScope memberScopeM152093V = m152093V();
        NoLookupLocation noLookupLocation = NoLookupLocation.FROM_REFLECTION;
        return CollectionsKt.m151106T0(memberScopeM152093V.mo152944c(name, noLookupLocation), m152094W().mo152944c(name, noLookupLocation));
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: I */
    public String mo151714I() {
        return ((Data) this.data.invoke()).m152115v();
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final ReflectProperties.LazyVal getData() {
        return this.data;
    }

    @Override // kotlin.reflect.jvm.internal.KClassifierImpl
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor getDescriptor() {
        return ((Data) this.data.invoke()).m152110o();
    }

    /* JADX INFO: renamed from: V */
    public final MemberScope m152093V() {
        return getDescriptor().mo152678r().mo153889q();
    }

    /* JADX INFO: renamed from: W */
    public final MemberScope m152094W() {
        MemberScope memberScopeMo152532r0 = getDescriptor().mo152532r0();
        Intrinsics.m151743i(memberScopeMo152532r0, "descriptor.staticScope");
        return memberScopeMo152532r0;
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: a, reason: from getter */
    public Class getJClass() {
        return this.jClass;
    }

    public boolean equals(Object other) {
        return (other instanceof KClassImpl) && Intrinsics.m151739e(JvmClassMappingKt.m151691c(this), JvmClassMappingKt.m151691c((KClass) other));
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: g */
    public Collection mo151715g() {
        return ((Data) this.data.invoke()).m152107k();
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
        return ((Data) this.data.invoke()).m152106j();
    }

    @Override // kotlin.reflect.KClass
    public int hashCode() {
        return JvmClassMappingKt.m151691c(this).hashCode();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: i */
    public List mo151716i() {
        return ((Data) this.data.invoke()).m152116w();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: n */
    public List mo151717n() {
        return ((Data) this.data.invoke()).m152114u();
    }

    @Override // kotlin.reflect.KDeclarationContainer
    /* JADX INFO: renamed from: o */
    public Collection mo151718o() {
        return ((Data) this.data.invoke()).m152103g();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: t */
    public boolean mo151719t() {
        return getDescriptor().mo152535t();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("class ");
        ClassId classIdM152089S = m152089S();
        FqName fqNameM155624h = classIdM152089S.m155624h();
        Intrinsics.m151743i(fqNameM155624h, "classId.packageFqName");
        if (fqNameM155624h.m155633d()) {
            str = "";
        } else {
            str = fqNameM155624h.m155631b() + '.';
        }
        String strM155631b = classIdM152089S.m155625i().m155631b();
        Intrinsics.m151743i(strM155631b, "classId.relativeClassName.asString()");
        sb.append(str + StringsKt.m157962I(strM155631b, '.', '$', false, 4, null));
        return sb.toString();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: u */
    public String mo151720u() {
        return ((Data) this.data.invoke()).m152113t();
    }

    @Override // kotlin.reflect.KClass
    /* JADX INFO: renamed from: x */
    public Collection mo151721x() {
        return ((Data) this.data.invoke()).m152111r();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* JADX INFO: renamed from: z */
    public Collection mo152022z() {
        ClassDescriptor descriptor = getDescriptor();
        if (descriptor.getKind() == ClassKind.INTERFACE || descriptor.getKind() == ClassKind.OBJECT) {
            return CollectionsKt.m151042n();
        }
        Collection collectionMo152523g = descriptor.mo152523g();
        Intrinsics.m151743i(collectionMo152523g, "descriptor.constructors");
        return collectionMo152523g;
    }
}
