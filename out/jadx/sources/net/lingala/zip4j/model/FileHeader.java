package net.lingala.zip4j.model;

import java.util.ArrayList;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.unzip.Unzip;
import net.lingala.zip4j.util.Zip4jUtil;

/* JADX INFO: loaded from: classes.dex */
public class FileHeader {

    /* JADX INFO: renamed from: A */
    private boolean f183645A;

    /* JADX INFO: renamed from: a */
    private int f183646a;

    /* JADX INFO: renamed from: b */
    private int f183647b;

    /* JADX INFO: renamed from: c */
    private int f183648c;

    /* JADX INFO: renamed from: d */
    private byte[] f183649d;

    /* JADX INFO: renamed from: e */
    private int f183650e;

    /* JADX INFO: renamed from: f */
    private int f183651f;

    /* JADX INFO: renamed from: h */
    private byte[] f183653h;

    /* JADX INFO: renamed from: i */
    private long f183654i;

    /* JADX INFO: renamed from: k */
    private int f183656k;

    /* JADX INFO: renamed from: l */
    private int f183657l;

    /* JADX INFO: renamed from: m */
    private int f183658m;

    /* JADX INFO: renamed from: n */
    private byte[] f183659n;

    /* JADX INFO: renamed from: o */
    private byte[] f183660o;

    /* JADX INFO: renamed from: p */
    private long f183661p;

    /* JADX INFO: renamed from: q */
    private String f183662q;

    /* JADX INFO: renamed from: r */
    private String f183663r;

    /* JADX INFO: renamed from: s */
    private boolean f183664s;

    /* JADX INFO: renamed from: t */
    private boolean f183665t;

    /* JADX INFO: renamed from: v */
    private String f183667v;

    /* JADX INFO: renamed from: w */
    private boolean f183668w;

    /* JADX INFO: renamed from: x */
    private Zip64ExtendedInfo f183669x;

    /* JADX INFO: renamed from: y */
    private AESExtraDataRecord f183670y;

    /* JADX INFO: renamed from: z */
    private ArrayList f183671z;

    /* JADX INFO: renamed from: u */
    private int f183666u = -1;

    /* JADX INFO: renamed from: g */
    private long f183652g = 0;

    /* JADX INFO: renamed from: j */
    private long f183655j = 0;

    /* JADX INFO: renamed from: A */
    public void m161312A(long j3) {
        this.f183654i = j3;
    }

    /* JADX INFO: renamed from: B */
    public void m161313B(int i3) {
        this.f183650e = i3;
    }

    /* JADX INFO: renamed from: C */
    public void m161314C(long j3) {
        this.f183652g = j3;
    }

    /* JADX INFO: renamed from: D */
    public void m161315D(byte[] bArr) {
        this.f183653h = bArr;
    }

    /* JADX INFO: renamed from: E */
    public void m161316E(boolean z2) {
        this.f183668w = z2;
    }

    /* JADX INFO: renamed from: F */
    public void m161317F(boolean z2) {
        this.f183664s = z2;
    }

    /* JADX INFO: renamed from: G */
    public void m161318G(int i3) {
        this.f183658m = i3;
    }

    /* JADX INFO: renamed from: H */
    public void m161319H(boolean z2) {
        this.f183665t = z2;
    }

    /* JADX INFO: renamed from: I */
    public void m161320I(int i3) {
        this.f183666u = i3;
    }

    /* JADX INFO: renamed from: J */
    public void m161321J(byte[] bArr) {
        this.f183660o = bArr;
    }

    /* JADX INFO: renamed from: K */
    public void m161322K(ArrayList arrayList) {
        this.f183671z = arrayList;
    }

    /* JADX INFO: renamed from: L */
    public void m161323L(int i3) {
        this.f183657l = i3;
    }

    /* JADX INFO: renamed from: M */
    public void m161324M(String str) {
        this.f183663r = str;
    }

    /* JADX INFO: renamed from: N */
    public void m161325N(String str) {
        this.f183662q = str;
    }

    /* JADX INFO: renamed from: O */
    public void m161326O(int i3) {
        this.f183656k = i3;
    }

    /* JADX INFO: renamed from: P */
    public void m161327P(boolean z2) {
        this.f183645A = z2;
    }

    /* JADX INFO: renamed from: Q */
    public void m161328Q(byte[] bArr) {
        this.f183649d = bArr;
    }

    /* JADX INFO: renamed from: R */
    public void m161329R(byte[] bArr) {
        this.f183659n = bArr;
    }

    /* JADX INFO: renamed from: S */
    public void m161330S(int i3) {
        this.f183651f = i3;
    }

    /* JADX INFO: renamed from: T */
    public void m161331T(long j3) {
        this.f183661p = j3;
    }

    /* JADX INFO: renamed from: U */
    public void m161332U(String str) {
        this.f183667v = str;
    }

    /* JADX INFO: renamed from: V */
    public void m161333V(int i3) {
        this.f183646a = i3;
    }

    /* JADX INFO: renamed from: W */
    public void m161334W(long j3) {
        this.f183655j = j3;
    }

    /* JADX INFO: renamed from: X */
    public void m161335X(int i3) {
        this.f183647b = i3;
    }

    /* JADX INFO: renamed from: Y */
    public void m161336Y(int i3) {
        this.f183648c = i3;
    }

    /* JADX INFO: renamed from: Z */
    public void m161337Z(Zip64ExtendedInfo zip64ExtendedInfo) {
        this.f183669x = zip64ExtendedInfo;
    }

    /* JADX INFO: renamed from: a */
    public void m161338a(ZipModel zipModel, String str, UnzipParameters unzipParameters, String str2, ProgressMonitor progressMonitor, boolean z2) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("input zipModel is null");
        }
        if (!Zip4jUtil.m161562e(str)) {
            throw new ZipException("Invalid output path");
        }
        new Unzip(zipModel).m161502f(this, str, unzipParameters, str2, progressMonitor, z2);
    }

    /* JADX INFO: renamed from: b */
    public AESExtraDataRecord m161339b() {
        return this.f183670y;
    }

    /* JADX INFO: renamed from: c */
    public long m161340c() {
        return this.f183654i;
    }

    /* JADX INFO: renamed from: d */
    public int m161341d() {
        return this.f183650e;
    }

    /* JADX INFO: renamed from: e */
    public long m161342e() {
        return this.f183652g & 4294967295L;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m161343f() {
        return this.f183653h;
    }

    /* JADX INFO: renamed from: g */
    public int m161344g() {
        return this.f183658m;
    }

    /* JADX INFO: renamed from: h */
    public int m161345h() {
        return this.f183666u;
    }

    /* JADX INFO: renamed from: i */
    public byte[] m161346i() {
        return this.f183660o;
    }

    /* JADX INFO: renamed from: j */
    public ArrayList m161347j() {
        return this.f183671z;
    }

    /* JADX INFO: renamed from: k */
    public int m161348k() {
        return this.f183657l;
    }

    /* JADX INFO: renamed from: l */
    public String m161349l() {
        return this.f183662q;
    }

    /* JADX INFO: renamed from: m */
    public int m161350m() {
        return this.f183656k;
    }

    /* JADX INFO: renamed from: n */
    public byte[] m161351n() {
        return this.f183649d;
    }

    /* JADX INFO: renamed from: o */
    public int m161352o() {
        return this.f183651f;
    }

    /* JADX INFO: renamed from: p */
    public long m161353p() {
        return this.f183661p;
    }

    /* JADX INFO: renamed from: q */
    public String m161354q() {
        return this.f183667v;
    }

    /* JADX INFO: renamed from: r */
    public int m161355r() {
        return this.f183646a;
    }

    /* JADX INFO: renamed from: s */
    public long m161356s() {
        return this.f183655j;
    }

    /* JADX INFO: renamed from: t */
    public int m161357t() {
        return this.f183647b;
    }

    /* JADX INFO: renamed from: u */
    public int m161358u() {
        return this.f183648c;
    }

    /* JADX INFO: renamed from: v */
    public Zip64ExtendedInfo m161359v() {
        return this.f183669x;
    }

    /* JADX INFO: renamed from: w */
    public boolean m161360w() {
        return this.f183664s;
    }

    /* JADX INFO: renamed from: x */
    public boolean m161361x() {
        return this.f183665t;
    }

    /* JADX INFO: renamed from: y */
    public boolean m161362y() {
        return this.f183645A;
    }

    /* JADX INFO: renamed from: z */
    public void m161363z(AESExtraDataRecord aESExtraDataRecord) {
        this.f183670y = aESExtraDataRecord;
    }
}
