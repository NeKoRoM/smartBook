package com.p346my.target;

/* JADX INFO: renamed from: com.my.target.w5 */
/* JADX INFO: loaded from: classes.dex */
public class C18089w5 {

    /* JADX INFO: renamed from: a */
    public final int f129406a;

    /* JADX INFO: renamed from: b */
    public final String f129407b;

    public C18089w5() {
        this.f129406a = -1;
        this.f129407b = "none";
    }

    public C18089w5(String str, int i3) {
        this.f129407b = str;
        this.f129406a = i3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000d  */
    /* JADX INFO: renamed from: a */
    public static C18089w5 m118157a(String str) {
        int i3 = 1;
        str.hashCode();
        switch (str) {
            case "none":
                i3 = -1;
                break;
            case "portrait":
                break;
            case "landscape":
                i3 = 0;
                break;
            default:
                return null;
        }
        return new C18089w5(str, i3);
    }

    /* JADX INFO: renamed from: b */
    public static C18089w5 m118158b() {
        return new C18089w5();
    }

    /* JADX INFO: renamed from: a */
    public int m118159a() {
        return this.f129406a;
    }

    public String toString() {
        return this.f129407b;
    }
}
