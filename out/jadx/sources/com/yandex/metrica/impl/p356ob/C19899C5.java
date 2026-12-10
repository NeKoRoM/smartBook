package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.C5 */
/* JADX INFO: loaded from: classes2.dex */
public class C19899C5 extends AbstractC20987s5 {

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20551c2 f144926b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20052I8 f144927c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20416Wn f144928d;

    public C19899C5(@NonNull C20635f4 c20635f4) {
        this(c20635f4, c20635f4.m132105w(), C20219P0.m130902i().m130916m(), new C20416Wn());
    }

    @VisibleForTesting
    C19899C5(@NonNull C20635f4 c20635f4, @NonNull C20052I8 c20052i8, @NonNull C20551c2 c20551c2, @NonNull C20416Wn c20416Wn) {
        super(c20635f4);
        this.f144927c = c20052i8;
        this.f144926b = c20551c2;
        this.f144928d = c20416Wn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20852n5
    /* JADX INFO: renamed from: a */
    public boolean mo130021a(@NonNull C20766k0 c20766k0) {
        String strM131615a;
        C20635f4 c20635f4M132911a = m132911a();
        if (this.f144927c.m130477n()) {
            return false;
        }
        C20766k0 c20766k0M132407e = c20635f4M132911a.m132096m().m132329Q() ? C20766k0.m132407e(c20766k0) : C20766k0.m132405c(c20766k0);
        JSONObject jSONObject = new JSONObject();
        C20416Wn c20416Wn = this.f144928d;
        Context contextM132090g = c20635f4M132911a.m132090g();
        String strM131879b = c20635f4M132911a.m132088e().m131879b();
        c20416Wn.getClass();
        JSONObject jSONObject2 = null;
        try {
            PackageManager packageManager = contextM132090g.getPackageManager();
            strM131615a = C20345U2.m131417a(30) ? C20441Xn.m131615a(packageManager, strM131879b) : packageManager.getInstallerPackageName(strM131879b);
        } catch (Throwable unused) {
            strM131615a = null;
        }
        if (strM131615a == null) {
            strM131615a = "";
        }
        try {
            jSONObject.put("appInstaller", strM131615a);
            C20133Le c20133LeM130051a = this.f144926b.m130051a();
            if (c20133LeM130051a.f145598c) {
                jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("trackingId", c20133LeM130051a.f145596a);
                    if (c20133LeM130051a.f145597b.length() > 0) {
                        jSONObject2.put("additionalParams", c20133LeM130051a.f145597b);
                    }
                } catch (Throwable unused2) {
                }
            }
            jSONObject.put("preloadInfo", jSONObject2);
        } catch (Throwable unused3) {
        }
        c20635f4M132911a.m132101r().m133088b(c20766k0M132407e.mo131277f(jSONObject.toString()));
        this.f144927c.m130463b(true);
        return false;
    }
}
