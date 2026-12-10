package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.inject.Provider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AbtComponent {

    /* JADX INFO: renamed from: a */
    private final Map f88804a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Context f88805b;

    /* JADX INFO: renamed from: c */
    private final Provider f88806c;

    protected AbtComponent(Context context, Provider provider) {
        this.f88805b = context;
        this.f88806c = provider;
    }

    /* JADX INFO: renamed from: a */
    protected FirebaseABTesting m82342a(String str) {
        return new FirebaseABTesting(this.f88805b, this.f88806c, str);
    }

    /* JADX INFO: renamed from: b */
    public synchronized FirebaseABTesting m82343b(String str) {
        try {
            if (!this.f88804a.containsKey(str)) {
                this.f88804a.put(str, m82342a(str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (FirebaseABTesting) this.f88804a.get(str);
    }
}
