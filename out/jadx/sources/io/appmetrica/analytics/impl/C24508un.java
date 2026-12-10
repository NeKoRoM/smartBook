package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.un */
/* JADX INFO: loaded from: classes6.dex */
public final class C24508un {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24586xn f165850a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24586xn f165851b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC24534vn f165852c;

    /* JADX INFO: renamed from: d */
    public JSONObject f165853d;

    public C24508un(InterfaceC24586xn interfaceC24586xn, InterfaceC24586xn interfaceC24586xn2, InterfaceC24534vn interfaceC24534vn) {
        this.f165850a = interfaceC24586xn;
        this.f165851b = interfaceC24586xn2;
        this.f165852c = interfaceC24534vn;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m145905a(InterfaceC24586xn interfaceC24586xn) {
        try {
            String strMo144782a = interfaceC24586xn.mo144782a();
            return strMo144782a != null ? new JSONObject(strMo144782a) : new JSONObject();
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized JSONObject m145906a() {
        JSONObject jSONObject;
        try {
            if (this.f165853d == null) {
                JSONObject jSONObjectMo145149a = this.f165852c.mo145149a(m145905a(this.f165850a), m145905a(this.f165851b));
                this.f165853d = jSONObjectMo145149a;
                m145907a(jSONObjectMo145149a);
            }
            jSONObject = this.f165853d;
            if (jSONObject == null) {
                Intrinsics.m151734B("fileContents");
                jSONObject = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145907a(JSONObject jSONObject) {
        String string = jSONObject.toString();
        try {
            this.f165850a.mo144783a(string);
        } catch (Throwable unused) {
        }
        try {
            this.f165851b.mo144783a(string);
        } catch (Throwable unused2) {
        }
    }
}
