package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Annotation;
import java.util.BitSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a(\u0010\u0006\u001a\u00020\u00052\u0019\b\u0002\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000b0\u000b*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0019\u001a\u00020\u0018*\u0006\u0012\u0002\b\u00030\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lkotlin/Function1;", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;", "", "Lkotlin/ExtensionFunctionType;", "initializer", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function1;)Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "Lcom/fasterxml/jackson/databind/ObjectMapper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/fasterxml/jackson/databind/ObjectMapper;)Lcom/fasterxml/jackson/databind/ObjectMapper;", "Lcom/fasterxml/jackson/databind/JsonMappingException;", "", "refFrom", "", "refFieldName", "kotlin.jvm.PlatformType", "f", "(Lcom/fasterxml/jackson/databind/JsonMappingException;Ljava/lang/Object;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JsonMappingException;", "", "Ljava/util/BitSet;", "e", "(I)Ljava/util/BitSet;", "Ljava/lang/Class;", "", "a", "(Ljava/lang/Class;)Z", "jackson-module-kotlin"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m65715a(Class cls) {
        Intrinsics.m151744j(cls, "<this>");
        Annotation[] annotations = cls.getAnnotations();
        Intrinsics.m151743i(annotations, "annotations");
        for (Annotation annotation : annotations) {
            if (annotation instanceof JvmInline) {
                return KotlinModuleKt.m65757a(cls);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final KotlinModule m65716b(Function1 initializer) {
        Intrinsics.m151744j(initializer, "initializer");
        KotlinModule.Builder builder = new KotlinModule.Builder();
        initializer.invoke(builder);
        return builder.m65754a();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ KotlinModule m65717c(Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            function1 = new Function1<KotlinModule.Builder, Unit>() { // from class: com.fasterxml.jackson.module.kotlin.ExtensionsKt$kotlinModule$1
                /* JADX INFO: renamed from: b */
                public final void m65723b(KotlinModule.Builder builder) {
                    Intrinsics.m151744j(builder, "$this$null");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m65723b((KotlinModule.Builder) obj2);
                    return Unit.f175455a;
                }
            };
        }
        return m65716b(function1);
    }

    /* JADX INFO: renamed from: d */
    public static final ObjectMapper m65718d(ObjectMapper objectMapper) {
        Intrinsics.m151744j(objectMapper, "<this>");
        ObjectMapper objectMapperM63234S = objectMapper.m63234S(m65717c(null, 1, null));
        Intrinsics.m151743i(objectMapperM63234S, "this.registerModule(kotlinModule())");
        return objectMapperM63234S;
    }

    /* JADX INFO: renamed from: e */
    public static final BitSet m65719e(int i3) {
        BitSet bitSet = new BitSet(32);
        int i4 = 0;
        while (i3 != 0) {
            if (i3 % 2 != 0) {
                bitSet.set(i4);
            }
            i4++;
            i3 >>= 1;
        }
        return bitSet;
    }

    /* JADX INFO: renamed from: f */
    public static final JsonMappingException m65720f(JsonMappingException jsonMappingException, Object obj, String refFieldName) {
        Intrinsics.m151744j(jsonMappingException, "<this>");
        Intrinsics.m151744j(refFieldName, "refFieldName");
        return JsonMappingException.m63149u(jsonMappingException, obj, refFieldName);
    }
}
