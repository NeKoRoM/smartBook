package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p195io.CharTypes;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes9.dex */
public abstract class JsonStreamContext {

    /* JADX INFO: renamed from: a */
    protected int f69462a;

    /* JADX INFO: renamed from: b */
    protected int f69463b;

    protected JsonStreamContext() {
    }

    protected JsonStreamContext(int i3, int i4) {
        this.f69462a = i3;
        this.f69463b = i4;
    }

    protected JsonStreamContext(JsonStreamContext jsonStreamContext) {
        this.f69462a = jsonStreamContext.f69462a;
        this.f69463b = jsonStreamContext.f69463b;
    }

    /* JADX INFO: renamed from: a */
    public final int m62056a() {
        int i3 = this.f69463b;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo62057b();

    /* JADX INFO: renamed from: c */
    public Object mo62058c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final int m62059d() {
        return this.f69463b + 1;
    }

    /* JADX INFO: renamed from: e */
    public abstract JsonStreamContext mo62060e();

    /* JADX INFO: renamed from: f */
    public final boolean m62061f() {
        return this.f69462a == 1;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m62062g() {
        return this.f69462a == 2;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m62063h() {
        return this.f69462a == 0;
    }

    /* JADX INFO: renamed from: i */
    public void mo62064i(Object obj) {
    }

    /* JADX INFO: renamed from: j */
    public String m62065j() {
        int i3 = this.f69462a;
        if (i3 == 0) {
            return "root";
        }
        if (i3 != 1) {
            return i3 != 2 ? "?" : "Object";
        }
        return "Array";
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        int i3 = this.f69462a;
        if (i3 == 0) {
            sb.append(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);
        } else if (i3 != 1) {
            sb.append('{');
            String strMo62057b = mo62057b();
            if (strMo62057b != null) {
                sb.append('\"');
                CharTypes.m62222a(sb, strMo62057b);
                sb.append('\"');
            } else {
                sb.append('?');
            }
            sb.append('}');
        } else {
            sb.append('[');
            sb.append(m62056a());
            sb.append(']');
        }
        return sb.toString();
    }
}
