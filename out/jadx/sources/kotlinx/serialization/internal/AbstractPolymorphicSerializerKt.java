package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"", "subClassName", "Lkotlin/reflect/KClass;", "baseClass", "", "a", "(Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/lang/Void;", "subClass", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;)Ljava/lang/Void;", "kotlinx-serialization-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AbstractPolymorphicSerializerKt {
    /* JADX INFO: renamed from: a */
    public static final Void m160034a(String str, KClass baseClass) {
        String str2;
        Intrinsics.m151744j(baseClass, "baseClass");
        String str3 = "in the polymorphic scope of '" + baseClass.mo151714I() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default serializers were registered " + str3 + '.';
        } else {
            str2 = "Serializer for subclass '" + str + "' is not found " + str3 + ".\nCheck if class with serial name '" + str + "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '" + str + "' has to be '@Serializable', and the base class '" + baseClass.mo151714I() + "' has to be sealed and '@Serializable'.";
        }
        throw new SerializationException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static final Void m160035b(KClass subClass, KClass baseClass) {
        Intrinsics.m151744j(subClass, "subClass");
        Intrinsics.m151744j(baseClass, "baseClass");
        String strMo151714I = subClass.mo151714I();
        if (strMo151714I == null) {
            strMo151714I = String.valueOf(subClass);
        }
        m160034a(strMo151714I, baseClass);
        throw new KotlinNothingValueException();
    }
}
