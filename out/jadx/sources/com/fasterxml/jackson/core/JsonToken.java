package com.fasterxml.jackson.core;

import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;

/* JADX INFO: loaded from: classes12.dex */
public enum JsonToken {
    NOT_AVAILABLE(null, -1),
    START_OBJECT("{", 1),
    END_OBJECT("}", 2),
    START_ARRAY(C14170v8.i.f104246d, 3),
    END_ARRAY(C14170v8.i.f104248e, 4),
    FIELD_NAME(null, 5),
    VALUE_EMBEDDED_OBJECT(null, 12),
    VALUE_STRING(null, 6),
    VALUE_NUMBER_INT(null, 7),
    VALUE_NUMBER_FLOAT(null, 8),
    VALUE_TRUE(C13781a.f101796g, 9),
    VALUE_FALSE("false", 10),
    VALUE_NULL("null", 11);


    /* JADX INFO: renamed from: b */
    final String f69478b;

    /* JADX INFO: renamed from: c */
    final char[] f69479c;

    /* JADX INFO: renamed from: d */
    final byte[] f69480d;

    /* JADX INFO: renamed from: f */
    final int f69481f;

    /* JADX INFO: renamed from: g */
    final boolean f69482g;

    /* JADX INFO: renamed from: h */
    final boolean f69483h;

    /* JADX INFO: renamed from: i */
    final boolean f69484i;

    /* JADX INFO: renamed from: j */
    final boolean f69485j;

    /* JADX INFO: renamed from: k */
    final boolean f69486k;

    JsonToken(String str, int i3) {
        boolean z2 = false;
        if (str == null) {
            this.f69478b = null;
            this.f69479c = null;
            this.f69480d = null;
        } else {
            this.f69478b = str;
            char[] charArray = str.toCharArray();
            this.f69479c = charArray;
            int length = charArray.length;
            this.f69480d = new byte[length];
            for (int i4 = 0; i4 < length; i4++) {
                this.f69480d[i4] = (byte) this.f69479c[i4];
            }
        }
        this.f69481f = i3;
        this.f69485j = i3 == 10 || i3 == 9;
        this.f69484i = i3 == 7 || i3 == 8;
        boolean z3 = i3 == 1 || i3 == 3;
        this.f69482g = z3;
        boolean z4 = i3 == 2 || i3 == 4;
        this.f69483h = z4;
        if (!z3 && !z4 && i3 != 5 && i3 != -1) {
            z2 = true;
        }
        this.f69486k = z2;
    }

    /* JADX INFO: renamed from: a */
    public final char[] m62066a() {
        return this.f69479c;
    }

    /* JADX INFO: renamed from: b */
    public final String m62067b() {
        return this.f69478b;
    }

    /* JADX INFO: renamed from: c */
    public final int m62068c() {
        return this.f69481f;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m62069d() {
        return this.f69484i;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m62070e() {
        return this.f69486k;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m62071g() {
        return this.f69483h;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m62072i() {
        return this.f69482g;
    }
}
