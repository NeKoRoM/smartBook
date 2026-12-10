package org.jsoup.parser;

import java.io.StringReader;
import org.jsoup.nodes.Document;

/* JADX INFO: loaded from: classes2.dex */
public class Parser {

    /* JADX INFO: renamed from: a */
    private TreeBuilder f186750a;

    /* JADX INFO: renamed from: c */
    private ParseSettings f186752c;

    /* JADX INFO: renamed from: d */
    private boolean f186753d = false;

    /* JADX INFO: renamed from: b */
    private ParseErrorList f186751b = ParseErrorList.m164548e();

    public Parser(TreeBuilder treeBuilder) {
        this.f186750a = treeBuilder;
        this.f186752c = treeBuilder.mo164497e();
    }

    /* JADX INFO: renamed from: d */
    public static Parser m164557d() {
        return new Parser(new HtmlTreeBuilder());
    }

    /* JADX INFO: renamed from: g */
    public static Document m164558g(String str, String str2) {
        HtmlTreeBuilder htmlTreeBuilder = new HtmlTreeBuilder();
        return htmlTreeBuilder.m164719j(new StringReader(str), str2, new Parser(htmlTreeBuilder));
    }

    /* JADX INFO: renamed from: a */
    public String m164559a() {
        return m164561c().mo164715d();
    }

    /* JADX INFO: renamed from: b */
    public ParseErrorList m164560b() {
        return this.f186751b;
    }

    /* JADX INFO: renamed from: c */
    public TreeBuilder m164561c() {
        return this.f186750a;
    }

    /* JADX INFO: renamed from: e */
    public boolean m164562e() {
        return this.f186751b.m164550d() > 0;
    }

    /* JADX INFO: renamed from: f */
    public boolean m164563f() {
        return this.f186753d;
    }

    /* JADX INFO: renamed from: h */
    public Document m164564h(String str, String str2) {
        return this.f186750a.m164719j(new StringReader(str), str2, this);
    }

    /* JADX INFO: renamed from: i */
    public ParseSettings m164565i() {
        return this.f186752c;
    }

    /* JADX INFO: renamed from: j */
    public Parser m164566j(ParseSettings parseSettings) {
        this.f186752c = parseSettings;
        return this;
    }
}
