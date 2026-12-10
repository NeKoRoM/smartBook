package com.bytedance.sdk.openadsdk.core.qsH;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.p165Sg.C6641vc;
import com.bytedance.sdk.openadsdk.utils.C6957GS;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.Ne */
/* JADX INFO: loaded from: classes9.dex */
public class C6746Ne extends GestureDetector {

    /* JADX INFO: renamed from: Sg */
    private final C6641vc f66840Sg;
    private final YFl YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.Ne$YFl */
    /* JADX INFO: loaded from: classes10.dex */
    static class YFl extends GestureDetector.SimpleOnGestureListener {
        boolean YFl = false;

        YFl() {
        }

        /* JADX INFO: renamed from: Sg */
        boolean m59547Sg() {
            return this.YFl;
        }

        void YFl() {
            this.YFl = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.YFl = true;
            return super.onSingleTapUp(motionEvent);
        }
    }

    public C6746Ne(Context context) {
        this(context, new YFl());
    }

    public C6746Ne(Context context, YFl yFl) {
        super(context, yFl);
        this.YFl = yFl;
        this.f66840Sg = new C6641vc();
        setIsLongpressEnabled(false);
    }

    /* JADX INFO: renamed from: Sg */
    public boolean m59546Sg() {
        return this.YFl.m59547Sg();
    }

    public C6717nc YFl(Context context, View view, View view2) {
        if (this.f66840Sg == null) {
            return new C6717nc.YFl().YFl();
        }
        return new C6717nc.YFl().m59446vc(this.f66840Sg.YFl).m59448wN(this.f66840Sg.f66315Sg).AlY(this.f66840Sg.f66318tN).m59443tN(this.f66840Sg.AlY).m59440Sg(this.f66840Sg.f66320wN).YFl(this.f66840Sg.f66319vc).m59442Sg(C6957GS.YFl(view)).YFl(C6957GS.YFl(view2)).m59445tN(C6957GS.m60093tN(view)).AlY(C6957GS.m60093tN(view2)).AlY(this.f66840Sg.DSW).m59449wN(this.f66840Sg.qsH).m59447vc(this.f66840Sg.NjR).YFl(this.f66840Sg.YoT).m59439Sg(com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().YFl() ? 1 : 2).YFl("vessel").YFl(C6957GS.m60096wN(context)).m59444tN(C6957GS.DSW(context)).m59438Sg(C6957GS.m60094vc(context)).YFl();
    }

    void YFl() {
        this.YFl.YFl();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f66840Sg.YFl(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
