package nl.siegmann.epublib.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import nl.siegmann.epublib.service.MediatypeService;
import nl.siegmann.epublib.util.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public class Metadata implements Serializable {

    /* JADX INFO: renamed from: b */
    private boolean f184006b;

    /* JADX INFO: renamed from: c */
    private List f184007c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private List f184008d = new ArrayList();

    /* JADX INFO: renamed from: f */
    private List f184009f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private String f184010g = "en";

    /* JADX INFO: renamed from: h */
    private Map f184011h = new HashMap();

    /* JADX INFO: renamed from: i */
    private List f184012i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private List f184013j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private List f184014k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private List f184015l = new ArrayList();

    /* JADX INFO: renamed from: m */
    private String f184016m = MediatypeService.f184277b.getName();

    /* JADX INFO: renamed from: n */
    private List f184017n = new ArrayList();

    /* JADX INFO: renamed from: o */
    private List f184018o = new ArrayList();

    /* JADX INFO: renamed from: p */
    private List f184019p = new ArrayList();

    /* JADX INFO: renamed from: q */
    private Map f184020q = new HashMap();

    public Metadata() {
        this.f184006b = true;
        this.f184014k.add(new Identifier());
        this.f184006b = true;
    }

    /* JADX INFO: renamed from: a */
    public List m161774a() {
        return this.f184007c;
    }

    /* JADX INFO: renamed from: b */
    public String m161775b() {
        List list = this.f184013j;
        if (list != null && !list.isEmpty()) {
            for (String str : this.f184013j) {
                if (StringUtil.m161904i(str)) {
                    return str;
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    public String m161776c() {
        return this.f184010g;
    }

    /* JADX INFO: renamed from: d */
    public void m161777d(List list) {
        this.f184007c = list;
    }

    /* JADX INFO: renamed from: e */
    public void m161778e(List list) {
        this.f184008d = list;
    }

    /* JADX INFO: renamed from: f */
    public void m161779f(List list) {
        this.f184009f = list;
    }

    /* JADX INFO: renamed from: g */
    public void m161780g(List list) {
        this.f184018o = list;
    }

    /* JADX INFO: renamed from: i */
    public void m161781i(List list) {
        this.f184014k = list;
        this.f184006b = false;
    }

    /* JADX INFO: renamed from: j */
    public void m161782j(String str) {
        this.f184010g = str;
    }

    /* JADX INFO: renamed from: k */
    public void m161783k(Map map) {
        this.f184020q = map;
    }

    /* JADX INFO: renamed from: m */
    public void m161784m(Map map) {
        this.f184011h = map;
    }

    /* JADX INFO: renamed from: n */
    public void m161785n(List list) {
        this.f184019p = list;
    }

    /* JADX INFO: renamed from: o */
    public void m161786o(List list) {
        this.f184012i = list;
    }

    /* JADX INFO: renamed from: p */
    public void m161787p(List list) {
        this.f184015l = list;
    }

    /* JADX INFO: renamed from: q */
    public void m161788q(List list) {
        this.f184013j = list;
    }

    /* JADX INFO: renamed from: r */
    public void m161789r(List list) {
        this.f184017n = list;
    }
}
