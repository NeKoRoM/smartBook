package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Path;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.YFl.Sg */
/* JADX INFO: loaded from: classes2.dex */
public class C5712Sg {
    private final List<wXo> YFl = new ArrayList();

    public void YFl(Path path) {
        for (int size = this.YFl.size() - 1; size >= 0; size--) {
            C5770vc.YFl(path, this.YFl.get(size));
        }
    }

    void YFl(wXo wxo) {
        this.YFl.add(wxo);
    }
}
