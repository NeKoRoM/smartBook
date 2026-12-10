package com.monetization.ads.exo.metadata.scte35;

import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.ba1;
import com.yandex.mobile.ads.impl.ca1;
import com.yandex.mobile.ads.impl.jy1;
import com.yandex.mobile.ads.impl.mv0;
import com.yandex.mobile.ads.impl.yr1;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.monetization.ads.exo.metadata.scte35.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C17643a extends yr1 {

    /* JADX INFO: renamed from: a */
    private final ca1 f127610a = new ca1();

    /* JADX INFO: renamed from: b */
    private final ba1 f127611b = new ba1();

    /* JADX INFO: renamed from: c */
    private jy1 f127612c;

    @Override // com.yandex.mobile.ads.impl.yr1
    /* JADX INFO: renamed from: a */
    protected final Metadata mo116276a(mv0 mv0Var, ByteBuffer byteBuffer) {
        Metadata.Entry spliceNullCommand;
        jy1 jy1Var = this.f127612c;
        if (jy1Var == null || mv0Var.f155721j != jy1Var.m137879c()) {
            jy1 jy1Var2 = new jy1(mv0Var.f151163f);
            this.f127612c = jy1Var2;
            jy1Var2.m137876a(mv0Var.f151163f - mv0Var.f155721j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f127610a.m134756a(iLimit, bArrArray);
        this.f127611b.m134266a(iLimit, bArrArray);
        this.f127611b.m134274d(39);
        long jM134269b = (((long) this.f127611b.m134269b(1)) << 32) | ((long) this.f127611b.m134269b(32));
        this.f127611b.m134274d(20);
        int iM134269b = this.f127611b.m134269b(12);
        int iM134269b2 = this.f127611b.m134269b(8);
        this.f127610a.m134768f(14);
        if (iM134269b2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iM134269b2 == 255) {
            spliceNullCommand = PrivateCommand.m116266a(this.f127610a, iM134269b, jM134269b);
        } else if (iM134269b2 == 4) {
            spliceNullCommand = SpliceScheduleCommand.m116269a(this.f127610a);
        } else if (iM134269b2 != 5) {
            spliceNullCommand = iM134269b2 != 6 ? null : TimeSignalCommand.m116275a(this.f127610a, jM134269b, this.f127612c);
        } else {
            spliceNullCommand = SpliceInsertCommand.m116267a(this.f127610a, jM134269b, this.f127612c);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
