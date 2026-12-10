package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.p188tN.C6945nc;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TTDislikeDialogAbstract extends Dialog implements C6945nc.Sg {
    private View AlY;

    /* JADX INFO: renamed from: Sg */
    protected List<FilterWord> f65251Sg;
    protected String YFl;

    /* JADX INFO: renamed from: tN */
    protected final C6945nc f65252tN;

    /* JADX INFO: renamed from: wN */
    private String f65253wN;

    public TTDislikeDialogAbstract(@NonNull Context context) {
        super(context);
        C6945nc c6945nc = new C6945nc();
        this.f65252tN = c6945nc;
        c6945nc.YFl(this);
    }

    public TTDislikeDialogAbstract(@NonNull Context context, int i3, String str) {
        super(context, i3);
        this.f65253wN = str;
        C6945nc c6945nc = new C6945nc();
        this.f65252tN = c6945nc;
        c6945nc.YFl(this);
    }

    public void destroy() {
        C6945nc c6945nc = this.f65252tN;
        if (c6945nc != null) {
            c6945nc.YFl();
        }
    }

    public C6945nc getDislikeManager() {
        return this.f65252tN;
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View layoutView = getLayoutView();
        this.AlY = layoutView;
        if (layoutView == null) {
            YoT.m57490Sg("getLayoutView,layout  may be abnormal, please check");
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        View view = this.AlY;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        setContentView(view, layoutParams);
    }

    public void onSuggestionSubmit(String str) {
        C6945nc c6945nc = this.f65252tN;
        if (c6945nc != null) {
            c6945nc.m60032tN(str);
        }
    }

    public void setMaterialMeta(String str, List<FilterWord> list) {
        this.YFl = str;
        this.f65251Sg = list;
        this.f65252tN.YFl(str);
        this.f65252tN.YFl(this.f65251Sg);
    }
}
