package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xk */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9106Xk implements InterfaceC7889Db {
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 23 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7889Db
    public final Metadata A5N(C7930EX c7930ex) {
        ByteBuffer byteBuffer = c7930ex.A01;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        C8145I4 c8145i4 = new C8145I4(bArrArray, iLimit);
        String strA0Q = c8145i4.A0Q();
        String strA0Q2 = c8145i4.A0Q();
        long jA0M = c8145i4.A0M();
        return new Metadata(new EventMessage(strA0Q, strA0Q2, AbstractC8161IK.A0F(c8145i4.A0M(), 1000L, jA0M), c8145i4.A0M(), Arrays.copyOfRange(bArrArray, c8145i4.A06(), iLimit), AbstractC8161IK.A0F(c8145i4.A0M(), 1000000L, jA0M)));
    }
}
