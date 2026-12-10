package com.bytedance.adsdk.ugeno.yoga;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes12.dex */
public enum DSW {
    FLEX_START(0, "flex_start"),
    CENTER(1, TtmlNode.CENTER),
    FLEX_END(2, "flex_end"),
    SPACE_BETWEEN(3, "space_between"),
    SPACE_AROUND(4, "space_around"),
    SPACE_EVENLY(5, "space_evenly");

    private final int DSW;
    private final String qsH;

    DSW(int i3, String str) {
        this.DSW = i3;
        this.qsH = str;
    }

    public static DSW YFl(int i3) {
        if (i3 == 0) {
            return FLEX_START;
        }
        if (i3 == 1) {
            return CENTER;
        }
        if (i3 == 2) {
            return FLEX_END;
        }
        if (i3 == 3) {
            return SPACE_BETWEEN;
        }
        if (i3 == 4) {
            return SPACE_AROUND;
        }
        if (i3 == 5) {
            return SPACE_EVENLY;
        }
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(i3)));
    }

    public static DSW YFl(String str) {
        str.hashCode();
        switch (str) {
            case "center":
                return CENTER;
            case "space_around":
                return SPACE_AROUND;
            case "space_evenly":
                return SPACE_EVENLY;
            case "flex_start":
                return FLEX_START;
            case "space_between":
                return SPACE_BETWEEN;
            case "flex_end":
                return FLEX_END;
            default:
                throw new IllegalArgumentException("Unknown enum value: ".concat(str));
        }
    }

    public int YFl() {
        return this.DSW;
    }
}
