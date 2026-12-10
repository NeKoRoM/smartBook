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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \b*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0002\t\nB\u0017\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\u000b¨\u0006\f"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ValueClassSerializer;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;", "Ljava/lang/Class;", "t", "<init>", "(Ljava/lang/Class;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "StaticJsonValue", "Lcom/fasterxml/jackson/module/kotlin/ValueClassSerializer$StaticJsonValue;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public abstract class ValueClassSerializer<T> extends StdSerializer<T> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ValueClassSerializer$Companion;", "", "<init>", "()V", "Ljava/lang/Class;", "t", "Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;", "a", "(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final StdSerializer m65812a(Class t2) {
            Intrinsics.m151744j(t2, "t");
            Method methodM65773b = KotlinSerializersKt.m65773b(t2);
            StaticJsonValue staticJsonValue = methodM65773b == null ? null : new StaticJsonValue(t2, methodM65773b);
            return staticJsonValue == null ? ValueClassUnboxSerializer.f71734d : staticJsonValue;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0015"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ValueClassSerializer$StaticJsonValue;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/fasterxml/jackson/module/kotlin/ValueClassSerializer;", "Ljava/lang/Class;", "t", "Ljava/lang/reflect/Method;", "staticJsonValueGetter", "<init>", "(Ljava/lang/Class;Ljava/lang/reflect/Method;)V", "value", "Lcom/fasterxml/jackson/core/JsonGenerator;", IronSourceSegment.GENDER, "Lcom/fasterxml/jackson/databind/SerializerProvider;", IronSourceConstants.EVENTS_PROVIDER, "", "f", "(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V", "Ljava/lang/reflect/Method;", "g", "unboxMethod", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class StaticJsonValue<T> extends ValueClassSerializer<T> {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final Method staticJsonValueGetter;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Method unboxMethod;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StaticJsonValue(Class t2, Method staticJsonValueGetter) throws NoSuchMethodException {
            super(t2, null);
            Intrinsics.m151744j(t2, "t");
            Intrinsics.m151744j(staticJsonValueGetter, "staticJsonValueGetter");
            this.staticJsonValueGetter = staticJsonValueGetter;
            Method method = t2.getMethod("unbox-impl", null);
            Intrinsics.m151743i(method, "t.getMethod(\"unbox-impl\")");
            this.unboxMethod = method;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.JsonSerializer
        /* JADX INFO: renamed from: f */
        public void mo63179f(Object value, JsonGenerator gen, SerializerProvider provider) throws IllegalAccessException, InvocationTargetException {
            Unit unit;
            Intrinsics.m151744j(value, "value");
            Intrinsics.m151744j(gen, "gen");
            Intrinsics.m151744j(provider, "provider");
            Object objInvoke = this.staticJsonValueGetter.invoke(null, this.unboxMethod.invoke(value, null));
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

    private ValueClassSerializer(Class cls) {
        super(cls);
    }

    public /* synthetic */ ValueClassSerializer(Class cls, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls);
    }
}
