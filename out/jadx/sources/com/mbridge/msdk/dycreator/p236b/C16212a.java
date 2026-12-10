package com.mbridge.msdk.dycreator.p236b;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.b.a */
/* JADX INFO: loaded from: classes11.dex */
public final class C16212a {

    /* JADX INFO: renamed from: a */
    private int f122189a;

    /* JADX INFO: renamed from: b */
    private String f122190b;

    public C16212a(int i3, String str) {
        this.f122189a = i3;
        this.f122190b = str;
    }

    public C16212a(EnumC16213b enumC16213b) {
        if (enumC16213b != null) {
            this.f122189a = enumC16213b.m111734a();
            this.f122190b = enumC16213b.m111735b();
        }
    }

    public final String toString() {
        return "DyError{errorCode=" + this.f122189a + '}';
    }
}
