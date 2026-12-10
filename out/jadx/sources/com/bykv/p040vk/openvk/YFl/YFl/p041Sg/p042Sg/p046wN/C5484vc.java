package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN;

import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.NjR;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.C5955vc;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.Sg.Sg.wN.vc */
/* JADX INFO: loaded from: classes3.dex */
public class C5484vc extends YFl {

    /* JADX INFO: renamed from: c */
    private AbstractC5940EH f62218c;

    public C5484vc(AbstractC5940EH abstractC5940EH, C5485wN c5485wN) {
        C5955vc c5955vcDSW;
        this.f62218c = abstractC5940EH;
        this.f62215a = new ArrayList();
        if (abstractC5940EH != null && (c5955vcDSW = abstractC5940EH.DSW()) != null) {
            for (int i3 = 0; i3 < c5955vcDSW.YFl(); i3++) {
                this.f62215a.add(new NjR.C5465Sg(c5955vcDSW.YFl(i3), c5955vcDSW.m56861Sg(i3)));
            }
        }
        this.f62216b = c5485wN;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl
    /* JADX INFO: renamed from: a */
    public InputStream mo55553a() {
        return this.f62218c.mo56823vc().mo56856tN();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl
    /* JADX INFO: renamed from: c */
    public boolean mo55555c() {
        return this.f62218c.mo56822tN() >= 200 && this.f62218c.mo56822tN() < 300;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl
    /* JADX INFO: renamed from: d */
    public int mo55556d() {
        return this.f62218c.mo56822tN();
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl
    /* JADX INFO: renamed from: g */
    public String mo55559g(String str, String str2) {
        return m55557e(str) != null ? m55557e(str).f62076b : str2;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl
    /* JADX INFO: renamed from: h */
    public List mo55560h() {
        return this.f62215a;
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl
    /* JADX INFO: renamed from: i */
    public String mo55561i() {
        return m55558f(this.f62218c.mo56822tN());
    }

    @Override // com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN.YFl
    /* JADX INFO: renamed from: j */
    public String mo55562j() {
        AbstractC5940EH abstractC5940EH = this.f62218c;
        return (abstractC5940EH == null || abstractC5940EH.qsH() == null) ? "http/1.1" : this.f62218c.qsH().toString();
    }
}
