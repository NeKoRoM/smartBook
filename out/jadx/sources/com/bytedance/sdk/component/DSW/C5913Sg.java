package com.bytedance.sdk.component.DSW;

import com.bytedance.sdk.component.p114Sg.YFl.C5953nc;
import java.io.File;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.component.DSW.Sg */
/* JADX INFO: loaded from: classes12.dex */
public class C5913Sg {
    final String AlY;
    C5953nc DSW;
    private final boolean NjR;

    /* JADX INFO: renamed from: Sg */
    final String f63852Sg;
    final int YFl;

    /* JADX INFO: renamed from: tN */
    final Map<String, String> f63854tN;

    /* JADX INFO: renamed from: vc */
    final long f63855vc;

    /* JADX INFO: renamed from: wN */
    final long f63856wN;
    private File qsH = null;

    /* JADX INFO: renamed from: nc */
    private byte[] f63853nc = null;

    public C5913Sg(boolean z2, int i3, String str, Map<String, String> map, String str2, long j3, long j4) {
        this.NjR = z2;
        this.YFl = i3;
        this.f63852Sg = str;
        this.f63854tN = map;
        this.AlY = str2;
        this.f63856wN = j3;
        this.f63855vc = j4;
    }

    public String AlY() {
        return this.AlY;
    }

    public long DSW() {
        return this.f63856wN - this.f63855vc;
    }

    /* JADX INFO: renamed from: Sg */
    public String m56719Sg() {
        return this.f63852Sg;
    }

    public int YFl() {
        return this.YFl;
    }

    public void YFl(C5953nc c5953nc) {
        this.DSW = c5953nc;
    }

    public void YFl(File file) {
        this.qsH = file;
    }

    public void YFl(byte[] bArr) {
        this.f63853nc = bArr;
    }

    public C5953nc qsH() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: tN */
    public Map<String, String> m56720tN() {
        return this.f63854tN;
    }

    /* JADX INFO: renamed from: vc */
    public boolean m56721vc() {
        return this.NjR;
    }

    /* JADX INFO: renamed from: wN */
    public File m56722wN() {
        return this.qsH;
    }
}
