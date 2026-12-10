package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes7.dex */
public class RenderOptions {

    /* JADX INFO: renamed from: a */
    CSSParser.Ruleset f67736a;

    /* JADX INFO: renamed from: b */
    PreserveAspectRatio f67737b;

    /* JADX INFO: renamed from: c */
    String f67738c;

    /* JADX INFO: renamed from: d */
    SVG.Box f67739d;

    /* JADX INFO: renamed from: e */
    String f67740e;

    /* JADX INFO: renamed from: f */
    SVG.Box f67741f;

    public RenderOptions() {
        this.f67736a = null;
        this.f67737b = null;
        this.f67738c = null;
        this.f67739d = null;
        this.f67740e = null;
        this.f67741f = null;
    }

    public RenderOptions(RenderOptions renderOptions) {
        this.f67736a = null;
        this.f67737b = null;
        this.f67738c = null;
        this.f67739d = null;
        this.f67740e = null;
        this.f67741f = null;
        if (renderOptions == null) {
            return;
        }
        this.f67736a = renderOptions.f67736a;
        this.f67737b = renderOptions.f67737b;
        this.f67739d = renderOptions.f67739d;
        this.f67740e = renderOptions.f67740e;
        this.f67741f = renderOptions.f67741f;
    }

    /* JADX INFO: renamed from: a */
    public RenderOptions m60289a(String str) {
        this.f67736a = new CSSParser(CSSParser.Source.RenderOptions).m60245d(str);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public boolean m60290b() {
        CSSParser.Ruleset ruleset = this.f67736a;
        return ruleset != null && ruleset.m60269f() > 0;
    }

    /* JADX INFO: renamed from: c */
    public boolean m60291c() {
        return this.f67737b != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m60292d() {
        return this.f67738c != null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m60293e() {
        return this.f67740e != null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m60294f() {
        return this.f67739d != null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m60295g() {
        return this.f67741f != null;
    }

    /* JADX INFO: renamed from: h */
    public RenderOptions m60296h(float f3, float f4, float f5, float f6) {
        this.f67741f = new SVG.Box(f3, f4, f5, f6);
        return this;
    }
}
