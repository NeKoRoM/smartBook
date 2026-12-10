package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0013B\u001f\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ValueClassStaticJsonValueSerializer;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;", "Ljava/lang/Class;", "innerClazz", "Ljava/lang/reflect/Method;", "staticJsonValueGetter", "<init>", "(Ljava/lang/Class;Ljava/lang/reflect/Method;)V", "value", "Lcom/fasterxml/jackson/core/JsonGenerator;", IronSourceSegment.GENDER, "Lcom/fasterxml/jackson/databind/SerializerProvider;", IronSourceConstants.EVENTS_PROVIDER, "", "f", "(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/reflect/Method;", "Companion", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ValueClassStaticJsonValueSerializer<T> extends StdSerializer<T> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Method staticJsonValueGetter;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\"\u0004\b\u0001\u0010\u00042\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ValueClassStaticJsonValueSerializer$Companion;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "outerClazz", "innerClazz", "Lcom/fasterxml/jackson/module/kotlin/ValueClassStaticJsonValueSerializer;", "a", "(Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/module/kotlin/ValueClassStaticJsonValueSerializer;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ValueClassStaticJsonValueSerializer m65813a(Class outerClazz, Class innerClazz) {
            Intrinsics.m151744j(outerClazz, "outerClazz");
            Intrinsics.m151744j(innerClazz, "innerClazz");
            Method methodM65773b = KotlinSerializersKt.m65773b(outerClazz);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (methodM65773b == null) {
                return null;
            }
            return new ValueClassStaticJsonValueSerializer(innerClazz, methodM65773b, defaultConstructorMarker);
        }
    }

    private ValueClassStaticJsonValueSerializer(Class cls, Method method) {
        super(cls);
        this.staticJsonValueGetter = method;
    }

    public /* synthetic */ ValueClassStaticJsonValueSerializer(Class cls, Method method, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, method);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
    /* JADX INFO: renamed from: f */
    public void mo63179f(Object value, JsonGenerator gen, SerializerProvider provider) throws IllegalAccessException, InvocationTargetException {
        Unit unit;
        Intrinsics.m151744j(gen, "gen");
        Intrinsics.m151744j(provider, "provider");
        Object objInvoke = this.staticJsonValueGetter.invoke(null, value);
        if (objInvoke == null) {
            unit = null;
        } else {
            provider.m63380W(objInvoke.getClass()).mo63179f(objInvoke, gen, provider);
            unit = Unit.f175455a;
        }
        if (unit == null) {
            provider.m63371N(null).mo63179f(null, gen, provider);
        }
    }
}
