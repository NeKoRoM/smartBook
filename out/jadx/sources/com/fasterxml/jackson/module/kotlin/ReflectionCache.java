package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.databind.util.LRUMap;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.jvm.ReflectJvmMapping;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0007\u001a\u00020\u001d2\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018¢\u0006\u0004\b\u001e\u0010\u001fR,\u0010\"\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R,\u0010#\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\f0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R$\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R*\u0010&\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010!R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00190 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\"\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010*0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010!R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00190 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010!¨\u00061"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "", "", "reflectionCacheSize", "<init>", "(I)V", "Ljava/lang/Class;", C14170v8.h.f104159W, "Lkotlin/reflect/KClass;", "c", "(Ljava/lang/Class;)Lkotlin/reflect/KClass;", "Ljava/lang/reflect/Constructor;", "Lkotlin/reflect/KFunction;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/reflect/Constructor;)Lkotlin/reflect/KFunction;", "Ljava/lang/reflect/Method;", "e", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/KFunction;", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;", "_withArgsCreator", "Lcom/fasterxml/jackson/module/kotlin/ValueCreator;", "f", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedWithParams;)Lcom/fasterxml/jackson/module/kotlin/ValueCreator;", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;", "Lkotlin/Function1;", "", "calc", "a", "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor;Lkotlin/jvm/functions/Function1;)Z", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "Lcom/fasterxml/jackson/databind/util/LRUMap;", "Lcom/fasterxml/jackson/databind/util/LRUMap;", "javaClassToKotlin", "javaConstructorToKotlin", "javaMethodToKotlin", "Lcom/fasterxml/jackson/module/kotlin/ConstructorValueCreator;", "javaConstructorToValueCreator", "Lcom/fasterxml/jackson/module/kotlin/MethodValueCreator;", "javaMethodToValueCreator", "javaConstructorIsCreatorAnnotated", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState;", "g", "javaMemberIsRequired", "Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;", "h", "kotlinGeneratedMethod", "BooleanTriState", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ReflectionCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LRUMap javaClassToKotlin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LRUMap javaConstructorToKotlin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LRUMap javaMethodToKotlin;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LRUMap javaConstructorToValueCreator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final LRUMap javaMethodToValueCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LRUMap javaConstructorIsCreatorAnnotated;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final LRUMap javaMemberIsRequired;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LRUMap kotlinGeneratedMethod;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \n2\u00020\u0001:\u0004\u000b\f\r\u000eB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState;", "", "", "value", "<init>", "(Ljava/lang/Boolean;)V", "a", "Ljava/lang/Boolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Boolean;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "Empty", "False", "True", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$True;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$False;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$Empty;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static abstract class BooleanTriState {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: c */
        private static final True f71702c = new True();

        /* JADX INFO: renamed from: d */
        private static final False f71703d = new False();

        /* JADX INFO: renamed from: e */
        private static final Empty f71704e = new Empty();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Boolean value;

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$Companion;", "", "<init>", "()V", "", "value", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState;", "a", "(Ljava/lang/Boolean;)Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$Empty;", "EMPTY", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$Empty;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$False;", "FALSE", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$False;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$True;", "TRUE", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$True;", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final BooleanTriState m65789a(Boolean value) {
                if (value == null) {
                    return BooleanTriState.f71704e;
                }
                if (Intrinsics.m151739e(value, Boolean.TRUE)) {
                    return BooleanTriState.f71702c;
                }
                if (Intrinsics.m151739e(value, Boolean.FALSE)) {
                    return BooleanTriState.f71703d;
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$Empty;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState;", "()V", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Empty extends BooleanTriState {
            /* JADX WARN: Multi-variable type inference failed */
            public Empty() {
                super(null, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$False;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState;", "()V", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class False extends BooleanTriState {
            public False() {
                super(Boolean.FALSE, null);
            }
        }

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState$True;", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache$BooleanTriState;", "()V", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class True extends BooleanTriState {
            public True() {
                super(Boolean.TRUE, null);
            }
        }

        private BooleanTriState(Boolean bool) {
            this.value = bool;
        }

        public /* synthetic */ BooleanTriState(Boolean bool, DefaultConstructorMarker defaultConstructorMarker) {
            this(bool);
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Boolean getValue() {
            return this.value;
        }
    }

    public ReflectionCache(int i3) {
        this.javaClassToKotlin = new LRUMap(i3, i3);
        this.javaConstructorToKotlin = new LRUMap(i3, i3);
        this.javaMethodToKotlin = new LRUMap(i3, i3);
        this.javaConstructorToValueCreator = new LRUMap(i3, i3);
        this.javaMethodToValueCreator = new LRUMap(i3, i3);
        this.javaConstructorIsCreatorAnnotated = new LRUMap(i3, i3);
        this.javaMemberIsRequired = new LRUMap(i3, i3);
        this.kotlinGeneratedMethod = new LRUMap(i3, i3);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m65779a(AnnotatedConstructor key, Function1 calc) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(calc, "calc");
        Boolean bool = (Boolean) this.javaConstructorIsCreatorAnnotated.get(key);
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = (Boolean) calc.invoke(key);
        boolean zBooleanValue = bool2.booleanValue();
        Boolean bool3 = (Boolean) this.javaConstructorIsCreatorAnnotated.putIfAbsent(key, bool2);
        return bool3 == null ? zBooleanValue : bool3.booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public final Boolean m65780b(AnnotatedMember key, Function1 calc) {
        Boolean value;
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(calc, "calc");
        BooleanTriState booleanTriState = (BooleanTriState) this.javaMemberIsRequired.get(key);
        Boolean value2 = booleanTriState == null ? null : booleanTriState.getValue();
        if (value2 != null) {
            return value2;
        }
        Boolean bool = (Boolean) calc.invoke(key);
        BooleanTriState booleanTriState2 = (BooleanTriState) this.javaMemberIsRequired.putIfAbsent(key, BooleanTriState.INSTANCE.m65789a(bool));
        return (booleanTriState2 == null || (value = booleanTriState2.getValue()) == null) ? bool : value;
    }

    /* JADX INFO: renamed from: c */
    public final KClass m65781c(Class key) {
        Intrinsics.m151744j(key, "key");
        KClass kClass = (KClass) this.javaClassToKotlin.get(key);
        if (kClass != null) {
            return kClass;
        }
        KClass kClassM151693e = JvmClassMappingKt.m151693e(key);
        KClass kClass2 = (KClass) this.javaClassToKotlin.putIfAbsent(key, kClassM151693e);
        return kClass2 == null ? kClassM151693e : kClass2;
    }

    /* JADX INFO: renamed from: d */
    public final KFunction m65782d(Constructor key) {
        Intrinsics.m151744j(key, "key");
        KFunction kFunction = (KFunction) this.javaConstructorToKotlin.get(key);
        if (kFunction != null) {
            return kFunction;
        }
        KFunction kFunctionM151997h = ReflectJvmMapping.m151997h(key);
        if (kFunctionM151997h == null) {
            return null;
        }
        KFunction kFunction2 = (KFunction) this.javaConstructorToKotlin.putIfAbsent(key, kFunctionM151997h);
        return kFunction2 == null ? kFunctionM151997h : kFunction2;
    }

    /* JADX INFO: renamed from: e */
    public final KFunction m65783e(Method key) {
        Intrinsics.m151744j(key, "key");
        KFunction kFunction = (KFunction) this.javaMethodToKotlin.get(key);
        if (kFunction != null) {
            return kFunction;
        }
        KFunction kFunctionM151998i = ReflectJvmMapping.m151998i(key);
        if (kFunctionM151998i == null) {
            return null;
        }
        KFunction kFunction2 = (KFunction) this.javaMethodToKotlin.putIfAbsent(key, kFunctionM151998i);
        return kFunction2 == null ? kFunctionM151998i : kFunction2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r3 == null) goto L15;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ValueCreator m65784f(AnnotatedWithParams _withArgsCreator) {
        ValueCreator valueCreatorM65778a;
        ValueCreator valueCreator;
        Intrinsics.m151744j(_withArgsCreator, "_withArgsCreator");
        if (!(_withArgsCreator instanceof AnnotatedConstructor)) {
            if (!(_withArgsCreator instanceof AnnotatedMethod)) {
                throw new IllegalStateException(Intrinsics.m151753s("Expected a constructor or method to create a Kotlin object, instead found ", _withArgsCreator.mo64412b().getClass().getName()));
            }
            Method methodMo64412b = ((AnnotatedMethod) _withArgsCreator).mo64412b();
            if (methodMo64412b == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Method");
            }
            valueCreatorM65778a = (MethodValueCreator) this.javaMethodToValueCreator.get(methodMo64412b);
            if (valueCreatorM65778a == null) {
                KFunction kFunctionM65783e = m65783e(methodMo64412b);
                if (kFunctionM65783e == null) {
                    return null;
                }
                valueCreatorM65778a = MethodValueCreator.INSTANCE.m65778a(kFunctionM65783e);
                valueCreator = (MethodValueCreator) this.javaMethodToValueCreator.putIfAbsent(methodMo64412b, valueCreatorM65778a);
            }
            return valueCreatorM65778a;
        }
        Constructor constructorMo64412b = ((AnnotatedConstructor) _withArgsCreator).mo64412b();
        if (constructorMo64412b == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.Constructor<kotlin.Any>");
        }
        valueCreatorM65778a = (ConstructorValueCreator) this.javaConstructorToValueCreator.get(constructorMo64412b);
        if (valueCreatorM65778a == null) {
            KFunction kFunctionM65782d = m65782d(constructorMo64412b);
            if (kFunctionM65782d == null) {
                return null;
            }
            ConstructorValueCreator constructorValueCreator = new ConstructorValueCreator(kFunctionM65782d);
            valueCreator = (ConstructorValueCreator) this.javaConstructorToValueCreator.putIfAbsent(constructorMo64412b, constructorValueCreator);
            if (valueCreator == null) {
                return constructorValueCreator;
            }
            return valueCreator;
        }
        return valueCreatorM65778a;
    }
}
