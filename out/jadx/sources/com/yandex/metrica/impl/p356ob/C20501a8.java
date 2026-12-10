package com.yandex.metrica.impl.p356ob;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a8 */
/* JADX INFO: loaded from: classes7.dex */
class C20501a8 implements InterfaceC20340Tm<String, Bundle, C20475Z7> {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20828m8 f146996a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20909p8 f146997b;

    C20501a8() {
        this(new C20828m8(), new C20909p8());
    }

    @VisibleForTesting
    C20501a8(@NonNull C20828m8 c20828m8, @NonNull C20909p8 c20909p8) {
        this.f146996a = c20828m8;
        this.f146997b = c20909p8;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0025  */
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20340Tm
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C20475Z7 mo130154a(@NonNull String str, @NonNull Bundle bundle) {
        C20557c8 c20557c8;
        C19898C4 c19898c4M132614a;
        C20882o8 c20882o8;
        if (!TextUtils.isEmpty(str) && bundle.containsKey("arg_df") && bundle.containsKey("arg_ct")) {
            String string = bundle.getString("arg_df");
            if (TextUtils.isEmpty(string)) {
                c20557c8 = null;
            } else {
                c20557c8 = new C20557c8(str, string, bundle.getLong("arg_ct"));
            }
        } else {
            c20557c8 = null;
        }
        if (c20557c8 != null) {
            String string2 = bundle.getString("arg_cd");
            if (!TextUtils.isEmpty(string2) && (c19898c4M132614a = this.f146996a.m132614a(string2)) != null) {
                C20909p8 c20909p8 = this.f146997b;
                String string3 = bundle.getString("arg_rc");
                if (string3 == null) {
                    string3 = "";
                }
                c20909p8.getClass();
                try {
                    C21166ym.a aVar = new C21166ym.a(new String(Base64.decode(string3, 0)));
                    try {
                        String strOptString = aVar.optString("arg_ee", "");
                        String string4 = aVar.has("arg_hv") ? aVar.getString("arg_hv") : null;
                        if (TextUtils.isEmpty(strOptString)) {
                            strOptString = null;
                        }
                        if (TextUtils.isEmpty(string4)) {
                            string4 = null;
                        }
                        c20882o8 = new C20882o8(strOptString, string4);
                    } catch (Exception unused) {
                        c20882o8 = new C20882o8(null, null);
                    }
                } catch (Exception unused2) {
                    c20882o8 = new C20882o8(null, null);
                }
                return new C20475Z7(c20557c8, c19898c4M132614a, c20882o8);
            }
        }
        return null;
    }
}
