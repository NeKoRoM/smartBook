package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ne */
/* JADX INFO: loaded from: classes6.dex */
public class C20861ne implements InterfaceC20699he {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f148271a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final String f148272b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20416Wn f148273c;

    public C20861ne(@NonNull Context context, @NonNull String str, @NonNull C20416Wn c20416Wn) {
        this.f148271a = context;
        this.f148272b = str;
        this.f148273c = c20416Wn;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20699he
    @NonNull
    /* JADX INFO: renamed from: a */
    public List<C20726ie> mo132228a() {
        ArrayList arrayList = new ArrayList();
        PackageInfo packageInfoM131579b = this.f148273c.m131579b(this.f148271a, this.f148272b, 4096);
        if (packageInfoM131579b != null) {
            for (String str : packageInfoM131579b.requestedPermissions) {
                arrayList.add(new C20726ie(str, true));
            }
        }
        return arrayList;
    }
}
