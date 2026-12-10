package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Nn */
/* JADX INFO: loaded from: classes13.dex */
public class C20192Nn extends AbstractC19917Cn<String> {
    public C20192Nn(int i3, @NonNull String str) {
        this(i3, str, C20066Im.m130544g());
    }

    public C20192Nn(int i3, @NonNull String str, @NonNull C20066Im c20066Im) {
        super(i3, str, c20066Im);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20242Pn
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String mo130191a(@Nullable String str) {
        if (str == null || str.length() <= super.m130149b()) {
            return str;
        }
        String strSubstring = str.substring(0, super.m130149b());
        if (this.f144948c.m133570c()) {
            this.f144948c.m133569c("\"%s\" %s size exceeded limit of %d characters", super.m130148a(), str, Integer.valueOf(super.m130149b()));
        }
        return strSubstring;
    }
}
