package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.CounterConfiguration;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.C2 */
/* JADX INFO: loaded from: classes6.dex */
public class C19896C2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f144917a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Context f144918b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final CounterConfiguration.EnumC19767b f144919c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C19946E2 f144920d;

    public C19896C2(@NonNull String str, @NonNull Context context, @NonNull CounterConfiguration.EnumC19767b enumC19767b, @NonNull C19946E2 c19946e2) {
        this.f144917a = str;
        this.f144918b = context;
        int iOrdinal = enumC19767b.ordinal();
        if (iOrdinal == 0) {
            this.f144919c = CounterConfiguration.EnumC19767b.SELF_DIAGNOSTIC_MAIN;
        } else if (iOrdinal != 1) {
            this.f144919c = null;
        } else {
            this.f144919c = CounterConfiguration.EnumC19767b.SELF_DIAGNOSTIC_MANUAL;
        }
        this.f144920d = c19946e2;
    }

    /* JADX INFO: renamed from: a */
    public void m130122a(@NonNull C20766k0 c20766k0) {
        if (this.f144919c != null) {
            try {
                String str = this.f144917a;
                CounterConfiguration counterConfiguration = new CounterConfiguration();
                synchronized (counterConfiguration) {
                    counterConfiguration.m129862r(str);
                }
                counterConfiguration.m129859e(this.f144919c);
                this.f144920d.m130202a(c20766k0.m132415b(new C20768k2(new C20346U3(this.f144918b, (ResultReceiver) null), counterConfiguration, null).m132441c()));
            } catch (Throwable unused) {
            }
        }
    }
}
