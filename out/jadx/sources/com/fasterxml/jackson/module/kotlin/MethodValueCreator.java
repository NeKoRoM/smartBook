package com.fasterxml.jackson.module.kotlin;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.full.KCallables;
import kotlin.reflect.jvm.KCallablesJvm;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u0013*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u001bB'\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/MethodValueCreator;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/fasterxml/jackson/module/kotlin/ValueCreator;", "Lkotlin/reflect/KFunction;", "callable", "", "accessible", "", "companionObjectInstance", "<init>", "(Lkotlin/reflect/KFunction;ZLjava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/reflect/KFunction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/reflect/KFunction;", "c", "Z", "()Z", "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "Lkotlin/reflect/KParameter;", "e", "Lkotlin/reflect/KParameter;", "g", "()Lkotlin/reflect/KParameter;", "instanceParameter", "Companion", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class MethodValueCreator<T> extends ValueCreator<T> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KFunction callable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean accessible;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Object companionObjectInstance;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final KParameter instanceParameter;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\"\u0004\b\u0001\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/MethodValueCreator$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KFunction;", "callable", "Lcom/fasterxml/jackson/module/kotlin/MethodValueCreator;", "a", "(Lkotlin/reflect/KFunction;)Lcom/fasterxml/jackson/module/kotlin/MethodValueCreator;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final MethodValueCreator m65778a(KFunction callable) {
            Field field;
            Pair pairM150704a;
            Intrinsics.m151744j(callable, "callable");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (KCallables.m151962c(callable) != null) {
                return null;
            }
            KParameter kParameterM151963d = KCallables.m151963d(callable);
            Intrinsics.m151741g(kParameterM151963d);
            KClass kClassM151693e = JvmClassMappingKt.m151693e(TypesKt.m65795a(kParameterM151963d.getType()));
            if (!kClassM151693e.mo151712C()) {
                return null;
            }
            boolean zM151986a = KCallablesJvm.m151986a(callable);
            if (!zM151986a) {
                KCallablesJvm.m151987b(callable, true);
            }
            try {
                Object objMo151711A = kClassM151693e.mo151711A();
                Intrinsics.m151741g(objMo151711A);
                pairM150704a = TuplesKt.m150704a(objMo151711A, Boolean.valueOf(zM151986a));
            } catch (IllegalAccessException e3) {
                Field[] declaredFields = JvmClassMappingKt.m151690b(kClassM151693e).getEnclosingClass().getDeclaredFields();
                Intrinsics.m151743i(declaredFields, "possibleCompanion.java.e…osingClass.declaredFields");
                int length = declaredFields.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        field = null;
                        break;
                    }
                    field = declaredFields[i3];
                    Class<?> type = field.getType();
                    Intrinsics.m151743i(type, "it.type");
                    if (JvmClassMappingKt.m151693e(type).mo151712C()) {
                        break;
                    }
                    i3++;
                }
                if (field == null) {
                    pairM150704a = null;
                } else {
                    field.setAccessible(true);
                    pairM150704a = TuplesKt.m150704a(field.get(null), Boolean.FALSE);
                }
                if (pairM150704a == null) {
                    throw e3;
                }
            }
            return new MethodValueCreator(callable, ((Boolean) pairM150704a.getSecond()).booleanValue(), pairM150704a.getFirst(), defaultConstructorMarker);
        }
    }

    private MethodValueCreator(KFunction kFunction, boolean z2, Object obj) {
        super(null);
        this.callable = kFunction;
        this.accessible = z2;
        this.companionObjectInstance = obj;
        KParameter kParameterM151963d = KCallables.m151963d(getCallable());
        Intrinsics.m151741g(kParameterM151963d);
        this.instanceParameter = kParameterM151963d;
    }

    public /* synthetic */ MethodValueCreator(KFunction kFunction, boolean z2, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(kFunction, z2, obj);
    }

    @Override // com.fasterxml.jackson.module.kotlin.ValueCreator
    /* JADX INFO: renamed from: c, reason: from getter */
    protected boolean getAccessible() {
        return this.accessible;
    }

    @Override // com.fasterxml.jackson.module.kotlin.ValueCreator
    /* JADX INFO: renamed from: d, reason: from getter */
    protected KFunction getCallable() {
        return this.callable;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Object getCompanionObjectInstance() {
        return this.companionObjectInstance;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final KParameter getInstanceParameter() {
        return this.instanceParameter;
    }
}
