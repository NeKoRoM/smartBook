package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.internal.sql.SqlTypesSupport;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class GsonBuilder {

    /* JADX INFO: renamed from: a */
    private Excluder f92644a = Excluder.f92717i;

    /* JADX INFO: renamed from: b */
    private LongSerializationPolicy f92645b = LongSerializationPolicy.DEFAULT;

    /* JADX INFO: renamed from: c */
    private FieldNamingStrategy f92646c = FieldNamingPolicy.IDENTITY;

    /* JADX INFO: renamed from: d */
    private final Map f92647d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final List f92648e = new ArrayList();

    /* JADX INFO: renamed from: f */
    private final List f92649f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private boolean f92650g = false;

    /* JADX INFO: renamed from: h */
    private String f92651h = Gson.f92609B;

    /* JADX INFO: renamed from: i */
    private int f92652i = 2;

    /* JADX INFO: renamed from: j */
    private int f92653j = 2;

    /* JADX INFO: renamed from: k */
    private boolean f92654k = false;

    /* JADX INFO: renamed from: l */
    private boolean f92655l = false;

    /* JADX INFO: renamed from: m */
    private boolean f92656m = true;

    /* JADX INFO: renamed from: n */
    private FormattingStyle f92657n = Gson.f92608A;

    /* JADX INFO: renamed from: o */
    private boolean f92658o = false;

    /* JADX INFO: renamed from: p */
    private Strictness f92659p = Gson.f92613z;

    /* JADX INFO: renamed from: q */
    private boolean f92660q = true;

    /* JADX INFO: renamed from: r */
    private ToNumberStrategy f92661r = Gson.f92611D;

    /* JADX INFO: renamed from: s */
    private ToNumberStrategy f92662s = Gson.f92612E;

    /* JADX INFO: renamed from: t */
    private final ArrayDeque f92663t = new ArrayDeque();

    /* JADX INFO: renamed from: a */
    private static void m87110a(String str, int i3, int i4, List list) {
        TypeAdapterFactory typeAdapterFactoryM87248b;
        TypeAdapterFactory typeAdapterFactoryM87248b2;
        boolean z2 = SqlTypesSupport.f92938a;
        TypeAdapterFactory typeAdapterFactoryM87247a = null;
        if (str != null && !str.trim().isEmpty()) {
            typeAdapterFactoryM87248b = DefaultDateTypeAdapter.DateType.f92781b.m87248b(str);
            if (z2) {
                typeAdapterFactoryM87247a = SqlTypesSupport.f92940c.m87248b(str);
                typeAdapterFactoryM87248b2 = SqlTypesSupport.f92939b.m87248b(str);
            } else {
                typeAdapterFactoryM87248b2 = null;
            }
        } else {
            if (i3 == 2 && i4 == 2) {
                return;
            }
            TypeAdapterFactory typeAdapterFactoryM87247a2 = DefaultDateTypeAdapter.DateType.f92781b.m87247a(i3, i4);
            if (z2) {
                typeAdapterFactoryM87247a = SqlTypesSupport.f92940c.m87247a(i3, i4);
                TypeAdapterFactory typeAdapterFactoryM87247a3 = SqlTypesSupport.f92939b.m87247a(i3, i4);
                typeAdapterFactoryM87248b = typeAdapterFactoryM87247a2;
                typeAdapterFactoryM87248b2 = typeAdapterFactoryM87247a3;
            } else {
                typeAdapterFactoryM87248b = typeAdapterFactoryM87247a2;
                typeAdapterFactoryM87248b2 = null;
            }
        }
        list.add(typeAdapterFactoryM87248b);
        if (z2) {
            list.add(typeAdapterFactoryM87247a);
            list.add(typeAdapterFactoryM87248b2);
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m87111c(Type type) {
        return (type instanceof Class) && (type == Object.class || JsonElement.class.isAssignableFrom((Class) type));
    }

    /* JADX INFO: renamed from: b */
    public Gson m87112b() {
        ArrayList arrayList = new ArrayList(this.f92648e.size() + this.f92649f.size() + 3);
        arrayList.addAll(this.f92648e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f92649f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m87110a(this.f92651h, this.f92652i, this.f92653j, arrayList);
        return new Gson(this.f92644a, this.f92646c, new HashMap(this.f92647d), this.f92650g, this.f92654k, this.f92658o, this.f92656m, this.f92657n, this.f92659p, this.f92655l, this.f92660q, this.f92645b, this.f92651h, this.f92652i, this.f92653j, new ArrayList(this.f92648e), new ArrayList(this.f92649f), arrayList, this.f92661r, this.f92662s, new ArrayList(this.f92663t));
    }

    /* JADX INFO: renamed from: d */
    public GsonBuilder m87113d(Type type, Object obj) {
        Objects.requireNonNull(type);
        boolean z2 = obj instanceof JsonSerializer;
        C$Gson$Preconditions.m87155a(z2 || (obj instanceof JsonDeserializer) || (obj instanceof InstanceCreator) || (obj instanceof TypeAdapter));
        if (m87111c(type)) {
            throw new IllegalArgumentException("Cannot override built-in adapter for " + type);
        }
        if (obj instanceof InstanceCreator) {
            this.f92647d.put(type, (InstanceCreator) obj);
        }
        if (z2 || (obj instanceof JsonDeserializer)) {
            this.f92648e.add(TreeTypeAdapter.m87325g(TypeToken.m87427b(type), obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f92648e.add(TypeAdapters.m87328a(TypeToken.m87427b(type), (TypeAdapter) obj));
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public GsonBuilder m87114e(FieldNamingStrategy fieldNamingStrategy) {
        Objects.requireNonNull(fieldNamingStrategy);
        this.f92646c = fieldNamingStrategy;
        return this;
    }
}
