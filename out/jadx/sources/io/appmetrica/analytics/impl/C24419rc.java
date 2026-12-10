package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import com.json.C14170v8;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.rc */
/* JADX INFO: loaded from: classes5.dex */
public final class C24419rc {

    /* JADX INFO: renamed from: c */
    public static final SparseArray f165640c;

    /* JADX INFO: renamed from: a */
    public final String f165641a;

    /* JADX INFO: renamed from: b */
    public final String f165642b;

    static {
        SparseArray sparseArray = new SparseArray();
        f165640c = sparseArray;
        EnumC23871Wa enumC23871Wa = EnumC23871Wa.EVENT_TYPE_UNDEFINED;
        sparseArray.put(5891, new C24419rc("jvm", "binder"));
        sparseArray.put(5890, new C24419rc("jvm", "intent"));
        sparseArray.put(5889, new C24419rc("jvm", C14170v8.h.f104164b));
        sparseArray.put(5897, new C24419rc("jni_native", C14170v8.h.f104164b));
        sparseArray.put(5898, new C24419rc("jni_native", C14170v8.h.f104164b));
    }

    public C24419rc(String str, String str2) {
        this.f165641a = str;
        this.f165642b = str2;
    }
}
