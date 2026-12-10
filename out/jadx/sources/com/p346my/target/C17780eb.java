package com.p346my.target;

import android.content.Context;
import android.graphics.Point;
import com.p346my.target.common.MyTargetConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.eb */
/* JADX INFO: loaded from: classes.dex */
public class C17780eb extends AbstractC17987q1 {
    /* JADX INFO: renamed from: a */
    public Map m116743a(MyTargetConfig myTargetConfig, Context context) {
        HashMap map = new HashMap();
        Point pointM117169b = C17881ka.m117169b(context);
        int i3 = pointM117169b.x;
        int i4 = pointM117169b.y;
        if (i3 != 0 && i4 != 0) {
            map.put("vpw", String.valueOf(i3));
            map.put("vph", String.valueOf(i4));
        }
        return map;
    }
}
