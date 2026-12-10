package com.apm.insight;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.apm.insight.a */
/* JADX INFO: loaded from: classes6.dex */
public class C3898a {

    /* JADX INFO: renamed from: a */
    private Map<CrashType, List<AttachUserData>> f51868a = new HashMap();

    /* JADX INFO: renamed from: b */
    private Map<CrashType, List<AttachUserData>> f51869b = new HashMap();

    /* JADX INFO: renamed from: c */
    private Map<String, String> f51870c = new HashMap();

    /* JADX INFO: renamed from: d */
    private ICrashFilter f51871d = null;

    /* JADX INFO: renamed from: c */
    private void m44407c(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> arrayList;
        if (this.f51868a.get(crashType) == null) {
            arrayList = new ArrayList<>();
            this.f51868a.put(crashType, arrayList);
        } else {
            arrayList = this.f51868a.get(crashType);
        }
        arrayList.add(attachUserData);
    }

    /* JADX INFO: renamed from: d */
    private void m44408d(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> arrayList;
        if (this.f51869b.get(crashType) == null) {
            arrayList = new ArrayList<>();
            this.f51869b.put(crashType, arrayList);
        } else {
            arrayList = this.f51869b.get(crashType);
        }
        arrayList.add(attachUserData);
    }

    /* JADX INFO: renamed from: e */
    private void m44409e(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list = this.f51868a.get(crashType);
        if (list != null) {
            list.remove(attachUserData);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m44410f(CrashType crashType, AttachUserData attachUserData) {
        List<AttachUserData> list = this.f51869b.get(crashType);
        if (list != null) {
            list.remove(attachUserData);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public List<AttachUserData> m44411a(CrashType crashType) {
        return this.f51868a.get(crashType);
    }

    /* JADX INFO: renamed from: a */
    public Map<String, String> m44412a() {
        return this.f51870c;
    }

    /* JADX INFO: renamed from: a */
    void m44413a(AttachUserData attachUserData, CrashType crashType) {
        if (crashType == CrashType.ALL) {
            m44407c(CrashType.LAUNCH, attachUserData);
            m44407c(CrashType.JAVA, attachUserData);
            m44407c(CrashType.CUSTOM_JAVA, attachUserData);
            m44407c(CrashType.NATIVE, attachUserData);
            m44407c(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        m44407c(crashType, attachUserData);
    }

    /* JADX INFO: renamed from: a */
    void m44414a(CrashType crashType, AttachUserData attachUserData) {
        if (crashType == CrashType.ALL) {
            m44409e(CrashType.LAUNCH, attachUserData);
            m44409e(CrashType.JAVA, attachUserData);
            m44409e(CrashType.CUSTOM_JAVA, attachUserData);
            m44409e(CrashType.NATIVE, attachUserData);
            m44409e(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        m44409e(crashType, attachUserData);
    }

    /* JADX INFO: renamed from: a */
    void m44415a(ICrashFilter iCrashFilter) {
        this.f51871d = iCrashFilter;
    }

    /* JADX INFO: renamed from: a */
    void m44416a(Map<? extends String, ? extends String> map) {
        this.f51870c.putAll(map);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public ICrashFilter m44417b() {
        return this.f51871d;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public List<AttachUserData> m44418b(CrashType crashType) {
        return this.f51869b.get(crashType);
    }

    /* JADX INFO: renamed from: b */
    void m44419b(AttachUserData attachUserData, CrashType crashType) {
        if (crashType == CrashType.ALL) {
            m44408d(CrashType.LAUNCH, attachUserData);
            m44408d(CrashType.JAVA, attachUserData);
            m44408d(CrashType.CUSTOM_JAVA, attachUserData);
            m44408d(CrashType.NATIVE, attachUserData);
            m44408d(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        m44408d(crashType, attachUserData);
    }

    /* JADX INFO: renamed from: b */
    void m44420b(CrashType crashType, AttachUserData attachUserData) {
        if (crashType == CrashType.ALL) {
            m44410f(CrashType.LAUNCH, attachUserData);
            m44410f(CrashType.JAVA, attachUserData);
            m44410f(CrashType.CUSTOM_JAVA, attachUserData);
            m44410f(CrashType.NATIVE, attachUserData);
            m44410f(CrashType.ANR, attachUserData);
            crashType = CrashType.DART;
        }
        m44410f(crashType, attachUserData);
    }
}
