package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.YandexMetrica;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.T3 */
/* JADX INFO: loaded from: classes14.dex */
public class C20321T3 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C20346U3 f146323a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final CounterConfiguration f146324b;

    public C20321T3(@NonNull Bundle bundle) {
        this.f146323a = C20346U3.m131426a(bundle);
        this.f146324b = CounterConfiguration.m129831a(bundle);
    }

    public C20321T3(@NonNull C20346U3 c20346u3, @NonNull CounterConfiguration counterConfiguration) {
        this.f146323a = c20346u3;
        this.f146324b = counterConfiguration;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m131340a(@Nullable C20321T3 c20321t3, @NonNull Context context) {
        return (c20321t3.f146323a != null && context.getPackageName().equals(c20321t3.f146323a.m131438f()) && c20321t3.f146323a.m131441i() == YandexMetrica.getLibraryApiLevel()) ? false : true;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20346U3 m131341a() {
        return this.f146323a;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public CounterConfiguration m131342b() {
        return this.f146324b;
    }

    public String toString() {
        return "ClientConfiguration{mProcessConfiguration=" + this.f146323a + ", mCounterConfiguration=" + this.f146324b + '}';
    }
}
