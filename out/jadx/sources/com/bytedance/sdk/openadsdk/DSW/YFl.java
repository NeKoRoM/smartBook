package com.bytedance.sdk.openadsdk.DSW;

import android.util.Pair;
import com.bykv.p040vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.p040vk.openvk.preload.geckox.net.INetWork;
import com.bykv.p040vk.openvk.preload.geckox.net.Response;
import com.bykv.p040vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5940EH;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5941GA;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import com.bytedance.sdk.component.p114Sg.YFl.C5955vc;
import com.bytedance.sdk.component.p114Sg.YFl.C5956wN;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5942Sg;
import com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN;
import com.bytedance.sdk.component.p114Sg.YFl.NjR;
import com.bytedance.sdk.component.p114Sg.YFl.pDU;
import com.json.mediationsdk.metadata.C13781a;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes8.dex */
public class YFl implements INetWork {

    /* JADX INFO: renamed from: Sg */
    protected AbstractC5951eT f65203Sg;
    protected AbstractC5951eT YFl;

    public YFl() {
        AbstractC5951eT.YFl yFl = new AbstractC5951eT.YFl();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.YFl = yFl.YFl(10L, timeUnit).m56859Sg(10L, timeUnit).m56860tN(10L, timeUnit).YFl();
        this.f65203Sg = new AbstractC5951eT.YFl().YFl(10L, timeUnit).m56859Sg(30L, timeUnit).m56860tN(30L, timeUnit).YFl();
    }

    private Map<String, String> YFl(C5955vc c5955vc) {
        if (c5955vc == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < c5955vc.YFl(); i3++) {
            map.put(c5955vc.YFl(i3), c5955vc.m56861Sg(i3));
        }
        return map;
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.net.INetWork
    public Response doGet(String str) throws Exception {
        AbstractC5940EH abstractC5940EHMo56832Sg = this.YFl.YFl(new AbstractC5941GA.YFl().YFl().m56829Sg(str).m56831Sg()).mo56832Sg();
        return new Response(YFl(abstractC5940EHMo56832Sg.DSW()), abstractC5940EHMo56832Sg.mo56822tN() == 200 ? abstractC5940EHMo56832Sg.mo56823vc().mo56855Sg() : null, abstractC5940EHMo56832Sg.mo56822tN(), abstractC5940EHMo56832Sg.mo56824wN());
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, String str2) throws Exception {
        AbstractC5940EH abstractC5940EHMo56832Sg = this.YFl.YFl(new AbstractC5941GA.YFl().m56829Sg(str).YFl(pDU.YFl(NjR.YFl("application/json; charset=utf-8"), str2)).m56831Sg()).mo56832Sg();
        return new Response(YFl(abstractC5940EHMo56832Sg.DSW()), abstractC5940EHMo56832Sg.mo56822tN() == 200 ? abstractC5940EHMo56832Sg.mo56823vc().mo56855Sg() : null, abstractC5940EHMo56832Sg.mo56822tN(), abstractC5940EHMo56832Sg.mo56824wN());
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.net.INetWork
    public Response doPost(String str, List<Pair<String, String>> list) throws Exception {
        C5956wN.YFl yFl = new C5956wN.YFl();
        if (list != null) {
            for (Pair<String, String> pair : list) {
                yFl.YFl((String) pair.first, (String) pair.second);
            }
        }
        AbstractC5940EH abstractC5940EHMo56832Sg = this.YFl.YFl(new AbstractC5941GA.YFl().m56829Sg(str).YFl((pDU) yFl.YFl()).m56831Sg()).mo56832Sg();
        return new Response(YFl(abstractC5940EHMo56832Sg.DSW()), abstractC5940EHMo56832Sg.mo56822tN() == 200 ? abstractC5940EHMo56832Sg.mo56823vc().mo56855Sg() : null, abstractC5940EHMo56832Sg.mo56822tN(), abstractC5940EHMo56832Sg.mo56824wN());
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.net.INetWork
    public void downloadFile(String str, long j3, BufferOutputStream bufferOutputStream) throws Exception {
        BufferedInputStream bufferedInputStream;
        Exception e3;
        BufferedInputStream bufferedInputStream2 = null;
        int i3 = 0;
        try {
            try {
                AbstractC5940EH abstractC5940EHMo56832Sg = this.f65203Sg.YFl(new AbstractC5941GA.YFl().YFl().m56829Sg(str).m56831Sg()).mo56832Sg();
                int iMo56822tN = abstractC5940EHMo56832Sg.mo56822tN();
                try {
                    bufferedInputStream = new BufferedInputStream(abstractC5940EHMo56832Sg.mo56823vc().mo56856tN());
                    try {
                        try {
                            byte[] bArr = new byte[C13781a.f101803n];
                            while (true) {
                                int i4 = bufferedInputStream.read(bArr, 0, C13781a.f101803n);
                                if (i4 == -1) {
                                    CloseableUtils.close(bufferedInputStream);
                                    return;
                                }
                                bufferOutputStream.write(bArr, 0, i4);
                                th = th;
                                bufferedInputStream2 = bufferedInputStream;
                                CloseableUtils.close(bufferedInputStream2);
                                throw th;
                            }
                        } catch (Exception e4) {
                            e3 = e4;
                            i3 = iMo56822tN;
                            throw new RuntimeException("downloadFile failed, code: " + i3 + ", url:" + str + ", caused by:" + e3.getMessage(), e3);
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream2 = bufferedInputStream;
                    }
                } catch (Exception e5) {
                    bufferedInputStream = null;
                    e3 = e5;
                }
            } catch (Exception e6) {
                bufferedInputStream = null;
                e3 = e6;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.geckox.net.INetWork
    public void syncDoGet(final String str) {
        this.YFl.YFl(new AbstractC5941GA.YFl().YFl().m56829Sg(str).m56831Sg()).YFl(new InterfaceC5954tN() { // from class: com.bytedance.sdk.openadsdk.DSW.YFl.1
            @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
            public void YFl(InterfaceC5942Sg interfaceC5942Sg, AbstractC5940EH abstractC5940EH) throws IOException {
            }

            @Override // com.bytedance.sdk.component.p114Sg.YFl.InterfaceC5954tN
            public void YFl(InterfaceC5942Sg interfaceC5942Sg, IOException iOException) {
            }
        });
    }
}
