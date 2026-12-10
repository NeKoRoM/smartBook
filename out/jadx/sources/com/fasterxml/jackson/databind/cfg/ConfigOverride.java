package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ConfigOverride {

    /* JADX INFO: renamed from: b */
    protected JsonFormat.Value f70297b;

    /* JADX INFO: renamed from: c */
    protected JsonInclude.Value f70298c;

    /* JADX INFO: renamed from: d */
    protected JsonInclude.Value f70299d;

    /* JADX INFO: renamed from: f */
    protected JsonIgnoreProperties.Value f70300f;

    /* JADX INFO: renamed from: g */
    protected JsonSetter.Value f70301g;

    /* JADX INFO: renamed from: h */
    protected JsonAutoDetect.Value f70302h;

    /* JADX INFO: renamed from: i */
    protected Boolean f70303i;

    /* JADX INFO: renamed from: j */
    protected Boolean f70304j;

    /* JADX INFO: loaded from: classes8.dex */
    static final class Empty extends ConfigOverride {

        /* JADX INFO: renamed from: k */
        static final Empty f70305k = new Empty();

        private Empty() {
        }
    }

    protected ConfigOverride() {
    }

    /* JADX INFO: renamed from: a */
    public static ConfigOverride m63438a() {
        return Empty.f70305k;
    }

    /* JADX INFO: renamed from: b */
    public JsonFormat.Value m63439b() {
        return this.f70297b;
    }

    /* JADX INFO: renamed from: c */
    public JsonIgnoreProperties.Value m63440c() {
        return this.f70300f;
    }

    /* JADX INFO: renamed from: d */
    public JsonInclude.Value m63441d() {
        return this.f70298c;
    }

    /* JADX INFO: renamed from: e */
    public JsonInclude.Value m63442e() {
        return this.f70299d;
    }

    /* JADX INFO: renamed from: f */
    public Boolean m63443f() {
        return this.f70303i;
    }

    /* JADX INFO: renamed from: g */
    public Boolean m63444g() {
        return this.f70304j;
    }

    /* JADX INFO: renamed from: i */
    public JsonSetter.Value m63445i() {
        return this.f70301g;
    }

    /* JADX INFO: renamed from: j */
    public JsonAutoDetect.Value m63446j() {
        return this.f70302h;
    }
}
