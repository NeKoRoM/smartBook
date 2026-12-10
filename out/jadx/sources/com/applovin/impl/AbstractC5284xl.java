package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.xl */
/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractC5284xl {

    /* JADX INFO: renamed from: a */
    protected final InterfaceC4883qo f60462a;

    /* JADX INFO: renamed from: com.applovin.impl.xl$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends C4250ch {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    protected AbstractC5284xl(InterfaceC4883qo interfaceC4883qo) {
        this.f60462a = interfaceC4883qo;
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo47652a(C4177ah c4177ah);

    /* JADX INFO: renamed from: a */
    public final boolean m53877a(C4177ah c4177ah, long j3) {
        return mo47652a(c4177ah) && mo47653b(c4177ah, j3);
    }

    /* JADX INFO: renamed from: b */
    protected abstract boolean mo47653b(C4177ah c4177ah, long j3);
}
