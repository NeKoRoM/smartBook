package kotlin.reflect.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010 \u001a\u0004\u0018\u00010\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR!\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b#\u0010$R\u0016\u0010'\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010&R\u0014\u0010*\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020+0!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010$¨\u0006/²\u0006\u0012\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050!8\nX\u008a\u0084\u0002"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KTypeImpl;", "Lkotlin/jvm/internal/KTypeBase;", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "type", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/reflect/KClassifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/KClassifier;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "c", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "f", "()Lkotlin/reflect/KClassifier;", "classifier", "", "Lkotlin/reflect/KTypeProjection;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "arguments", "()Ljava/lang/reflect/Type;", "javaType", TtmlNode.TAG_P, "()Z", "isMarkedNullable", "", "getAnnotations", "annotations", "parameterizedTypeArguments", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KTypeImpl implements KTypeBase {

    /* JADX INFO: renamed from: g */
    static final /* synthetic */ KProperty[] f176327g = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(KTypeImpl.class), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(KTypeImpl.class), "arguments", "getArguments()Ljava/util/List;"))};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KotlinType type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal computeJavaType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal classifier;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal arguments;

    public KTypeImpl(KotlinType type, Function0 function0) {
        Intrinsics.m151744j(type, "type");
        this.type = type;
        ReflectProperties.LazySoftVal lazySoftValM152251d = null;
        ReflectProperties.LazySoftVal lazySoftVal = function0 instanceof ReflectProperties.LazySoftVal ? (ReflectProperties.LazySoftVal) function0 : null;
        if (lazySoftVal != null) {
            lazySoftValM152251d = lazySoftVal;
        } else if (function0 != null) {
            lazySoftValM152251d = ReflectProperties.m152251d(function0);
        }
        this.computeJavaType = lazySoftValM152251d;
        this.classifier = ReflectProperties.m152251d(new Function0<KClassifier>() { // from class: kotlin.reflect.jvm.internal.KTypeImpl$classifier$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KClassifier invoke() {
                KTypeImpl kTypeImpl = this.f176339g;
                return kTypeImpl.m152238d(kTypeImpl.getType());
            }
        });
        this.arguments = ReflectProperties.m152251d(new KTypeImpl$arguments$2(this, function0));
    }

    public /* synthetic */ KTypeImpl(KotlinType kotlinType, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(kotlinType, (i3 & 2) != 0 ? null : function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final KClassifier m152238d(KotlinType type) {
        KotlinType type2;
        ClassifierDescriptor classifierDescriptorMo152538d = type.mo156539J0().mo152538d();
        if (!(classifierDescriptorMo152538d instanceof ClassDescriptor)) {
            if (classifierDescriptorMo152538d instanceof TypeParameterDescriptor) {
                return new KTypeParameterImpl(null, (TypeParameterDescriptor) classifierDescriptorMo152538d);
            }
            if (!(classifierDescriptorMo152538d instanceof TypeAliasDescriptor)) {
                return null;
            }
            throw new NotImplementedError("An operation is not implemented: Type alias classifiers are not yet supported");
        }
        Class clsM152294p = UtilKt.m152294p((ClassDescriptor) classifierDescriptorMo152538d);
        if (clsM152294p == null) {
            return null;
        }
        if (!clsM152294p.isArray()) {
            if (TypeUtils.m157397l(type)) {
                return new KClassImpl(clsM152294p);
            }
            Class clsM153218e = ReflectClassUtilKt.m153218e(clsM152294p);
            if (clsM153218e != null) {
                clsM152294p = clsM153218e;
            }
            return new KClassImpl(clsM152294p);
        }
        TypeProjection typeProjection = (TypeProjection) CollectionsKt.m151113a1(type.mo156537H0());
        if (typeProjection == null || (type2 = typeProjection.getType()) == null) {
            return new KClassImpl(clsM152294p);
        }
        KClassifier kClassifierM152238d = m152238d(type2);
        if (kClassifierM152238d != null) {
            return new KClassImpl(UtilKt.m152284f(JvmClassMappingKt.m151690b(KTypesJvm.m151988a(kClassifierM152238d))));
        }
        throw new KotlinReflectionInternalError("Cannot determine classifier for array element type: " + this);
    }

    @Override // kotlin.jvm.internal.KTypeBase
    /* JADX INFO: renamed from: c */
    public Type mo151761c() {
        ReflectProperties.LazySoftVal lazySoftVal = this.computeJavaType;
        if (lazySoftVal != null) {
            return (Type) lazySoftVal.invoke();
        }
        return null;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final KotlinType getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (other instanceof KTypeImpl) {
            KTypeImpl kTypeImpl = (KTypeImpl) other;
            if (Intrinsics.m151739e(this.type, kTypeImpl.type) && Intrinsics.m151739e(getClassifier(), kTypeImpl.getClassifier()) && Intrinsics.m151739e(getArguments(), kTypeImpl.getArguments())) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: f */
    public KClassifier getClassifier() {
        return (KClassifier) this.classifier.m152255c(this, f176327g[0]);
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
        return UtilKt.m152283e(this.type);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        KClassifier kClassifierMo151824f = getClassifier();
        return ((iHashCode + (kClassifierMo151824f != null ? kClassifierMo151824f.hashCode() : 0)) * 31) + getArguments().hashCode();
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: k */
    public List getArguments() {
        Object objM152255c = this.arguments.m152255c(this, f176327g[1]);
        Intrinsics.m151743i(objM152255c, "<get-arguments>(...)");
        return (List) objM152255c;
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: p */
    public boolean mo151826p() {
        return this.type.mo153952K0();
    }

    public String toString() {
        return ReflectionObjectRenderer.f176352a.m152265h(this.type);
    }
}
