package com.mbridge.msdk.mbbid.out;

/* JADX INFO: loaded from: classes8.dex */
public class BidLossCode {

    /* JADX INFO: renamed from: a */
    private static int f124010a;

    private BidLossCode(int i3) {
        f124010a = i3;
    }

    public static BidLossCode bidPriceNotHighest() {
        return new BidLossCode(102);
    }

    public static BidLossCode bidTimeOut() {
        return new BidLossCode(2);
    }

    public static BidLossCode bidWinButNotShow() {
        return new BidLossCode(3001);
    }

    public int getCurrentCode() {
        return f124010a;
    }
}
