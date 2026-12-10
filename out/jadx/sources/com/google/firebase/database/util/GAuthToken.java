package com.google.firebase.database.util;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class GAuthToken {

    /* JADX INFO: renamed from: a */
    private final String f90914a;

    /* JADX INFO: renamed from: b */
    private final Map f90915b;

    public GAuthToken(String str, Map map) {
        this.f90914a = str;
        this.f90915b = map;
    }

    /* JADX INFO: renamed from: c */
    public static GAuthToken m84936c(String str) {
        if (!str.startsWith("gauth|")) {
            return null;
        }
        try {
            Map mapM84939a = JsonMapper.m84939a(str.substring(6));
            return new GAuthToken((String) mapM84939a.get("token"), (Map) mapM84939a.get("auth"));
        } catch (IOException e3) {
            throw new RuntimeException("Failed to parse gauth token", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public Map m84937a() {
        return this.f90915b;
    }

    /* JADX INFO: renamed from: b */
    public String m84938b() {
        return this.f90914a;
    }
}
