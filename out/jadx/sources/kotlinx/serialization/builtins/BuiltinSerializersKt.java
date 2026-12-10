package kotlinx.serialization.builtins;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanArraySerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.ByteArraySerializer;
import kotlinx.serialization.internal.ByteSerializer;
import kotlinx.serialization.internal.CharArraySerializer;
import kotlinx.serialization.internal.CharSerializer;
import kotlinx.serialization.internal.DoubleArraySerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.DurationSerializer;
import kotlinx.serialization.internal.FloatArraySerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.IntArraySerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.LongArraySerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.MapEntrySerializer;
import kotlinx.serialization.internal.NothingSerializer;
import kotlinx.serialization.internal.NullableSerializer;
import kotlinx.serialization.internal.PairSerializer;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.ShortArraySerializer;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.internal.TripleSerializer;
import kotlinx.serialization.internal.UByteArraySerializer;
import kotlinx.serialization.internal.UByteSerializer;
import kotlinx.serialization.internal.UIntArraySerializer;
import kotlinx.serialization.internal.UIntSerializer;
import kotlinx.serialization.internal.ULongArraySerializer;
import kotlinx.serialization.internal.ULongSerializer;
import kotlinx.serialization.internal.UShortArraySerializer;
import kotlinx.serialization.internal.UShortSerializer;
import kotlinx.serialization.internal.UnitSerializer;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000Ê\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\u001aG\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\t\u0010\u0007\u001aa\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00100\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b\"\u0004\b\u0002\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002*\u00020\u0013¢\u0006\u0004\b\f\u0010\u0015\u001a\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0002*\u00020\u0019¢\u0006\u0004\b\u000b\u0010\u001b\u001a\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0002¢\u0006\u0004\b\u001d\u0010\u0018\u001a\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0002H\u0007¢\u0006\u0004\b\u001f\u0010\u0018\u001a\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0002*\u00020 ¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0002¢\u0006\u0004\b%\u0010\u0018\u001a\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0002H\u0007¢\u0006\u0004\b'\u0010\u0018\u001a\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0002*\u00020(¢\u0006\u0004\b*\u0010+\u001a\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u0002¢\u0006\u0004\b-\u0010\u0018\u001a\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0002H\u0007¢\u0006\u0004\b/\u0010\u0018\u001a\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002010\u0002*\u000200¢\u0006\u0004\b2\u00103\u001a\u0013\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0002¢\u0006\u0004\b5\u0010\u0018\u001a\u0015\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0002H\u0007¢\u0006\u0004\b7\u0010\u0018\u001a\u0017\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u0002*\u000208¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0002¢\u0006\u0004\b=\u0010\u0018\u001a\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u0002*\u00020>¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u0002¢\u0006\u0004\bC\u0010\u0018\u001a\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020E0\u0002*\u00020D¢\u0006\u0004\b\n\u0010F\u001a\u0013\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u0002¢\u0006\u0004\bH\u0010\u0018\u001a\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u0002*\u00020I¢\u0006\u0004\bJ\u0010K\u001a\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u0002*\u00020L¢\u0006\u0004\bN\u0010O\u001aM\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010U0\u0002\"\b\b\u0000\u0010Q*\u00020P\"\n\b\u0001\u0010:*\u0004\u0018\u00018\u00002\f\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000R2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\bV\u0010W\u001a-\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000X0\u0002\"\u0004\b\u0000\u0010Q2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bY\u0010Z\u001a-\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000[0\u0002\"\u0004\b\u0000\u0010Q2\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\\\u0010Z\u001aG\u0010^\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010]0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b^\u0010\u0007\u001a\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020`0\u0002*\u00020_¢\u0006\u0004\ba\u0010b\u001a\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020d0\u0002*\u00020c¢\u0006\u0004\be\u0010f\u001a\u0017\u0010i\u001a\b\u0012\u0004\u0012\u00020h0\u0002*\u00020g¢\u0006\u0004\bi\u0010j\u001a\u0017\u0010m\u001a\b\u0012\u0004\u0012\u00020l0\u0002*\u00020k¢\u0006\u0004\bm\u0010n\u001a\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020p0\u0002*\u00020o¢\u0006\u0004\bq\u0010r\u001a\u0015\u0010t\u001a\b\u0012\u0004\u0012\u00020s0\u0002H\u0007¢\u0006\u0004\bt\u0010\u0018\"3\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\b\b\u0000\u0010Q*\u00020P*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\f\u0012\u0004\bv\u0010w\u001a\u0004\bu\u0010Z¨\u0006y"}, m150671d2 = {"K", "V", "Lkotlinx/serialization/KSerializer;", "keySerializer", "valueSerializer", "Lkotlin/Pair;", "m", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "", "j", "A", "B", "C", "aSerializer", "bSerializer", "cSerializer", "Lkotlin/Triple;", TtmlNode.TAG_P, "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "Lkotlin/Char$Companion;", "", "(Lkotlin/jvm/internal/CharCompanionObject;)Lkotlinx/serialization/KSerializer;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlinx/serialization/KSerializer;", "Lkotlin/Byte$Companion;", "", "(Lkotlin/jvm/internal/ByteCompanionObject;)Lkotlinx/serialization/KSerializer;", "", "c", "Lkotlin/UByteArray;", CampaignEx.JSON_KEY_AD_Q, "Lkotlin/Short$Companion;", "", "H", "(Lkotlin/jvm/internal/ShortCompanionObject;)Lkotlinx/serialization/KSerializer;", "", "o", "Lkotlin/UShortArray;", "t", "Lkotlin/Int$Companion;", "", "F", "(Lkotlin/jvm/internal/IntCompanionObject;)Lkotlinx/serialization/KSerializer;", "", "g", "Lkotlin/UIntArray;", "r", "Lkotlin/Long$Companion;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlin/jvm/internal/LongCompanionObject;)Lkotlinx/serialization/KSerializer;", "", "i", "Lkotlin/ULongArray;", "s", "Lkotlin/Float$Companion;", "", "E", "(Lkotlin/jvm/internal/FloatCompanionObject;)Lkotlinx/serialization/KSerializer;", "", "f", "Lkotlin/Double$Companion;", "", "D", "(Lkotlin/jvm/internal/DoubleCompanionObject;)Lkotlinx/serialization/KSerializer;", "", "e", "Lkotlin/Boolean$Companion;", "", "(Lkotlin/jvm/internal/BooleanCompanionObject;)Lkotlinx/serialization/KSerializer;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "z", "(Lkotlin/Unit;)Lkotlinx/serialization/KSerializer;", "Lkotlin/String$Companion;", "", "I", "(Lkotlin/jvm/internal/StringCompanionObject;)Lkotlinx/serialization/KSerializer;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/reflect/KClass;", "kClass", "elementSerializer", "", "a", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "", "h", "(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "", C13832nb.f102296q, "", CampaignEx.JSON_KEY_AD_K, "Lkotlin/UInt$Companion;", "Lkotlin/UInt;", "w", "(Lkotlin/UInt$Companion;)Lkotlinx/serialization/KSerializer;", "Lkotlin/ULong$Companion;", "Lkotlin/ULong;", "x", "(Lkotlin/ULong$Companion;)Lkotlinx/serialization/KSerializer;", "Lkotlin/UByte$Companion;", "Lkotlin/UByte;", "v", "(Lkotlin/UByte$Companion;)Lkotlinx/serialization/KSerializer;", "Lkotlin/UShort$Companion;", "Lkotlin/UShort;", "y", "(Lkotlin/UShort$Companion;)Lkotlinx/serialization/KSerializer;", "Lkotlin/time/Duration$Companion;", "Lkotlin/time/Duration;", "J", "(Lkotlin/time/Duration$Companion;)Lkotlinx/serialization/KSerializer;", "", "l", "u", "getNullable$annotations", "(Lkotlinx/serialization/KSerializer;)V", "nullable", "kotlinx-serialization-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BuiltinSerializersKt {
    /* JADX INFO: renamed from: A */
    public static final KSerializer m159886A(BooleanCompanionObject booleanCompanionObject) {
        Intrinsics.m151744j(booleanCompanionObject, "<this>");
        return BooleanSerializer.f182624a;
    }

    /* JADX INFO: renamed from: B */
    public static final KSerializer m159887B(ByteCompanionObject byteCompanionObject) {
        Intrinsics.m151744j(byteCompanionObject, "<this>");
        return ByteSerializer.f182629a;
    }

    /* JADX INFO: renamed from: C */
    public static final KSerializer m159888C(CharCompanionObject charCompanionObject) {
        Intrinsics.m151744j(charCompanionObject, "<this>");
        return CharSerializer.f182636a;
    }

    /* JADX INFO: renamed from: D */
    public static final KSerializer m159889D(DoubleCompanionObject doubleCompanionObject) {
        Intrinsics.m151744j(doubleCompanionObject, "<this>");
        return DoubleSerializer.f182653a;
    }

    /* JADX INFO: renamed from: E */
    public static final KSerializer m159890E(FloatCompanionObject floatCompanionObject) {
        Intrinsics.m151744j(floatCompanionObject, "<this>");
        return FloatSerializer.f182671a;
    }

    /* JADX INFO: renamed from: F */
    public static final KSerializer m159891F(IntCompanionObject intCompanionObject) {
        Intrinsics.m151744j(intCompanionObject, "<this>");
        return IntSerializer.f182680a;
    }

    /* JADX INFO: renamed from: G */
    public static final KSerializer m159892G(LongCompanionObject longCompanionObject) {
        Intrinsics.m151744j(longCompanionObject, "<this>");
        return LongSerializer.f182693a;
    }

    /* JADX INFO: renamed from: H */
    public static final KSerializer m159893H(ShortCompanionObject shortCompanionObject) {
        Intrinsics.m151744j(shortCompanionObject, "<this>");
        return ShortSerializer.f182745a;
    }

    /* JADX INFO: renamed from: I */
    public static final KSerializer m159894I(StringCompanionObject stringCompanionObject) {
        Intrinsics.m151744j(stringCompanionObject, "<this>");
        return StringSerializer.f182747a;
    }

    /* JADX INFO: renamed from: J */
    public static final KSerializer m159895J(Duration.Companion companion) {
        Intrinsics.m151744j(companion, "<this>");
        return DurationSerializer.f182655a;
    }

    /* JADX INFO: renamed from: a */
    public static final KSerializer m159896a(KClass kClass, KSerializer elementSerializer) {
        Intrinsics.m151744j(kClass, "kClass");
        Intrinsics.m151744j(elementSerializer, "elementSerializer");
        return new ReferenceArraySerializer(kClass, elementSerializer);
    }

    /* JADX INFO: renamed from: b */
    public static final KSerializer m159897b() {
        return BooleanArraySerializer.f182623c;
    }

    /* JADX INFO: renamed from: c */
    public static final KSerializer m159898c() {
        return ByteArraySerializer.f182628c;
    }

    /* JADX INFO: renamed from: d */
    public static final KSerializer m159899d() {
        return CharArraySerializer.f182635c;
    }

    /* JADX INFO: renamed from: e */
    public static final KSerializer m159900e() {
        return DoubleArraySerializer.f182652c;
    }

    /* JADX INFO: renamed from: f */
    public static final KSerializer m159901f() {
        return FloatArraySerializer.f182670c;
    }

    /* JADX INFO: renamed from: g */
    public static final KSerializer m159902g() {
        return IntArraySerializer.f182679c;
    }

    /* JADX INFO: renamed from: h */
    public static final KSerializer m159903h(KSerializer elementSerializer) {
        Intrinsics.m151744j(elementSerializer, "elementSerializer");
        return new ArrayListSerializer(elementSerializer);
    }

    /* JADX INFO: renamed from: i */
    public static final KSerializer m159904i() {
        return LongArraySerializer.f182692c;
    }

    /* JADX INFO: renamed from: j */
    public static final KSerializer m159905j(KSerializer keySerializer, KSerializer valueSerializer) {
        Intrinsics.m151744j(keySerializer, "keySerializer");
        Intrinsics.m151744j(valueSerializer, "valueSerializer");
        return new MapEntrySerializer(keySerializer, valueSerializer);
    }

    /* JADX INFO: renamed from: k */
    public static final KSerializer m159906k(KSerializer keySerializer, KSerializer valueSerializer) {
        Intrinsics.m151744j(keySerializer, "keySerializer");
        Intrinsics.m151744j(valueSerializer, "valueSerializer");
        return new LinkedHashMapSerializer(keySerializer, valueSerializer);
    }

    /* JADX INFO: renamed from: l */
    public static final KSerializer m159907l() {
        return NothingSerializer.f182709a;
    }

    /* JADX INFO: renamed from: m */
    public static final KSerializer m159908m(KSerializer keySerializer, KSerializer valueSerializer) {
        Intrinsics.m151744j(keySerializer, "keySerializer");
        Intrinsics.m151744j(valueSerializer, "valueSerializer");
        return new PairSerializer(keySerializer, valueSerializer);
    }

    /* JADX INFO: renamed from: n */
    public static final KSerializer m159909n(KSerializer elementSerializer) {
        Intrinsics.m151744j(elementSerializer, "elementSerializer");
        return new LinkedHashSetSerializer(elementSerializer);
    }

    /* JADX INFO: renamed from: o */
    public static final KSerializer m159910o() {
        return ShortArraySerializer.f182744c;
    }

    /* JADX INFO: renamed from: p */
    public static final KSerializer m159911p(KSerializer aSerializer, KSerializer bSerializer, KSerializer cSerializer) {
        Intrinsics.m151744j(aSerializer, "aSerializer");
        Intrinsics.m151744j(bSerializer, "bSerializer");
        Intrinsics.m151744j(cSerializer, "cSerializer");
        return new TripleSerializer(aSerializer, bSerializer, cSerializer);
    }

    /* JADX INFO: renamed from: q */
    public static final KSerializer m159912q() {
        return UByteArraySerializer.f182759c;
    }

    /* JADX INFO: renamed from: r */
    public static final KSerializer m159913r() {
        return UIntArraySerializer.f182764c;
    }

    /* JADX INFO: renamed from: s */
    public static final KSerializer m159914s() {
        return ULongArraySerializer.f182769c;
    }

    /* JADX INFO: renamed from: t */
    public static final KSerializer m159915t() {
        return UShortArraySerializer.f182774c;
    }

    /* JADX INFO: renamed from: u */
    public static final KSerializer m159916u(KSerializer kSerializer) {
        Intrinsics.m151744j(kSerializer, "<this>");
        return kSerializer.getDescriptor().mo55167b() ? kSerializer : new NullableSerializer(kSerializer);
    }

    /* JADX INFO: renamed from: v */
    public static final KSerializer m159917v(UByte.Companion companion) {
        Intrinsics.m151744j(companion, "<this>");
        return UByteSerializer.f182760a;
    }

    /* JADX INFO: renamed from: w */
    public static final KSerializer m159918w(UInt.Companion companion) {
        Intrinsics.m151744j(companion, "<this>");
        return UIntSerializer.f182765a;
    }

    /* JADX INFO: renamed from: x */
    public static final KSerializer m159919x(ULong.Companion companion) {
        Intrinsics.m151744j(companion, "<this>");
        return ULongSerializer.f182770a;
    }

    /* JADX INFO: renamed from: y */
    public static final KSerializer m159920y(UShort.Companion companion) {
        Intrinsics.m151744j(companion, "<this>");
        return UShortSerializer.f182775a;
    }

    /* JADX INFO: renamed from: z */
    public static final KSerializer m159921z(Unit unit) {
        Intrinsics.m151744j(unit, "<this>");
        return UnitSerializer.f182777b;
    }
}
