package com.applovin.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.applovin.impl.j6 */
/* JADX INFO: loaded from: classes12.dex */
public class C4499j6 implements InterfaceC5133ti {

    /* JADX INFO: renamed from: a */
    private final Context f55381a;

    /* JADX INFO: renamed from: d */
    private boolean f55384d;

    /* JADX INFO: renamed from: f */
    private boolean f55386f;

    /* JADX INFO: renamed from: g */
    private boolean f55387g;

    /* JADX INFO: renamed from: h */
    private boolean f55388h;

    /* JADX INFO: renamed from: i */
    private boolean f55389i;

    /* JADX INFO: renamed from: j */
    private boolean f55390j;

    /* JADX INFO: renamed from: k */
    private boolean f55391k;

    /* JADX INFO: renamed from: b */
    private int f55382b = 0;

    /* JADX INFO: renamed from: c */
    private long f55383c = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    /* JADX INFO: renamed from: e */
    private InterfaceC4580ld f55385e = InterfaceC4580ld.f56070a;

    public C4499j6(Context context) {
        this.f55381a = context;
    }

    /* JADX INFO: renamed from: a */
    protected InterfaceC4897r1 m48929a(Context context, boolean z2, boolean z3, boolean z4) {
        return new C4901r5(C4743n1.m50195a(context), new C4901r5.d(new InterfaceC4817p1[0]), z2, z3, z4 ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    protected void m48930a(Context context, int i3, InterfaceC4580ld interfaceC4580ld, boolean z2, Handler handler, InterfaceC5252wq interfaceC5252wq, long j3, ArrayList arrayList) {
        String str;
        int i4;
        int i5;
        C4792od c4792od = new C4792od(context, interfaceC4580ld, j3, z2, handler, interfaceC5252wq, 50);
        c4792od.m49300a(this.f55386f);
        c4792od.m49302b(this.f55387g);
        c4792od.m49304c(this.f55388h);
        arrayList.add(c4792od);
        if (i3 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i3 == 2) {
            size--;
        }
        try {
            try {
                i4 = size + 1;
                try {
                    arrayList.add(size, (InterfaceC4877qi) Class.forName("com.applovin.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, InterfaceC5252wq.class, Integer.TYPE).newInstance(Long.valueOf(j3), handler, interfaceC5252wq, 50));
                    str = "DefaultRenderersFactory";
                    try {
                        AbstractC4791oc.m50450c(str, "Loaded LibvpxVideoRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i4;
                        i4 = size;
                    }
                } catch (ClassNotFoundException unused2) {
                    str = "DefaultRenderersFactory";
                }
            } catch (ClassNotFoundException unused3) {
                str = "DefaultRenderersFactory";
            }
            try {
                try {
                    i5 = i4 + 1;
                    try {
                        arrayList.add(i4, (InterfaceC4877qi) Class.forName("com.applovin.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, InterfaceC5252wq.class, Integer.TYPE).newInstance(Long.valueOf(j3), handler, interfaceC5252wq, 50));
                        AbstractC4791oc.m50450c(str, "Loaded Libgav1VideoRenderer.");
                    } catch (ClassNotFoundException unused4) {
                        i4 = i5;
                        i5 = i4;
                    }
                } catch (ClassNotFoundException unused5) {
                }
                try {
                    arrayList.add(i5, (InterfaceC4877qi) Class.forName("com.applovin.exoplayer2.ext.ffmpeg.FfmpegVideoRenderer").getConstructor(Long.TYPE, Handler.class, InterfaceC5252wq.class, Integer.TYPE).newInstance(Long.valueOf(j3), handler, interfaceC5252wq, 50));
                    AbstractC4791oc.m50450c(str, "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused6) {
                } catch (Exception e3) {
                    throw new RuntimeException("Error instantiating FFmpeg extension", e3);
                }
            } catch (Exception e4) {
                throw new RuntimeException("Error instantiating AV1 extension", e4);
            }
        } catch (Exception e5) {
            throw new RuntimeException("Error instantiating VP9 extension", e5);
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m48931a(Context context, int i3, InterfaceC4580ld interfaceC4580ld, boolean z2, InterfaceC4897r1 interfaceC4897r1, Handler handler, InterfaceC4860q1 interfaceC4860q1, ArrayList arrayList) {
        int i4;
        int i5;
        C4433hd c4433hd = new C4433hd(context, interfaceC4580ld, z2, handler, interfaceC4860q1, interfaceC4897r1);
        c4433hd.m49300a(this.f55386f);
        c4433hd.m49302b(this.f55387g);
        c4433hd.m49304c(this.f55388h);
        arrayList.add(c4433hd);
        if (i3 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i3 == 2) {
            size--;
        }
        try {
            try {
                i4 = size + 1;
                try {
                    arrayList.add(size, (InterfaceC4877qi) Class.forName("com.applovin.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, InterfaceC4860q1.class, InterfaceC4897r1.class).newInstance(handler, interfaceC4860q1, interfaceC4897r1));
                    AbstractC4791oc.m50450c("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i4;
                    i4 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i5 = i4 + 1;
                    try {
                        arrayList.add(i4, (InterfaceC4877qi) Class.forName("com.applovin.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, InterfaceC4860q1.class, InterfaceC4897r1.class).newInstance(handler, interfaceC4860q1, interfaceC4897r1));
                        AbstractC4791oc.m50450c("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i4 = i5;
                        i5 = i4;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    arrayList.add(i5, (InterfaceC4877qi) Class.forName("com.applovin.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, InterfaceC4860q1.class, InterfaceC4897r1.class).newInstance(handler, interfaceC4860q1, interfaceC4897r1));
                    AbstractC4791oc.m50450c("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                } catch (ClassNotFoundException unused5) {
                } catch (Exception e3) {
                    throw new RuntimeException("Error instantiating FFmpeg extension", e3);
                }
            } catch (Exception e4) {
                throw new RuntimeException("Error instantiating FLAC extension", e4);
            }
        } catch (Exception e5) {
            throw new RuntimeException("Error instantiating Opus extension", e5);
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m48932a(Context context, int i3, ArrayList arrayList) {
        arrayList.add(new C5228w2());
    }

    /* JADX INFO: renamed from: a */
    protected void m48933a(Context context, Handler handler, int i3, ArrayList arrayList) {
    }

    /* JADX INFO: renamed from: a */
    protected void m48934a(Context context, InterfaceC4184ao interfaceC4184ao, Looper looper, int i3, ArrayList arrayList) {
        arrayList.add(new C4221bo(interfaceC4184ao, looper));
    }

    /* JADX INFO: renamed from: a */
    protected void m48935a(Context context, InterfaceC4324ef interfaceC4324ef, Looper looper, int i3, ArrayList arrayList) {
        arrayList.add(new C4361ff(interfaceC4324ef, looper));
    }

    @Override // com.applovin.impl.InterfaceC5133ti
    /* JADX INFO: renamed from: a */
    public InterfaceC4877qi[] mo48936a(Handler handler, InterfaceC5252wq interfaceC5252wq, InterfaceC4860q1 interfaceC4860q1, InterfaceC4184ao interfaceC4184ao, InterfaceC4324ef interfaceC4324ef) {
        ArrayList arrayList = new ArrayList();
        m48930a(this.f55381a, this.f55382b, this.f55385e, this.f55384d, handler, interfaceC5252wq, this.f55383c, arrayList);
        InterfaceC4897r1 interfaceC4897r1M48929a = m48929a(this.f55381a, this.f55389i, this.f55390j, this.f55391k);
        if (interfaceC4897r1M48929a != null) {
            m48931a(this.f55381a, this.f55382b, this.f55385e, this.f55384d, interfaceC4897r1M48929a, handler, interfaceC4860q1, arrayList);
        }
        m48934a(this.f55381a, interfaceC4184ao, handler.getLooper(), this.f55382b, arrayList);
        m48935a(this.f55381a, interfaceC4324ef, handler.getLooper(), this.f55382b, arrayList);
        m48932a(this.f55381a, this.f55382b, arrayList);
        m48933a(this.f55381a, handler, this.f55382b, arrayList);
        return (InterfaceC4877qi[]) arrayList.toArray(new InterfaceC4877qi[0]);
    }
}
