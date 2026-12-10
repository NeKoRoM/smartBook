package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C14170v8;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Am */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC19866Am extends AbstractC21195zo {

    /* JADX INFO: renamed from: c */
    private static String f144832c = "";

    /* JADX INFO: renamed from: b */
    @NonNull
    private final String f144833b;

    public AbstractC19866Am(@Nullable String str) {
        super(false);
        this.f144833b = C14170v8.i.f104246d + C20345U2.m131405a(str) + "] ";
    }

    /* JADX INFO: renamed from: a */
    public static void m130048a(Context context) {
        f144832c = C14170v8.i.f104246d + context.getPackageName() + "] : ";
    }

    @Override // com.yandex.metrica.impl.p356ob.AbstractC21195zo
    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo130049a() {
        String str = f144832c;
        int i3 = C20196O2.f145794a;
        if (str == null) {
            str = "";
        }
        String str2 = this.f144833b;
        return str + (str2 != null ? str2 : "");
    }
}
