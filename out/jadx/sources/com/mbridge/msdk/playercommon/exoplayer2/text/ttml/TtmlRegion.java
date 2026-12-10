package com.mbridge.msdk.playercommon.exoplayer2.text.ttml;

/* JADX INFO: loaded from: classes14.dex */
final class TtmlRegion {

    /* JADX INFO: renamed from: id */
    public final String f124993id;
    public final float line;
    public final int lineAnchor;
    public final int lineType;
    public final float position;
    public final float textSize;
    public final int textSizeType;
    public final float width;

    public TtmlRegion(String str) {
        this(str, Float.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public TtmlRegion(String str, float f3, float f4, int i3, int i4, float f5, int i5, float f6) {
        this.f124993id = str;
        this.position = f3;
        this.line = f4;
        this.lineType = i3;
        this.lineAnchor = i4;
        this.width = f5;
        this.textSizeType = i5;
        this.textSize = f6;
    }
}
