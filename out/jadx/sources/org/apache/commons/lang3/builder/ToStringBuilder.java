package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes4.dex */
public class ToStringBuilder implements Builder<String> {

    /* JADX INFO: renamed from: f */
    private static volatile ToStringStyle f185578f = ToStringStyle.f185586w;

    /* JADX INFO: renamed from: b */
    private final StringBuffer f185579b;

    /* JADX INFO: renamed from: c */
    private final Object f185580c;

    /* JADX INFO: renamed from: d */
    private final ToStringStyle f185581d;

    public ToStringBuilder(Object obj, ToStringStyle toStringStyle) {
        this(obj, toStringStyle, null);
    }

    public ToStringBuilder(Object obj, ToStringStyle toStringStyle, StringBuffer stringBuffer) {
        toStringStyle = toStringStyle == null ? m163218d() : toStringStyle;
        stringBuffer = stringBuffer == null ? new StringBuffer(512) : stringBuffer;
        this.f185579b = stringBuffer;
        this.f185581d = toStringStyle;
        this.f185580c = obj;
        toStringStyle.m163238J(stringBuffer, obj);
    }

    /* JADX INFO: renamed from: d */
    public static ToStringStyle m163218d() {
        return f185578f;
    }

    /* JADX INFO: renamed from: a */
    public ToStringBuilder m163219a(String str, Object obj) {
        this.f185581d.mo163254a(this.f185579b, str, obj, null);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public ToStringBuilder m163220b(String str, Object obj, boolean z2) {
        this.f185581d.mo163254a(this.f185579b, str, obj, Boolean.valueOf(z2));
        return this;
    }

    /* JADX INFO: renamed from: c */
    public String m163221c() {
        return toString();
    }

    /* JADX INFO: renamed from: e */
    public Object m163222e() {
        return this.f185580c;
    }

    /* JADX INFO: renamed from: f */
    public StringBuffer m163223f() {
        return this.f185579b;
    }

    /* JADX INFO: renamed from: g */
    public ToStringStyle m163224g() {
        return this.f185581d;
    }

    public String toString() {
        if (m163222e() == null) {
            m163223f().append(m163224g().mo163216Z());
        } else {
            this.f185581d.m163231C(m163223f(), m163222e());
        }
        return m163223f().toString();
    }
}
