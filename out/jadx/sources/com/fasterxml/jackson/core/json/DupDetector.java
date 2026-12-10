package com.fasterxml.jackson.core.json;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import java.util.HashSet;

/* JADX INFO: loaded from: classes12.dex */
public class DupDetector {

    /* JADX INFO: renamed from: a */
    protected final Object f69698a;

    /* JADX INFO: renamed from: b */
    protected String f69699b;

    /* JADX INFO: renamed from: c */
    protected String f69700c;

    /* JADX INFO: renamed from: d */
    protected HashSet f69701d;

    private DupDetector(Object obj) {
        this.f69698a = obj;
    }

    /* JADX INFO: renamed from: e */
    public static DupDetector m62346e(JsonGenerator jsonGenerator) {
        return new DupDetector(jsonGenerator);
    }

    /* JADX INFO: renamed from: f */
    public static DupDetector m62347f(JsonParser jsonParser) {
        return new DupDetector(jsonParser);
    }

    /* JADX INFO: renamed from: a */
    public DupDetector m62348a() {
        return new DupDetector(this.f69698a);
    }

    /* JADX INFO: renamed from: b */
    public Object m62349b() {
        return this.f69698a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m62350c(String str) {
        String str2 = this.f69699b;
        if (str2 == null) {
            this.f69699b = str;
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        String str3 = this.f69700c;
        if (str3 == null) {
            this.f69700c = str;
            return false;
        }
        if (str.equals(str3)) {
            return true;
        }
        if (this.f69701d == null) {
            HashSet hashSet = new HashSet(16);
            this.f69701d = hashSet;
            hashSet.add(this.f69699b);
            this.f69701d.add(this.f69700c);
        }
        return !this.f69701d.add(str);
    }

    /* JADX INFO: renamed from: d */
    public void m62351d() {
        this.f69699b = null;
        this.f69700c = null;
        this.f69701d = null;
    }
}
