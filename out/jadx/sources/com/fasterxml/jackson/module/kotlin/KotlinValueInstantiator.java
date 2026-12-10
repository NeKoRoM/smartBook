package com.fasterxml.jackson.module.kotlin;

import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.NullsAsEmptyProvider;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KParameter;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.ReflectJvmMapping;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\u0005*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0005*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001d¨\u0006!"}, m150671d2 = {"Lcom/fasterxml/jackson/module/kotlin/KotlinValueInstantiator;", "Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;", "src", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "cache", "", "nullToEmptyCollection", "nullToEmptyMap", "nullIsSameAsDefault", "strictNullChecks", "<init>", "(Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZZ)V", "Lkotlin/reflect/KParameter;", "X", "(Lkotlin/reflect/KParameter;)Z", "Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;", "W", "(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Z", "Lcom/fasterxml/jackson/databind/DeserializationContext;", "ctxt", "", "props", "Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;", "buffer", "", "v", "(Lcom/fasterxml/jackson/databind/DeserializationContext;[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/impl/PropertyValueBuffer;)Ljava/lang/Object;", "u", "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;", "Z", "w", "x", "y", "jackson-module-kotlin"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class KotlinValueInstantiator extends StdValueInstantiator {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final ReflectionCache cache;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final boolean nullToEmptyCollection;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final boolean nullToEmptyMap;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final boolean nullIsSameAsDefault;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final boolean strictNullChecks;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KotlinValueInstantiator(StdValueInstantiator src, ReflectionCache cache, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(src);
        Intrinsics.m151744j(src, "src");
        Intrinsics.m151744j(cache, "cache");
        this.cache = cache;
        this.nullToEmptyCollection = z2;
        this.nullToEmptyMap = z3;
        this.nullIsSameAsDefault = z4;
        this.strictNullChecks = z5;
    }

    /* JADX INFO: renamed from: W */
    private final boolean m65774W(SettableBeanProperty settableBeanProperty) {
        return settableBeanProperty.mo63779t() != null;
    }

    /* JADX INFO: renamed from: X */
    private final boolean m65775X(KParameter kParameter) {
        Type typeM151995f = ReflectJvmMapping.m151995f(kParameter.getType());
        if (typeM151995f instanceof Class) {
            return ((Class) typeM151995f).isPrimitive();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0283  */
    /* JADX WARN: Code duplicated, block: B:127:0x028a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x01bf A[EDGE_INSN: B:86:0x01bf->B:87:0x01c2 BREAK  A[LOOP:1: B:81:0x019b->B:161:?]] */
    @Override // com.fasterxml.jackson.databind.deser.ValueInstantiator
    /* JADX INFO: renamed from: v */
    public Object mo63890v(DeserializationContext ctxt, SettableBeanProperty[] props, PropertyValueBuffer buffer) throws IllegalAccessException, DatabindException {
        KParameter[] kParameterArr;
        Object[] objArr;
        int i3;
        Object objM64015g;
        Iterator it;
        int i4;
        String str;
        KType kTypeM151940c;
        KType kTypeM151940c2;
        KTypeProjection kTypeProjection;
        KType kTypeM151940c3;
        KType kTypeM151940c4;
        KTypeProjection kTypeProjection2;
        KType kTypeM151940c5;
        JsonDeserializer jsonDeserializerMo63853x;
        SettableBeanProperty[] props2 = props;
        PropertyValueBuffer buffer2 = buffer;
        Intrinsics.m151744j(ctxt, "ctxt");
        Intrinsics.m151744j(props2, "props");
        Intrinsics.m151744j(buffer2, "buffer");
        ReflectionCache reflectionCache = this.cache;
        AnnotatedWithParams _withArgsCreator = this.f70736f;
        Intrinsics.m151743i(_withArgsCreator, "_withArgsCreator");
        ValueCreator valueCreatorM65784f = reflectionCache.m65784f(_withArgsCreator);
        if (valueCreatorM65784f == null) {
            return super.mo63890v(ctxt, props, buffer);
        }
        if (valueCreatorM65784f instanceof MethodValueCreator) {
            int length = props2.length + 1;
            kParameterArr = new KParameter[length];
            MethodValueCreator methodValueCreator = (MethodValueCreator) valueCreatorM65784f;
            kParameterArr[0] = methodValueCreator.getInstanceParameter();
            objArr = new Object[length];
            objArr[0] = methodValueCreator.getCompanionObjectInstance();
            i3 = 1;
        } else {
            int length2 = props2.length;
            kParameterArr = new KParameter[length2];
            objArr = new Object[length2];
            i3 = 0;
        }
        Iterator it2 = valueCreatorM65784f.m65816e().iterator();
        int i5 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.m151052x();
            }
            KParameter kParameter = (KParameter) next;
            SettableBeanProperty settableBeanProperty = props2[i5];
            boolean zM64018j = buffer2.m64018j(settableBeanProperty);
            if (zM64018j || !kParameter.mo151935m()) {
                if (zM64018j || m65775X(kParameter) || m65774W(settableBeanProperty)) {
                    objM64015g = buffer2.m64015g(settableBeanProperty);
                    if (!this.nullIsSameAsDefault || objM64015g != null || !kParameter.mo151935m()) {
                    }
                } else {
                    objM64015g = (kParameter.getType().mo151826p() || (jsonDeserializerMo63853x = settableBeanProperty.mo63853x()) == null) ? null : jsonDeserializerMo63853x.getAbsentValue(ctxt);
                }
                if (objM64015g == null && ((this.nullToEmptyCollection && settableBeanProperty.getType().mo63099D()) || (this.nullToEmptyMap && settableBeanProperty.getType().mo63107L()))) {
                    objM64015g = new NullsAsEmptyProvider(settableBeanProperty.mo63853x()).getNullValue(ctxt);
                }
                boolean z2 = ReflectJvmMapping.m151995f(kParameter.getType()) instanceof TypeVariable;
                if ((objM64015g == null && !zM64018j && settableBeanProperty.m64585f()) || (!z2 && objM64015g == null && !kParameter.getType().mo151826p())) {
                    MissingKotlinParameterException missingKotlinParameterException = new MissingKotlinParameterException(kParameter, ctxt.m63059Y(), "Instantiation of " + ((Object) m64318S()) + " value failed for JSON property " + ((Object) settableBeanProperty.getName()) + " due to missing (therefore NULL) value for creator parameter " + ((Object) kParameter.getName()) + " which is a non-nullable type");
                    Class clsMo63870H = mo63870H();
                    String name = settableBeanProperty.getName();
                    Intrinsics.m151743i(name, "jsonProp.name");
                    JsonMappingException jsonMappingExceptionM65720f = ExtensionsKt.m65720f(missingKotlinParameterException, clsMo63870H, name);
                    Intrinsics.m151743i(jsonMappingExceptionM65720f, "MissingKotlinParameterEx…alueClass, jsonProp.name)");
                    throw jsonMappingExceptionM65720f;
                }
                if (!this.strictNullChecks || objM64015g == null) {
                    it = it2;
                    i4 = i6;
                } else {
                    if (settableBeanProperty.getType().mo63099D() && (kTypeProjection2 = (KTypeProjection) CollectionsKt.m151154x0(kParameter.getType().getArguments(), 0)) != null && (kTypeM151940c5 = kTypeProjection2.m151940c()) != null && !kTypeM151940c5.mo151826p()) {
                        Collection collection = (Collection) objM64015g;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            Iterator it3 = collection.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    str = null;
                                    kTypeM151940c = null;
                                    break;
                                }
                                if (it3.next() == null) {
                                    str = "collection";
                                    kTypeM151940c = ((KTypeProjection) kParameter.getType().getArguments().get(0)).m151940c();
                                    break;
                                }
                            }
                        } else {
                            str = null;
                            kTypeM151940c = null;
                            break;
                        }
                    } else {
                        str = null;
                        kTypeM151940c = null;
                        break;
                    }
                    if (settableBeanProperty.getType().mo63107L()) {
                        it = it2;
                        KTypeProjection kTypeProjection3 = (KTypeProjection) CollectionsKt.m151154x0(kParameter.getType().getArguments(), 1);
                        if (kTypeProjection3 != null && (kTypeM151940c4 = kTypeProjection3.m151940c()) != null && !kTypeM151940c4.mo151826p()) {
                            Map map = (Map) objM64015g;
                            if (!map.isEmpty()) {
                                Iterator it4 = map.entrySet().iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        if (((Map.Entry) it4.next()).getValue() == null) {
                                            kTypeM151940c = ((KTypeProjection) kParameter.getType().getArguments().get(1)).m151940c();
                                            str = "map";
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (settableBeanProperty.getType().mo63098C() || (kTypeProjection = (KTypeProjection) CollectionsKt.m151154x0(kParameter.getType().getArguments(), 0)) == null || (kTypeM151940c3 = kTypeProjection.m151940c()) == null || kTypeM151940c3.mo151826p()) {
                            i4 = i6;
                        } else {
                            Object[] objArr2 = (Object[]) objM64015g;
                            int length3 = objArr2.length;
                            i4 = i6;
                            int i7 = 0;
                            while (true) {
                                if (i7 < length3) {
                                    if (objArr2[i7] == null) {
                                        str = "array";
                                        kTypeM151940c2 = ((KTypeProjection) kParameter.getType().getArguments().get(0)).m151940c();
                                    } else {
                                        i7++;
                                    }
                                }
                                if (str != null && kTypeM151940c2 != null) {
                                    MissingKotlinParameterException missingKotlinParameterException2 = new MissingKotlinParameterException(kParameter, ctxt.m63059Y(), "Instantiation of " + kTypeM151940c2 + ' ' + ((Object) str) + " failed for JSON property " + ((Object) settableBeanProperty.getName()) + " due to null value in a " + ((Object) str) + " that does not allow null values");
                                    Class clsMo63870H2 = mo63870H();
                                    String name2 = settableBeanProperty.getName();
                                    Intrinsics.m151743i(name2, "jsonProp.name");
                                    JsonMappingException jsonMappingExceptionM65720f2 = ExtensionsKt.m65720f(missingKotlinParameterException2, clsMo63870H2, name2);
                                    Intrinsics.m151743i(jsonMappingExceptionM65720f2, "MissingKotlinParameterEx…alueClass, jsonProp.name)");
                                    throw jsonMappingExceptionM65720f2;
                                }
                            }
                        }
                        kTypeM151940c2 = kTypeM151940c;
                        if (str != null) {
                            MissingKotlinParameterException missingKotlinParameterException3 = new MissingKotlinParameterException(kParameter, ctxt.m63059Y(), "Instantiation of " + kTypeM151940c2 + ' ' + ((Object) str) + " failed for JSON property " + ((Object) settableBeanProperty.getName()) + " due to null value in a " + ((Object) str) + " that does not allow null values");
                            Class clsMo63870H3 = mo63870H();
                            String name3 = settableBeanProperty.getName();
                            Intrinsics.m151743i(name3, "jsonProp.name");
                            JsonMappingException jsonMappingExceptionM65720f3 = ExtensionsKt.m65720f(missingKotlinParameterException3, clsMo63870H3, name3);
                            Intrinsics.m151743i(jsonMappingExceptionM65720f3, "MissingKotlinParameterEx…alueClass, jsonProp.name)");
                            throw jsonMappingExceptionM65720f3;
                        }
                    } else {
                        it = it2;
                    }
                    if (settableBeanProperty.getType().mo63098C()) {
                        i4 = i6;
                        kTypeM151940c2 = kTypeM151940c;
                    } else {
                        i4 = i6;
                        kTypeM151940c2 = kTypeM151940c;
                    }
                    if (str != null) {
                        MissingKotlinParameterException missingKotlinParameterException4 = new MissingKotlinParameterException(kParameter, ctxt.m63059Y(), "Instantiation of " + kTypeM151940c2 + ' ' + ((Object) str) + " failed for JSON property " + ((Object) settableBeanProperty.getName()) + " due to null value in a " + ((Object) str) + " that does not allow null values");
                        Class clsMo63870H4 = mo63870H();
                        String name4 = settableBeanProperty.getName();
                        Intrinsics.m151743i(name4, "jsonProp.name");
                        JsonMappingException jsonMappingExceptionM65720f4 = ExtensionsKt.m65720f(missingKotlinParameterException4, clsMo63870H4, name4);
                        Intrinsics.m151743i(jsonMappingExceptionM65720f4, "MissingKotlinParameterEx…alueClass, jsonProp.name)");
                        throw jsonMappingExceptionM65720f4;
                    }
                }
                objArr[i3] = objM64015g;
                kParameterArr[i3] = kParameter;
                i3++;
                props2 = props;
                buffer2 = buffer;
                it2 = it;
                i5 = i4;
            }
            i5 = i6;
        }
        int i8 = 0;
        if (i3 == objArr.length && (valueCreatorM65784f instanceof ConstructorValueCreator)) {
            return super.mo63891w(ctxt, objArr);
        }
        valueCreatorM65784f.m65815b(ctxt);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(kParameterArr.length);
        int length4 = kParameterArr.length;
        int i9 = 0;
        while (i9 < length4) {
            KParameter kParameter2 = kParameterArr[i9];
            int i10 = i8 + 1;
            if (kParameter2 != null) {
                linkedHashMap.put(kParameter2, objArr[i8]);
            }
            arrayList.add(Unit.f175455a);
            i9++;
            i8 = i10;
        }
        return valueCreatorM65784f.m65814a(linkedHashMap);
    }
}
