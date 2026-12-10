package com.yandex.metrica.impl.p356ob;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.json.C14170v8;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Z6 */
/* JADX INFO: loaded from: classes.dex */
public class C20474Z6 {

    /* JADX INFO: renamed from: c */
    private static SparseArray<C20474Z6> f146893c;

    /* JADX INFO: renamed from: a */
    public final String f146894a;

    /* JADX INFO: renamed from: b */
    public final String f146895b;

    static {
        SparseArray<C20474Z6> sparseArray = new SparseArray<>();
        f146893c = sparseArray;
        sparseArray.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED.m132437b(), new C20474Z6("jvm", "binder"));
        f146893c.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF.m132437b(), new C20474Z6("jvm", "binder"));
        f146893c.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT.m132437b(), new C20474Z6("jvm", "intent"));
        f146893c.put(EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE.m132437b(), new C20474Z6("jvm", C14170v8.h.f104164b));
        f146893c.put(EnumC20767k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH.m132437b(), new C20474Z6("jni_native", C14170v8.h.f104164b));
        f146893c.put(EnumC20767k1.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF.m132437b(), new C20474Z6("jni_native", C14170v8.h.f104164b));
        f146893c.put(EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH.m132437b(), new C20474Z6("jni_native", C14170v8.h.f104164b));
        f146893c.put(EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF.m132437b(), new C20474Z6("jni_native", C14170v8.h.f104164b));
        f146893c.put(EnumC20767k1.EVENT_TYPE_CURRENT_SESSION_CRASHPAD_CRASH_PROTOBUF.m132437b(), new C20474Z6("jni_native", C14170v8.h.f104164b));
        f146893c.put(EnumC20767k1.EVENT_TYPE_API_NATIVE_CRASH_PROTOBUF.m132437b(), new C20474Z6("jni_native", "binder"));
    }

    private C20474Z6(@NonNull String str, @NonNull String str2) {
        this.f146894a = str;
        this.f146895b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C20474Z6 m131711a(int i3) {
        return f146893c.get(i3);
    }
}
