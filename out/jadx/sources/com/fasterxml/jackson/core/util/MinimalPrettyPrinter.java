package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.PrettyPrinter;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class MinimalPrettyPrinter implements PrettyPrinter, Serializable {

    /* JADX INFO: renamed from: b */
    protected String f69952b;

    /* JADX INFO: renamed from: c */
    protected Separators f69953c;

    public MinimalPrettyPrinter() {
        this(PrettyPrinter.f69492n8.toString());
    }

    public MinimalPrettyPrinter(String str) {
        this.f69952b = str;
        this.f69953c = PrettyPrinter.f69491m8;
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: a */
    public void mo62079a(JsonGenerator jsonGenerator) {
        String str = this.f69952b;
        if (str != null) {
            jsonGenerator.mo61949k1(str);
        }
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: b */
    public void mo62080b(JsonGenerator jsonGenerator) {
        jsonGenerator.mo61943i1(this.f69953c.m62814b());
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: c */
    public void mo62081c(JsonGenerator jsonGenerator) {
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: d */
    public void mo62082d(JsonGenerator jsonGenerator, int i3) {
        jsonGenerator.mo61943i1(']');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: e */
    public void mo62083e(JsonGenerator jsonGenerator) {
        jsonGenerator.mo61943i1(this.f69953c.m62816d());
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: f */
    public void mo62084f(JsonGenerator jsonGenerator) {
        jsonGenerator.mo61943i1('[');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: g */
    public void mo62085g(JsonGenerator jsonGenerator) {
        jsonGenerator.mo61943i1('{');
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: i */
    public void mo62086i(JsonGenerator jsonGenerator) {
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: j */
    public void mo62087j(JsonGenerator jsonGenerator) {
        jsonGenerator.mo61943i1(this.f69953c.m62815c());
    }

    @Override // com.fasterxml.jackson.core.PrettyPrinter
    /* JADX INFO: renamed from: m */
    public void mo62088m(JsonGenerator jsonGenerator, int i3) {
        jsonGenerator.mo61943i1('}');
    }
}
