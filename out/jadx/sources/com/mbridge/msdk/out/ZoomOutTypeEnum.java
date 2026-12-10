package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes11.dex */
public enum ZoomOutTypeEnum {
    FloatBall(1),
    BigView(4),
    MediumView(3),
    SmallView(2);

    private int index;

    ZoomOutTypeEnum(int i3) {
        this.index = i3;
    }

    public final int getIndex() {
        return this.index;
    }
}
