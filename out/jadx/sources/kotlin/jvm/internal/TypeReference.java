package kotlin.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes3.dex */
@SinceKotlin
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\u0007\b\u0007\u0018\u0000 62\u00020\u0001:\u00017B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0010*\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R \u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010*\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001aR\u001c\u00100\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010$R\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00068"}, m150671d2 = {"Lkotlin/jvm/internal/TypeReference;", "Lkotlin/reflect/KType;", "Lkotlin/reflect/KClassifier;", "classifier", "", "Lkotlin/reflect/KTypeProjection;", "arguments", "platformTypeUpperBound", "", "flags", "<init>", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Lkotlin/reflect/KType;I)V", "", "isMarkedNullable", "(Lkotlin/reflect/KClassifier;Ljava/util/List;Z)V", "convertPrimitiveToWrapper", "", "e", "(Z)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/String;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/reflect/KClassifier;", "f", "()Lkotlin/reflect/KClassifier;", "c", "Ljava/util/List;", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "Lkotlin/reflect/KType;", "getPlatformTypeUpperBound$kotlin_stdlib", "()Lkotlin/reflect/KType;", "getPlatformTypeUpperBound$kotlin_stdlib$annotations", "()V", "I", "getFlags$kotlin_stdlib", "getFlags$kotlin_stdlib$annotations", "Ljava/lang/Class;", "h", "(Ljava/lang/Class;)Ljava/lang/String;", "arrayClassName", "", "getAnnotations", "annotations", TtmlNode.TAG_P, "()Z", "g", "Companion", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class TypeReference implements KType {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KClassifier classifier;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List arguments;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final KType platformTypeUpperBound;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int flags;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f175987a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f175987a = iArr;
        }
    }

    public TypeReference(KClassifier classifier, List arguments, KType kType, int i3) {
        Intrinsics.m151744j(classifier, "classifier");
        Intrinsics.m151744j(arguments, "arguments");
        this.classifier = classifier;
        this.arguments = arguments;
        this.platformTypeUpperBound = kType;
        this.flags = i3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TypeReference(KClassifier classifier, List arguments, boolean z2) {
        this(classifier, arguments, null, z2 ? 1 : 0);
        Intrinsics.m151744j(classifier, "classifier");
        Intrinsics.m151744j(arguments, "arguments");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final String m151821d(KTypeProjection kTypeProjection) {
        String strValueOf;
        if (kTypeProjection.m151941d() == null) {
            return "*";
        }
        KType kTypeM151940c = kTypeProjection.m151940c();
        TypeReference typeReference = kTypeM151940c instanceof TypeReference ? (TypeReference) kTypeM151940c : null;
        if (typeReference == null || (strValueOf = typeReference.m151822e(true)) == null) {
            strValueOf = String.valueOf(kTypeProjection.m151940c());
        }
        int i3 = WhenMappings.f175987a[kTypeProjection.m151941d().ordinal()];
        if (i3 == 1) {
            return strValueOf;
        }
        if (i3 == 2) {
            return "in " + strValueOf;
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return "out " + strValueOf;
    }

    /* JADX INFO: renamed from: e */
    private final String m151822e(boolean convertPrimitiveToWrapper) {
        String name;
        KClassifier classifier = getClassifier();
        KClass kClass = classifier instanceof KClass ? (KClass) classifier : null;
        Class clsM151690b = kClass != null ? JvmClassMappingKt.m151690b(kClass) : null;
        if (clsM151690b == null) {
            name = getClassifier().toString();
        } else if ((this.flags & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsM151690b.isArray()) {
            name = m151823h(clsM151690b);
        } else if (convertPrimitiveToWrapper && clsM151690b.isPrimitive()) {
            KClassifier classifier2 = getClassifier();
            Intrinsics.m151742h(classifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = JvmClassMappingKt.m151691c((KClass) classifier2).getName();
        } else {
            name = clsM151690b.getName();
        }
        String str = name + (getArguments().isEmpty() ? "" : CollectionsKt.m151091E0(getArguments(), ", ", "<", ">", 0, null, new Function1<KTypeProjection, CharSequence>() { // from class: kotlin.jvm.internal.TypeReference$asString$args$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(KTypeProjection it) {
                Intrinsics.m151744j(it, "it");
                return this.f175988g.m151821d(it);
            }
        }, 24, null)) + (mo151826p() ? "?" : "");
        KType kType = this.platformTypeUpperBound;
        if (!(kType instanceof TypeReference)) {
            return str;
        }
        String strM151822e = ((TypeReference) kType).m151822e(true);
        if (Intrinsics.m151739e(strM151822e, str)) {
            return str;
        }
        if (Intrinsics.m151739e(strM151822e, str + '?')) {
            return str + '!';
        }
        return '(' + str + ".." + strM151822e + ')';
    }

    /* JADX INFO: renamed from: h */
    private final String m151823h(Class cls) {
        if (Intrinsics.m151739e(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (Intrinsics.m151739e(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (Intrinsics.m151739e(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (Intrinsics.m151739e(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (Intrinsics.m151739e(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (Intrinsics.m151739e(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (Intrinsics.m151739e(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return Intrinsics.m151739e(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    public boolean equals(Object other) {
        if (other instanceof TypeReference) {
            TypeReference typeReference = (TypeReference) other;
            if (Intrinsics.m151739e(getClassifier(), typeReference.getClassifier()) && Intrinsics.m151739e(getArguments(), typeReference.getArguments()) && Intrinsics.m151739e(this.platformTypeUpperBound, typeReference.platformTypeUpperBound) && this.flags == typeReference.flags) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: f, reason: from getter */
    public KClassifier getClassifier() {
        return this.classifier;
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public List getAnnotations() {
        return CollectionsKt.m151042n();
    }

    public int hashCode() {
        return (((getClassifier().hashCode() * 31) + getArguments().hashCode()) * 31) + this.flags;
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: k, reason: from getter */
    public List getArguments() {
        return this.arguments;
    }

    @Override // kotlin.reflect.KType
    /* JADX INFO: renamed from: p */
    public boolean mo151826p() {
        return (this.flags & 1) != 0;
    }

    public String toString() {
        return m151822e(false) + " (Kotlin reflection is not available)";
    }
}
