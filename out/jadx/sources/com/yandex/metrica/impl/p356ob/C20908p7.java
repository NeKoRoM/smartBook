package com.yandex.metrica.impl.p356ob;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p7 */
/* JADX INFO: loaded from: classes8.dex */
public class C20908p7 {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final C20854n7 f148385a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final C20611e7 f148386b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final List<C20800l7> f148387c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final String f148388d;

    /* JADX INFO: renamed from: e */
    @Nullable
    public final String f148389e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final Map<String, String> f148390f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public final String f148391g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public final Boolean f148392h;

    @VisibleForTesting
    public C20908p7(@Nullable C20854n7 c20854n7, @Nullable C20611e7 c20611e7, @Nullable List<C20800l7> list, @Nullable String str, @Nullable String str2, @Nullable Map<String, String> map, @Nullable String str3, @Nullable Boolean bool) {
        this.f148385a = c20854n7;
        this.f148386b = c20611e7;
        this.f148387c = list;
        this.f148388d = str;
        this.f148389e = str2;
        this.f148390f = map;
        this.f148391g = str3;
        this.f148392h = bool;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        C20854n7 c20854n7 = this.f148385a;
        if (c20854n7 != null) {
            for (C20800l7 c20800l7 : c20854n7.m132670d()) {
                sb.append("at " + c20800l7.m132568a() + "." + c20800l7.m132572e() + "(" + c20800l7.m132570c() + StringUtils.PROCESS_POSTFIX_DELIMITER + c20800l7.m132571d() + StringUtils.PROCESS_POSTFIX_DELIMITER + c20800l7.m132569b() + ")\n");
            }
        }
        return "UnhandledException{exception=" + this.f148385a + "\n" + sb.toString() + '}';
    }
}
