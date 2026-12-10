package net.lingala.zip4j.model;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ZipModel implements Cloneable {

    /* JADX INFO: renamed from: b */
    private List f183719b;

    /* JADX INFO: renamed from: c */
    private CentralDirectory f183720c;

    /* JADX INFO: renamed from: d */
    private EndCentralDirRecord f183721d;

    /* JADX INFO: renamed from: f */
    private Zip64EndCentralDirLocator f183722f;

    /* JADX INFO: renamed from: g */
    private Zip64EndCentralDirRecord f183723g;

    /* JADX INFO: renamed from: h */
    private boolean f183724h;

    /* JADX INFO: renamed from: i */
    private long f183725i = -1;

    /* JADX INFO: renamed from: j */
    private String f183726j;

    /* JADX INFO: renamed from: k */
    private boolean f183727k;

    /* JADX INFO: renamed from: l */
    private String f183728l;

    /* JADX INFO: renamed from: a */
    public CentralDirectory m161441a() {
        return this.f183720c;
    }

    /* JADX INFO: renamed from: b */
    public EndCentralDirRecord m161442b() {
        return this.f183721d;
    }

    /* JADX INFO: renamed from: c */
    public String m161443c() {
        return this.f183728l;
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: d */
    public List m161444d() {
        return this.f183719b;
    }

    /* JADX INFO: renamed from: e */
    public long m161445e() {
        return this.f183725i;
    }

    /* JADX INFO: renamed from: f */
    public Zip64EndCentralDirLocator m161446f() {
        return this.f183722f;
    }

    /* JADX INFO: renamed from: h */
    public Zip64EndCentralDirRecord m161447h() {
        return this.f183723g;
    }

    /* JADX INFO: renamed from: i */
    public String m161448i() {
        return this.f183726j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m161449l() {
        return this.f183724h;
    }

    /* JADX INFO: renamed from: m */
    public boolean m161450m() {
        return this.f183727k;
    }

    /* JADX INFO: renamed from: n */
    public void m161451n(CentralDirectory centralDirectory) {
        this.f183720c = centralDirectory;
    }

    /* JADX INFO: renamed from: o */
    public void m161452o(EndCentralDirRecord endCentralDirRecord) {
        this.f183721d = endCentralDirRecord;
    }

    /* JADX INFO: renamed from: p */
    public void m161453p(String str) {
        this.f183728l = str;
    }

    /* JADX INFO: renamed from: q */
    public void m161454q(List list) {
        this.f183719b = list;
    }

    /* JADX INFO: renamed from: r */
    public void m161455r(boolean z2) {
        this.f183724h = z2;
    }

    /* JADX INFO: renamed from: s */
    public void m161456s(long j3) {
        this.f183725i = j3;
    }

    /* JADX INFO: renamed from: t */
    public void m161457t(Zip64EndCentralDirLocator zip64EndCentralDirLocator) {
        this.f183722f = zip64EndCentralDirLocator;
    }

    /* JADX INFO: renamed from: u */
    public void m161458u(Zip64EndCentralDirRecord zip64EndCentralDirRecord) {
        this.f183723g = zip64EndCentralDirRecord;
    }

    /* JADX INFO: renamed from: v */
    public void m161459v(boolean z2) {
        this.f183727k = z2;
    }

    /* JADX INFO: renamed from: w */
    public void m161460w(String str) {
        this.f183726j = str;
    }
}
