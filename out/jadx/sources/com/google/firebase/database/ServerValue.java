package com.google.firebase.database;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class ServerValue {

    /* JADX INFO: renamed from: a */
    public static final Map f90025a = m83741a("timestamp");

    /* JADX INFO: renamed from: a */
    private static Map m83741a(String str) {
        HashMap map = new HashMap();
        map.put(".sv", str);
        return Collections.unmodifiableMap(map);
    }
}
