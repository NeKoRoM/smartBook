package com.kursx.fb2;

import java.util.ArrayList;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes3.dex */
public class Description {

    /* JADX INFO: renamed from: a */
    protected TitleInfo f104980a;

    /* JADX INFO: renamed from: b */
    protected SrcTitleInfo f104981b;

    /* JADX INFO: renamed from: c */
    protected DocumentInfo f104982c;

    /* JADX INFO: renamed from: d */
    protected PublishInfo f104983d;

    /* JADX INFO: renamed from: e */
    protected ArrayList f104984e = new ArrayList();

    Description(Document document) {
        this.f104980a = new TitleInfo(document);
        this.f104981b = new SrcTitleInfo(document);
        this.f104982c = new DocumentInfo(document);
        this.f104983d = new PublishInfo(document);
    }

    /* JADX INFO: renamed from: a */
    public PublishInfo m99283a() {
        return this.f104983d;
    }

    /* JADX INFO: renamed from: b */
    public SrcTitleInfo m99284b() {
        return this.f104981b;
    }

    /* JADX INFO: renamed from: c */
    public TitleInfo m99285c() {
        return this.f104980a;
    }
}
