package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.BitSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002-.BE\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fB\u0011\b\u0012\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001cR\u001e\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006/"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "Lcom/fasterxml/jackson/databind/module/SimpleModule;", "", "reflectionCacheSize", "", "nullToEmptyCollection", "nullToEmptyMap", "nullIsSameAsDefault", "Lcom/fasterxml/jackson/module/kotlin/SingletonSupport;", "singletonSupport", "strictNullChecks", "<init>", "(IZZZLcom/fasterxml/jackson/module/kotlin/SingletonSupport;Z)V", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;", "builder", "(Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;)V", "Lcom/fasterxml/jackson/databind/Module$SetupContext;", "context", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V", "r", "I", "getReflectionCacheSize", "()I", "s", "Z", "getNullToEmptyCollection", "()Z", "t", "getNullToEmptyMap", "u", "getNullIsSameAsDefault", "v", "Lcom/fasterxml/jackson/module/kotlin/SingletonSupport;", "getSingletonSupport", "()Lcom/fasterxml/jackson/module/kotlin/SingletonSupport;", "w", "getStrictNullChecks", "", "Lkotlin/reflect/KClass;", "x", "Ljava/util/Set;", "ignoredClassesForImplyingJsonCreator", "y", "Builder", "Companion", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class KotlinModule extends SimpleModule {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final int reflectionCacheSize;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final boolean nullToEmptyCollection;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final boolean nullToEmptyMap;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final boolean nullIsSameAsDefault;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final SingletonSupport singletonSupport;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final boolean strictNullChecks;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final Set ignoredClassesForImplyingJsonCreator;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinModule$Builder;", "", "<init>", "()V", "Lcom/fasterxml/jackson/module/kotlin/KotlinFeature;", "feature", "", "c", "(Lcom/fasterxml/jackson/module/kotlin/KotlinFeature;)Z", "Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "a", "()Lcom/fasterxml/jackson/module/kotlin/KotlinModule;", "", "<set-?>", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "reflectionCacheSize", "Ljava/util/BitSet;", "Ljava/util/BitSet;", "bitSet", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private int reflectionCacheSize = 512;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final BitSet bitSet = KotlinFeature.INSTANCE.m65752a();

        @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f71673a;

            static {
                int[] iArr = new int[SingletonSupport.values().length];
                iArr[SingletonSupport.CANONICALIZE.ordinal()] = 1;
                f71673a = iArr;
            }
        }

        /* JADX INFO: renamed from: a */
        public final KotlinModule m65754a() {
            return new KotlinModule(this, null);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getReflectionCacheSize() {
            return this.reflectionCacheSize;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m65756c(KotlinFeature feature) {
            Intrinsics.m151744j(feature, "feature");
            return this.bitSet.intersects(feature.getBitSet());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f71674a;

        static {
            int[] iArr = new int[SingletonSupport.values().length];
            iArr[SingletonSupport.DISABLED.ordinal()] = 1;
            iArr[SingletonSupport.CANONICALIZE.ordinal()] = 2;
            f71674a = iArr;
        }
    }

    public KotlinModule() {
        this(0, false, false, false, null, false, 63, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinModule(int i3, boolean z2, boolean z3, boolean z4, SingletonSupport singletonSupport, boolean z5) {
        super(KotlinModule.class.getName(), PackageVersion.f71692b);
        Intrinsics.m151744j(singletonSupport, "singletonSupport");
        this.reflectionCacheSize = i3;
        this.nullToEmptyCollection = z2;
        this.nullToEmptyMap = z3;
        this.nullIsSameAsDefault = z4;
        this.singletonSupport = singletonSupport;
        this.strictNullChecks = z5;
        this.ignoredClassesForImplyingJsonCreator = SetsKt.m151242e();
    }

    public /* synthetic */ KotlinModule(int i3, boolean z2, boolean z3, boolean z4, SingletonSupport singletonSupport, boolean z5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 512 : i3, (i4 & 2) != 0 ? false : z2, (i4 & 4) != 0 ? false : z3, (i4 & 8) != 0 ? false : z4, (i4 & 16) != 0 ? SingletonSupport.DISABLED : singletonSupport, (i4 & 32) == 0 ? z5 : false);
    }

    private KotlinModule(Builder builder) {
        this(builder.getReflectionCacheSize(), builder.m65756c(KotlinFeature.NullToEmptyCollection), builder.m65756c(KotlinFeature.NullToEmptyMap), builder.m65756c(KotlinFeature.NullIsSameAsDefault), builder.m65756c(KotlinFeature.SingletonSupport) ? SingletonSupport.CANONICALIZE : SingletonSupport.DISABLED, builder.m65756c(KotlinFeature.StrictNullChecks));
    }

    public /* synthetic */ KotlinModule(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    /* JADX INFO: renamed from: i */
    private static final void m65753i(Module.SetupContext setupContext, Class cls, Class cls2) {
        setupContext.mo63210l(cls, cls2);
    }

    @Override // com.fasterxml.jackson.databind.module.SimpleModule, com.fasterxml.jackson.databind.Module
    /* JADX INFO: renamed from: d */
    public void mo63197d(Module.SetupContext context) {
        Intrinsics.m151744j(context, "context");
        super.mo63197d(context);
        if (!context.mo63204f(MapperFeature.USE_ANNOTATIONS)) {
            throw new IllegalStateException("The Jackson Kotlin module requires USE_ANNOTATIONS to be true or it cannot function");
        }
        ReflectionCache reflectionCache = new ReflectionCache(this.reflectionCacheSize);
        context.mo63202d(new KotlinInstantiators(reflectionCache, this.nullToEmptyCollection, this.nullToEmptyMap, this.nullIsSameAsDefault, this.strictNullChecks));
        if (WhenMappings.f71674a[this.singletonSupport.ordinal()] == 2) {
            context.mo63212n(KotlinBeanDeserializerModifier.f71647a);
        }
        context.mo63203e(new KotlinAnnotationIntrospector(context, reflectionCache, this.nullToEmptyCollection, this.nullToEmptyMap, this.nullIsSameAsDefault));
        context.mo63208j(new KotlinNamesAnnotationIntrospector(this, reflectionCache, this.ignoredClassesForImplyingJsonCreator));
        context.mo63201c(new KotlinDeserializers());
        context.mo63205g(KotlinKeyDeserializers.f71662b);
        context.mo63200b(new KotlinSerializers());
        context.mo63207i(new KotlinKeySerializers());
        m65753i(context, IntRange.class, ClosedRangeMixin.class);
        m65753i(context, CharRange.class, ClosedRangeMixin.class);
        m65753i(context, LongRange.class, ClosedRangeMixin.class);
        m65753i(context, ClosedRange.class, ClosedRangeMixin.class);
    }
}
