package com.bytedance.sdk.component.NjR;

import com.bytedance.sdk.component.utils.YoT;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.bytedance.sdk.component.NjR.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C5931Sg {
    public static boolean YFl(List<String> list, String str) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                try {
                    if (Pattern.matches(it.next(), str)) {
                        return true;
                    }
                } catch (Throwable th) {
                    YoT.m57490Sg(th.toString());
                }
            }
        }
        return false;
    }
}
