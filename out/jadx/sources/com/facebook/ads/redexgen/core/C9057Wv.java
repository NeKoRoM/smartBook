package com.facebook.ads.redexgen.core;

import android.os.Looper;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wv */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9057Wv {
    public static String[] A03 = {"ZyytKuNh7ntg7sY8uFdOkQQn3Zd8e", "OPYUEYxxfuFToCoqAJ7LijcBVLMkd", "hMaagKVbo326jUCFjE6xrMqdrUFYGLiL", "YWHqi729yDjGR8jfxkm0wnxT", "fBJq4naDVNOawpqdOhpwTAHQcatL3neF", "IBZtQd8oLy5hBWitakJgcXsasC5LRKBV", "BBZxvQdMJfTK4iSntx4hV9BXJvxyJ8bf", "qOO0IEqnjZtOEmSRMHkcuAad"};
    public HandlerC8091HC<? extends InterfaceC8092HD> A00;
    public IOException A01;
    public final ExecutorService A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final <T extends InterfaceC8092HD> long A04(T t2, InterfaceC8090HB<T> interfaceC8090HB, int i3) {
        Looper looperMyLooper = Looper.myLooper();
        AbstractC8120Hf.A04(looperMyLooper != null);
        this.A01 = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new HandlerC8091HC(this, looperMyLooper, t2, interfaceC8090HB, i3, jElapsedRealtime).A06(0L);
        return jElapsedRealtime;
    }

    public C9057Wv(String str) {
        this.A02 = AbstractC8161IK.A0T(str);
    }

    public final void A05() {
        this.A00.A07(false);
    }

    public final void A06(int i3) throws IOException {
        if (this.A01 == null) {
            if (this.A00 != null) {
                HandlerC8091HC<? extends InterfaceC8092HD> handlerC8091HC = this.A00;
                if (i3 == Integer.MIN_VALUE) {
                    i3 = this.A00.A03;
                }
                handlerC8091HC.A05(i3);
                return;
            }
            return;
        }
        throw this.A01;
    }

    public final void A07(InterfaceC8093HE interfaceC8093HE) {
        if (this.A00 != null) {
            HandlerC8091HC<? extends InterfaceC8092HD> handlerC8091HC = this.A00;
            if (A03[1].length() != 29) {
                throw new RuntimeException();
            }
            A03[0] = "olNXxetGG";
            handlerC8091HC.A07(true);
        }
        if (interfaceC8093HE != null) {
            this.A02.execute(new RunnableC8094HF(interfaceC8093HE));
        }
        this.A02.shutdown();
    }

    public final boolean A08() {
        return this.A00 != null;
    }
}
