package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.identifiers.AdsIdentifiersProvider;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.rc */
/* JADX INFO: loaded from: classes4.dex */
public class C20967rc implements InterfaceC20561cc {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final String f148568a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20940qc f148569b;

    public C20967rc(@NonNull String str) {
        this(str, new C20940qc());
    }

    @VisibleForTesting
    C20967rc(@NonNull String str, @NonNull C20940qc c20940qc) {
        this.f148568a = str;
        this.f148569b = c20940qc;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private C20533bc m132879b(@NonNull Context context) throws Throwable {
        int i3 = AdsIdentifiersProvider.f144748a;
        Method method = AdsIdentifiersProvider.class.getMethod("requestIdentifiers", Context.class, Bundle.class);
        Bundle bundle = new Bundle();
        bundle.putString("com.yandex.metrica.identifiers.extra.PROVIDER", this.f148568a);
        C20940qc c20940qc = this.f148569b;
        Object[] objArr = {context, bundle};
        C20505ac c20505ac = null;
        Bundle bundle2 = (Bundle) method.invoke(null, objArr);
        c20940qc.getClass();
        if (bundle2 == null) {
            return null;
        }
        Bundle bundle3 = bundle2.getBundle("com.yandex.metrica.identifiers.extra.TRACKING_INFO");
        if (bundle3 != null) {
            C20505ac.a aVar = C20913pc.f148399a.get(bundle3.getString("com.yandex.metrica.identifiers.extra.PROVIDER"));
            if (aVar == null) {
                throw new IllegalArgumentException(("Provider " + bundle3.getString("com.yandex.metrica.identifiers.extra.PROVIDER") + " is invalid").toString());
            }
            c20505ac = new C20505ac(aVar, bundle3.getString("com.yandex.metrica.identifiers.extra.ID"), bundle3.containsKey("com.yandex.metrica.identifiers.extra.LIMITED") ? Boolean.valueOf(bundle3.getBoolean("com.yandex.metrica.identifiers.extra.LIMITED")) : null);
        }
        return new C20533bc(c20505ac, EnumC20605e1.m131991a(bundle2.getString("com.yandex.metrica.identifiers.extra.STATUS")), bundle2.getString("com.yandex.metrica.identifiers.extra.ERROR_MESSAGE"));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20561cc
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20533bc mo131884a(@NonNull Context context) {
        return mo131885a(context, new C20832mc());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20561cc
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20533bc mo131885a(@NonNull Context context, @NonNull InterfaceC20859nc interfaceC20859nc) {
        C20533bc c20533bc;
        interfaceC20859nc.mo132677c();
        C20533bc c20533bc2 = null;
        while (interfaceC20859nc.mo132676b()) {
            try {
                return m132879b(context);
            } catch (InvocationTargetException e3) {
                String message = e3.getTargetException() != null ? e3.getTargetException().getMessage() : null;
                c20533bc = new C20533bc(null, EnumC20605e1.UNKNOWN, "exception while fetching " + this.f148568a + " adv_id: " + message);
                c20533bc2 = c20533bc;
                try {
                    Thread.sleep(interfaceC20859nc.mo132675a());
                } catch (InterruptedException unused) {
                }
            } catch (Throwable th) {
                c20533bc = new C20533bc(null, EnumC20605e1.UNKNOWN, "exception while fetching " + this.f148568a + " adv_id: " + th.getMessage());
                c20533bc2 = c20533bc;
                Thread.sleep(interfaceC20859nc.mo132675a());
            }
        }
        return c20533bc2 == null ? new C20533bc() : c20533bc2;
    }
}
