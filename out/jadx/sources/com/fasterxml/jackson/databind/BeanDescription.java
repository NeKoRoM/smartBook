package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.ObjectIdInfo;
import com.fasterxml.jackson.databind.util.Annotations;
import com.fasterxml.jackson.databind.util.Converter;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BeanDescription {

    /* JADX INFO: renamed from: a */
    protected final JavaType f69982a;

    protected BeanDescription(JavaType javaType) {
        this.f69982a = javaType;
    }

    /* JADX INFO: renamed from: A */
    public abstract boolean mo62938A();

    /* JADX INFO: renamed from: B */
    public abstract Object mo62939B(boolean z2);

    /* JADX INFO: renamed from: C */
    public boolean m62940C() {
        return mo62959s().m64431u();
    }

    /* JADX INFO: renamed from: a */
    public abstract AnnotatedMember mo62941a();

    /* JADX INFO: renamed from: b */
    public abstract AnnotatedMember mo62942b();

    /* JADX INFO: renamed from: c */
    public abstract List mo62943c();

    /* JADX INFO: renamed from: d */
    public abstract AnnotatedConstructor mo62944d();

    /* JADX INFO: renamed from: e */
    public abstract Class[] mo62945e();

    /* JADX INFO: renamed from: f */
    public abstract Converter mo62946f();

    /* JADX INFO: renamed from: g */
    public abstract JsonFormat.Value mo62947g(JsonFormat.Value value);

    /* JADX INFO: renamed from: h */
    public abstract Map mo62948h();

    /* JADX INFO: renamed from: i */
    public AnnotatedMember mo62949i() {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public abstract AnnotatedMember mo62950j();

    /* JADX INFO: renamed from: k */
    public abstract AnnotatedMethod mo62951k(String str, Class[] clsArr);

    /* JADX INFO: renamed from: l */
    public abstract Class mo62952l();

    /* JADX INFO: renamed from: m */
    public abstract JsonPOJOBuilder.Value mo62953m();

    /* JADX INFO: renamed from: n */
    public abstract List mo62954n();

    /* JADX INFO: renamed from: o */
    public abstract JsonInclude.Value mo62955o(JsonInclude.Value value);

    /* JADX INFO: renamed from: p */
    public abstract Converter mo62956p();

    /* JADX INFO: renamed from: q */
    public Class m62957q() {
        return this.f69982a.m63133s();
    }

    /* JADX INFO: renamed from: r */
    public abstract Annotations mo62958r();

    /* JADX INFO: renamed from: s */
    public abstract AnnotatedClass mo62959s();

    /* JADX INFO: renamed from: t */
    public abstract List mo62960t();

    /* JADX INFO: renamed from: u */
    public abstract List mo62961u();

    /* JADX INFO: renamed from: v */
    public abstract List mo62962v();

    /* JADX INFO: renamed from: w */
    public abstract List mo62963w();

    /* JADX INFO: renamed from: x */
    public abstract Set mo62964x();

    /* JADX INFO: renamed from: y */
    public abstract ObjectIdInfo mo62965y();

    /* JADX INFO: renamed from: z */
    public JavaType m62966z() {
        return this.f69982a;
    }
}
