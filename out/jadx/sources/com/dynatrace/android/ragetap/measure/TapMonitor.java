package com.dynatrace.android.ragetap.measure;

import android.view.MotionEvent;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.ragetap.detection.RageTapDetector;
import com.dynatrace.android.ragetap.detection.TapData;
import com.dynatrace.android.ragetap.detection.TapEventData;
import com.dynatrace.android.window.OnTouchEventListener;

/* JADX INFO: loaded from: classes3.dex */
public class TapMonitor implements OnTouchEventListener {

    /* JADX INFO: renamed from: f */
    private static final String f69117f = Global.f68522a + "TapMonitor";

    /* JADX INFO: renamed from: a */
    private final RageTapDetector f69118a;

    /* JADX INFO: renamed from: b */
    private final MotionEventConverter f69119b;

    /* JADX INFO: renamed from: c */
    private final TimeLineProvider f69120c;

    /* JADX INFO: renamed from: d */
    private State f69121d = State.NO_TAP;

    /* JADX INFO: renamed from: e */
    private TapEventData f69122e;

    /* JADX INFO: loaded from: classes13.dex */
    enum State {
        NO_TAP,
        TAP_DOWN,
        INVALID_TAP_STATE
    }

    public TapMonitor(RageTapDetector rageTapDetector, MotionEventConverter motionEventConverter, TimeLineProvider timeLineProvider) {
        this.f69118a = rageTapDetector;
        this.f69119b = motionEventConverter;
        this.f69120c = timeLineProvider;
    }

    @Override // com.dynatrace.android.window.OnTouchEventListener
    public void onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f69122e = this.f69119b.m61642a(motionEvent, this.f69120c.m61059c());
            this.f69121d = State.TAP_DOWN;
            return;
        }
        if (actionMasked == 1) {
            if (this.f69121d == State.TAP_DOWN) {
                this.f69118a.m61630d(new TapData(this.f69122e, this.f69119b.m61642a(motionEvent, this.f69120c.m61059c())));
            }
            this.f69121d = State.NO_TAP;
            this.f69122e = null;
            return;
        }
        if (actionMasked != 2) {
            if (actionMasked == 5 || actionMasked == 6) {
                if (this.f69121d == State.TAP_DOWN) {
                    if (Global.f68523b) {
                        Utility.m61509r(f69117f, "multi-touch tap detected");
                    }
                    this.f69118a.m61628a();
                }
                this.f69121d = State.INVALID_TAP_STATE;
                this.f69122e = null;
                return;
            }
            if (Global.f68523b) {
                Utility.m61509r(f69117f, "unexpected event type detected: " + motionEvent.toString());
            }
        }
    }
}
