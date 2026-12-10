package kotlin.reflect.jvm.internal;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KCallable;
import kotlin.reflect.KParameter;
import kotlin.reflect.KType;
import kotlin.reflect.KVisibility;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00028\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00070\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00028\u00002\u0016\u0010\f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00028\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00070\nH\u0016¢\u0006\u0004\b\u0018\u0010\u000eJ3\u0010\u0001\u001a\u00028\u00002\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00070\n2\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u0001\u0010\u001bR.\u0010\"\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001e \u001f*\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R.\u0010%\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b \u001f*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010#0#0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010!R\"\u0010(\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010&0&0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010!R.\u0010+\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020) \u001f*\n\u0012\u0004\u0012\u00020)\u0018\u00010\u001d0\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010!R2\u0010-\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0007 \u001f*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010!R\u0018\u00101\u001a\u0006\u0012\u0002\b\u00030.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00100R\u0014\u00107\u001a\u0002048&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010=R\u0014\u0010C\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020D0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010=R\u0016\u0010J\u001a\u0004\u0018\u00010G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010K\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010:R\u0014\u0010L\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010:R\u0014\u0010M\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010:R\u0014\u0010O\u001a\u0002088DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bN\u0010:R\u0014\u0010S\u001a\u00020P8&X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010R¨\u0006T"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/KCallableImpl;", "R", "Lkotlin/reflect/KCallable;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "<init>", "()V", "", "", "U", "()[Ljava/lang/Object;", "", "Lkotlin/reflect/KParameter;", "args", "O", "(Ljava/util/Map;)Ljava/lang/Object;", "Lkotlin/reflect/KType;", "type", "S", "(Lkotlin/reflect/KType;)Ljava/lang/Object;", "Ljava/lang/reflect/Type;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()Ljava/lang/reflect/Type;", NotificationCompat.CATEGORY_CALL, "([Ljava/lang/Object;)Ljava/lang/Object;", "callBy", "Lkotlin/coroutines/Continuation;", "continuationArgument", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "", "", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "_annotations", "Ljava/util/ArrayList;", "c", "_parameters", "Lkotlin/reflect/jvm/internal/KTypeImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "_returnType", "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "f", "_typeParameters", "g", "_absentArguments", "Lkotlin/reflect/jvm/internal/calls/Caller;", "V", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "caller", "X", "defaultCaller", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "W", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "container", "", "a0", "()Z", "isBound", "getAnnotations", "()Ljava/util/List;", "annotations", "getParameters", "parameters", "getReturnType", "()Lkotlin/reflect/KType;", "returnType", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "typeParameters", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "visibility", "isFinal", "isOpen", "isAbstract", "Z", "isAnnotationConstructor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "descriptor", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class KCallableImpl<R> implements KCallable<R>, KTypeParameterOwnerImpl {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal _annotations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal _parameters;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal _returnType;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal _typeParameters;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ReflectProperties.LazySoftVal _absentArguments;

    public KCallableImpl() {
        ReflectProperties.LazySoftVal lazySoftValM152251d = ReflectProperties.m152251d(new Function0<List<? extends Annotation>>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_annotations$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return UtilKt.m152283e(this.f176172g.mo152221b0());
            }
        });
        Intrinsics.m151743i(lazySoftValM152251d, "lazySoft { descriptor.computeAnnotations() }");
        this._annotations = lazySoftValM152251d;
        ReflectProperties.LazySoftVal lazySoftValM152251d2 = ReflectProperties.m152251d(new Function0<ArrayList<KParameter>>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ArrayList invoke() {
                int i3;
                final CallableMemberDescriptor callableMemberDescriptorMo152221b0 = this.f176173g.mo152221b0();
                ArrayList arrayList = new ArrayList();
                final int i4 = 0;
                if (this.f176173g.mo152079a0()) {
                    i3 = 0;
                } else {
                    final ReceiverParameterDescriptor receiverParameterDescriptorM152287i = UtilKt.m152287i(callableMemberDescriptorMo152221b0);
                    if (receiverParameterDescriptorM152287i != null) {
                        arrayList.add(new KParameterImpl(this.f176173g, 0, KParameter.Kind.INSTANCE, new Function0<ParameterDescriptor>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ParameterDescriptor invoke() {
                                return receiverParameterDescriptorM152287i;
                            }
                        }));
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    final ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = callableMemberDescriptorMo152221b0.mo152668e0();
                    if (receiverParameterDescriptorMo152668e0 != null) {
                        arrayList.add(new KParameterImpl(this.f176173g, i3, KParameter.Kind.EXTENSION_RECEIVER, new Function0<ParameterDescriptor>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.2
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final ParameterDescriptor invoke() {
                                return receiverParameterDescriptorMo152668e0;
                            }
                        }));
                        i3++;
                    }
                }
                int size = callableMemberDescriptorMo152221b0.mo152669h().size();
                while (i4 < size) {
                    arrayList.add(new KParameterImpl(this.f176173g, i3, KParameter.Kind.VALUE, new Function0<ParameterDescriptor>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ParameterDescriptor invoke() {
                            Object obj = callableMemberDescriptorMo152221b0.mo152669h().get(i4);
                            Intrinsics.m151743i(obj, "descriptor.valueParameters[i]");
                            return (ParameterDescriptor) obj;
                        }
                    }));
                    i4++;
                    i3++;
                }
                if (this.f176173g.m152078Z() && (callableMemberDescriptorMo152221b0 instanceof JavaCallableMemberDescriptor) && arrayList.size() > 1) {
                    CollectionsKt.m151059D(arrayList, new Comparator() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$invoke$$inlined$sortBy$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return ComparisonsKt.m151394d(((KParameter) obj).getName(), ((KParameter) obj2).getName());
                        }
                    });
                }
                arrayList.trimToSize();
                return arrayList;
            }
        });
        Intrinsics.m151743i(lazySoftValM152251d2, "lazySoft {\n        val d…ze()\n        result\n    }");
        this._parameters = lazySoftValM152251d2;
        ReflectProperties.LazySoftVal lazySoftValM152251d3 = ReflectProperties.m152251d(new Function0<KTypeImpl>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_returnType$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KTypeImpl invoke() {
                KotlinType returnType = this.f176178g.mo152221b0().getReturnType();
                Intrinsics.m151741g(returnType);
                final KCallableImpl kCallableImpl = this.f176178g;
                return new KTypeImpl(returnType, new Function0<Type>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_returnType$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Type invoke() {
                        Type typeM152070T = kCallableImpl.m152070T();
                        return typeM152070T == null ? kCallableImpl.mo152074V().getReturnType() : typeM152070T;
                    }
                });
            }
        });
        Intrinsics.m151743i(lazySoftValM152251d3, "lazySoft {\n        KType…eturnType\n        }\n    }");
        this._returnType = lazySoftValM152251d3;
        ReflectProperties.LazySoftVal lazySoftValM152251d4 = ReflectProperties.m152251d(new Function0<List<? extends KTypeParameterImpl>>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_typeParameters$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                List typeParameters = this.f176180g.mo152221b0().getTypeParameters();
                Intrinsics.m151743i(typeParameters, "descriptor.typeParameters");
                List<TypeParameterDescriptor> list = typeParameters;
                KCallableImpl kCallableImpl = this.f176180g;
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                for (TypeParameterDescriptor descriptor : list) {
                    Intrinsics.m151743i(descriptor, "descriptor");
                    arrayList.add(new KTypeParameterImpl(kCallableImpl, descriptor));
                }
                return arrayList;
            }
        });
        Intrinsics.m151743i(lazySoftValM152251d4, "lazySoft {\n        descr…this, descriptor) }\n    }");
        this._typeParameters = lazySoftValM152251d4;
        ReflectProperties.LazySoftVal lazySoftValM152251d5 = ReflectProperties.m152251d(new Function0<Object[]>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_absentArguments$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object[] invoke() {
                int size = this.f176171g.getParameters().size() + (this.f176171g.isSuspend() ? 1 : 0);
                int size2 = (this.f176171g.getParameters().size() + 31) / 32;
                Object[] objArr = new Object[size + size2 + 1];
                List<KParameter> parameters = this.f176171g.getParameters();
                KCallableImpl kCallableImpl = this.f176171g;
                for (KParameter kParameter : parameters) {
                    if (kParameter.mo151935m() && !UtilKt.m152289k(kParameter.getType())) {
                        objArr[kParameter.getIndex()] = UtilKt.m152285g(ReflectJvmMapping.m151995f(kParameter.getType()));
                    } else if (kParameter.mo151934b()) {
                        objArr[kParameter.getIndex()] = kCallableImpl.m152069S(kParameter.getType());
                    }
                }
                for (int i3 = 0; i3 < size2; i3++) {
                    objArr[size + i3] = 0;
                }
                return objArr;
            }
        });
        Intrinsics.m151743i(lazySoftValM152251d5, "lazySoft {\n        val p…\n\n        arguments\n    }");
        this._absentArguments = lazySoftValM152251d5;
    }

    /* JADX INFO: renamed from: O */
    private final Object m152068O(Map args) throws IllegalCallableAccessException {
        Object objM152069S;
        List<KParameter> parameters = getParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(parameters, 10));
        for (KParameter kParameter : parameters) {
            if (args.containsKey(kParameter)) {
                objM152069S = args.get(kParameter);
                if (objM152069S == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + ')');
                }
            } else if (kParameter.mo151935m()) {
                objM152069S = null;
            } else {
                if (!kParameter.mo151934b()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
                }
                objM152069S = m152069S(kParameter.getType());
            }
            arrayList.add(objM152069S);
        }
        Caller callerMo152076X = mo152076X();
        if (callerMo152076X != null) {
            try {
                return callerMo152076X.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e3) {
                throw new IllegalCallableAccessException(e3);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo152221b0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final Object m152069S(KType type) {
        Class clsM151690b = JvmClassMappingKt.m151690b(KTypesJvm.m151989b(type));
        if (clsM151690b.isArray()) {
            Object objNewInstance = Array.newInstance(clsM151690b.getComponentType(), 0);
            Intrinsics.m151743i(objNewInstance, "type.jvmErasure.java.run…\"\n            )\n        }");
            return objNewInstance;
        }
        throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + clsM151690b.getSimpleName() + ", because it is not an array type");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final Type m152070T() {
        Type[] lowerBounds;
        if (!isSuspend()) {
            return null;
        }
        Object objI0 = CollectionsKt.m151095I0(mo152074V().getParameterTypes());
        ParameterizedType parameterizedType = objI0 instanceof ParameterizedType ? (ParameterizedType) objI0 : null;
        if (!Intrinsics.m151739e(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.m151743i(actualTypeArguments, "continuationType.actualTypeArguments");
        Object objF1 = ArraysKt.m150975f1(actualTypeArguments);
        WildcardType wildcardType = objF1 instanceof WildcardType ? (WildcardType) objF1 : null;
        if (wildcardType == null || (lowerBounds = wildcardType.getLowerBounds()) == null) {
            return null;
        }
        return (Type) ArraysKt.m150994p0(lowerBounds);
    }

    /* JADX INFO: renamed from: U */
    private final Object[] m152071U() {
        return (Object[]) ((Object[]) this._absentArguments.invoke()).clone();
    }

    /* JADX INFO: renamed from: R */
    public final Object m152073R(Map args, Continuation continuationArgument) throws IllegalCallableAccessException {
        Intrinsics.m151744j(args, "args");
        List<KParameter> parameters = getParameters();
        boolean z2 = false;
        if (parameters.isEmpty()) {
            try {
                return mo152074V().call(isSuspend() ? new Continuation[]{continuationArgument} : new Continuation[0]);
            } catch (IllegalAccessException e3) {
                throw new IllegalCallableAccessException(e3);
            }
        }
        int size = parameters.size() + (isSuspend() ? 1 : 0);
        Object[] objArrM152071U = m152071U();
        if (isSuspend()) {
            objArrM152071U[parameters.size()] = continuationArgument;
        }
        int i3 = 0;
        for (KParameter kParameter : parameters) {
            if (args.containsKey(kParameter)) {
                objArrM152071U[kParameter.getIndex()] = args.get(kParameter);
            } else if (kParameter.mo151935m()) {
                int i4 = (i3 / 32) + size;
                Object obj = objArrM152071U[i4];
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Int");
                objArrM152071U[i4] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i3 % 32)));
                z2 = true;
            } else if (!kParameter.mo151934b()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
            }
            if (kParameter.getKind() == KParameter.Kind.VALUE) {
                i3++;
            }
        }
        if (!z2) {
            try {
                Caller callerMo152074V = mo152074V();
                Object[] objArrCopyOf = Arrays.copyOf(objArrM152071U, size);
                Intrinsics.m151743i(objArrCopyOf, "copyOf(this, newSize)");
                return callerMo152074V.call(objArrCopyOf);
            } catch (IllegalAccessException e4) {
                throw new IllegalCallableAccessException(e4);
            }
        }
        Caller callerMo152076X = mo152076X();
        if (callerMo152076X != null) {
            try {
                return callerMo152076X.call(objArrM152071U);
            } catch (IllegalAccessException e5) {
                throw new IllegalCallableAccessException(e5);
            }
        }
        throw new KotlinReflectionInternalError("This callable does not support a default call: " + mo152221b0());
    }

    /* JADX INFO: renamed from: V */
    public abstract Caller mo152074V();

    /* JADX INFO: renamed from: W */
    public abstract KDeclarationContainerImpl getContainer();

    /* JADX INFO: renamed from: X */
    public abstract Caller mo152076X();

    /* JADX INFO: renamed from: Y */
    public abstract CallableMemberDescriptor mo152221b0();

    /* JADX INFO: renamed from: Z */
    protected final boolean m152078Z() {
        return Intrinsics.m151739e(getName(), "<init>") && getContainer().getJClass().isAnnotation();
    }

    /* JADX INFO: renamed from: a0 */
    public abstract boolean mo152079a0();

    @Override // kotlin.reflect.KCallable
    public Object call(Object... args) throws IllegalCallableAccessException {
        Intrinsics.m151744j(args, "args");
        try {
            return mo152074V().call(args);
        } catch (IllegalAccessException e3) {
            throw new IllegalCallableAccessException(e3);
        }
    }

    @Override // kotlin.reflect.KCallable
    public Object callBy(Map args) {
        Intrinsics.m151744j(args, "args");
        return m152078Z() ? m152068O(args) : m152073R(args, null);
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
        Object objInvoke = this._annotations.invoke();
        Intrinsics.m151743i(objInvoke, "_annotations()");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.KCallable
    public List getParameters() {
        Object objInvoke = this._parameters.invoke();
        Intrinsics.m151743i(objInvoke, "_parameters()");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.KCallable
    public KType getReturnType() {
        Object objInvoke = this._returnType.invoke();
        Intrinsics.m151743i(objInvoke, "_returnType()");
        return (KType) objInvoke;
    }

    @Override // kotlin.reflect.KCallable
    public List getTypeParameters() {
        Object objInvoke = this._typeParameters.invoke();
        Intrinsics.m151743i(objInvoke, "_typeParameters()");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.KCallable
    public KVisibility getVisibility() {
        DescriptorVisibility visibility = mo152221b0().getVisibility();
        Intrinsics.m151743i(visibility, "descriptor.visibility");
        return UtilKt.m152295q(visibility);
    }

    @Override // kotlin.reflect.KCallable
    public boolean isAbstract() {
        return mo152221b0().mo152525i() == Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.KCallable
    public boolean isFinal() {
        return mo152221b0().mo152525i() == Modality.FINAL;
    }

    @Override // kotlin.reflect.KCallable
    public boolean isOpen() {
        return mo152221b0().mo152525i() == Modality.OPEN;
    }
}
