package kotlinx.serialization.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f\"\b\b\u0000\u0010\r*\u00020\f*\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\"6\u0010\u0016\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000f0\u00128\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u0012\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"", "serialName", "Lkotlinx/serialization/descriptors/PrimitiveKind;", "kind", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "a", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/PrimitiveKind;)Lkotlinx/serialization/descriptors/SerialDescriptor;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)V", "c", "(Ljava/lang/String;)Ljava/lang/String;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/KSerializer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/KSerializer;", "", "Ljava/util/Map;", "getBUILTIN_SERIALIZERS$annotations", "()V", "BUILTIN_SERIALIZERS", "kotlinx-serialization-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PrimitivesKt {

    /* JADX INFO: renamed from: a */
    private static final Map f182736a = MapsKt.m151210o(kotlin.TuplesKt.m150704a(Reflection.m151767b(String.class), BuiltinSerializersKt.m159894I(StringCompanionObject.f175975a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(Character.TYPE), BuiltinSerializersKt.m159888C(CharCompanionObject.f175945a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(char[].class), BuiltinSerializersKt.m159899d()), kotlin.TuplesKt.m150704a(Reflection.m151767b(Double.TYPE), BuiltinSerializersKt.m159889D(DoubleCompanionObject.f175954a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(double[].class), BuiltinSerializersKt.m159900e()), kotlin.TuplesKt.m150704a(Reflection.m151767b(Float.TYPE), BuiltinSerializersKt.m159890E(FloatCompanionObject.f175956a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(float[].class), BuiltinSerializersKt.m159901f()), kotlin.TuplesKt.m150704a(Reflection.m151767b(Long.TYPE), BuiltinSerializersKt.m159892G(LongCompanionObject.f175959a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(long[].class), BuiltinSerializersKt.m159904i()), kotlin.TuplesKt.m150704a(Reflection.m151767b(ULong.class), BuiltinSerializersKt.m159919x(ULong.INSTANCE)), kotlin.TuplesKt.m150704a(Reflection.m151767b(ULongArray.class), BuiltinSerializersKt.m159914s()), kotlin.TuplesKt.m150704a(Reflection.m151767b(Integer.TYPE), BuiltinSerializersKt.m159891F(IntCompanionObject.f175958a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(int[].class), BuiltinSerializersKt.m159902g()), kotlin.TuplesKt.m150704a(Reflection.m151767b(UInt.class), BuiltinSerializersKt.m159918w(UInt.INSTANCE)), kotlin.TuplesKt.m150704a(Reflection.m151767b(UIntArray.class), BuiltinSerializersKt.m159913r()), kotlin.TuplesKt.m150704a(Reflection.m151767b(Short.TYPE), BuiltinSerializersKt.m159893H(ShortCompanionObject.f175973a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(short[].class), BuiltinSerializersKt.m159910o()), kotlin.TuplesKt.m150704a(Reflection.m151767b(UShort.class), BuiltinSerializersKt.m159920y(UShort.INSTANCE)), kotlin.TuplesKt.m150704a(Reflection.m151767b(UShortArray.class), BuiltinSerializersKt.m159915t()), kotlin.TuplesKt.m150704a(Reflection.m151767b(Byte.TYPE), BuiltinSerializersKt.m159887B(ByteCompanionObject.f175943a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(byte[].class), BuiltinSerializersKt.m159898c()), kotlin.TuplesKt.m150704a(Reflection.m151767b(UByte.class), BuiltinSerializersKt.m159917v(UByte.INSTANCE)), kotlin.TuplesKt.m150704a(Reflection.m151767b(UByteArray.class), BuiltinSerializersKt.m159912q()), kotlin.TuplesKt.m150704a(Reflection.m151767b(Boolean.TYPE), BuiltinSerializersKt.m159886A(BooleanCompanionObject.f175942a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(boolean[].class), BuiltinSerializersKt.m159897b()), kotlin.TuplesKt.m150704a(Reflection.m151767b(Unit.class), BuiltinSerializersKt.m159921z(Unit.f175455a)), kotlin.TuplesKt.m150704a(Reflection.m151767b(Void.class), BuiltinSerializersKt.m159907l()), kotlin.TuplesKt.m150704a(Reflection.m151767b(Duration.class), BuiltinSerializersKt.m159895J(Duration.INSTANCE)));

    /* JADX INFO: renamed from: a */
    public static final SerialDescriptor m160254a(String serialName, PrimitiveKind kind) {
        Intrinsics.m151744j(serialName, "serialName");
        Intrinsics.m151744j(kind, "kind");
        m160257d(serialName);
        return new PrimitiveDescriptor(serialName, kind);
    }

    /* JADX INFO: renamed from: b */
    public static final KSerializer m160255b(KClass kClass) {
        Intrinsics.m151744j(kClass, "<this>");
        return (KSerializer) f182736a.get(kClass);
    }

    /* JADX INFO: renamed from: c */
    private static final String m160256c(String str) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? CharsKt.m157869j(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private static final void m160257d(String str) {
        Iterator it = f182736a.keySet().iterator();
        while (it.hasNext()) {
            String strMo151714I = ((KClass) it.next()).mo151714I();
            Intrinsics.m151741g(strMo151714I);
            String strM160256c = m160256c(strMo151714I);
            if (StringsKt.m157954A(str, "kotlin." + strM160256c, true) || StringsKt.m157954A(str, strM160256c, true)) {
                throw new IllegalArgumentException(StringsKt.m157939f("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exist " + m160256c(strM160256c) + "Serializer.\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
            }
        }
    }
}
