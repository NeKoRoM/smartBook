package com.group_ib.sdk;

import android.os.SystemClock;
import android.view.MotionEvent;
import com.json.C12918ad;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12538g0 extends C12582q implements HandlerC12590s.b {

    /* JADX INFO: renamed from: d */
    public final C12614y.a f94236d;

    /* JADX INFO: renamed from: e */
    public final a[] f94237e;

    /* JADX INFO: renamed from: f */
    public final JSONArray f94238f;

    /* JADX INFO: renamed from: g */
    public boolean f94239g;

    /* JADX INFO: renamed from: h */
    public HashSet f94240h;

    /* JADX INFO: renamed from: i */
    public long f94241i;

    /* JADX INFO: renamed from: com.group_ib.sdk.g0$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final JSONArray f94242a;

        /* JADX INFO: renamed from: b */
        public long f94243b;

        /* JADX INFO: renamed from: c */
        public float f94244c;

        /* JADX INFO: renamed from: d */
        public float f94245d;

        /* JADX INFO: renamed from: e */
        public float f94246e;

        /* JADX INFO: renamed from: f */
        public float f94247f;

        public a(int i3, MotionEvent motionEvent) {
            JSONArray jSONArray = new JSONArray();
            this.f94242a = jSONArray;
            this.f94243b = motionEvent.getEventTime();
            this.f94244c = motionEvent.getX(i3);
            this.f94245d = motionEvent.getY(i3);
            this.f94246e = motionEvent.getPressure(i3);
            this.f94247f = motionEvent.getSize(i3);
            jSONArray.put(new JSONObject().put("t", this.f94243b).put("x", this.f94244c).put("y", this.f94245d).put(TtmlNode.TAG_P, this.f94246e).put("s", this.f94247f));
        }

        /* JADX INFO: renamed from: a */
        public final void m89024a(int i3, MotionEvent motionEvent) throws JSONException {
            if (motionEvent.getActionMasked() == 2) {
                int historySize = motionEvent.getHistorySize();
                for (int i4 = 0; i4 < historySize; i4++) {
                    m89025b(motionEvent.getHistoricalEventTime(i4), motionEvent.getHistoricalX(i3, i4), motionEvent.getHistoricalY(i3, i4), motionEvent.getHistoricalPressure(i3, i4), motionEvent.getHistoricalSize(i3, i4));
                }
            }
            m89025b(motionEvent.getEventTime(), motionEvent.getX(i3), motionEvent.getY(i3), motionEvent.getPressure(i3), motionEvent.getSize(i3));
        }

        /* JADX INFO: renamed from: b */
        public final void m89025b(long j3, float f3, float f4, float f5, float f6) throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put(C12918ad.f95470l0, j3 - this.f94243b);
            this.f94243b = j3;
            float f7 = this.f94244c;
            if (f3 != f7) {
                jSONObjectPut.put("dx", f3 - f7);
                this.f94244c = f3;
            }
            float f8 = this.f94245d;
            if (f4 != f8) {
                jSONObjectPut.put("dy", f4 - f8);
                this.f94245d = f4;
            }
            float f9 = this.f94246e;
            if (f5 != f9) {
                jSONObjectPut.put("dp", f5 - f9);
                this.f94246e = f5;
            }
            float f10 = this.f94247f;
            if (f6 != f10) {
                jSONObjectPut.put("ds", f6 - f10);
                this.f94247f = f6;
            }
            this.f94242a.put(jSONObjectPut);
        }
    }

    public C12538g0(C12614y.a aVar, C12602v c12602v) {
        super(C12582q.a.swipe, c12602v);
        this.f94237e = new a[10];
        this.f94238f = new JSONArray();
        this.f94239g = false;
        this.f94240h = null;
        this.f94241i = 0L;
        this.f94236d = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    @Override // com.group_ib.sdk.HandlerC12590s.b
    /* JADX INFO: renamed from: a */
    public final C12578p mo89020a(C12600u1 c12600u1) {
        C12578p c12547i = null;
        if (c12600u1 != null) {
            int type = c12600u1.f94459c.getType();
            if (type == 4) {
                c12547i = new C12547i(c12600u1.f94459c.getType(), this.f94241i);
            } else if (type == 9) {
                c12547i = new C12562l(this.f94241i);
            } else if (type == 10) {
                c12547i = new C12547i(c12600u1.f94459c.getType(), this.f94241i);
            }
            if (c12547i != null) {
                if (this.f94240h == null) {
                    this.f94240h = new HashSet();
                }
                c12547i.f94354a = 1;
                this.f94240h.add(c12547i);
            }
        }
        return c12547i;
    }

    @Override // com.group_ib.sdk.HandlerC12590s.b
    /* JADX INFO: renamed from: a */
    public final void mo89021a() {
        HashSet hashSet = this.f94240h;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((C12578p) it.next()).f94354a = 4;
            }
        }
        ((HandlerC12518c0) this.f94236d).m88999b(this);
    }

    @Override // com.group_ib.sdk.C12582q
    /* JADX INFO: renamed from: b */
    public final JSONObject mo89022b() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("type", this.f94385a.name()).put("data", this.f94238f);
        if (jSONObjectPut != null && this.f94240h != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f94240h.iterator();
            while (it.hasNext()) {
                C12578p c12578p = (C12578p) ((C12600u1.b) it.next());
                c12578p.getClass();
                JSONArray jSONArray2 = new JSONArray();
                for (C12578p.a aVar : c12578p.f94360g) {
                    jSONArray2.put(aVar.mo89061a());
                }
                jSONArray.put(new JSONObject().put("type", c12578p.f94359f).put("num", c12578p.f94355b).put("mean_delay", c12578p.f94358e).put("data", jSONArray2));
            }
            jSONObjectPut.put("sensors", jSONArray);
        }
        return jSONObjectPut;
    }

    /* JADX INFO: renamed from: c */
    public final void m89023c(MotionEvent motionEvent) {
        a aVar;
        a aVar2;
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                Arrays.fill(this.f94237e, (Object) null);
                int actionIndex = motionEvent.getActionIndex();
                int pointerId = motionEvent.getPointerId(actionIndex);
                a[] aVarArr = this.f94237e;
                if (pointerId < aVarArr.length) {
                    aVarArr[pointerId] = new a(actionIndex, motionEvent);
                }
                this.f94241i = SystemClock.elapsedRealtimeNanos() - ((SystemClock.uptimeMillis() - (motionEvent.getEventTime() - 50)) * 1000000);
                if (((HandlerC12518c0) this.f94236d).m89000c(this)) {
                    return;
                }
                this.f94241i = 0L;
                return;
            }
            int i3 = 0;
            if (actionMasked == 1) {
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                a[] aVarArr2 = this.f94237e;
                if (pointerId2 < aVarArr2.length) {
                    a aVar3 = aVarArr2[pointerId2];
                    if (aVar3 != null) {
                        aVar3.m89024a(actionIndex2, motionEvent);
                        this.f94238f.put(aVar3.f94242a);
                    }
                    this.f94239g = true;
                }
                if (this.f94241i != 0) {
                    MobileSdkService mobileSdkService = ((HandlerC12518c0) this.f94236d).f94289b;
                    synchronized (mobileSdkService.f94149k) {
                        try {
                            InterfaceC12576o1 interfaceC12576o1 = (InterfaceC12576o1) mobileSdkService.f94149k.get("MotionCollectionCapability");
                            if (interfaceC12576o1 != null) {
                                HandlerC12590s handlerC12590s = (HandlerC12590s) interfaceC12576o1;
                                if (handlerC12590s.sendMessageDelayed(handlerC12590s.obtainMessage(C13781a.f101803n, this), 50L)) {
                                    i3 = 1;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (i3 != 0) {
                        return;
                    }
                }
                ((HandlerC12518c0) this.f94236d).m88999b(this);
                return;
            }
            if (actionMasked == 5) {
                int actionIndex3 = motionEvent.getActionIndex();
                int pointerId3 = motionEvent.getPointerId(actionIndex3);
                a[] aVarArr3 = this.f94237e;
                if (pointerId3 < aVarArr3.length) {
                    aVarArr3[pointerId3] = new a(actionIndex3, motionEvent);
                    return;
                }
                return;
            }
            if (actionMasked == 6) {
                int actionIndex4 = motionEvent.getActionIndex();
                int pointerId4 = motionEvent.getPointerId(actionIndex4);
                a[] aVarArr4 = this.f94237e;
                if (pointerId4 >= aVarArr4.length || (aVar2 = aVarArr4[pointerId4]) == null) {
                    return;
                }
                aVar2.m89024a(actionIndex4, motionEvent);
                this.f94238f.put(aVar2.f94242a);
                this.f94237e[pointerId4] = null;
                return;
            }
            if (actionMasked == 2) {
                int pointerCount = motionEvent.getPointerCount();
                while (i3 < pointerCount) {
                    int pointerId5 = motionEvent.getPointerId(i3);
                    a[] aVarArr5 = this.f94237e;
                    if (pointerId5 < aVarArr5.length && (aVar = aVarArr5[pointerId5]) != null) {
                        aVar.m89024a(i3, motionEvent);
                    }
                    i3++;
                }
            }
        } catch (Exception e3) {
            C12572n1.m89092f("ActivitySwipe", "failed to add motion event", e3);
        }
    }
}
