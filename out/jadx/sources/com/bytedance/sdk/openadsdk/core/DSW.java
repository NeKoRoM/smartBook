package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.C6131nc;
import com.bytedance.sdk.component.utils.HandlerC6128bZ;
import com.bytedance.sdk.openadsdk.core.p165Sg.AbstractViewOnClickListenerC6640tN;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class DSW extends View implements HandlerC6128bZ.YFl {
    private View AlY;
    private boolean DSW;

    /* JADX INFO: renamed from: GA */
    private final Runnable f66073GA;
    private final Handler NjR;

    /* JADX INFO: renamed from: Sg */
    private boolean f66074Sg;
    private boolean YFl;
    private boolean YoT;

    /* JADX INFO: renamed from: eT */
    private ViewTreeObserver.OnGlobalLayoutListener f66075eT;

    /* JADX INFO: renamed from: nc */
    private final AtomicBoolean f66076nc;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private YFl f66077tN;

    /* JADX INFO: renamed from: vc */
    @Nullable
    private List<View> f66078vc;

    /* JADX INFO: renamed from: wN */
    private List<View> f66079wN;

    /* JADX INFO: loaded from: classes.dex */
    public interface YFl {
        /* JADX INFO: renamed from: Sg */
        void mo58660Sg();

        void YFl();

        void YFl(View view);

        void YFl(boolean z2);
    }

    public DSW(Context context, View view) {
        super(C6707lG.YFl());
        this.NjR = new HandlerC6128bZ(pDU.m59522Sg().getLooper(), this);
        this.f66076nc = new AtomicBoolean(true);
        this.YoT = false;
        this.f66073GA = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.DSW.3
            @Override // java.lang.Runnable
            public void run() {
                if (DSW.this.f66077tN != null) {
                    DSW.this.f66077tN.YFl(DSW.this.AlY);
                }
            }
        };
        this.AlY = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.f66075eT = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.DSW.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (DSW.this.YoT) {
                    return;
                }
                DSW.this.m58659wN();
                DSW.this.AlY();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AlY() {
        if (!this.f66074Sg || this.YFl) {
            return;
        }
        this.YFl = true;
        this.NjR.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: Sg */
    private void m58652Sg() {
        YFl yFl;
        if (!this.f66076nc.getAndSet(false) || (yFl = this.f66077tN) == null) {
            return;
        }
        yFl.YFl();
    }

    private void YFl(final boolean z2) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        com.bytedance.sdk.component.utils.DSW.m57468Sg().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.DSW.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (DSW.this.f66075eT != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(DSW.this.f66075eT);
                    } catch (Exception unused) {
                    }
                }
                if (z2) {
                    DSW.this.f66075eT = null;
                }
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    private void m58654tN() {
        YFl yFl;
        if (this.f66076nc.getAndSet(true) || (yFl = this.f66077tN) == null) {
            return;
        }
        yFl.mo58660Sg();
    }

    /* JADX INFO: renamed from: vc */
    private boolean m58657vc() {
        View view = this.AlY;
        if (view instanceof C6766qO) {
            return ((C6766qO) view).m59578EH();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: wN */
    public void m58659wN() {
        if (this.YFl) {
            this.NjR.removeCallbacksAndMessages(null);
            this.YFl = false;
        }
    }

    public void YFl() {
        YFl(this.f66079wN, (AbstractViewOnClickListenerC6640tN) null);
        YFl(this.f66078vc, (AbstractViewOnClickListenerC6640tN) null);
    }

    @Override // com.bytedance.sdk.component.utils.HandlerC6128bZ.YFl
    public void YFl(Message message) {
        if (message.what == 1 && this.YFl) {
            if (!m58657vc() || !C6740pq.YFl(this.AlY, 20, this.qsH)) {
                this.NjR.sendEmptyMessageDelayed(1, 1000L);
                return;
            }
            m58659wN();
            this.YoT = true;
            pDU.m59523tN().post(this.f66073GA);
            YFl(true);
        }
    }

    public void YFl(List<View> list, AbstractViewOnClickListenerC6640tN abstractViewOnClickListenerC6640tN) {
        if (C6131nc.m57497Sg(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(abstractViewOnClickListenerC6640tN);
                    view.setOnTouchListener(abstractViewOnClickListenerC6640tN);
                }
            }
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.DSW = false;
        m58652Sg();
        if (this.f66075eT != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.f66075eT);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m58659wN();
        this.DSW = true;
        m58654tN();
        YFl(false);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m58652Sg();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m58654tN();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        YFl yFl = this.f66077tN;
        if (yFl != null) {
            yFl.YFl(z2);
        }
    }

    public void setAdType(int i3) {
        this.qsH = i3;
    }

    public void setCallback(YFl yFl) {
        this.f66077tN = yFl;
    }

    public void setNeedCheckingShow(boolean z2) {
        this.f66074Sg = z2;
        if (!z2 && this.YFl) {
            m58659wN();
        } else {
            if (!z2 || this.YFl) {
                return;
            }
            AlY();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.f66079wN = list;
    }

    public void setRefCreativeViews(@Nullable List<View> list) {
        this.f66078vc = list;
    }
}
