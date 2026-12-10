package net.lingala.zip4j.progress;

/* JADX INFO: loaded from: classes8.dex */
public class ProgressMonitor {

    /* JADX INFO: renamed from: a */
    private int f183743a;

    /* JADX INFO: renamed from: b */
    private long f183744b;

    /* JADX INFO: renamed from: c */
    private long f183745c;

    /* JADX INFO: renamed from: d */
    private int f183746d;

    /* JADX INFO: renamed from: e */
    private int f183747e;

    /* JADX INFO: renamed from: f */
    private String f183748f;

    /* JADX INFO: renamed from: g */
    private int f183749g;

    /* JADX INFO: renamed from: h */
    private Throwable f183750h;

    /* JADX INFO: renamed from: i */
    private boolean f183751i;

    /* JADX INFO: renamed from: j */
    private boolean f183752j;

    public ProgressMonitor() {
        m161488e();
        this.f183746d = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m161484a(Throwable th) {
        m161488e();
        this.f183749g = 2;
        this.f183750h = th;
    }

    /* JADX INFO: renamed from: b */
    public void m161485b() {
        m161488e();
        this.f183749g = 0;
    }

    /* JADX INFO: renamed from: c */
    public int m161486c() {
        return this.f183743a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m161487d() {
        return this.f183751i;
    }

    /* JADX INFO: renamed from: e */
    public void m161488e() {
        this.f183747e = -1;
        this.f183743a = 0;
        this.f183748f = null;
        this.f183744b = 0L;
        this.f183745c = 0L;
    }

    /* JADX INFO: renamed from: f */
    public void m161489f(int i3) {
        this.f183747e = i3;
    }

    /* JADX INFO: renamed from: g */
    public void m161490g(String str) {
        this.f183748f = str;
    }

    /* JADX INFO: renamed from: h */
    public void m161491h(int i3) {
        this.f183749g = i3;
    }

    /* JADX INFO: renamed from: i */
    public void m161492i(int i3) {
        this.f183743a = i3;
    }

    /* JADX INFO: renamed from: j */
    public void m161493j(long j3) {
        this.f183744b = j3;
    }

    /* JADX INFO: renamed from: k */
    public void m161494k(long j3) {
        long j4 = this.f183745c + j3;
        this.f183745c = j4;
        int i3 = (int) ((j4 * 100) / this.f183744b);
        this.f183746d = i3;
        if (i3 > 100) {
            this.f183746d = 100;
        }
        while (this.f183752j) {
            try {
                Thread.sleep(150L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
