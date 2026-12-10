package com.json;

import com.json.sdk.utils.SDKUtils;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ironsource.sf */
/* JADX INFO: loaded from: classes7.dex */
public class C14066sf {

    /* JADX INFO: renamed from: a */
    private HashMap<String, Object> f103570a = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public C14066sf m98233a(String str, Object obj) {
        if (obj != null) {
            this.f103570a.put(str, SDKUtils.encodeString(obj.toString()));
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public HashMap<String, Object> m98234a() {
        return this.f103570a;
    }
}
