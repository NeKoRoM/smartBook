package com.bytedance.sdk.openadsdk.p188tN;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.p176wN.C6826wN;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.tN.vc */
/* JADX INFO: loaded from: classes6.dex */
public class C6948vc extends ScrollView {

    /* JADX INFO: renamed from: Sg */
    private final C6826wN f67421Sg;
    private final C6945nc YFl;

    public C6948vc(Context context, C6945nc c6945nc) {
        super(context);
        this.YFl = c6945nc;
        C6826wN c6826wN = new C6826wN(context);
        this.f67421Sg = c6826wN;
        c6826wN.setOrientation(1);
        addView(c6826wN, new FrameLayout.LayoutParams(-1, -2));
        if (c6945nc.qsH() == 0) {
            YFl();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setVerticalScrollBarEnabled(false);
    }

    /* JADX INFO: renamed from: Sg */
    private void m60041Sg(List<FilterWord> list) {
        this.f67421Sg.removeAllViews();
        for (int i3 = 0; i3 < list.size(); i3++) {
            FilterWord filterWord = list.get(i3);
            if (filterWord != null) {
                this.f67421Sg.addView(new DSW(getContext(), filterWord, this.YFl));
            }
            if (i3 < list.size() - 1) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int iM60090tN = C6957GS.m60090tN(getContext(), this.YFl.NjR() ? 16.0f : 8.0f);
                layoutParams.topMargin = iM60090tN;
                layoutParams.bottomMargin = iM60090tN;
                this.f67421Sg.addView(new C6944eT(getContext()), layoutParams);
            }
        }
    }

    private void YFl() {
        if (this.YFl.qsH() != 0) {
            return;
        }
        this.YFl.YFl(C6957GS.m60089tN(getContext()), C6957GS.AlY(getContext()));
    }

    /* JADX INFO: renamed from: tN */
    private static List<FilterWord> m60042tN(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i3 = 0;
        int i4 = -1;
        for (int i5 = 0; i5 < list.size(); i5++) {
            if (list.get(i5).hasSecondOptions()) {
                i4 = i5;
            }
        }
        if (i4 != -1 && i4 <= list.size()) {
            i3 = i4;
        }
        FilterWord filterWord = list.get(i3);
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            FilterWord next = it.next();
            if (!next.hasSecondOptions()) {
                filterWord.addOption(next);
                it.remove();
            }
        }
        return list;
    }

    public void YFl(List<FilterWord> list) {
        List<FilterWord> listM60042tN = m60042tN(list);
        if (listM60042tN == null) {
            return;
        }
        m60041Sg(listM60042tN);
    }
}
