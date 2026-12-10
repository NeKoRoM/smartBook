package com.json;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.ia */
/* JADX INFO: loaded from: classes4.dex */
public class C13583ia {

    /* JADX INFO: renamed from: a */
    private final Map<String, C13546ha> f100672a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    private final Map<String, C13546ha> f100673b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    private final Map<String, C13546ha> f100674c = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    private void m95349a(C13947qf.e eVar, String str, C13546ha c13546ha) {
        Map<String, C13546ha> mapM95350b;
        if (TextUtils.isEmpty(str) || c13546ha == null || (mapM95350b = m95350b(eVar)) == null) {
            return;
        }
        mapM95350b.put(str, c13546ha);
    }

    /* JADX INFO: renamed from: b */
    private Map<String, C13546ha> m95350b(C13947qf.e eVar) {
        if (eVar.name().equalsIgnoreCase(C13947qf.e.RewardedVideo.name())) {
            return this.f100672a;
        }
        if (eVar.name().equalsIgnoreCase(C13947qf.e.Interstitial.name())) {
            return this.f100673b;
        }
        if (eVar.name().equalsIgnoreCase(C13947qf.e.Banner.name())) {
            return this.f100674c;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C13546ha m95351a(C13947qf.e eVar, C13802mi c13802mi) {
        C13546ha c13546ha = new C13546ha(c13802mi);
        m95349a(eVar, c13802mi.m96966e(), c13546ha);
        return c13546ha;
    }

    /* JADX INFO: renamed from: a */
    public C13546ha m95352a(C13947qf.e eVar, String str) {
        Map<String, C13546ha> mapM95350b;
        if (TextUtils.isEmpty(str) || (mapM95350b = m95350b(eVar)) == null) {
            return null;
        }
        return mapM95350b.get(str);
    }

    /* JADX INFO: renamed from: a */
    public C13546ha m95353a(C13947qf.e eVar, String str, Map<String, String> map, InterfaceC13294an interfaceC13294an) {
        C13546ha c13546ha = new C13546ha(str, str, map, interfaceC13294an);
        m95349a(eVar, str, c13546ha);
        return c13546ha;
    }

    /* JADX INFO: renamed from: a */
    public Collection<C13546ha> m95354a(C13947qf.e eVar) {
        Map<String, C13546ha> mapM95350b = m95350b(eVar);
        return mapM95350b != null ? mapM95350b.values() : new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    public void m95355b(C13947qf.e eVar, String str) {
        Map<String, C13546ha> mapM95350b;
        C13546ha c13546haRemove;
        if (TextUtils.isEmpty(str) || (mapM95350b = m95350b(eVar)) == null || (c13546haRemove = mapM95350b.remove(str)) == null) {
            return;
        }
        c13546haRemove.m95096a();
    }
}
