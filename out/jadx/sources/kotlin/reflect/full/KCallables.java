package kotlin.reflect.full;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.UtilKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\u001a;\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0016\u0010\u0004\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00030\u0002\"\u0004\u0018\u00010\u0003H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007H\u0087@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\"$\u0010\u000f\u001a\u0004\u0018\u00010\b*\u0006\u0012\u0002\b\u00030\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f\"$\u0010\u0012\u001a\u0004\u0018\u00010\b*\u0006\u0012\u0002\b\u00030\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0010\u0010\f\"(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0013*\u0006\u0012\u0002\b\u00030\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, m150671d2 = {"R", "Lkotlin/reflect/KCallable;", "", "", "args", "a", "(Lkotlin/reflect/KCallable;[Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lkotlin/reflect/KParameter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KCallable;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/KCallable;)Lkotlin/reflect/KParameter;", "getInstanceParameter$annotations", "(Lkotlin/reflect/KCallable;)V", "instanceParameter", "c", "getExtensionReceiverParameter$annotations", "extensionReceiverParameter", "", "e", "(Lkotlin/reflect/KCallable;)Ljava/util/List;", "getValueParameters$annotations", "valueParameters", "kotlin-reflection"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class KCallables {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m151960a(KCallable kCallable, Object[] objArr, Continuation continuation) {
        KCallables$callSuspend$1 kCallables$callSuspend$1;
        if (continuation instanceof KCallables$callSuspend$1) {
            kCallables$callSuspend$1 = (KCallables$callSuspend$1) continuation;
            int i3 = kCallables$callSuspend$1.f176115o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kCallables$callSuspend$1.f176115o = i3 - Integer.MIN_VALUE;
            } else {
                kCallables$callSuspend$1 = new KCallables$callSuspend$1(continuation);
            }
        } else {
            kCallables$callSuspend$1 = new KCallables$callSuspend$1(continuation);
        }
        Object objCall = kCallables$callSuspend$1.f176114n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = kCallables$callSuspend$1.f176115o;
        if (i4 == 0) {
            ResultKt.m150695b(objCall);
            if (!kCallable.isSuspend()) {
                return kCallable.call(Arrays.copyOf(objArr, objArr.length));
            }
            if (!(kCallable instanceof KFunction)) {
                throw new IllegalArgumentException("Cannot callSuspend on a property " + kCallable + ": suspend properties are not supported yet");
            }
            kCallables$callSuspend$1.f176112l = kCallable;
            kCallables$callSuspend$1.f176113m = objArr;
            kCallables$callSuspend$1.f176115o = 1;
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m151794b(objArr);
            spreadBuilder.m151793a(kCallables$callSuspend$1);
            objCall = kCallable.call(spreadBuilder.m151796d(new Object[spreadBuilder.m151795c()]));
            if (objCall == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(kCallables$callSuspend$1);
            }
            if (objCall == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kCallable = (KCallable) kCallables$callSuspend$1.f176112l;
            ResultKt.m150695b(objCall);
        }
        return (!Intrinsics.m151739e(kCallable.getReturnType().mo151824f(), Reflection.m151767b(Unit.class)) || kCallable.getReturnType().mo151826p()) ? objCall : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m151961b(KCallable kCallable, Map map, Continuation continuation) throws IllegalCallableAccessException {
        KCallables$callSuspendBy$1 kCallables$callSuspendBy$1;
        if (continuation instanceof KCallables$callSuspendBy$1) {
            kCallables$callSuspendBy$1 = (KCallables$callSuspendBy$1) continuation;
            int i3 = kCallables$callSuspendBy$1.f176120p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kCallables$callSuspendBy$1.f176120p = i3 - Integer.MIN_VALUE;
            } else {
                kCallables$callSuspendBy$1 = new KCallables$callSuspendBy$1(continuation);
            }
        } else {
            kCallables$callSuspendBy$1 = new KCallables$callSuspendBy$1(continuation);
        }
        Object objM152073R = kCallables$callSuspendBy$1.f176119o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = kCallables$callSuspendBy$1.f176120p;
        if (i4 == 0) {
            ResultKt.m150695b(objM152073R);
            if (!kCallable.isSuspend()) {
                return kCallable.callBy(map);
            }
            if (!(kCallable instanceof KFunction)) {
                throw new IllegalArgumentException("Cannot callSuspendBy on a property " + kCallable + ": suspend properties are not supported yet");
            }
            KCallableImpl kCallableImplM152280b = UtilKt.m152280b(kCallable);
            if (kCallableImplM152280b == null) {
                throw new KotlinReflectionInternalError("This callable does not support a default call: " + kCallable);
            }
            kCallables$callSuspendBy$1.f176116l = kCallable;
            kCallables$callSuspendBy$1.f176117m = map;
            kCallables$callSuspendBy$1.f176118n = kCallableImplM152280b;
            kCallables$callSuspendBy$1.f176120p = 1;
            objM152073R = kCallableImplM152280b.m152073R(map, kCallables$callSuspendBy$1);
            if (objM152073R == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(kCallables$callSuspendBy$1);
            }
            if (objM152073R == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kCallable = (KCallable) kCallables$callSuspendBy$1.f176116l;
            ResultKt.m150695b(objM152073R);
        }
        return (!Intrinsics.m151739e(kCallable.getReturnType().mo151824f(), Reflection.m151767b(Unit.class)) || kCallable.getReturnType().mo151826p()) ? objM152073R : Unit.f175455a;
    }

    /* JADX INFO: renamed from: c */
    public static final KParameter m151962c(KCallable kCallable) {
        Intrinsics.m151744j(kCallable, "<this>");
        Object obj = null;
        boolean z2 = false;
        Object obj2 = null;
        for (Object obj3 : kCallable.getParameters()) {
            if (((KParameter) obj3).getKind() == KParameter.Kind.EXTENSION_RECEIVER) {
                if (z2) {
                    return (KParameter) obj;
                }
                z2 = true;
                obj2 = obj3;
            }
        }
        if (z2) {
            obj = obj2;
        }
        return (KParameter) obj;
    }

    /* JADX INFO: renamed from: d */
    public static final KParameter m151963d(KCallable kCallable) {
        Intrinsics.m151744j(kCallable, "<this>");
        Object obj = null;
        boolean z2 = false;
        Object obj2 = null;
        for (Object obj3 : kCallable.getParameters()) {
            if (((KParameter) obj3).getKind() == KParameter.Kind.INSTANCE) {
                if (z2) {
                    return (KParameter) obj;
                }
                z2 = true;
                obj2 = obj3;
            }
        }
        if (z2) {
            obj = obj2;
        }
        return (KParameter) obj;
    }

    /* JADX INFO: renamed from: e */
    public static final List m151964e(KCallable kCallable) {
        Intrinsics.m151744j(kCallable, "<this>");
        List parameters = kCallable.getParameters();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parameters) {
            if (((KParameter) obj).getKind() == KParameter.Kind.VALUE) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
