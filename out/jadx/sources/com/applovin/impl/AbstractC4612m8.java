package com.applovin.impl;

import java.io.EOFException;

/* JADX INFO: renamed from: com.applovin.impl.m8 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC4612m8 {
    /* JADX INFO: renamed from: a */
    public static int m49676a(InterfaceC4538k8 interfaceC4538k8, byte[] bArr, int i3, int i4) {
        int i5 = 0;
        while (i5 < i4) {
            int iMo45806b = interfaceC4538k8.mo45806b(bArr, i3 + i5, i4 - i5);
            if (iMo45806b == -1) {
                break;
            }
            i5 += iMo45806b;
        }
        return i5;
    }

    /* JADX INFO: renamed from: a */
    public static void m49677a(boolean z2, String str) throws C4250ch {
        if (!z2) {
            throw C4250ch.m46849a(str, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49678a(InterfaceC4538k8 interfaceC4538k8, int i3) {
        try {
            interfaceC4538k8.mo45802a(i3);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49679a(InterfaceC4538k8 interfaceC4538k8, byte[] bArr, int i3, int i4, boolean z2) throws EOFException {
        try {
            return interfaceC4538k8.mo45809b(bArr, i3, i4, z2);
        } catch (EOFException e3) {
            if (z2) {
                return false;
            }
            throw e3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m49680b(InterfaceC4538k8 interfaceC4538k8, byte[] bArr, int i3, int i4) {
        try {
            interfaceC4538k8.mo45813d(bArr, i3, i4);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
