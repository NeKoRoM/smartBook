package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import org.json.JSONException;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Gm */
/* JADX INFO: loaded from: classes11.dex */
public class C20016Gm extends HashMap<String, String> {

    /* JADX INFO: renamed from: a */
    private int f145282a;

    public C20016Gm() {
        this.f145282a = 0;
    }

    public C20016Gm(@NonNull String str) throws JSONException {
        super(C21166ym.m133500e(str));
        this.f145282a = 0;
        for (String str2 : keySet()) {
            String str3 = (String) get(str2);
            this.f145282a += str2.length() + (str3 == null ? 0 : str3.length());
        }
    }

    /* JADX INFO: renamed from: a */
    public int m130385a() {
        return this.f145282a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String remove(@NonNull Object obj) {
        if (containsKey(obj)) {
            String str = get(obj);
            this.f145282a -= ((String) obj).length() + (str == null ? 0 : str.length());
        }
        return (String) super.remove(obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    @Nullable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String put(@NonNull String str, @Nullable String str2) {
        if (!containsKey(str)) {
            if (str2 == null) {
                return null;
            }
            this.f145282a += str.length() + str2.length();
            return (String) super.put(str, str2);
        }
        if (str2 == null) {
            return remove(str);
        }
        String str3 = get(str);
        this.f145282a += str2.length() - (str3 == null ? 0 : str3.length());
        return (String) super.put(str, str2);
    }
}
