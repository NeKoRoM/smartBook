package com.google.firebase.crashlytics.internal.common;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes12.dex */
class CLSUUID {

    /* JADX INFO: renamed from: b */
    private static final String f89152b = CommonUtils.m82777z(UUID.randomUUID().toString() + System.currentTimeMillis());

    /* JADX INFO: renamed from: c */
    private static final AtomicLong f89153c = new AtomicLong(0);

    /* JADX INFO: renamed from: a */
    private final String f89154a;

    CLSUUID() {
        byte[] bArr = new byte[10];
        m82749f(bArr);
        m82748e(bArr);
        m82747d(bArr);
        String strM82771t = CommonUtils.m82771t(bArr);
        Locale locale = Locale.US;
        this.f89154a = String.format(locale, "%s%s%s%s", strM82771t.substring(0, 12), strM82771t.substring(12, 16), strM82771t.subSequence(16, 20), f89152b.substring(0, 12)).toUpperCase(locale);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m82745a(long j3) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) j3);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m82746b(long j3) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j3);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: d */
    private void m82747d(byte[] bArr) {
        byte[] bArrM82746b = m82746b(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = bArrM82746b[0];
        bArr[9] = bArrM82746b[1];
    }

    /* JADX INFO: renamed from: e */
    private void m82748e(byte[] bArr) {
        byte[] bArrM82746b = m82746b(f89153c.incrementAndGet());
        bArr[6] = bArrM82746b[0];
        bArr[7] = bArrM82746b[1];
    }

    /* JADX INFO: renamed from: f */
    private void m82749f(byte[] bArr) {
        long time = new Date().getTime();
        byte[] bArrM82745a = m82745a(time / 1000);
        bArr[0] = bArrM82745a[0];
        bArr[1] = bArrM82745a[1];
        bArr[2] = bArrM82745a[2];
        bArr[3] = bArrM82745a[3];
        byte[] bArrM82746b = m82746b(time % 1000);
        bArr[4] = bArrM82746b[0];
        bArr[5] = bArrM82746b[1];
    }

    /* JADX INFO: renamed from: c */
    public String m82750c() {
        return this.f89154a;
    }

    public String toString() {
        return this.f89154a;
    }
}
