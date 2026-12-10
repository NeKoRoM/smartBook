package com.bytedance.sdk.openadsdk.p188tN;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AlY extends TTDislikeDialogAbstract {
    private YFl AlY;

    /* JADX INFO: renamed from: wN */
    private String f67387wN;

    /* JADX INFO: loaded from: classes6.dex */
    public interface YFl {
        /* JADX INFO: renamed from: Sg */
        void mo60015Sg();

        void YFl();

        void YFl(int i3, FilterWord filterWord);
    }

    public AlY(Context context, String str, List<FilterWord> list, String str2) {
        super(context, C6133qO.m57507vc(context, "tt_dislikeDialog"), str2);
        this.YFl = str;
        this.f65251Sg = list;
    }

    /* JADX INFO: renamed from: Sg */
    private void m60014Sg() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.sdk.openadsdk.tN.AlY.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (AlY.this.AlY != null) {
                    YFl unused = AlY.this.AlY;
                }
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.tN.AlY.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (AlY.this.AlY != null) {
                    AlY.this.AlY.mo60015Sg();
                }
            }
        });
    }

    private void YFl() {
        Window window = getWindow();
        if (window == null || window.getAttributes() == null) {
            return;
        }
        window.getAttributes().windowAnimations = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.p188tN.C6945nc.Sg
    public void YFl(int i3) {
        FilterWord filterWordM60030Sg;
        if (C6945nc.f67406tN == i3) {
            dismiss();
            return;
        }
        if (C6945nc.f67407wN == i3) {
            YFl yFl = this.AlY;
            if (yFl != null) {
                yFl.YFl();
                return;
            }
            return;
        }
        if (C6945nc.f67405Sg != i3 || (filterWordM60030Sg = this.f65252tN.m60030Sg()) == null || C6945nc.YFl.equals(filterWordM60030Sg)) {
            return;
        }
        YFl yFl2 = this.AlY;
        if (yFl2 != null) {
            try {
                yFl2.YFl(0, filterWordM60030Sg);
            } catch (Throwable unused) {
            }
        }
        dismiss();
    }

    public void YFl(YFl yFl) {
        this.AlY = yFl;
    }

    public void YFl(String str) {
        this.f67387wN = str;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(C6957GS.m60089tN(getContext()) - 120, -2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public View getLayoutView() {
        return new NjR(getContext(), this.f65252tN, this.f65251Sg);
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            setCanceledOnTouchOutside(true);
            setCancelable(true);
            YFl();
            m60014Sg();
            setMaterialMeta(this.YFl, this.f65251Sg);
        } catch (Throwable unused) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }
}
