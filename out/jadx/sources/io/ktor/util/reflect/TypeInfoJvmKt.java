package io.ktor.util.reflect;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u00072\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\u00020\f*\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\r\u0010\u000e*\n\u0010\u000f\"\u00020\u00002\u00020\u0000¨\u0006\u0010"}, m150671d2 = {"Ljava/lang/reflect/Type;", "Lio/ktor/util/reflect/Type;", "reifiedType", "Lkotlin/reflect/KClass;", "kClass", "Lkotlin/reflect/KType;", "kType", "Lio/ktor/util/reflect/TypeInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/reflect/Type;Lkotlin/reflect/KClass;Lkotlin/reflect/KType;)Lio/ktor/util/reflect/TypeInfo;", "", "type", "", "a", "(Ljava/lang/Object;Lkotlin/reflect/KClass;)Z", "Type", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TypeInfoJvmKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m148282a(Object obj, KClass type) {
        Intrinsics.m151744j(obj, "<this>");
        Intrinsics.m151744j(type, "type");
        return JvmClassMappingKt.m151690b(type).isInstance(obj);
    }

    /* JADX INFO: renamed from: b */
    public static final TypeInfo m148283b(Type reifiedType, KClass kClass, KType kType) {
        Intrinsics.m151744j(reifiedType, "reifiedType");
        Intrinsics.m151744j(kClass, "kClass");
        return new TypeInfo(kClass, reifiedType, kType);
    }
}
